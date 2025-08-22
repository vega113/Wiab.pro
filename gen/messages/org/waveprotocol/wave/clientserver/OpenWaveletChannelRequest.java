/**
 * Copyright 2010 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.waveprotocol.wave.clientserver;

import org.waveprotocol.wave.federation.ProtocolHashedVersion;
import org.waveprotocol.wave.federation.ProtocolWaveletDelta;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import java.util.List;

/**
 * Model interface for OpenWaveletChannelRequest.
 *
 * Generated from org/waveprotocol/wave/clientserver/clientserver.proto. Do not edit.
 */

/**
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
public interface OpenWaveletChannelRequest {

  /** Does a deep copy from model. */
  void copyFrom(OpenWaveletChannelRequest model);

  /**
   * Tests if this model is equal to another object.
   * "Equal" is recursively defined as:
   * <ul>
   * <li>both objects implement this interface,</li>
   * <li>all corresponding primitive fields of both objects have the same value, and</li>
   * <li>all corresponding nested-model fields of both objects are "equal".</li>
   * </ul>
   *
   * This is a coarser equivalence than provided by the equals() methods. Two
   * objects may not be equal() to each other, but may be isEqualTo() each other.
   */
  boolean isEqualTo(Object o);

  /**
   * Licensed under the Apache License, Version 2.0 (the "License");
   * you may not use this file except in compliance with the License.
   * You may obtain a copy of the License at
   *
   * http://www.apache.org/licenses/LICENSE-2.0
   *
   * Unless required by applicable law or agreed to in writing, software
   * distributed under the License is distributed on an "AS IS" BASIS,
   * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * See the License for the specific language governing permissions and
   * limitations under the License.
   */

  /** Returns waveletName, or null if hasn't been set. */
  String getWaveletName();

  /** Sets waveletName. */
  void setWaveletName(String waveletName);

  /**
   * Licensed under the Apache License, Version 2.0 (the "License");
   * you may not use this file except in compliance with the License.
   * You may obtain a copy of the License at
   *
   * http://www.apache.org/licenses/LICENSE-2.0
   *
   * Unless required by applicable law or agreed to in writing, software
   * distributed under the License is distributed on an "AS IS" BASIS,
   * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * See the License for the specific language governing permissions and
   * limitations under the License.
   */

  /** Returns segmentId, or null if hasn't been set. */
  List<String> getSegmentId();

  /** Adds an element to segmentId. */
  void addSegmentId(String value);

  /** Adds a list of elements to segmentId. */
  void addAllSegmentId(List<String> segmentId);

  /** Returns the nth element of segmentId. */
  String getSegmentId(int n);

  /** Sets the nth element of segmentId. */
  void setSegmentId(int n, String value);

  /** Returns the length of segmentId. */
  int getSegmentIdSize();

  /** Clears segmentId. */
  void clearSegmentId();

  /**
   * Licensed under the Apache License, Version 2.0 (the "License");
   * you may not use this file except in compliance with the License.
   * You may obtain a copy of the License at
   *
   * http://www.apache.org/licenses/LICENSE-2.0
   *
   * Unless required by applicable law or agreed to in writing, software
   * distributed under the License is distributed on an "AS IS" BASIS,
   * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * See the License for the specific language governing permissions and
   * limitations under the License.
   */

  /** Returns knownVersion, or null if hasn't been set. */
  List<? extends ProtocolHashedVersion> getKnownVersion();

  /** Adds an element to knownVersion. */
  void addKnownVersion(ProtocolHashedVersion value);

  /** Adds a list of elements to knownVersion. */
  void addAllKnownVersion(List<? extends ProtocolHashedVersion> knownVersion);

  /** Returns the nth element of knownVersion. */
  ProtocolHashedVersion getKnownVersion(int n);

  /** Sets the nth element of knownVersion. */
  void setKnownVersion(int n, ProtocolHashedVersion value);

  /** Returns the length of knownVersion. */
  int getKnownVersionSize();

  /** Clears knownVersion. */
  void clearKnownVersion();

  /**
   * Licensed under the Apache License, Version 2.0 (the "License");
   * you may not use this file except in compliance with the License.
   * You may obtain a copy of the License at
   *
   * http://www.apache.org/licenses/LICENSE-2.0
   *
   * Unless required by applicable law or agreed to in writing, software
   * distributed under the License is distributed on an "AS IS" BASIS,
   * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * See the License for the specific language governing permissions and
   * limitations under the License.
   */

  /** Returns whether unacknowledgedDelta has been set. */
  boolean hasUnacknowledgedDelta();

  /** Clears the value of unacknowledgedDelta. */
  void clearUnacknowledgedDelta();

  /** Returns unacknowledgedDelta, or null if hasn't been set. */
  ProtocolWaveletDelta getUnacknowledgedDelta();

  /** Sets unacknowledgedDelta. */
  void setUnacknowledgedDelta(ProtocolWaveletDelta unacknowledgedDelta);
}