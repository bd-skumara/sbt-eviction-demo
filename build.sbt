name := "sbt-eviction-demo"

version := "1.0"

scalaVersion := "2.13.12"

// We are using a pure Java project layout
crossPaths := false 
autoScalaLibrary := false

libraryDependencies ++= Seq(
  // 1. We explicitly ask for an older version of Guava
  "com.google.guava" % "guava" % "27.0-jre",

  // 2. We add Guice 5.1.0, which transitively depends on Guava 30.1-jre
  "com.google.inject" % "guice" % "5.1.0"
)

// FORCE version 27.0-jre to be selected despite the conflict
// dependencyOverrides += "com.google.guava" % "guava" % "27.0-jre"
