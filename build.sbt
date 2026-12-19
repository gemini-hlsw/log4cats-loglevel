Global / onChangedBuildSource := ReloadOnSourceChanges

ThisBuild / crossScalaVersions := List("3.10.1")
ThisBuild / tlBaseVersion      := "0.4"

ThisBuild / tlCiReleaseBranches     := Seq("master")
ThisBuild / lucumaSlackNotifyBranch := "master"

lazy val root = project
  .in(file("."))
  .settings(
    name    := "log4cats-loglevel",
    scalacOptions += "-language:implicitConversions",
    libraryDependencies ++= Seq(
      "org.typelevel" %%% "cats-effect"   % "3.7.1",
      "org.typelevel" %%% "log4cats-core" % "2.8.0"
    ),
    useYarn := true,
    Compile / npmDependencies ++= Seq(
      "loglevel" -> "1.9.2"
    )
  )
  .enablePlugins(ScalaJSBundlerPlugin)
