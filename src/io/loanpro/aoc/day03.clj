(ns io.loanpro.aoc.day03
  (:require [io.loanpro.aoc.util :as util]))

(def matrix (util/build-matrix (util/read-resource "day03.txt")))

(def target \#)

(defn valid-square?
  [row col row-step col-step]
  (and (= (get-in matrix [(+ row row-step) (+ col col-step)]) target)
        (= (get-in matrix [(- row col-step) (+ col row-step)]) target)
        (= (get-in matrix [(+ row (- row-step col-step))
                           (+ col col-step row-step)]) target)))

(defn count-square-for-step
  [{:keys [row col] :as state} [row-step col-step]]
  (if (valid-square? row col row-step col-step)
    (update state :square-count inc)
    state))

(defn count-squares-at-col
   [{:keys [row max-step col-step-limit] :as state} col]
  (if (= target (get-in matrix [row col]))
    (->> (for [row-step (range 1 max-step)
               col-step (range 0 col-step-limit)]
           [row-step col-step])
         (reduce count-square-for-step (assoc state :col col))) 
    state))

(defn count-squares-in-row
  [{:keys [col-count] :as state} row]
  (->> col-count
       range
       (reduce count-squares-at-col (assoc state :row row))))

(defn calculate-squares
  [matrix part2?]
  (let [row-count (count matrix)
        col-count (count (get matrix 0))
        max-step (max row-count col-count)
        col-step-limit (if part2? max-step 1)
        state {:square-count 0 :col-count col-count :col-step-limit col-step-limit :max-step max-step}]
    (->> row-count
         range
         (reduce count-squares-in-row state)
         :square-count)))

(calculate-squares matrix true)