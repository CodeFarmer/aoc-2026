(ns aoc-2026.day-2-test
  (:require [clojure.test :refer :all]
            [aoc-2026.day-2 :refer :all]
            [aoc-2026.core :refer :all]
            [clojure.string :as str]))

(def rainbow (cycle "roygbv"))

(deftest distance-to-test
  (is (= 1 (distance-to \o rainbow)))
  (is (= 5 (distance-to \v rainbow))))

(deftest total-distance-test
  (is (= 16 (total-distance "obbvb" rainbow)))
  (is (= 11 (total-distance "roygbv" rainbow)))
  (is (= 30 (total-distance "vbgyor" rainbow)))
  (is (= 35 (total-distance "vvvvvv" rainbow))))

(def input-path (str/trim (slurp "aoc-2026-inputs/input-2.txt")))

(deftest part-1-test
  (is (= 3790 (total-distance input-path rainbow))))

;; part 2

(deftest choose-max-step-test
  (is (= \r) (choose-max-step "rybryb" rainbow))
  (is (= \y) (choose-max-step "byb" rainbow)))

(deftest max-distance-test
  (is (= 32 (max-distance "rybryb" rainbow)))
  (is (= 33 (max-distance "vrvbvg" rainbow)))
  (is (= 55 (max-distance "groovyyoyo" rainbow)))
  (is (= 103 (max-distance "roygbvroygbvroygbv" rainbow))))

(deftest part-2-test
  (is (= 6409 (max-distance input-path rainbow))))
