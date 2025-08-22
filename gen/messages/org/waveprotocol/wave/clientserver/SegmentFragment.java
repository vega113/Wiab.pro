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

import org.waveprotocol.wave.clientserver.SegmentSnapshot;
import org.waveprotocol.wave.clientserver.SegmentOperation;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import java.util.List;

/**
 * Model interface for SegmentFragment.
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
public interface SegmentFragment {

  /** Does a deep copy from model. */
  void copyFrom(SegmentFragment model);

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

  /** Returns whether segmentSnapshot has been set. */
  boolean hasSegmentSnapshot();

  /** Clears the value of segmentSnapshot. */
  void clearSegmentSnapshot();

  /** Returns segmentSnapshot, or null if hasn't been set. */
  SegmentSnapshot getSegmentSnapshot();

  /** Sets segmentSnapshot. */
  void setSegmentSnapshot(SegmentSnapshot segmentSnapshot);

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

  /** Returns adjustOperation, or null if hasn't been set. */
  List<? extends SegmentOperation> getAdjustOperation();

  /** Adds an element to adjustOperation. */
  void addAdjustOperation(SegmentOperation value);

  /** Adds a list of elements to adjustOperation. */
  void addAllAdjustOperation(List<? extends SegmentOperation> adjustOperation);

  /** Returns the nth element of adjustOperation. */
  SegmentOperation getAdjustOperation(int n);

  /** Sets the nth element of adjustOperation. */
  void setAdjustOperation(int n, SegmentOperation value);

  /** Returns the length of adjustOperation. */
  int getAdjustOperationSize();

  /** Clears adjustOperation. */
  void clearAdjustOperation();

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

  /** Returns diffOperation, or null if hasn't been set. */
  List<? extends SegmentOperation> getDiffOperation();

  /** Adds an element to diffOperation. */
  void addDiffOperation(SegmentOperation value);

  /** Adds a list of elements to diffOperation. */
  void addAllDiffOperation(List<? extends SegmentOperation> diffOperation);

  /** Returns the nth element of diffOperation. */
  SegmentOperation getDiffOperation(int n);

  /** Sets the nth element of diffOperation. */
  void setDiffOperation(int n, SegmentOperation value);

  /** Returns the length of diffOperation. */
  int getDiffOperationSize();

  /** Clears diffOperation. */
  void clearDiffOperation();
}