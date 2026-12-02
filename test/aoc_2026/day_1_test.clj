(ns aoc-2026.day-1-test
  (:require [clojure.test :refer :all]
            [aoc-2026.day-1 :refer :all]
            [aoc-2026.core :refer :all]
            [clojure.string :as str]))

(def sample-data
  (intify-seq
   (str/split "57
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
76"
              #"\n")))

(deftest by-frequency-test
  (is (= [57 43 76]
         (take 3 (by-frequency sample-data)))))

(def input-data
  (intify-seq
   (str/split (slurp "aoc-2026-inputs/input-1.txt")
              #"\n")))

(deftest part-1-test
  (is (= 609261609
         (reduce * (take 3 (by-frequency input-data))))))

;; part 2

(deftest by-frequency-asc-test
  (is (= [55 45 78]
         (take 3 (by-frequency-asc sample-data)))))

(deftest part-2-test
  (is (= 136550880
         (reduce * (take 3 (by-frequency-asc input-data))))))
