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

package org.waveprotocol.wave.model.raw.jso;

import static org.waveprotocol.wave.communication.gwt.JsonHelper.*;
import com.google.gwt.core.client.*;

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
import org.waveprotocol.wave.federation.ProtocolDocumentOperation;
import org.waveprotocol.wave.federation.jso.ProtocolDocumentOperationJsoImpl;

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
import org.waveprotocol.wave.model.raw.ProtoWaveletOperation;
import org.waveprotocol.wave.model.raw.ProtoWaveletOperationUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of ProtoWaveletOperation backed by a GWT JavaScriptObject.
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

/** We have to use fully-qualified name of the GsonSerializable class here in order to make it
 * visible in case of nested classes.
 */
public final class ProtoWaveletOperationJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements ProtoWaveletOperation {
  private static final String keyAddSegment = "1";
  private static final String keyRemoveSegment = "2";
  private static final String keyStartModifyingSegment = "3";
  private static final String keyEndModifyingSegment = "4";
  private static final String keyAddParticipant = "5";
  private static final String keyRemoveParticipant = "6";
  private static final String keyAddDocumentContributor = "7";
  private static final String keyRemoveDocumentContributor = "8";
  private static final String keyDocumentOperation = "9";
  private static final String keyNoOp = "10";
  protected ProtoWaveletOperationJsoImpl() {
  }

  public static ProtoWaveletOperationJsoImpl create() {
    ProtoWaveletOperationJsoImpl instance = (ProtoWaveletOperationJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    return instance;
  }

  @Override
  public void copyFrom(ProtoWaveletOperation message) {
    super.copyFrom((ProtoWaveletOperationJsoImpl) message);
  }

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

  @Override
  public boolean hasAddSegment() {
    return hasProperty(this, keyAddSegment);
  }

  @Override
  public void clearAddSegment() {
    if (hasProperty(this, keyAddSegment)) {
      deleteProperty(this, keyAddSegment);
    }
  }

  @Override
  public String getAddSegment() {
    return hasProperty(this, keyAddSegment) ? getPropertyAsString(this, keyAddSegment) : null;
  }

  @Override
  public void setAddSegment(String value) {
    setPropertyAsString(this, keyAddSegment, value);
  }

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

  @Override
  public boolean hasRemoveSegment() {
    return hasProperty(this, keyRemoveSegment);
  }

  @Override
  public void clearRemoveSegment() {
    if (hasProperty(this, keyRemoveSegment)) {
      deleteProperty(this, keyRemoveSegment);
    }
  }

  @Override
  public String getRemoveSegment() {
    return hasProperty(this, keyRemoveSegment) ? getPropertyAsString(this, keyRemoveSegment) : null;
  }

  @Override
  public void setRemoveSegment(String value) {
    setPropertyAsString(this, keyRemoveSegment, value);
  }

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

  @Override
  public boolean hasStartModifyingSegment() {
    return hasProperty(this, keyStartModifyingSegment);
  }

  @Override
  public void clearStartModifyingSegment() {
    if (hasProperty(this, keyStartModifyingSegment)) {
      deleteProperty(this, keyStartModifyingSegment);
    }
  }

  @Override
  public String getStartModifyingSegment() {
    return hasProperty(this, keyStartModifyingSegment) ? getPropertyAsString(this, keyStartModifyingSegment) : null;
  }

  @Override
  public void setStartModifyingSegment(String value) {
    setPropertyAsString(this, keyStartModifyingSegment, value);
  }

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

  @Override
  public boolean hasEndModifyingSegment() {
    return hasProperty(this, keyEndModifyingSegment);
  }

  @Override
  public void clearEndModifyingSegment() {
    if (hasProperty(this, keyEndModifyingSegment)) {
      deleteProperty(this, keyEndModifyingSegment);
    }
  }

  @Override
  public String getEndModifyingSegment() {
    return hasProperty(this, keyEndModifyingSegment) ? getPropertyAsString(this, keyEndModifyingSegment) : null;
  }

  @Override
  public void setEndModifyingSegment(String value) {
    setPropertyAsString(this, keyEndModifyingSegment, value);
  }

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

  @Override
  public boolean hasAddParticipant() {
    return hasProperty(this, keyAddParticipant);
  }

  @Override
  public void clearAddParticipant() {
    if (hasProperty(this, keyAddParticipant)) {
      deleteProperty(this, keyAddParticipant);
    }
  }

  @Override
  public String getAddParticipant() {
    return hasProperty(this, keyAddParticipant) ? getPropertyAsString(this, keyAddParticipant) : null;
  }

  @Override
  public void setAddParticipant(String value) {
    setPropertyAsString(this, keyAddParticipant, value);
  }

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

  @Override
  public boolean hasRemoveParticipant() {
    return hasProperty(this, keyRemoveParticipant);
  }

  @Override
  public void clearRemoveParticipant() {
    if (hasProperty(this, keyRemoveParticipant)) {
      deleteProperty(this, keyRemoveParticipant);
    }
  }

  @Override
  public String getRemoveParticipant() {
    return hasProperty(this, keyRemoveParticipant) ? getPropertyAsString(this, keyRemoveParticipant) : null;
  }

  @Override
  public void setRemoveParticipant(String value) {
    setPropertyAsString(this, keyRemoveParticipant, value);
  }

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

  @Override
  public boolean hasAddDocumentContributor() {
    return hasProperty(this, keyAddDocumentContributor);
  }

  @Override
  public void clearAddDocumentContributor() {
    if (hasProperty(this, keyAddDocumentContributor)) {
      deleteProperty(this, keyAddDocumentContributor);
    }
  }

  @Override
  public boolean getAddDocumentContributor() {
    return hasProperty(this, keyAddDocumentContributor) ? getPropertyAsBoolean(this, keyAddDocumentContributor) : false;
  }

  @Override
  public void setAddDocumentContributor(boolean value) {
    setPropertyAsBoolean(this, keyAddDocumentContributor, value);
  }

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

  @Override
  public boolean hasRemoveDocumentContributor() {
    return hasProperty(this, keyRemoveDocumentContributor);
  }

  @Override
  public void clearRemoveDocumentContributor() {
    if (hasProperty(this, keyRemoveDocumentContributor)) {
      deleteProperty(this, keyRemoveDocumentContributor);
    }
  }

  @Override
  public boolean getRemoveDocumentContributor() {
    return hasProperty(this, keyRemoveDocumentContributor) ? getPropertyAsBoolean(this, keyRemoveDocumentContributor) : false;
  }

  @Override
  public void setRemoveDocumentContributor(boolean value) {
    setPropertyAsBoolean(this, keyRemoveDocumentContributor, value);
  }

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

  @Override
  public boolean hasDocumentOperation() {
    return hasProperty(this, keyDocumentOperation);
  }

  @Override
  public void clearDocumentOperation() {
    if (hasProperty(this, keyDocumentOperation)) {
      deleteProperty(this, keyDocumentOperation);
    }
  }

  @Override
  public ProtocolDocumentOperation getDocumentOperation() {
    return hasProperty(this, keyDocumentOperation) ? ((ProtocolDocumentOperationJsoImpl) getPropertyAsObject(this, keyDocumentOperation)) : null;
  }

  @Override
  public void setDocumentOperation(ProtocolDocumentOperation model) {
    setPropertyAsObject(this, keyDocumentOperation, (ProtocolDocumentOperationJsoImpl) model);
  }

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

  @Override
  public boolean hasNoOp() {
    return hasProperty(this, keyNoOp);
  }

  @Override
  public void clearNoOp() {
    if (hasProperty(this, keyNoOp)) {
      deleteProperty(this, keyNoOp);
    }
  }

  @Override
  public boolean getNoOp() {
    return hasProperty(this, keyNoOp) ? getPropertyAsBoolean(this, keyNoOp) : false;
  }

  @Override
  public void setNoOp(boolean value) {
    setPropertyAsBoolean(this, keyNoOp, value);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof ProtoWaveletOperationJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof ProtoWaveletOperation) {
      return ProtoWaveletOperationUtil.isEqual(this, (ProtoWaveletOperation) o);
    } else {
      return false;
    }
  }

}