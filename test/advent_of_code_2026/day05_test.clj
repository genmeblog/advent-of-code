(ns advent-of-code-2026.day05-test
  (:require [advent-of-code-2026.day05 :as sut]
            [clojure.test :as t]
            [common :refer [split-line read-single-line]]))

(def data (mapv sut/parse-button (split-line (read-single-line "examples" 2026 5))))

(t/deftest example
  (t/is (= 4268 (sut/up-to-three data)))
  (t/is (= 35332647 (sut/all-combinations data))))

(t/deftest sut
  (t/is (= 21013 sut/part-1))
  (t/is (= 39895704 sut/part-2)))
