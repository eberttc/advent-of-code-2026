(ns io.loanpro.aoc.day02
  (:require [clojure.string :as string]))

(def w "roygbv")

(defn concat-color 
  [result occ letter] 
  (str result (string/join (repeat occ letter))))

(def my-input "ooybrovvorvbvrvbobbybovorvyvvbbrrbboobovvvyvbvvvvvyovyoboboyoobobvovyrrybvvobvyvvobryovyvyooovyybvooyyobyorvvvvovoyvvbboyyoobrvrvobryrvooooyvroyoryvbbobbryvrbvbvvovroboyyyrbyoovrvvvyovbyvvobovbvbvrovorbrvyovovybyvvyovvbvrbbybvoovooobvyvbvoovroyvbvbrvvorbyovrbyvbyyvborrooboovyyyybyvvyovvovoorooyovvbbyyvyyvvrvbbvvbyyyryvyoyvvvvyvbvvyorrovvvyovovbyroobvryovvbbvovoobvrvvobbbroyvvooyrovyyvobbboovbovvyobvrovvbvbvbvovoborybybobvyboyryrovrovboovbvybvvbvovobvyyyovrvvboboyyvvrorbrbbrrovvyvyyroyrrvovrbvyvoooovyboovryvvoybrvvobbvobyoooobbbvrobvyyyvvvvyvvyybvoyoyovorooovovrvyvbvvvoyrooovbboyovryrvboyvvbrbvovbyyoyovvyvvyobvvyovyvvvvbvvyrovvobyvobrbvrvbyybbyvyvovyyyorvbovyyvbvoroyorbboyrobvroyovvyyrovvovorvvyvoyoovovvybobovrvvovorborvvryrbvvryyvvvrybybvoyvyovybyvyrboyyvrrbvvrovvorvrvybbbyvobbrovvvvvrvvbvrboyryryoovrovyooybyorrooorovyyvbvyobovyvovvoooyoyvvvvobvvvvvvobvyybbbyvyyyvoovvyyvbbrbybbvoyvrooobvorbooobrvvorbvbovroyvrvvbvvbvbrr")

(defn rearrange-program [p]
  (let [occ (frequencies p)
        r-occ (get occ \r) 
        o-occ (get occ \o) 
        y-occ (get occ \y) 
        g-occ (get occ \g) 
        b-occ (get occ \b) 
        v-occ (get occ \v)]
    (cond-> ""
      (some? r-occ) (concat-color r-occ "r")
      (some? v-occ) (concat-color v-occ "v")
      (some? b-occ) (concat-color b-occ "b")
      (some? g-occ) (concat-color g-occ "g")
      (some? y-occ) (concat-color y-occ "y")
      (some? o-occ) (concat-color o-occ "o"))))


(defn robot-distance
  [program]
  (let [waypoint (string/join (repeat (inc (count program)) w))]
    (loop [[letra & resto] waypoint
           [program-key & rest-program :as actual] program 
           acumulador 0
           c 0
           first-time true]
      ;;(println "letra= " letra ",program-key= " program-key ",acumulador= " acumulador ",c= " c ",actual= " actual)
      (if (nil? program-key)
        acumulador
        (if (and first-time (= program-key \r))
          (recur resto rest-program 6 (inc c) false)
          (if (= letra program-key)
            (recur resto rest-program (+ acumulador c) 1 false)
            (recur resto actual acumulador (inc c) false)))))))

(robot-distance (rearrange-program my-input))