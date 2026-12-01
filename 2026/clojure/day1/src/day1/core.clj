(ns day1.core
  (:require [clojure.string :as s])
  (:gen-class))

(defn parse-input
  [s]
  (map parse-long (s/split-lines s)))

(defn solve
  [ids op]
  (->> ids frequencies (sort-by val op) (take 3) (map first) (reduce *)))

(defn -main []
  (let [ids (parse-input (slurp "resources/day1.txt"))]
    (println "Part 1: " (solve ids >))
    (println "Part 2: " (solve ids <))))
