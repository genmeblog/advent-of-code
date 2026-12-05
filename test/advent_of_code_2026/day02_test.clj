(ns advent-of-code-2026.day02-test
  (:require [advent-of-code-2026.day02 :as sut]
            [clojure.test :as t]
            [common :refer [read-data]]))

(def data (vec (read-data "examples" 2026 2)))

(t/deftest examples
  (t/testing "part 1"
    (t/are [id res] (= res (sut/distance (data id) false))
      0 11 1 30 2 35 3 16))
  (t/testing "part 1"
    (t/are [id res] (= res (sut/distance (data id) true))
      4 32 5 33 6 55 7 103)))

(t/deftest sut
  (t/is (= 3527 sut/part-1))
  (t/is (= 5851 sut/part-2)))
