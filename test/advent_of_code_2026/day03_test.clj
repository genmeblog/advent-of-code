(ns advent-of-code-2026.day03-test
  (:require [advent-of-code-2026.day03 :as sut]
            [clojure.test :as t]
            [common :refer [read-data-as-blocks]]))

(def data (mapv sut/process-squares (read-data-as-blocks "examples" 2026 3)))

(t/deftest examples
  (t/testing "part 1"
    (t/are [id res] (= res (count (filter zero? (data id))))
      0 1 1 1 2 1 3 1
      4 2 5 2 6 2 7 2
      8 5 9 30))
  (t/testing "part 2"
    (t/are [id res] (= res (count (data id)))
      10 1 11 1 12 1 13 1
      14 6 15 6
      16 5 17 196)))

(t/deftest sut
  (t/is (= 366 sut/part-1))
  (t/is (= 1696 sut/part-2)))
