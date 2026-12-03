(ns day3.core-test
  (:require [clojure.test :refer [deftest is]]
            [day3.core :as sut]))

(deftest part1-example
  (is (= 1 (sut/part1 (sut/parse-input (slurp "resources/example1.txt")) 5)))
  (is (= 0 (sut/part1 (sut/parse-input (slurp "resources/example2.txt")) 5)))
  (is (= 0 (sut/part1 (sut/parse-input (slurp "resources/example3.txt")) 5)))
  (is (= 0 (sut/part1 (sut/parse-input (slurp "resources/example4.txt")) 7)))
  (is (= 5 (sut/part1 (sut/parse-input (slurp "resources/example5.txt")) 7)))
  (is (= 0 (sut/part1 (sut/parse-input (slurp "resources/example6.txt")) 7)))
  (is (= 1 (sut/part1 (sut/parse-input (slurp "resources/example7.txt")) 5)))
  (is (= 91 (sut/part1 (sut/parse-input (slurp "resources/example8.txt")) 7))))

(deftest part2-example
  (is (= 1 (sut/part2 (sut/parse-input (slurp "resources/example1.txt")) 5)))
  (is (= 1 (sut/part2 (sut/parse-input (slurp "resources/example2.txt")) 5)))
  (is (= 1 (sut/part2 (sut/parse-input (slurp "resources/example3.txt")) 5)))
  (is (= 1 (sut/part2 (sut/parse-input (slurp "resources/example4.txt")) 7)))
  (is (= 6 (sut/part2 (sut/parse-input (slurp "resources/example5.txt")) 7)))
  (is (= 6 (sut/part2 (sut/parse-input (slurp "resources/example6.txt")) 7)))
  (is (= 5 (sut/part2 (sut/parse-input (slurp "resources/example7.txt")) 5)))
  (is (= 196 (sut/part2 (sut/parse-input (slurp "resources/example8.txt")) 7))))
