(ns advent-of-code-2026.day01
  (:require [common :refer [read-data]]))

(def data (->> (read-data 2026 1)
               (mapv parse-long)))

(defn find-sorted
  [data op]
  (->> (frequencies data)
       (sort-by second op)
       (take 3)
       (map first)
       (apply *)))

(def part-1 (find-sorted data >))
;; => 165807936

(def part-2 (find-sorted data <))
;; => 302342992
