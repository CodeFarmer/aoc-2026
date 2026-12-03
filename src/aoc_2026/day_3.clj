(ns aoc-2026.day-3
  (:require [aoc-2026.core :refer :all]
            [clojure.string :as str]))


(defn square? [tmap [x y] length]
  (= (get-tile tmap [x y])
     (get-tile tmap [(+ x length) y])
     (get-tile tmap [(+ x length) (+ y length)])
     (get-tile tmap [x            (+ y length)])))

;; count the squares that include [x y] as their top left corner
(defn count-squares [tmap [x y]]
  (let [max-size (min (- (tmap-height tmap) y) (- (tmap-width tmap) x))]
    (count (filter #(square? tmap [x y] %) (range 1 max-size)))))

(defn count-all-squares [tmap]
  (let [tiles (tmap-find-locations tmap \#)]
    (reduce + (map #(count-squares tmap %) tiles))))

;; part 2
(defn square-rot? [tmap [x y] [d1 d2]]
  (and
   (= (get-tile tmap [x y])
      (get-tile tmap [(+ x d1) (+ y d2)])
      (get-tile tmap [(- (+ x d1) d2) (+ y d1 d2)])
      (get-tile tmap [(- x d2) (+ y d1)]))))

;; count the squares that include [x y] as their origin
(defn count-rotated-squares [tmap [x y]]
  (let [max-size (max (- (tmap-height tmap) y) (- (tmap-width tmap) x))]
    (count (for [d1 (range 1 max-size)
                 d2 (range 0 max-size)
                 :when (square-rot? tmap [x y] [d1 d2])]
             [d1 d2]))))

(defn count-all-rotated-squares [tmap]
  (let [tiles (tmap-find-locations tmap \#)]
    (reduce + (pmap #(count-rotated-squares tmap %) tiles))))

;; TODO count-squares etc can be implemented in terms of count-squares-rot
