val scala3Version = "3.10.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "aoc_2026",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.20" % "test"
  )
