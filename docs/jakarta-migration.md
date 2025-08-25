# Jakarta Migration Prep (Plan and Flags)

This document outlines the approach to migrate the server from the legacy `javax.*` stack (Jetty 9.4 / javax.servlet 3.1) to the modern `jakarta.*` stack (Jetty 11/12 or alternative containers), without changing application behavior. The build toggle and adapters are implemented; Jakarta mode is off by default. Jakarta mode compiles and runs with a minimal runtime.

## Goals

- Support building and running on a Jakarta servlet stack (`jakarta.servlet` and `jakarta.websocket`).
- Keep a simple toggle to build either legacy (javax) or Jakarta containers during the transition.
- Minimize invasive changes by leveraging the new container adapters introduced in Phase 3 (WebSocketRegistrar, ConnectorConfigurer, ResourceBaseConfigurer, ServletMappingsConfigurer, WebAppConfigurer).

## Target Containers & APIs

- Jakarta APIs
  - Servlet: `jakarta.servlet:jakarta.servlet-api` (v5+)
  - WebSocket: `jakarta.websocket:jakarta.websocket-api` (v2+)
- Containers (choose one for initial migration):
  - Jetty 11/12 (Jakarta namespace)
  - Tomcat 10+ (Jakarta namespace)
  - Undertow (Jakarta namespace)

## Source Changes (scaffolded)

- Namespace updates are localized to Jakarta-specific sources under `src-jakarta/`:
  - `jakarta.servlet.*` and `jakarta.websocket.*` imports exist in parallel adapter implementations.
  - Application code stays container-agnostic via adapters:
    - `org.waveprotocol.box.server.http.*`
    - `org.waveprotocol.box.server.ws.*`
    - Minimal touch points in `ServerRpcProvider` where adapters are invoked.

## Build Strategy & Flags

- Build-time toggle for Jakarta mode is implemented:
  - SBT setting key: `jakartaMode` (default false)
  - Enable via CLI: `sbt -Djakarta=true compile` or `sbt -Djakarta=true run`
  - When enabled: dependencies and adapters switch to Jakarta variants; Jakarta sources under `src-jakarta/` are used.
  - Java bytecode: Jakarta mode compiles with `--release 11`; default javax compiles with `--release 8`.

Dependencies and versions in Jakarta mode:
- Jetty 11.x (jakarta.servlet), websocket-jakarta-server
- Jakarta APIs: `jakarta.servlet:5.x`, `jakarta.websocket:2.x`
- Guice 5.1.0 (+ servlet + assistedinject)
- Guava 32.1.3-jre
- slf4j-simple 2.0.x
- Dependency mapping (javax → jakarta):
  - `javax.servlet:javax.servlet-api:3.1.0` → `jakarta.servlet:jakarta.servlet-api:5.0.x`
  - `javax.websocket:javax.websocket-api:1.1` → `jakarta.websocket:jakarta.websocket-api:2.0.x`
  - `org.eclipse.jetty:jetty-*-9.4.x` → `org.eclipse.jetty:jetty-*-11.x/12.x` (Jakarta)
  - `org.eclipse.jetty.websocket:javax-websocket-server-impl` → `org.eclipse.jetty.websocket:websocket-jakarta-server` (JSR‑356 impl for Jetty 11)

## Packaging & Compatibility

- Keep both modes runnable during transition; CI matrix can build both javax and jakarta to ensure parity.
- Validate `/statusz/socket` and the WebSocket handshake test page across both modes.
- Jakarta mode wires servlets: static resources (`/static/*`, `/webclient/*`, `/render/*`), `/statusz/socket`, login (`/auth/signin`), root (`/`), search endpoints (`/search/*`, `/searches`, `/notification/*`), attachments (`/attachment/*`, `/thumbnail/*`, `/attachmentsInfo`), helpers (`/waveref/*`, `/folder/*`, `/locale/*`), shared pages (`/render/wavelist`, `/render/wave/*`), profiles (`/profile/*`), contacts (`/contact/*`), robots APIs (`/robot/dataapi`, `/robot/dataapi/rpc`, `/robot/rpc`), robots/sitemap (`/robots.txt`, `/sitemap.txt`), and gadgets (`/gadget/gadgetlist`, `/gadgets/*`).
  - Persistence uses memory/file by default; MongoDB and migration tools are not wired yet.
- Logging via SLF4J remains unchanged; ensure container logging bridges are compatible.

## Phased Migration Plan

1) Phase 3C – Jakarta Toggle (no behavior change)
   - Introduce `jakartaMode` setting and dependency sets (javax vs jakarta) in SBT.
   - Provide Jakarta adapter implementations (parallel to Jetty 9.4 ones) under `http/` and `ws/` packages.
   - Ensure compile succeeds for both modes.

2) Phase 4 – Source Namespace Updates
   - Update imports from `javax.*` to `jakarta.*` where still referenced in non-adapter code (minimized by current adapter design).
   - Run full compile + functional checks on Jakarta container.

3) Phase 5 – Default to Jakarta
   - Flip the default to Jakarta mode after parity and stability.
   - Keep `javax` mode available for a transitional period (optional).

## Risks & Mitigations

- Legacy client code (GWT) and generated sources: ensure server-only build remains isolated. Client rebuild will be handled separately (GWT 2.12.x Jakarta artifacts or split modules).
- WebSocket differences across containers: continue to use standard JSR 356 adapters to reduce surface area.
- Third-party jars in `third_party/`: continue excluding vendored Jetty in the classpath to avoid conflicts.

## Running Jakarta Mode

- First time: `sbt -Djakarta=true compile`
- Run the server: `sbt -Djakarta=true run`
- If port 9898 is in use, change in `server.config` (`HTTP_FRONTEND_ADDRESSES`) or override via:
  - `sbt -Djakarta=true "set Compile / javaOptions += \"-DHTTP_FRONTEND_ADDRESSES=localhost:9899\"" run`
- Verify:
  - Status: `http://localhost:9898/statusz/socket` (or your port)
  - WebSocket: `http://localhost:9898/static/ws-test.html` connects to `/socket`

## Current Exclusions (Jakarta)

- Robots registration and active robot modules
- `server/rpc/render/*` template helpers
- MongoDB persistence and migration tools

Notes:
- Search has been re-enabled in Jakarta mode: Jakarta variants of `SearchServlet`, `NotificationServlet`, `SearchesServlet`, and `AbstractSearchServlet` are provided under `src-jakarta/`, and the core search/indexing (`org.waveprotocol.box.server.search.*`) is compiled for Jakarta. Default search type remains `lucene`; switching to `memory` is supported via `SEARCH_TYPE` in `server.config`.
- Jakarta Template usage binds `jakarta.servlet.ServletContext` programmatically in `JettyWebAppConfigurer` for render pages.
- Commons FileUpload is wired via `RequestContext` to accommodate `jakarta.servlet` signatures.

## Next Steps (actionable)

- Re-enable Search and render helpers by porting or isolating javax-era dependencies under `src-jakarta/`.
- Wire MongoDB persistence or keep memory/file only.
- Once parity is established, consider flipping the default to Jakarta mode and keep `javax` as a fallback for a transition period.
