(ns aoc-2026.day-3-test
  (:require [clojure.test :refer :all]
            [aoc-2026.day-3 :refer :all]
            [aoc-2026.core :refer :all]
            [clojure.string :as str]))

(def input-0
  (tmap "#...#
.....
.....
.....
#...#"))

(deftest is-square-test
  (is (not (square? input-0 [0 0] [1 0])))
  (is (square? input-0 [0 0] [4 0])))

(deftest count-squares-test
  (is (= 1 (count-squares input-0 [0 0]))))

(deftest count-all-squares-test
  (is (= 1 (count-all-squares input-0)))
  (is (= 2 (count-all-squares (tmap "#..#
.##.
.##.
#..#"))))
  (is (= 2 (count-all-squares (tmap "#...#..
.......
..#...#
.......
#...#..
.......
..#...#
"))))
  (is (= 5 (count-all-squares (tmap "#.#.#
.....
#.#.#
.....
#.#.#"))))
  (is (= 30 (count-all-squares (tmap "#####
#####
#####
#####
#####
")))))

(def input-data
  (tmap (slurp "aoc-2026-inputs/input-3.txt")))

(deftest part-1-test
  (is (= 347 (count-all-squares input-data))))

;; part 2

(deftest square-rot-test
  (is (square? (tmap "#...#
.....
.....
.....
#...#")
                   [0 0]
                   [4 0]))
  (is (square? (tmap ".#...
....#
.....
#....
...#.")
                   [1 0]
                   [3 1])))

(deftest count-rotated-squares-test
  (is (= 6 (count-all-rotated-squares (tmap "#..#..#
.......
.......
#..#..#
.......
.......
#..#..#"))))
  (is (= 6 (count-all-rotated-squares (tmap "..#....
....#..
.#....#
...#...
#....#.
..#....
....#.."))))
  (is (= 5 (count-all-rotated-squares (tmap "#.###
.##.#
##.##
.#.#.
.##.#"))))
  (is (= 196 (count-all-rotated-squares (tmap "#######
#######
#######
#######
#######
#######
#######")))))

(deftest part-2-test
  (is (= 1579 (count-all-rotated-squares input-data))))
