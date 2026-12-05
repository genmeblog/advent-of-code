(ns advent-of-code-2026.day05
  (:require [clojure.string :as str]
            [common :refer [read-single-line split-line]]))

(defn parse-button
  [button]
  (condp = button
    "[bksp]" #(let [ns (subs % 0 (dec (count %)))] (if (seq ns) ns "0"))
    "[oct]" #(Long/toString (parse-long %) 8)
    (condp = (count button)
      6 (let [[a b] (re-seq #"\d" button)] #(str/replace % a b))
      3 (let [[_ a] button] #(if (= "0" %) (str a) (str % a)))
      (let [[_ op a] button
            n (parse-long (str a))]
        (if (= \* op)
          #(str (* (parse-long %) n))
          #(str (quot (parse-long %) n)))))))

(def data (mapv parse-button (split-line (read-single-line 2026 5))))

(defn up-to-three
  [fs]
  (->> (for [a fs b fs c fs] (reduce (fn [b f] (f b)) "0" [a b c]))
       (map parse-long)
       (distinct)
       (reduce +)))

(def part-1 (up-to-three data))
;; => 21013

(defn limit [s v] (if (> (count s) 4) v s))
(defn propagate [fs v] (map (fn [f] (limit (f v) v)) fs))

(defn all-combinations
  ([fs] (all-combinations (partial propagate fs) #{"0"}))
  ([propagate-fs s]
   (let [ns (->> (mapcat propagate-fs s)
                 (apply conj s))]
     (if (= s ns)
       (reduce + (map parse-long ns))
       (recur propagate-fs ns)))))

(def part-2 (all-combinations data))
;; => 39895704
