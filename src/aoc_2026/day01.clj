(ns aoc-2026.day01
  (:require [aoc-2026.util :as util]))

(def ids (->> (util/input->lines "2026/day/1/input")
              (map parse-long)))

(defn multiply-ids [sort-fn]
  (->> (frequencies ids)
       (sort-by second sort-fn)
       (take 3)
       (map first)
       (reduce *)))

;; Part 1
(let [most-common-sort-fn >]
  (multiply-ids most-common-sort-fn))

;; Part 2
(let [least-common-sort-fn <]
  (multiply-ids least-common-sort-fn))
