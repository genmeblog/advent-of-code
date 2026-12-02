(ns advent-of-code-2026.day02
  (:require [common :refer [read-single-line]]))

(def data (read-single-line 2026 2))

(def waypoints (cycle "roygbv"))

(defn next-color
  [curr goal]
  (let [[p r] (split-with (complement #{goal}) curr)]
    (if (seq p)
      [(count p) r]
      (update (next-color (rest r) goal) 0 inc))))

(def waypoints-order {\r 0 \v 1 \b 2 \g 3 \y 4 \o 5})

(defn distance
  [path sort?]
  (->> (if sort? (sort-by waypoints-order path) path)
       (reduce (fn [[cnt wp] goal]
                 (let [[step nwp] (next-color wp goal)]
                   [(+ cnt step) nwp])) [0 waypoints])
       (first)))

(def part-1 (distance data false))
;; => 3527

(def part-2 (distance data true))
;; => 5851
