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
import org.waveprotocol.wave.model.raw.ProtoWaveletOperation;
import org.waveprotocol.wave.model.raw.jso.ProtoWaveletOperationJsoImpl;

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
import org.waveprotocol.wave.model.raw.ProtoWaveletOperations;
import org.waveprotocol.wave.model.raw.ProtoWaveletOperationsUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of ProtoWaveletOperations backed by a GWT JavaScriptObject.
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
public final class ProtoWaveletOperationsJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements ProtoWaveletOperations {
  private static final String keyOperation = "1";
  protected ProtoWaveletOperationsJsoImpl() {
  }

  public static ProtoWaveletOperationsJsoImpl create() {
    ProtoWaveletOperationsJsoImpl instance = (ProtoWaveletOperationsJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearOperation();
    return instance;
  }

  @Override
  public void copyFrom(ProtoWaveletOperations message) {
    super.copyFrom((ProtoWaveletOperationsJsoImpl) message);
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
  public List<ProtoWaveletOperationJsoImpl> getOperation() {
    initArray(this, keyOperation);
    List<ProtoWaveletOperationJsoImpl> list = new ArrayList<ProtoWaveletOperationJsoImpl>();
    for (int i = 0; i < getOperationSize(); i++) {
      list.add(getOperation(i));
    }
    return list;
  }

  @Override
  public void addAllOperation(List<? extends ProtoWaveletOperation> models) {
    for (ProtoWaveletOperation model : models) {
      addOperation(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public ProtoWaveletOperationJsoImpl getOperation(int n) {
    initArray(this, keyOperation);
    JsArray<ProtoWaveletOperationJsoImpl> array = getPropertyAsObject(this, keyOperation).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setOperation(int n, ProtoWaveletOperation model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyOperation);
    ((JsArray<ProtoWaveletOperationJsoImpl>) getPropertyAsObject(this, keyOperation)).set(n, (ProtoWaveletOperationJsoImpl) model);
  }

  @Override
  public int getOperationSize() {
    return hasProperty(this, keyOperation) ? ((JsArray<?>) getPropertyAsObject(this, keyOperation)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addOperation(ProtoWaveletOperation model) {
    initArray(this, keyOperation);
    ((JsArray<ProtoWaveletOperationJsoImpl>) getPropertyAsObject(this, keyOperation)).push((ProtoWaveletOperationJsoImpl) model);
  }

  @Override
  public void clearOperation() {
    clearArray(this, keyOperation);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof ProtoWaveletOperationsJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof ProtoWaveletOperations) {
      return ProtoWaveletOperationsUtil.isEqual(this, (ProtoWaveletOperations) o);
    } else {
      return false;
    }
  }

}