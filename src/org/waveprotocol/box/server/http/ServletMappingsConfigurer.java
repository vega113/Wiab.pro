package org.waveprotocol.box.server.http;

import org.waveprotocol.box.server.rpc.ServerRpcProvider;

/**
 * Configures default servlet and filter mappings for the embedded server.
 * Decouples URL mapping from ServerRpcProvider implementation details.
 */
public interface ServletMappingsConfigurer {
  void configure(ServerRpcProvider provider);
}

