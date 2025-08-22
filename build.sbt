// Wiab.pro SBT build (Phase 1: minimal Java-only skeleton)

ThisBuild / organization := "pro.wiab"
ThisBuild / scalaVersion := "3.3.4"
ThisBuild / version      := "0.1.0-SNAPSHOT"

// Compile Java first, Scala later (we'll add Scala modules in future phases)
Compile / compileOrder := CompileOrder.JavaThenScala

// Target Java 11 bytecode while running on JDK 17+
javacOptions ++= Seq("--release", "11")

// Include top-level legacy source layout and generated sources
Compile / unmanagedSourceDirectories ++= Seq(
  baseDirectory.value / "src",
  baseDirectory.value / "proto_src",
  baseDirectory.value / "gen" / "gxp",
  baseDirectory.value / "gen" / "messages"
)

Test / unmanagedSourceDirectories += baseDirectory.value / "test"

// Bring in vendored jars from third_party to minimize drift initially
Compile / unmanagedJars ++= (baseDirectory.value / "third_party" ** "*.jar").classpath
Test / unmanagedJars    ++= (baseDirectory.value / "third_party" / "test" ** "*.jar").classpath

// Serve static assets from war/ via classpath resources (Jetty will still serve filesystem if desired)
Compile / resourceDirectories += baseDirectory.value / "war"

// Prefer forking when running, to mimic production flags when needed
fork := true

// Server entrypoint
Compile / mainClass := Some("org.waveprotocol.box.server.ServerMain")

// Assembly settings (Phase 1 placeholder): enable when migrating off unmanaged jars
// assembly / mainClass := (Compile / mainClass).value
// assembly / assemblyJarName := s"${name.value}-server-${version.value}.jar"

// Optional: When moving to managed dependencies, uncomment and pin versions
// libraryDependencies ++= Seq(
//   "org.eclipse.jetty" % "jetty-server"        % "9.4.x",
//   "org.eclipse.jetty" % "jetty-servlet"       % "9.4.x",
//   "org.eclipse.jetty" % "jetty-webapp"        % "9.4.x",
//   "org.eclipse.jetty.websocket" % "websocket-server"  % "9.4.x",
//   "org.eclipse.jetty.websocket" % "websocket-servlet" % "9.4.x",
//   // javax servlet api for Jetty 9.4 line
//   "javax.servlet" % "javax.servlet-api" % "3.1.0"
// )
