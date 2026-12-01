(ns day1.core-test
  (:require [clojure.test :refer [deftest  is]]
            [day1.core :as sut]))

(def example "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(deftest solve-sample
  (let [ids (sut/parse-input example)]
    (is (= 186276 (sut/solve ids >)))
    (is (= 193050 (sut/solve ids <)))))
