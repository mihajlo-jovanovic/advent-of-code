(ns day3.core
  (:require [clojure.string :as str])
  (:gen-class))

(defn parse-input
  [input]
  (let [lines (str/split-lines input)]
    (set (for [[y line] (map-indexed vector lines)
               [x c] (map-indexed vector line)
               :when  (= c \#)]
           [x y]))))

(defn corners [p d]
  (map #(mapv + p %) [[d 0] [0 d] [d d]]))

(defn count-squares [p m d]
  (let [c (corners p d)]
    (if (every? m c)
      1
      0)))

(defn count-squares-any-size [f p m n]
  (reduce + (map #(f p m (inc %)) (range n))))

(defn part1
  [m n]
  (reduce + (map #(count-squares-any-size count-squares % m n) m)))

(defn rotate-square
  "Corners of the square inscribed in the n-square at [x y],
   with each corner shifted k steps along the perimeter."
  [[x y] n k]
  [[(+ x k)       y]
   [(+ x n)       (+ y k)]
   [x             (+ y (- n k))]
   [(+ x (- n k)) (+ y n)]])

(defn count-squares-p2 [p m d]
  (reduce #(let [c (rotate-square p d %2)]
             (if (every? m c)
               (inc %1)
               %1)) 0 (range d)))

(defn part2
  [m n]
  (reduce + (map #(count-squares-any-size count-squares-p2 % m n) (for [x (range n) y (range n)] [x y]))))

(defn -main []
  (let [data (parse-input (slurp "resources/day3.txt"))]
    (println "Part 1:" (part1 data 141))
    (println "Part 2:" (part2 data 141))))

(comment
  (def data (parse-input (slurp "resources/day3.txt")))
  (part1 data 141)
  (part2 data 141))
