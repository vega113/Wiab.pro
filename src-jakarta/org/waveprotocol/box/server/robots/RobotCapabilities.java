package org.waveprotocol.box.server.robots;

import com.google.wave.api.ProtocolVersion;
import com.google.wave.api.event.EventType;
import com.google.wave.api.robot.Capability;
import java.util.Map;

/** Minimal stub of RobotCapabilities for Jakarta build. */
public class RobotCapabilities {
  private final Map<EventType, Capability> capabilities;
  private final String capabilitiesHash;
  private final ProtocolVersion protocolVersion;

  public RobotCapabilities(Map<EventType, Capability> capabilitiesMap, String capabilitiesHash, ProtocolVersion protocolVersion) {
    this.capabilities = capabilitiesMap;
    this.capabilitiesHash = capabilitiesHash;
    this.protocolVersion = protocolVersion;
  }

  public Map<EventType, Capability> getCapabilitiesMap() { return capabilities; }
  public String getCapabilitiesHash() { return capabilitiesHash; }
  public ProtocolVersion getProtocolVersion() { return protocolVersion; }
}
