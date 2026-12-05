(ns io.loanpro.aoc.util
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn read-resource
 [name]
  (if-let [res (io/resource name)]
    (str/trimr (slurp res))
    (throw (ex-info (str "Resource not found: " name) {:resource name}))))

(defn build-matrix
  [grid]
  (mapv vec (str/split-lines grid)))
