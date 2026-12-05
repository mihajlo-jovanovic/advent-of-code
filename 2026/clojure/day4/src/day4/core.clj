(ns day4.core
  (:require [clojure.string :as str])
  (:gen-class))

(defn parse-input
  [input]
  (str/split-lines input))

(defn fewest-num-of-instructions [s]
  (let [valid? #(<= (count (set (remove #{\?} %))) 1)]
    (if (valid? s)
      1
      (some #(when (every? valid? (apply map vector (partition % % (repeat \?) s))) %) (range 2 (inc (count s)))))))

(defn part1
  [barcodes]
  (reduce + (map fewest-num-of-instructions barcodes)))

(defn part2
  [barcode]
  (fewest-num-of-instructions (str/replace barcode "\n" "")))

(defn -main []
  (let [barcodes (parse-input (slurp "resources/day4.txt"))]
    (println "Part 1:" (part1 barcodes))
    (println "Part 2:" (part2 (slurp "resources/day4.txt")))))

(comment
  (def barcode (slurp "resources/day4.txt"))
  (def barcodes (parse-input barcode))
  (part1 barcodes)
  (part2 barcode))
