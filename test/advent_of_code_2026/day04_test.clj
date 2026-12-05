(ns advent-of-code-2026.day04-test
  (:require [advent-of-code-2026.day04 :as sut]
            [clojure.test :as t]
            [common :refer [read-data]]))

(def data-1 (read-data "examples" 2026 4))
(def data-2 (reduce str (read-data "examples" 2026 4 1)))

(t/deftest example
  (t/testing "part 1"
    (t/is (= 16 (reduce + (map sut/find-lowest data-1)))))
  (t/testing "part 2"
    (t/is (= 16 (sut/find-lowest data-2)))))

(t/deftest sut
  (t/is (= 7874 sut/part-1))
  (t/is (= 1772 sut/part-2)))
