(ns aoc-2026.util
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn input->lines [input]
  (->> (io/resource input)
       slurp
       str/split-lines))