package org.waveprotocol.box.server.robots;

import com.google.wave.api.event.EventType;
import com.google.wave.api.robot.Capability;
import java.util.Map;

/** Minimal stub of RobotCapabilities for Jakarta build. */
public class RobotCapabilities {
  private final Map<EventType, Capability> capabilities;
  private final String capabilitiesHash;
  private final String version;

  public RobotCapabilities(Map<EventType, Capability> capabilitiesMap, String capabilitiesHash, String version) {
    this.capabilities = capabilitiesMap;
    this.capabilitiesHash = capabilitiesHash;
    this.version = version;
  }

  public Map<EventType, Capability> getCapabilitiesMap() { return capabilities; }
  public String getCapabilitiesHash() { return capabilitiesHash; }
  public String getVersion() { return version; }
}

