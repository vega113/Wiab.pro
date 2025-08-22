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

package org.waveprotocol.wave.clientserver.proto;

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
import org.waveprotocol.wave.clientserver.SegmentSnapshot;
import org.waveprotocol.wave.clientserver.SegmentOperation;
import org.waveprotocol.wave.clientserver.proto.SegmentSnapshotProtoImpl;
import org.waveprotocol.wave.clientserver.proto.SegmentOperationProtoImpl;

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
import org.waveprotocol.wave.clientserver.SegmentFragment;
import org.waveprotocol.wave.clientserver.SegmentFragmentUtil;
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
 * Server implementation of SegmentFragment.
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
// NOTE(kalman): It would be nicer to add a proto serialisation
// utility rather than having this class at all.
public final class SegmentFragmentProtoImpl
    implements SegmentFragment,
// Note: fully-qualified path is required for GsonSerializable and ProtoWrapper.
// An import of it is not resolved correctly from inner classes.
// This appears to be a javac bug. The Eclipse compiler handles it fine.
org.waveprotocol.wave.communication.gson.GsonSerializable,
org.waveprotocol.wave.communication.proto.ProtoWrapper<org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment> {
  private org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment proto = null;
  private org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment.Builder protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment.newBuilder();
  public SegmentFragmentProtoImpl() {
  }

  public SegmentFragmentProtoImpl(org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment proto) {
    this.proto = proto;
  }

  public SegmentFragmentProtoImpl(SegmentFragment message) {
    copyFrom(message);
  }

  @Override
  public org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment getPB() {
    switchToProto();
    return proto;
  }

  @Override
  public void setPB(org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment proto) {
    this.proto = proto;
    this.protoBuilder = null;
  }

  @Override
  public void copyFrom(SegmentFragment message) {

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
    setSegmentId(message.getSegmentId());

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
    if (message.hasSegmentSnapshot()) {
      setSegmentSnapshot(new SegmentSnapshotProtoImpl(message.getSegmentSnapshot()));
    } else {
      clearSegmentSnapshot();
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
    clearAdjustOperation();
    for (SegmentOperation field : message.getAdjustOperation()) {
      addAdjustOperation(new SegmentOperationProtoImpl(field));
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
    clearDiffOperation();
    for (SegmentOperation field : message.getDiffOperation()) {
      addDiffOperation(new SegmentOperationProtoImpl(field));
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
  public String getSegmentId() {
    switchToProto();
    return proto.getSegmentId();
  }

  @Override
  public void setSegmentId(String value) {
    switchToProtoBuilder();
    protoBuilder.setSegmentId(value);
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
  public boolean hasSegmentSnapshot() {
    switchToProto();
    return proto.hasSegmentSnapshot();
  }

  @Override
  public void clearSegmentSnapshot() {
    switchToProtoBuilder();
    protoBuilder.clearSegmentSnapshot();
  }

  @Override
  public SegmentSnapshotProtoImpl getSegmentSnapshot() {
    switchToProto();
    return new SegmentSnapshotProtoImpl(proto.getSegmentSnapshot());
  }

  @Override
  public void setSegmentSnapshot(SegmentSnapshot value) {
    switchToProtoBuilder();
    protoBuilder.clearSegmentSnapshot();
    protoBuilder.setSegmentSnapshot(getOrCreateSegmentSnapshotProtoImpl(value).getPB());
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
  public List<SegmentOperationProtoImpl> getAdjustOperation() {
    switchToProto();
    List<SegmentOperationProtoImpl> list = new ArrayList<SegmentOperationProtoImpl>();
    for (int i = 0; i < getAdjustOperationSize(); i++) {
      SegmentOperationProtoImpl message = new SegmentOperationProtoImpl(proto.getAdjustOperation(i));
      list.add(message);
    }
    return list;
  }

  @Override
  public void addAllAdjustOperation(List<? extends SegmentOperation> values) {
    for (SegmentOperation message : values) {
      addAdjustOperation(message);
    }
  }

  @Override
  public SegmentOperationProtoImpl getAdjustOperation(int n) {
    switchToProto();
    return new SegmentOperationProtoImpl(proto.getAdjustOperation(n));
  }

  @Override
  public void setAdjustOperation(int n, SegmentOperation value) {
    switchToProtoBuilder();
    protoBuilder.setAdjustOperation(n, getOrCreateSegmentOperationProtoImpl(value).getPB());
  }

  @Override
  public int getAdjustOperationSize() {
    switchToProto();
    return proto.getAdjustOperationCount();
  }

  @Override
  public void addAdjustOperation(SegmentOperation value) {
    switchToProtoBuilder();
    protoBuilder.addAdjustOperation(getOrCreateSegmentOperationProtoImpl(value).getPB());
  }

  @Override
  public void clearAdjustOperation() {
    switchToProtoBuilder();
    protoBuilder.clearAdjustOperation();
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
  public List<SegmentOperationProtoImpl> getDiffOperation() {
    switchToProto();
    List<SegmentOperationProtoImpl> list = new ArrayList<SegmentOperationProtoImpl>();
    for (int i = 0; i < getDiffOperationSize(); i++) {
      SegmentOperationProtoImpl message = new SegmentOperationProtoImpl(proto.getDiffOperation(i));
      list.add(message);
    }
    return list;
  }

  @Override
  public void addAllDiffOperation(List<? extends SegmentOperation> values) {
    for (SegmentOperation message : values) {
      addDiffOperation(message);
    }
  }

  @Override
  public SegmentOperationProtoImpl getDiffOperation(int n) {
    switchToProto();
    return new SegmentOperationProtoImpl(proto.getDiffOperation(n));
  }

  @Override
  public void setDiffOperation(int n, SegmentOperation value) {
    switchToProtoBuilder();
    protoBuilder.setDiffOperation(n, getOrCreateSegmentOperationProtoImpl(value).getPB());
  }

  @Override
  public int getDiffOperationSize() {
    switchToProto();
    return proto.getDiffOperationCount();
  }

  @Override
  public void addDiffOperation(SegmentOperation value) {
    switchToProtoBuilder();
    protoBuilder.addDiffOperation(getOrCreateSegmentOperationProtoImpl(value).getPB());
  }

  @Override
  public void clearDiffOperation() {
    switchToProtoBuilder();
    protoBuilder.clearDiffOperation();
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

  /** Get or create a SegmentSnapshotProtoImpl from a SegmentSnapshot. */
  private SegmentSnapshotProtoImpl getOrCreateSegmentSnapshotProtoImpl(SegmentSnapshot message) {
    if (message instanceof SegmentSnapshotProtoImpl) {
      return (SegmentSnapshotProtoImpl) message;
    } else {
      SegmentSnapshotProtoImpl messageImpl = new SegmentSnapshotProtoImpl();
      messageImpl.copyFrom(message);
      return messageImpl;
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

  /** Get or create a SegmentOperationProtoImpl from a SegmentOperation. */
  private SegmentOperationProtoImpl getOrCreateSegmentOperationProtoImpl(SegmentOperation message) {
    if (message instanceof SegmentOperationProtoImpl) {
      return (SegmentOperationProtoImpl) message;
    } else {
      SegmentOperationProtoImpl messageImpl = new SegmentOperationProtoImpl();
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
          ? org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment.newBuilder()
          : org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment.newBuilder(proto);
      proto = null;
    }
  }

  private void invalidateAll() {
    proto = null;
    protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.SegmentFragment.newBuilder();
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
    json.add("1", new JsonPrimitive(getSegmentId()));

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
    if (hasSegmentSnapshot()) {
      {
        JsonElement elem = ((GsonSerializable) getSegmentSnapshot()).toGson(raw, gson);
        json.add("2", elem);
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
    {
      JsonArray array = new JsonArray();
      for (int i = 0; i < getAdjustOperationSize(); i++) {
        JsonElement elem = ((GsonSerializable) getAdjustOperation(i)).toGson(raw, gson);
        // NOTE(kalman): if multistage parsing worked, split point would go here.
        array.add(elem);
      }
      json.add("3", array);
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
    {
      JsonArray array = new JsonArray();
      for (int i = 0; i < getDiffOperationSize(); i++) {
        JsonElement elem = ((GsonSerializable) getDiffOperation(i)).toGson(raw, gson);
        // NOTE(kalman): if multistage parsing worked, split point would go here.
        array.add(elem);
      }
      json.add("4", array);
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
      setSegmentId(elem.getAsString());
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
    if (jsonObject.has("2")) {
      JsonElement elem = jsonObject.get("2");
      if (!elem.isJsonNull()) {
        {
          SegmentSnapshotProtoImpl payload = new SegmentSnapshotProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setSegmentSnapshot(payload);
        }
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
    if (jsonObject.has("3")) {
      JsonElement elem = jsonObject.get("3");
      {
        JsonArray array = elem.getAsJsonArray();
        for (int i = 0; i < array.size(); i++) {
          SegmentOperationProtoImpl payload = new SegmentOperationProtoImpl();
          GsonUtil.extractJsonObject(payload, array.get(i), gson, raw);
          addAdjustOperation(payload);
        }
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
    if (jsonObject.has("4")) {
      JsonElement elem = jsonObject.get("4");
      {
        JsonArray array = elem.getAsJsonArray();
        for (int i = 0; i < array.size(); i++) {
          SegmentOperationProtoImpl payload = new SegmentOperationProtoImpl();
          GsonUtil.extractJsonObject(payload, array.get(i), gson, raw);
          addDiffOperation(payload);
        }
      }
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    } else if (o instanceof SegmentFragmentProtoImpl) {
      return getPB().equals(((SegmentFragmentProtoImpl) o).getPB());
    } else {
      return false;
    }
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (equals(o)) {
      return true;
    } else if (o instanceof SegmentFragment) {
      return SegmentFragmentUtil.isEqual(this, (SegmentFragment) o);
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