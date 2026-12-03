(ns advent-of-code-2026.day03
  (:require [common :refer [read-data]]))

(defn ids
  [data]
  (-> (for [[rid r] (map-indexed vector data)
            [cid c] (map-indexed vector r)
            :when (= \# c)]
        [rid cid])
      (set)))

(defn process-squares
  [data]
  (let [tset (ids data)]
    (for [[a b] tset
          [c d] tset
          :let [diff1 (- c a)
                diff2 (- d b)]
          :when (and (not (pos? diff1)) ;; only current line or below
                     (pos? diff2) ;; only right side, then check clockwise other two
                     (tset [(+ c diff2) (- d diff1)])
                     (tset [(+ a diff2) (- b diff1)]))]
      diff1)))

(def data (process-squares (read-data 2026 3)))

(def part-1 (count (filter zero? data)))
;; => 366

(def part-2 (count data))
;; => 1696
