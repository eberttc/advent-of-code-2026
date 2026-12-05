(ns io.loanpro.aoc.day03-test
  (:require [clojure.test :refer [deftest is testing]]
            [io.loanpro.aoc.day03 :as day03]
            [io.loanpro.aoc.util :as util]))

(deftest calculate-squares-test
   (testing "My numbers"
     (is (= 1594 (day03/calculate-squares (util/build-matrix (util/read-resource "day03.txt")) true)) "part2")
     (is (= 364 (day03/calculate-squares (util/build-matrix (util/read-resource "day03.txt")) false)) "part1")))


