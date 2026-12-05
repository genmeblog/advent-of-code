(ns advent-of-code-2026.day01-test
  (:require [advent-of-code-2026.day01 :as sut]
            [clojure.test :as t]
            [common :refer [read-data]]))

(def data (->> (read-data "examples" 2026 1)
               (mapv parse-long)))

(t/deftest example
  (t/is (= 186276 (sut/find-sorted data >)))
  (t/is (= 193050 (sut/find-sorted data <))))

(t/deftest sut
  (t/is (= 165807936 sut/part-1))
  (t/is (= 302342992 sut/part-2)))
