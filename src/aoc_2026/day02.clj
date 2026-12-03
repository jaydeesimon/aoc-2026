(ns aoc-2026.day02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def input (slurp (io/resource "2026/day/2/input")))

(def pattern "roygbv")

(def positions (->> pattern
                    (map-indexed (fn [idx e]
                                   [e idx]))
                    (into {})))

;; I want the distance between \r and \r
;; to equal 6 and not 0 so shift by -1 and
;; then +1 to make the result range from 1 to 6.
;; distance = 1 + ((end - start - 1) % 6)
(defn color-distance [color1 color2]
  (let [position1 (get positions color1)
        position2 (get positions color2)]
    (inc (mod (- position2 position1 1)
              (count pattern)))))

(defn distance [start-color program]
  (let [program* (concat [start-color] program)]
    (->> (partition 2 1 program*)
         (map (fn [[color1 color2]]
                (color-distance color1 color2)))
         (reduce +))))

;; Part 1
(distance \r input)
