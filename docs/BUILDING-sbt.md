# Building with SBT (Phase 1)

This is the initial SBT skeleton to compile and run the server on modern JDKs. It reuses vendored jars under `third_party/` (no external downloads required at compile time).

## Prerequisites

- Java 17+ installed (Temurin recommended). The build targets `--release 11` for bytecode.
- SBT 1.10+ installed. (Running SBT will attempt to download itself/plugins; compiling with the current setup should not require additional dependencies.)

## Layout and decisions

- Sources:
  - `src/` (legacy layout)
  - `proto_src/` (generated Protobuf Java sources, from legacy Ant flow)
  - `gen/gxp/`, `gen/messages/` (generated sources, if present)
  - `test/` (JUnit tests, not yet wired fully)
- Dependencies: all vendored jars in `third_party/**` are added to the classpath (runtime and test jars). This keeps drift minimal while we bootstrap.
- Resources: `war/` is added to the classpath for static content.
- Main class: `org.waveprotocol.box.server.ServerMain`.

## Commands

- Compile Java sources:
  - `sbt compile`

- Run the server (from repo root):
  - Ensure `server.config` exists (copy from `server.config.example` and edit as needed).
  - `sbt run`
  - Optional JVM flags (example):
    - `sbt 'runMain org.waveprotocol.box.server.ServerMain'`
    - Or edit `javaOptions` in `build.sbt` to include logging or config paths.

- Package fat JAR (later):
  - After we switch to managed dependencies, enable `sbt-assembly` in `project/plugins.sbt` and set `assembly` settings in `build.sbt`.

## Notes

- GWT client is not compiled by SBT yet. We will upgrade to GWT 2.12.2 and add a dedicated module in a later phase.
- Protobuf/GXP/PST codegen is deferred to Phase 2. For now, `proto_src` (and any pre-generated sources) are compiled as-is.
- Jetty upgrade to 9.4.x and JSR 356 WebSocket adoption are addressed in modernization plan and will follow once the SBT skeleton proves out.

## Troubleshooting

- If SBT cannot resolve itself or plugins due to network restrictions, you can still compile if `third_party/` covers all runtime jars and no managed dependencies are defined (current setup). Running `sbt` requires internet on first use; consider using a local SBT launcher if necessary.
- If `gen/` directories are missing, initial compile may still pass; features depending on generated sources may be unavailable until we add codegen tasks.

