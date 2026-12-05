(ns day5.core
  (:require [clojure.string :as str])
  (:gen-class))

(defn parse-button [s]
  (condp re-matches s
    #"\[(\d+)\]"    :>> (fn [[_ a]] [:append (parse-long a)])
    #"\[\*(\d+)\]"  :>> (fn [[_ a]] [:multiply (parse-long a)])
    #"\[\/(\d+)\]"  :>> (fn [[_ a]] [:divide (parse-long a)])
    #"\[(\d+)->(\d+)\]"  :>> (fn [[_ a b]] [:replace (parse-long a) (parse-long b)])
    #"\[oct\]" [:oct]
    #"\[bksp\]" [:bksp]
    (throw (ex-info "Unknown op" {:s s}))))

(defn parse-input
  [input]
  (map parse-button (str/split input #" ")))

(defn compile-button [[type a b]]
  (case type
    :append #(if (zero? %) a (+ a (* 10 %)))
    :divide #(quot % a)
    :multiply #(* % a)
    :replace #(parse-long (str/replace (str %) (char (+ 48 a)) (char (+ 48 b))))
    :oct #(parse-long (Long/toString % 8))
    :bksp #(quot % 10)))

(defn part1
  [buttons]
  (reduce + (distinct (map (fn [coll] (reduce #(%2 %1) 0 (map compile-button coll))) (for [x buttons y buttons z buttons] [x y z])))))

(defn step [buttons nums]
  (set (for [b buttons
             n nums]
         (let [res ((compile-button b) n)]
           (if (> res 9999) n res)))))

(defn first-duplicate [coll]
  (let [r (reduce (fn [seen x]
                    (if (contains? seen x) (reduced x) (conj seen x)))
                  #{} coll)]
    (when-not (set? r) r)))

(defn part2 [buttons]
  (first-duplicate (map  #(reduce + (last (take % (iterate (partial step buttons) [0])))) (range 1 ##Inf))))

(defn -main []
  (let [data (parse-input (str/trim-newline (slurp "resources/day5.txt")))]
    (println "Part 1:" (part1 data))
    (println "Part 2:" (part2 data))))
