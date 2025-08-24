package org.waveprotocol.box.server.ws;

public interface WebSocketRegistrar {
  void register(Object context, Object provider);
}

