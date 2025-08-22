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

import org.waveprotocol.wave.federation.ProtocolDocumentOperation;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import java.util.List;

/**
 * Model interface for ProtoWaveletOperation.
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
public interface ProtoWaveletOperation {

  /** Does a deep copy from model. */
  void copyFrom(ProtoWaveletOperation model);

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

  /** Returns whether addSegment has been set. */
  boolean hasAddSegment();

  /** Clears the value of addSegment. */
  void clearAddSegment();

  /** Returns addSegment, or null if hasn't been set. */
  String getAddSegment();

  /** Sets addSegment. */
  void setAddSegment(String addSegment);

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

  /** Returns whether removeSegment has been set. */
  boolean hasRemoveSegment();

  /** Clears the value of removeSegment. */
  void clearRemoveSegment();

  /** Returns removeSegment, or null if hasn't been set. */
  String getRemoveSegment();

  /** Sets removeSegment. */
  void setRemoveSegment(String removeSegment);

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

  /** Returns whether startModifyingSegment has been set. */
  boolean hasStartModifyingSegment();

  /** Clears the value of startModifyingSegment. */
  void clearStartModifyingSegment();

  /** Returns startModifyingSegment, or null if hasn't been set. */
  String getStartModifyingSegment();

  /** Sets startModifyingSegment. */
  void setStartModifyingSegment(String startModifyingSegment);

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

  /** Returns whether endModifyingSegment has been set. */
  boolean hasEndModifyingSegment();

  /** Clears the value of endModifyingSegment. */
  void clearEndModifyingSegment();

  /** Returns endModifyingSegment, or null if hasn't been set. */
  String getEndModifyingSegment();

  /** Sets endModifyingSegment. */
  void setEndModifyingSegment(String endModifyingSegment);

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

  /** Returns whether addParticipant has been set. */
  boolean hasAddParticipant();

  /** Clears the value of addParticipant. */
  void clearAddParticipant();

  /** Returns addParticipant, or null if hasn't been set. */
  String getAddParticipant();

  /** Sets addParticipant. */
  void setAddParticipant(String addParticipant);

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

  /** Returns whether removeParticipant has been set. */
  boolean hasRemoveParticipant();

  /** Clears the value of removeParticipant. */
  void clearRemoveParticipant();

  /** Returns removeParticipant, or null if hasn't been set. */
  String getRemoveParticipant();

  /** Sets removeParticipant. */
  void setRemoveParticipant(String removeParticipant);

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

  /** Returns whether addDocumentContributor has been set. */
  boolean hasAddDocumentContributor();

  /** Clears the value of addDocumentContributor. */
  void clearAddDocumentContributor();

  /** Returns addDocumentContributor, or null if hasn't been set. */
  boolean getAddDocumentContributor();

  /** Sets addDocumentContributor. */
  void setAddDocumentContributor(boolean addDocumentContributor);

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

  /** Returns whether removeDocumentContributor has been set. */
  boolean hasRemoveDocumentContributor();

  /** Clears the value of removeDocumentContributor. */
  void clearRemoveDocumentContributor();

  /** Returns removeDocumentContributor, or null if hasn't been set. */
  boolean getRemoveDocumentContributor();

  /** Sets removeDocumentContributor. */
  void setRemoveDocumentContributor(boolean removeDocumentContributor);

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

  /** Returns whether documentOperation has been set. */
  boolean hasDocumentOperation();

  /** Clears the value of documentOperation. */
  void clearDocumentOperation();

  /** Returns documentOperation, or null if hasn't been set. */
  ProtocolDocumentOperation getDocumentOperation();

  /** Sets documentOperation. */
  void setDocumentOperation(ProtocolDocumentOperation documentOperation);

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

  /** Returns whether noOp has been set. */
  boolean hasNoOp();

  /** Clears the value of noOp. */
  void clearNoOp();

  /** Returns noOp, or null if hasn't been set. */
  boolean getNoOp();

  /** Sets noOp. */
  void setNoOp(boolean noOp);
}