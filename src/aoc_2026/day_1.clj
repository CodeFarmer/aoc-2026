(ns aoc-2026.day-1
  (:require [aoc-2026.core :refer :all]
            [clojure.string :as str]))

(defn by-frequency-asc [aseq]
  (map first (sort-by second (counts aseq))))

(defn by-frequency [aseq]
  (reverse (by-frequency-asc aseq)))


