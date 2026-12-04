(ns advent-of-code-2026.day04
  (:require [common :refer [read-data]]))

(def data (read-data 2026 4))

(defn maybe-merge
  [a b]
  (or (->> (map vector a b)         
           (reduce (fn [buff [c1 c2]]
                     (cond
                       (or (= c1 c2) (= c1 \?)) (conj buff c2)
                       (= c2 \?) (conj buff c1)
                       :else (reduced nil))) []))
      (reduced nil)))

(defn merge-substrings
  [[f & sublabels]]
  (reduce maybe-merge f sublabels))

(defn substrings
  [label]
  (let [cnt (count label)
        labelenh (concat label (repeat cnt \?))]
    (for [i (range cnt)]
      (partition (inc i) labelenh))))

(defn find-lowest
  [label]
  (->> label
       (substrings)
       (map merge-substrings)
       (drop-while nil?)
       (first)
       (count)))

(def part-1 (reduce + (map find-lowest data)))
;; => 7874

(def part-2 (find-lowest (reduce str data)))
;; => 1772
