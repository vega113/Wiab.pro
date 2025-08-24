# Jakarta Migration Prep (Plan and Flags)

This document outlines the plan to migrate the server from the legacy `javax.*` stack (Jetty 9.4 / javax.servlet 3.1) to the modern `jakarta.*` stack (Jetty 11/12 or alternative containers), without changing application behavior. This is a preparation guide — no code changes are activated by default.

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

## Source Changes (anticipated, not yet applied)

- Namespace updates:
  - `javax.servlet.*` → `jakarta.servlet.*`
  - `javax.websocket.*` → `jakarta.websocket.*`
  - Replace any container-specific classes (Jetty 9.4) with Jakarta-compliant equivalents provided by the chosen container.
- Adapters ensure these are localized primarily to:
  - `org.waveprotocol.box.server.http.*`
  - `org.waveprotocol.box.server.ws.*`
  - Minimal touch points in `ServerRpcProvider` where adapters are invoked.

## Build Strategy & Flags

- Add a build-time toggle for Jakarta mode (to be implemented):
  - SBT setting key (planned): `jakartaMode := false`
  - CLI override (planned): `sbt -Djakarta=true ...` or `sbt "set ThisBuild / jakartaMode := true" ...`
  - When enabled: swap dependencies and adapter implementations to Jakarta variants.
- Dependency mapping (javax → jakarta):
  - `javax.servlet:javax.servlet-api:3.1.0` → `jakarta.servlet:jakarta.servlet-api:5.0.x`
  - `javax.websocket:javax.websocket-api:1.1` → `jakarta.websocket:jakarta.websocket-api:2.0.x`
  - `org.eclipse.jetty:jetty-*-9.4.x` → `org.eclipse.jetty:jetty-*-11.x/12.x` (Jakarta)
  - `org.eclipse.jetty.websocket:javax-websocket-server-impl` → `org.eclipse.jetty.websocket:jakarta-websocket-server-impl` (or container-provided JSR-356 for Jakarta)

## Packaging & Compatibility

- Keep both modes runnable during transition; CI matrix can build both javax and jakarta to ensure parity.
- Validate `/statusz/socket` and the WebSocket handshake test page across both modes.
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

## Next Steps (actionable)

- Implement `jakartaMode` SBT flag (without flipping defaults).
- Add Jakarta dependency set (commented or behind `jakartaMode`).
- Provide Jakarta adapter implementations mirroring current Jetty ones (kept unused until the flag is enabled).

