(defproject day2 "0.1.0-SNAPSHOT"
  :description "Advent of Code 2026 - Day 2"
  :dependencies [[org.clojure/clojure "1.12.7"]]
  :main ^:skip-aot day2.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})
