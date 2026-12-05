(ns day5.core-test
  (:require [clojure.test :refer [deftest is]]
            [day5.core :as sut]))

(def example "[9] [*9] [/2] [1->9] [oct] [bksp]")

(deftest parse-button-test
  (is (= [:append 9] (sut/parse-button "[9]")))
  (is (= [:multiply 9] (sut/parse-button "[*9]")))
  (is (= [:divide 2] (sut/parse-button "[/2]")))
  (is (= [:replace 1 9] (sut/parse-button "[1->9]")))
  (is (= [:oct] (sut/parse-button "[oct]")))
  (is (= [:bksp] (sut/parse-button "[bksp]"))))

(deftest part1-example
  (is (= nil (sut/part1 (sut/parse-input example)))))

(deftest part2-example
  (is (= nil (sut/part2 (sut/parse-input example)))))
