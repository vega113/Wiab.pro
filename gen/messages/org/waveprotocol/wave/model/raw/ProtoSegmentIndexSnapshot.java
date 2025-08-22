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

package org.waveprotocol.wave.model.raw;

import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshot.SegmentInfo;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import java.util.List;

/**
 * Model interface for ProtoSegmentIndexSnapshot.
 *
 * Generated from org/waveprotocol/wave/model/raw/raw.proto. Do not edit.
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
public interface ProtoSegmentIndexSnapshot {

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
  public interface SegmentInfo {

    /** Does a deep copy from model. */
    void copyFrom(SegmentInfo model);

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

    /** Returns segmentId, or null if hasn't been set. */
    String getSegmentId();

    /** Sets segmentId. */
    void setSegmentId(String segmentId);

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

    /** Returns creationTime, or null if hasn't been set. */
    long getCreationTime();

    /** Sets creationTime. */
    void setCreationTime(long creationTime);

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

    /** Returns lastModificationVersion, or null if hasn't been set. */
    long getLastModificationVersion();

    /** Sets lastModificationVersion. */
    void setLastModificationVersion(long lastModificationVersion);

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

    /** Returns whether removed has been set. */
    boolean hasRemoved();

    /** Clears the value of removed. */
    void clearRemoved();

    /** Returns removed, or null if hasn't been set. */
    boolean getRemoved();

    /** Sets removed. */
    void setRemoved(boolean removed);
  }

  /** Does a deep copy from model. */
  void copyFrom(ProtoSegmentIndexSnapshot model);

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

  /** Returns whether creationTime has been set. */
  boolean hasCreationTime();

  /** Clears the value of creationTime. */
  void clearCreationTime();

  /** Returns creationTime, or null if hasn't been set. */
  long getCreationTime();

  /** Sets creationTime. */
  void setCreationTime(long creationTime);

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

  /** Returns segments, or null if hasn't been set. */
  List<? extends SegmentInfo> getSegments();

  /** Adds an element to segments. */
  void addSegments(SegmentInfo value);

  /** Adds a list of elements to segments. */
  void addAllSegments(List<? extends SegmentInfo> segments);

  /** Returns the nth element of segments. */
  SegmentInfo getSegments(int n);

  /** Sets the nth element of segments. */
  void setSegments(int n, SegmentInfo value);

  /** Returns the length of segments. */
  int getSegmentsSize();

  /** Clears segments. */
  void clearSegments();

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

  /** Returns beingModifiedSegments, or null if hasn't been set. */
  List<String> getBeingModifiedSegments();

  /** Adds an element to beingModifiedSegments. */
  void addBeingModifiedSegments(String value);

  /** Adds a list of elements to beingModifiedSegments. */
  void addAllBeingModifiedSegments(List<String> beingModifiedSegments);

  /** Returns the nth element of beingModifiedSegments. */
  String getBeingModifiedSegments(int n);

  /** Sets the nth element of beingModifiedSegments. */
  void setBeingModifiedSegments(int n, String value);

  /** Returns the length of beingModifiedSegments. */
  int getBeingModifiedSegmentsSize();

  /** Clears beingModifiedSegments. */
  void clearBeingModifiedSegments();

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

  /** Returns whether lastModifiedSegmentId has been set. */
  boolean hasLastModifiedSegmentId();

  /** Clears the value of lastModifiedSegmentId. */
  void clearLastModifiedSegmentId();

  /** Returns lastModifiedSegmentId, or null if hasn't been set. */
  String getLastModifiedSegmentId();

  /** Sets lastModifiedSegmentId. */
  void setLastModifiedSegmentId(String lastModifiedSegmentId);
}