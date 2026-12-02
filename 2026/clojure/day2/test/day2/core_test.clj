(ns day2.core-test
  (:require [clojure.test :refer [deftest is]]
            [day2.core :as sut]))

(deftest part1-example
  (is (= 16 (sut/part1 "obbvb")))
  (is (= 11 (sut/part1 "roygbv")))
  (is (= 30 (sut/part1 "vbgyor")))
  (is (= 35 (sut/part1 "vvvvvv"))))

(deftest part2-example
  (is (= 32 (sut/part2 "rybryb")))
  (is (= 33 (sut/part2 "vrvbvg")))
  (is (= 55 (sut/part2 "groovyyoyo")))
  (is (= 103 (sut/part2 "roygbvroygbvroygbv"))))
