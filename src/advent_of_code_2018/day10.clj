(ns advent-of-code-2018.day10
  (:require [common :refer [read-data]]
            [clojure2d.core :as c2d]
            [fastmath.core :as m]))

(set! *unchecked-math* :warn-on-boxed)
(set! *warn-on-reflection* true)

(def ^:const ^int mini Integer/MIN_VALUE)
(def ^:const ^int maxi Integer/MAX_VALUE)

(def coords (mapv #(let [[x y vx vy] (map read-string (rest (re-find #"position=<([-\s]?\d+),\s+([-\s]?\d+)>\svelocity=<([-\s]?\d+),\s+([-\s]?\d+)>" %)))]
                   [[x y] [vx vy]])
                (read-data 2018 10)))

(defn min-max [[^long minx ^long miny ^long maxx ^long maxy] [^long x ^long y]]
  [(min minx x) (min miny y) (max maxx x) (max maxy y)])

(defn max-coord [^long mx [^long x ^long y]] (max mx x y (Math/abs x) (Math/abs y)))

(defn next-move
  ([^long scale [[^long x ^long y] [^long vx ^long vy :as v]]]
   [[(+ x (* scale vx)) (+ y (* scale vy))] v])
  ([v] (next-move 1 v)))



(defn animate
  [canvas _ _ [crds ^long time ^long curr-area :as state]]
  (let [[^long minx ^long miny ^long maxx ^long maxy :as varea] (reduce min-max [maxi maxi mini mini] (mapv first crds))
        ex (- maxx minx)
        hx (* ex 0.5)
        area (* ex (- maxy miny))]
    (if (< area curr-area) ; draw only when current area is smaller
      (do
        (-> canvas
            (c2d/set-background :black 50)
            (c2d/set-color :red))
        (doseq [[[x y]] crds
                :let [sx (m/norm x (- minx 10) (+ maxx 10) 0 (c2d/width canvas))
                      sy (m/norm y (- miny hx) (+ maxy hx) 0 (c2d/height canvas))]]
          (c2d/ellipse canvas sx sy 10 10))
        (-> canvas
            (c2d/set-color :white)
            (c2d/text (str time) 20 20))
        [(mapv next-move crds) (inc time) area])
      state)))

(def c (c2d/canvas 800 800 :highest))

(defn calc-extent [f]
  (reduce max-coord Integer/MIN_VALUE (mapv f coords)))

(def initial-time
  (let [extent (calc-extent first)
        vextent (calc-extent second)]
    (long (* 0.93 (long (/ ^long extent ^long vextent))))))

(c2d/show-window {:canvas c
                  :draw-state [(map (partial next-move initial-time) coords) initial-time maxi]
                  :draw-fn animate
                  :window-name "d10"})

(defmethod c2d/key-pressed ["d10" \space] [_ _]
  (c2d/save c "images/day10.jpg"))
