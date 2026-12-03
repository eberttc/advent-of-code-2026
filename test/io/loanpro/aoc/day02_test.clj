(ns io.loanpro.aoc.day02-test
  (:require [clojure.test :refer [deftest is testing]]
            [io.loanpro.aoc.day02 :as day02]))

(deftest multiply-ids-test
   (testing "My numbers"
     (is (= 3384 (day02/robot-distance day02/my-input)))
     (is (= 5587 (day02/robot-distance (day02/rearrange-program day02/my-input))))))


