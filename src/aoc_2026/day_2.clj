(ns aoc-2026.day-2
  (:require [aoc-2026.core :refer :all]
            [clojure.string :as str]))

(defn distance-to
  [x aseq]
  (count (take-while #(not (= x %)) aseq)))

(defn total-distance
  ([astr aseq]
   (total-distance 0 astr aseq))
  ([acc astr aseq]
   (if (empty? astr)
     acc
     (let [d (inc (distance-to (first astr) (rest aseq)))]
       (recur (+ acc d) (rest astr) (drop d aseq))))))

(defn choose-max-step
  ; this ends up calling distance-to about a hojillion times
  ([steps aseq]
   (reduce (fn [x y] (if (>
                          (distance-to y (rest aseq))
                          (distance-to x (rest aseq)))
                       y
                       x))
           steps)))

(defn max-distance
  ([astr aseq]
   (max-distance 0 (counts astr) aseq))
  ([acc possibility-map aseq]
   (if (empty? possibility-map)
     acc
     (let [steps (keys possibility-map)
           m (choose-max-step steps aseq)
           map' (if (= 1 (get possibility-map m))
                  (dissoc possibility-map m)
                  (update possibility-map m dec))
           d (inc (distance-to m (rest aseq)))]
       (recur (+ acc d) map' (drop d aseq))))))
