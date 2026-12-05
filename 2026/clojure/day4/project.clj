(defproject day4 "0.1.0-SNAPSHOT"
  :description "Advent of Code 2026 - Day 4"
  :dependencies [[org.clojure/clojure "1.12.7"]]
  :main ^:skip-aot day4.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})
