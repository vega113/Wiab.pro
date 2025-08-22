# Building with SBT (Phase 1)

This is the initial SBT skeleton to compile and run the server on modern JDKs. It reuses vendored jars under `third_party/` (no external downloads required at compile time).

## Prerequisites

- Java 17+ installed (Temurin recommended). The build targets `--release 8` for bytecode in Phase 1 to accommodate legacy source (use of `_` identifiers).
- SBT 1.10+ installed.
- Protobuf compiler (`protoc`) available on PATH. Any modern version should work; `.protodevel` files are copied to `.proto` temporarily for compatibility. (Original project used protoc 2.5.0.)
- Apache Ant installed (used to run the GXP generator task).

Quick setup (macOS Apple Silicon)
- Run: `bash tools/install-macos-deps.sh`
- This uses Homebrew to install `protobuf` (protoc) and `ant`, and downloads a modern `protobuf-java` runtime jar (4.29.3) into `third_party/runtime/protobuf/` to match the generated sources.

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
  - First-time setup: `sbt prepareServerConfig` (generates `server.config` via Ant with localhost defaults)
  - Then: `sbt run`
  - Defaults in `build.sbt` set:
    - `-Dwave.server.config=server.config`
    - `-Djava.util.logging.config.file=wiab-logging.conf`
    - `-Djava.security.auth.login.config=jaas.config`
  - To override: `sbt "set Compile / javaOptions += \"-Dwave.server.config=/path/to/server.config\"" run`

- Package fat JAR (later):
  - After we switch to managed dependencies, enable `sbt-assembly` in `project/plugins.sbt` and set `assembly` settings in `build.sbt`.

## Backend tests

- Preferred (offline, via Ant): `sbt testBackend`
  - Requirements:
    - Ant installed (used to invoke the legacy JUnit runner).
    - JUnit jar present under `third_party/test/junit/` (e.g. `junit-4.13.2.jar`). Hamcrest is already vendored under `third_party/test/hamcrest/`.
  - Behavior: runs the same selection as Ant target `test` (excludes GWT and large tests; includes in-memory and file persistence tests).

- Optional (managed deps via SBT):
  - Set `WIAB_USE_MANAGED_TEST_DEPS=true` then run `sbt test`.
  - This enables managed Test dependencies for JUnit and the SBT JUnit interface; requires network or populated caches.

## Notes

- GWT client is not compiled by SBT yet. We will upgrade to GWT 2.12.2 and add a dedicated module in a later phase.
- SBT now performs basic code generation before compiling:
  - Protobuf Java code generated from `src/**.proto` and `src/**.protodevel` into `proto_src/` using `protoc`.
  - PST DTO sources generated into `gen/messages/` using the in-repo `pst` tool.
  - GXP templates generated into `gen/gxp/` by invoking the existing Ant `gen-gxp` target.
- Jetty upgrade to 9.4.x and JSR 356 WebSocket adoption are addressed in modernization plan and will follow once the SBT skeleton proves out.

## Troubleshooting

- If SBT cannot resolve itself or plugins due to network restrictions, you can still compile if `third_party/` covers all runtime jars and no managed dependencies are defined (current setup). Running `sbt` requires internet on first use; consider using a local SBT launcher if necessary.
- If `gen/` directories are missing, initial compile may still pass; features depending on generated sources may be unavailable until we add codegen tasks.
