(ns io.loanpro.aoc.day01-test
  (:require [clojure.test :refer [deftest is testing]]
            [io.loanpro.aoc.day01 :as day01]))

(deftest multiply-ids-test
  (testing "Sample numbers"
    (is (= 186276 (day01/multiply-ids (day01/three-most-common-ids day01/sample-id-numbers))))
    (is (= 193050 (day01/multiply-ids (day01/three-least-common-ids day01/sample-id-numbers)))))
   (testing "My numbers"
     (is (= 50516100 (day01/multiply-ids (day01/three-most-common-ids day01/my-input-numbers))))
     (is (= 65444400 (day01/multiply-ids (day01/three-least-common-ids day01/my-input-numbers))))))


