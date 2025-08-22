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

package org.waveprotocol.wave.model.raw.proto;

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
import org.waveprotocol.wave.model.raw.proto.ProtoWaveletOperationProtoImpl;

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
import org.waveprotocol.wave.communication.Codec;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.proto.Int52;
import org.waveprotocol.wave.communication.proto.ProtoWrapper;
import org.waveprotocol.wave.communication.gson.GsonException;
import org.waveprotocol.wave.communication.gson.GsonSerializable;
import org.waveprotocol.wave.communication.gson.GsonUtil;
import org.waveprotocol.wave.communication.json.RawStringData;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Server implementation of ProtoWaveletOperations.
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
// NOTE(kalman): It would be nicer to add a proto serialisation
// utility rather than having this class at all.
public final class ProtoWaveletOperationsProtoImpl
    implements ProtoWaveletOperations,
// Note: fully-qualified path is required for GsonSerializable and ProtoWrapper.
// An import of it is not resolved correctly from inner classes.
// This appears to be a javac bug. The Eclipse compiler handles it fine.
org.waveprotocol.wave.communication.gson.GsonSerializable,
org.waveprotocol.wave.communication.proto.ProtoWrapper<org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations> {
  private org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations proto = null;
  private org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations.Builder protoBuilder = org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations.newBuilder();
  public ProtoWaveletOperationsProtoImpl() {
  }

  public ProtoWaveletOperationsProtoImpl(org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations proto) {
    this.proto = proto;
  }

  public ProtoWaveletOperationsProtoImpl(ProtoWaveletOperations message) {
    copyFrom(message);
  }

  @Override
  public org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations getPB() {
    switchToProto();
    return proto;
  }

  @Override
  public void setPB(org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations proto) {
    this.proto = proto;
    this.protoBuilder = null;
  }

  @Override
  public void copyFrom(ProtoWaveletOperations message) {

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
    clearOperation();
    for (ProtoWaveletOperation field : message.getOperation()) {
      addOperation(new ProtoWaveletOperationProtoImpl(field));
    }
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
  public List<ProtoWaveletOperationProtoImpl> getOperation() {
    switchToProto();
    List<ProtoWaveletOperationProtoImpl> list = new ArrayList<ProtoWaveletOperationProtoImpl>();
    for (int i = 0; i < getOperationSize(); i++) {
      ProtoWaveletOperationProtoImpl message = new ProtoWaveletOperationProtoImpl(proto.getOperation(i));
      list.add(message);
    }
    return list;
  }

  @Override
  public void addAllOperation(List<? extends ProtoWaveletOperation> values) {
    for (ProtoWaveletOperation message : values) {
      addOperation(message);
    }
  }

  @Override
  public ProtoWaveletOperationProtoImpl getOperation(int n) {
    switchToProto();
    return new ProtoWaveletOperationProtoImpl(proto.getOperation(n));
  }

  @Override
  public void setOperation(int n, ProtoWaveletOperation value) {
    switchToProtoBuilder();
    protoBuilder.setOperation(n, getOrCreateProtoWaveletOperationProtoImpl(value).getPB());
  }

  @Override
  public int getOperationSize() {
    switchToProto();
    return proto.getOperationCount();
  }

  @Override
  public void addOperation(ProtoWaveletOperation value) {
    switchToProtoBuilder();
    protoBuilder.addOperation(getOrCreateProtoWaveletOperationProtoImpl(value).getPB());
  }

  @Override
  public void clearOperation() {
    switchToProtoBuilder();
    protoBuilder.clearOperation();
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

  /** Get or create a ProtoWaveletOperationProtoImpl from a ProtoWaveletOperation. */
  private ProtoWaveletOperationProtoImpl getOrCreateProtoWaveletOperationProtoImpl(ProtoWaveletOperation message) {
    if (message instanceof ProtoWaveletOperationProtoImpl) {
      return (ProtoWaveletOperationProtoImpl) message;
    } else {
      ProtoWaveletOperationProtoImpl messageImpl = new ProtoWaveletOperationProtoImpl();
      messageImpl.copyFrom(message);
      return messageImpl;
    }
  }

  private void switchToProto() {
    if (proto == null) {
      proto = protoBuilder.build();
      protoBuilder = null;
    }
  }

  private void switchToProtoBuilder() {
    if (protoBuilder == null) {
      protoBuilder = (proto == null)
          ? org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations.newBuilder()
          : org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations.newBuilder(proto);
      proto = null;
    }
  }

  private void invalidateAll() {
    proto = null;
    protoBuilder = org.waveprotocol.wave.model.raw.Raw.ProtoWaveletOperations.newBuilder();
  }

  @Override
  public JsonElement toGson(RawStringData raw, Gson gson) {
    JsonObject json = new JsonObject();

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
    {
      JsonArray array = new JsonArray();
      for (int i = 0; i < getOperationSize(); i++) {
        JsonElement elem = ((GsonSerializable) getOperation(i)).toGson(raw, gson);
        // NOTE(kalman): if multistage parsing worked, split point would go here.
        array.add(elem);
      }
      json.add("1", array);
    }
    return json;
  }

  @Override
  public void fromGson(JsonElement json, Gson gson, RawStringData raw) throws GsonException {
    JsonObject jsonObject = json.getAsJsonObject();
    // NOTE: always check with has(...) as the json might not have all required
    // fields set; however these (obviously) will need to be set by other means
    // before accessing this object.
    invalidateAll();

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
    if (jsonObject.has("1")) {
      JsonElement elem = jsonObject.get("1");
      {
        JsonArray array = elem.getAsJsonArray();
        for (int i = 0; i < array.size(); i++) {
          ProtoWaveletOperationProtoImpl payload = new ProtoWaveletOperationProtoImpl();
          GsonUtil.extractJsonObject(payload, array.get(i), gson, raw);
          addOperation(payload);
        }
      }
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    } else if (o instanceof ProtoWaveletOperationsProtoImpl) {
      return getPB().equals(((ProtoWaveletOperationsProtoImpl) o).getPB());
    } else {
      return false;
    }
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (equals(o)) {
      return true;
    } else if (o instanceof ProtoWaveletOperations) {
      return ProtoWaveletOperationsUtil.isEqual(this, (ProtoWaveletOperations) o);
    } else {
      return false;
    }
  }

  @Override
  public int hashCode() {
    return getPB().hashCode();
  }

  @Override
  public String toString() {
    return getPB().toString();
  }

}