(ns advent-of-code-2026.day03
  (:require [common :refer [read-data]]

            [clojure2d.core :as c2d]))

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

;; image

(comment (c2d/with-canvas [canv (c2d/canvas 850 850)]
           (c2d/set-background canv [20 20 20])
           (c2d/set-color canv [255 55 50 20])
           (c2d/scale canv 6)
           (c2d/set-stroke canv 0.3)
           (let [tset (ids (read-data 2026 3))]
             (doseq [[a b :as t1] tset
                     [c d :as t2] tset
                     :let [diff1 (- c a)
                           diff2 (- d b)
                           t3 [(+ c diff2) (- d diff1)]
                           t4 [(+ a diff2) (- b diff1)]]
                     :when (and (not (pos? diff1)) (pos? diff2)
                                (tset t3) (tset t4))]
               (c2d/path canv [t1 t2 t3 t4] true)))
           (c2d/save canv "images/advent_of_code_2026/day03.png")))
