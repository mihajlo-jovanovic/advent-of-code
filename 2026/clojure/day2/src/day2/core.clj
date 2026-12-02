(ns day2.core
  (:require [clojure.string :as str])
  (:gen-class))

(defn parse-input
  [input]
  (str/trim-newline input))

(def waypoints "roygbv")
(def n (count waypoints))
(def index (zipmap waypoints (range)))
(def priority (dissoc index \r))

(defn distance [[a b]]
  (inc (mod (- (index b) (index a) 1) n)))

(defn part1
  [program]
  (reduce + (map distance (partition 2 1 (str \r program)))))

(defn part2 [program]
  (let [lowest (apply min (keep priority program))]
    (- (* n (count program)) (- n lowest))))

(defn -main []
  (let [data (parse-input (slurp "resources/day2.txt"))]
    (println "Part 1:" (part1 data))
    (println "Part 2:" (part2 data))))
