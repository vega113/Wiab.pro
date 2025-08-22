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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.ChannelOpen;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.WaveletUpdate;
import org.waveprotocol.wave.federation.ProtocolHashedVersion;
import org.waveprotocol.wave.clientserver.WaveletChannelTerminator;
import org.waveprotocol.wave.clientserver.SegmentFragment;
import org.waveprotocol.wave.federation.ProtocolWaveletDelta;
import org.waveprotocol.wave.clientserver.proto.OpenWaveletChannelStreamProtoImpl.ChannelOpenProtoImpl;
import org.waveprotocol.wave.clientserver.proto.OpenWaveletChannelStreamProtoImpl.WaveletUpdateProtoImpl;
import org.waveprotocol.wave.federation.proto.ProtocolHashedVersionProtoImpl;
import org.waveprotocol.wave.clientserver.proto.WaveletChannelTerminatorProtoImpl;
import org.waveprotocol.wave.clientserver.proto.SegmentFragmentProtoImpl;
import org.waveprotocol.wave.federation.proto.ProtocolWaveletDeltaProtoImpl;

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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStreamUtil;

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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.ChannelOpen;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStreamUtil.ChannelOpenUtil;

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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.WaveletUpdate;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStreamUtil.WaveletUpdateUtil;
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
 * Server implementation of OpenWaveletChannelStream.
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
public final class OpenWaveletChannelStreamProtoImpl
    implements OpenWaveletChannelStream,
// Note: fully-qualified path is required for GsonSerializable and ProtoWrapper.
// An import of it is not resolved correctly from inner classes.
// This appears to be a javac bug. The Eclipse compiler handles it fine.
org.waveprotocol.wave.communication.gson.GsonSerializable,
org.waveprotocol.wave.communication.proto.ProtoWrapper<org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream> {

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
  public static final class ChannelOpenProtoImpl
      implements ChannelOpen,
  // Note: fully-qualified path is required for GsonSerializable and ProtoWrapper.
  // An import of it is not resolved correctly from inner classes.
  // This appears to be a javac bug. The Eclipse compiler handles it fine.
  org.waveprotocol.wave.communication.gson.GsonSerializable,
  org.waveprotocol.wave.communication.proto.ProtoWrapper<org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen> {
    private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen proto = null;
    private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen.Builder protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen.newBuilder();
    public ChannelOpenProtoImpl() {
    }

    public ChannelOpenProtoImpl(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen proto) {
      this.proto = proto;
    }

    public ChannelOpenProtoImpl(ChannelOpen message) {
      copyFrom(message);
    }

    @Override
    public org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen getPB() {
      switchToProto();
      return proto;
    }

    @Override
    public void setPB(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen proto) {
      this.proto = proto;
      this.protoBuilder = null;
    }

    @Override
    public void copyFrom(ChannelOpen message) {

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
      setConnectVersion(new ProtocolHashedVersionProtoImpl(message.getConnectVersion()));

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
      clearFragment();
      for (SegmentFragment field : message.getFragment()) {
        addFragment(new SegmentFragmentProtoImpl(field));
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
      setLastModifiedVersion(new ProtocolHashedVersionProtoImpl(message.getLastModifiedVersion()));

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
      setLastModifiedTime(message.getLastModifiedTime());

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
      if (message.hasUnacknowledgedDeltaVersion()) {
        setUnacknowledgedDeltaVersion(new ProtocolHashedVersionProtoImpl(message.getUnacknowledgedDeltaVersion()));
      } else {
        clearUnacknowledgedDeltaVersion();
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
    public ProtocolHashedVersionProtoImpl getConnectVersion() {
      switchToProto();
      return new ProtocolHashedVersionProtoImpl(proto.getConnectVersion());
    }

    @Override
    public void setConnectVersion(ProtocolHashedVersion value) {
      switchToProtoBuilder();
      protoBuilder.clearConnectVersion();
      protoBuilder.setConnectVersion(getOrCreateProtocolHashedVersionProtoImpl(value).getPB());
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
    public List<SegmentFragmentProtoImpl> getFragment() {
      switchToProto();
      List<SegmentFragmentProtoImpl> list = new ArrayList<SegmentFragmentProtoImpl>();
      for (int i = 0; i < getFragmentSize(); i++) {
        SegmentFragmentProtoImpl message = new SegmentFragmentProtoImpl(proto.getFragment(i));
        list.add(message);
      }
      return list;
    }

    @Override
    public void addAllFragment(List<? extends SegmentFragment> values) {
      for (SegmentFragment message : values) {
        addFragment(message);
      }
    }

    @Override
    public SegmentFragmentProtoImpl getFragment(int n) {
      switchToProto();
      return new SegmentFragmentProtoImpl(proto.getFragment(n));
    }

    @Override
    public void setFragment(int n, SegmentFragment value) {
      switchToProtoBuilder();
      protoBuilder.setFragment(n, getOrCreateSegmentFragmentProtoImpl(value).getPB());
    }

    @Override
    public int getFragmentSize() {
      switchToProto();
      return proto.getFragmentCount();
    }

    @Override
    public void addFragment(SegmentFragment value) {
      switchToProtoBuilder();
      protoBuilder.addFragment(getOrCreateSegmentFragmentProtoImpl(value).getPB());
    }

    @Override
    public void clearFragment() {
      switchToProtoBuilder();
      protoBuilder.clearFragment();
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
    public ProtocolHashedVersionProtoImpl getLastModifiedVersion() {
      switchToProto();
      return new ProtocolHashedVersionProtoImpl(proto.getLastModifiedVersion());
    }

    @Override
    public void setLastModifiedVersion(ProtocolHashedVersion value) {
      switchToProtoBuilder();
      protoBuilder.clearLastModifiedVersion();
      protoBuilder.setLastModifiedVersion(getOrCreateProtocolHashedVersionProtoImpl(value).getPB());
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
    public long getLastModifiedTime() {
      switchToProto();
      return proto.getLastModifiedTime();
    }

    @Override
    public void setLastModifiedTime(long value) {
      switchToProtoBuilder();
      protoBuilder.setLastModifiedTime(value);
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
    public boolean hasUnacknowledgedDeltaVersion() {
      switchToProto();
      return proto.hasUnacknowledgedDeltaVersion();
    }

    @Override
    public void clearUnacknowledgedDeltaVersion() {
      switchToProtoBuilder();
      protoBuilder.clearUnacknowledgedDeltaVersion();
    }

    @Override
    public ProtocolHashedVersionProtoImpl getUnacknowledgedDeltaVersion() {
      switchToProto();
      return new ProtocolHashedVersionProtoImpl(proto.getUnacknowledgedDeltaVersion());
    }

    @Override
    public void setUnacknowledgedDeltaVersion(ProtocolHashedVersion value) {
      switchToProtoBuilder();
      protoBuilder.clearUnacknowledgedDeltaVersion();
      protoBuilder.setUnacknowledgedDeltaVersion(getOrCreateProtocolHashedVersionProtoImpl(value).getPB());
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

    /** Get or create a ProtocolHashedVersionProtoImpl from a ProtocolHashedVersion. */
    private ProtocolHashedVersionProtoImpl getOrCreateProtocolHashedVersionProtoImpl(ProtocolHashedVersion message) {
      if (message instanceof ProtocolHashedVersionProtoImpl) {
        return (ProtocolHashedVersionProtoImpl) message;
      } else {
        ProtocolHashedVersionProtoImpl messageImpl = new ProtocolHashedVersionProtoImpl();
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

    /** Get or create a SegmentFragmentProtoImpl from a SegmentFragment. */
    private SegmentFragmentProtoImpl getOrCreateSegmentFragmentProtoImpl(SegmentFragment message) {
      if (message instanceof SegmentFragmentProtoImpl) {
        return (SegmentFragmentProtoImpl) message;
      } else {
        SegmentFragmentProtoImpl messageImpl = new SegmentFragmentProtoImpl();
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
            ? org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen.newBuilder()
            : org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen.newBuilder(proto);
        proto = null;
      }
    }

    private void invalidateAll() {
      proto = null;
      protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.ChannelOpen.newBuilder();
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
        JsonElement elem = ((GsonSerializable) getConnectVersion()).toGson(raw, gson);
        json.add("1", elem);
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
        for (int i = 0; i < getFragmentSize(); i++) {
          JsonElement elem = ((GsonSerializable) getFragment(i)).toGson(raw, gson);
          // NOTE(kalman): if multistage parsing worked, split point would go here.
          array.add(elem);
        }
        json.add("2", array);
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
        JsonElement elem = ((GsonSerializable) getLastModifiedVersion()).toGson(raw, gson);
        json.add("3", elem);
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
      json.add("4", GsonUtil.toJson(getLastModifiedTime()));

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
      if (hasUnacknowledgedDeltaVersion()) {
        {
          JsonElement elem = ((GsonSerializable) getUnacknowledgedDeltaVersion()).toGson(raw, gson);
          json.add("5", elem);
        }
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
          ProtocolHashedVersionProtoImpl payload = new ProtocolHashedVersionProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setConnectVersion(payload);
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
      if (jsonObject.has("2")) {
        JsonElement elem = jsonObject.get("2");
        {
          JsonArray array = elem.getAsJsonArray();
          for (int i = 0; i < array.size(); i++) {
            SegmentFragmentProtoImpl payload = new SegmentFragmentProtoImpl();
            GsonUtil.extractJsonObject(payload, array.get(i), gson, raw);
            addFragment(payload);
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
          ProtocolHashedVersionProtoImpl payload = new ProtocolHashedVersionProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setLastModifiedVersion(payload);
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
        setLastModifiedTime(GsonUtil.fromJson(elem));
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
      if (jsonObject.has("5")) {
        JsonElement elem = jsonObject.get("5");
        if (!elem.isJsonNull()) {
          {
            ProtocolHashedVersionProtoImpl payload = new ProtocolHashedVersionProtoImpl();
            GsonUtil.extractJsonObject(payload, elem, gson, raw);
            setUnacknowledgedDeltaVersion(payload);
          }
        }
      }
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      } else if (o instanceof ChannelOpenProtoImpl) {
        return getPB().equals(((ChannelOpenProtoImpl) o).getPB());
      } else {
        return false;
      }
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (equals(o)) {
        return true;
      } else if (o instanceof ChannelOpen) {
        return ChannelOpenUtil.isEqual(this, (ChannelOpen) o);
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
  public static final class WaveletUpdateProtoImpl
      implements WaveletUpdate,
  // Note: fully-qualified path is required for GsonSerializable and ProtoWrapper.
  // An import of it is not resolved correctly from inner classes.
  // This appears to be a javac bug. The Eclipse compiler handles it fine.
  org.waveprotocol.wave.communication.gson.GsonSerializable,
  org.waveprotocol.wave.communication.proto.ProtoWrapper<org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate> {
    private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate proto = null;
    private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate.Builder protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate.newBuilder();
    public WaveletUpdateProtoImpl() {
    }

    public WaveletUpdateProtoImpl(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate proto) {
      this.proto = proto;
    }

    public WaveletUpdateProtoImpl(WaveletUpdate message) {
      copyFrom(message);
    }

    @Override
    public org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate getPB() {
      switchToProto();
      return proto;
    }

    @Override
    public void setPB(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate proto) {
      this.proto = proto;
      this.protoBuilder = null;
    }

    @Override
    public void copyFrom(WaveletUpdate message) {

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
      setDelta(new ProtocolWaveletDeltaProtoImpl(message.getDelta()));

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
      setResultingVersion(new ProtocolHashedVersionProtoImpl(message.getResultingVersion()));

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
      setApplicationTimestamp(message.getApplicationTimestamp());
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
    public ProtocolWaveletDeltaProtoImpl getDelta() {
      switchToProto();
      return new ProtocolWaveletDeltaProtoImpl(proto.getDelta());
    }

    @Override
    public void setDelta(ProtocolWaveletDelta value) {
      switchToProtoBuilder();
      protoBuilder.clearDelta();
      protoBuilder.setDelta(getOrCreateProtocolWaveletDeltaProtoImpl(value).getPB());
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
    public ProtocolHashedVersionProtoImpl getResultingVersion() {
      switchToProto();
      return new ProtocolHashedVersionProtoImpl(proto.getResultingVersion());
    }

    @Override
    public void setResultingVersion(ProtocolHashedVersion value) {
      switchToProtoBuilder();
      protoBuilder.clearResultingVersion();
      protoBuilder.setResultingVersion(getOrCreateProtocolHashedVersionProtoImpl(value).getPB());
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
    public long getApplicationTimestamp() {
      switchToProto();
      return proto.getApplicationTimestamp();
    }

    @Override
    public void setApplicationTimestamp(long value) {
      switchToProtoBuilder();
      protoBuilder.setApplicationTimestamp(value);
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

    /** Get or create a ProtocolWaveletDeltaProtoImpl from a ProtocolWaveletDelta. */
    private ProtocolWaveletDeltaProtoImpl getOrCreateProtocolWaveletDeltaProtoImpl(ProtocolWaveletDelta message) {
      if (message instanceof ProtocolWaveletDeltaProtoImpl) {
        return (ProtocolWaveletDeltaProtoImpl) message;
      } else {
        ProtocolWaveletDeltaProtoImpl messageImpl = new ProtocolWaveletDeltaProtoImpl();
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

    /** Get or create a ProtocolHashedVersionProtoImpl from a ProtocolHashedVersion. */
    private ProtocolHashedVersionProtoImpl getOrCreateProtocolHashedVersionProtoImpl(ProtocolHashedVersion message) {
      if (message instanceof ProtocolHashedVersionProtoImpl) {
        return (ProtocolHashedVersionProtoImpl) message;
      } else {
        ProtocolHashedVersionProtoImpl messageImpl = new ProtocolHashedVersionProtoImpl();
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
            ? org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate.newBuilder()
            : org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate.newBuilder(proto);
        proto = null;
      }
    }

    private void invalidateAll() {
      proto = null;
      protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.WaveletUpdate.newBuilder();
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
        JsonElement elem = ((GsonSerializable) getDelta()).toGson(raw, gson);
        json.add("1", elem);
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
        JsonElement elem = ((GsonSerializable) getResultingVersion()).toGson(raw, gson);
        json.add("2", elem);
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
      json.add("3", GsonUtil.toJson(getApplicationTimestamp()));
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
          ProtocolWaveletDeltaProtoImpl payload = new ProtocolWaveletDeltaProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setDelta(payload);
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
      if (jsonObject.has("2")) {
        JsonElement elem = jsonObject.get("2");
        {
          ProtocolHashedVersionProtoImpl payload = new ProtocolHashedVersionProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setResultingVersion(payload);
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
        setApplicationTimestamp(GsonUtil.fromJson(elem));
      }
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      } else if (o instanceof WaveletUpdateProtoImpl) {
        return getPB().equals(((WaveletUpdateProtoImpl) o).getPB());
      } else {
        return false;
      }
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (equals(o)) {
        return true;
      } else if (o instanceof WaveletUpdate) {
        return WaveletUpdateUtil.isEqual(this, (WaveletUpdate) o);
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

  private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream proto = null;
  private org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.Builder protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.newBuilder();
  public OpenWaveletChannelStreamProtoImpl() {
  }

  public OpenWaveletChannelStreamProtoImpl(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream proto) {
    this.proto = proto;
  }

  public OpenWaveletChannelStreamProtoImpl(OpenWaveletChannelStream message) {
    copyFrom(message);
  }

  @Override
  public org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream getPB() {
    switchToProto();
    return proto;
  }

  @Override
  public void setPB(org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream proto) {
    this.proto = proto;
    this.protoBuilder = null;
  }

  @Override
  public void copyFrom(OpenWaveletChannelStream message) {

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
    if (message.hasChannelId()) {
      setChannelId(message.getChannelId());
    } else {
      clearChannelId();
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
    if (message.hasChannelOpen()) {
      setChannelOpen(new ChannelOpenProtoImpl(message.getChannelOpen()));
    } else {
      clearChannelOpen();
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
    clearDelta();
    for (WaveletUpdate field : message.getDelta()) {
      addDelta(new WaveletUpdateProtoImpl(field));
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
    if (message.hasCommitVersion()) {
      setCommitVersion(new ProtocolHashedVersionProtoImpl(message.getCommitVersion()));
    } else {
      clearCommitVersion();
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
    if (message.hasTerminator()) {
      setTerminator(new WaveletChannelTerminatorProtoImpl(message.getTerminator()));
    } else {
      clearTerminator();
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
  public boolean hasChannelId() {
    switchToProto();
    return proto.hasChannelId();
  }

  @Override
  public void clearChannelId() {
    switchToProtoBuilder();
    protoBuilder.clearChannelId();
  }

  @Override
  public String getChannelId() {
    switchToProto();
    return proto.getChannelId();
  }

  @Override
  public void setChannelId(String value) {
    switchToProtoBuilder();
    protoBuilder.setChannelId(value);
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
  public boolean hasChannelOpen() {
    switchToProto();
    return proto.hasChannelOpen();
  }

  @Override
  public void clearChannelOpen() {
    switchToProtoBuilder();
    protoBuilder.clearChannelOpen();
  }

  @Override
  public ChannelOpenProtoImpl getChannelOpen() {
    switchToProto();
    return new ChannelOpenProtoImpl(proto.getChannelOpen());
  }

  @Override
  public void setChannelOpen(ChannelOpen value) {
    switchToProtoBuilder();
    protoBuilder.clearChannelOpen();
    protoBuilder.setChannelOpen(getOrCreateChannelOpenProtoImpl(value).getPB());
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
  public List<WaveletUpdateProtoImpl> getDelta() {
    switchToProto();
    List<WaveletUpdateProtoImpl> list = new ArrayList<WaveletUpdateProtoImpl>();
    for (int i = 0; i < getDeltaSize(); i++) {
      WaveletUpdateProtoImpl message = new WaveletUpdateProtoImpl(proto.getDelta(i));
      list.add(message);
    }
    return list;
  }

  @Override
  public void addAllDelta(List<? extends WaveletUpdate> values) {
    for (WaveletUpdate message : values) {
      addDelta(message);
    }
  }

  @Override
  public WaveletUpdateProtoImpl getDelta(int n) {
    switchToProto();
    return new WaveletUpdateProtoImpl(proto.getDelta(n));
  }

  @Override
  public void setDelta(int n, WaveletUpdate value) {
    switchToProtoBuilder();
    protoBuilder.setDelta(n, getOrCreateWaveletUpdateProtoImpl(value).getPB());
  }

  @Override
  public int getDeltaSize() {
    switchToProto();
    return proto.getDeltaCount();
  }

  @Override
  public void addDelta(WaveletUpdate value) {
    switchToProtoBuilder();
    protoBuilder.addDelta(getOrCreateWaveletUpdateProtoImpl(value).getPB());
  }

  @Override
  public void clearDelta() {
    switchToProtoBuilder();
    protoBuilder.clearDelta();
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
  public boolean hasCommitVersion() {
    switchToProto();
    return proto.hasCommitVersion();
  }

  @Override
  public void clearCommitVersion() {
    switchToProtoBuilder();
    protoBuilder.clearCommitVersion();
  }

  @Override
  public ProtocolHashedVersionProtoImpl getCommitVersion() {
    switchToProto();
    return new ProtocolHashedVersionProtoImpl(proto.getCommitVersion());
  }

  @Override
  public void setCommitVersion(ProtocolHashedVersion value) {
    switchToProtoBuilder();
    protoBuilder.clearCommitVersion();
    protoBuilder.setCommitVersion(getOrCreateProtocolHashedVersionProtoImpl(value).getPB());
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
  public boolean hasTerminator() {
    switchToProto();
    return proto.hasTerminator();
  }

  @Override
  public void clearTerminator() {
    switchToProtoBuilder();
    protoBuilder.clearTerminator();
  }

  @Override
  public WaveletChannelTerminatorProtoImpl getTerminator() {
    switchToProto();
    return new WaveletChannelTerminatorProtoImpl(proto.getTerminator());
  }

  @Override
  public void setTerminator(WaveletChannelTerminator value) {
    switchToProtoBuilder();
    protoBuilder.clearTerminator();
    protoBuilder.setTerminator(getOrCreateWaveletChannelTerminatorProtoImpl(value).getPB());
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

  /** Get or create a ChannelOpenProtoImpl from a ChannelOpen. */
  private ChannelOpenProtoImpl getOrCreateChannelOpenProtoImpl(ChannelOpen message) {
    if (message instanceof ChannelOpenProtoImpl) {
      return (ChannelOpenProtoImpl) message;
    } else {
      ChannelOpenProtoImpl messageImpl = new ChannelOpenProtoImpl();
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

  /** Get or create a WaveletUpdateProtoImpl from a WaveletUpdate. */
  private WaveletUpdateProtoImpl getOrCreateWaveletUpdateProtoImpl(WaveletUpdate message) {
    if (message instanceof WaveletUpdateProtoImpl) {
      return (WaveletUpdateProtoImpl) message;
    } else {
      WaveletUpdateProtoImpl messageImpl = new WaveletUpdateProtoImpl();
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

  /** Get or create a ProtocolHashedVersionProtoImpl from a ProtocolHashedVersion. */
  private ProtocolHashedVersionProtoImpl getOrCreateProtocolHashedVersionProtoImpl(ProtocolHashedVersion message) {
    if (message instanceof ProtocolHashedVersionProtoImpl) {
      return (ProtocolHashedVersionProtoImpl) message;
    } else {
      ProtocolHashedVersionProtoImpl messageImpl = new ProtocolHashedVersionProtoImpl();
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

  /** Get or create a WaveletChannelTerminatorProtoImpl from a WaveletChannelTerminator. */
  private WaveletChannelTerminatorProtoImpl getOrCreateWaveletChannelTerminatorProtoImpl(WaveletChannelTerminator message) {
    if (message instanceof WaveletChannelTerminatorProtoImpl) {
      return (WaveletChannelTerminatorProtoImpl) message;
    } else {
      WaveletChannelTerminatorProtoImpl messageImpl = new WaveletChannelTerminatorProtoImpl();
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

  /** Get or create a SegmentFragmentProtoImpl from a SegmentFragment. */
  private SegmentFragmentProtoImpl getOrCreateSegmentFragmentProtoImpl(SegmentFragment message) {
    if (message instanceof SegmentFragmentProtoImpl) {
      return (SegmentFragmentProtoImpl) message;
    } else {
      SegmentFragmentProtoImpl messageImpl = new SegmentFragmentProtoImpl();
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

  /** Get or create a ProtocolWaveletDeltaProtoImpl from a ProtocolWaveletDelta. */
  private ProtocolWaveletDeltaProtoImpl getOrCreateProtocolWaveletDeltaProtoImpl(ProtocolWaveletDelta message) {
    if (message instanceof ProtocolWaveletDeltaProtoImpl) {
      return (ProtocolWaveletDeltaProtoImpl) message;
    } else {
      ProtocolWaveletDeltaProtoImpl messageImpl = new ProtocolWaveletDeltaProtoImpl();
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
          ? org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.newBuilder()
          : org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.newBuilder(proto);
      proto = null;
    }
  }

  private void invalidateAll() {
    proto = null;
    protoBuilder = org.waveprotocol.wave.clientserver.ClientServer.OpenWaveletChannelStream.newBuilder();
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
    if (hasChannelId()) {
      json.add("1", new JsonPrimitive(getChannelId()));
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
    if (hasChannelOpen()) {
      {
        JsonElement elem = ((GsonSerializable) getChannelOpen()).toGson(raw, gson);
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
      for (int i = 0; i < getDeltaSize(); i++) {
        JsonElement elem = ((GsonSerializable) getDelta(i)).toGson(raw, gson);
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
    if (hasCommitVersion()) {
      {
        JsonElement elem = ((GsonSerializable) getCommitVersion()).toGson(raw, gson);
        json.add("4", elem);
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
    if (hasTerminator()) {
      {
        JsonElement elem = ((GsonSerializable) getTerminator()).toGson(raw, gson);
        json.add("5", elem);
      }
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
      if (!elem.isJsonNull()) {
        setChannelId(elem.getAsString());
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
    if (jsonObject.has("2")) {
      JsonElement elem = jsonObject.get("2");
      if (!elem.isJsonNull()) {
        {
          ChannelOpenProtoImpl payload = new ChannelOpenProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setChannelOpen(payload);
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
          WaveletUpdateProtoImpl payload = new WaveletUpdateProtoImpl();
          GsonUtil.extractJsonObject(payload, array.get(i), gson, raw);
          addDelta(payload);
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
      if (!elem.isJsonNull()) {
        {
          ProtocolHashedVersionProtoImpl payload = new ProtocolHashedVersionProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setCommitVersion(payload);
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
    if (jsonObject.has("5")) {
      JsonElement elem = jsonObject.get("5");
      if (!elem.isJsonNull()) {
        {
          WaveletChannelTerminatorProtoImpl payload = new WaveletChannelTerminatorProtoImpl();
          GsonUtil.extractJsonObject(payload, elem, gson, raw);
          setTerminator(payload);
        }
      }
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    } else if (o instanceof OpenWaveletChannelStreamProtoImpl) {
      return getPB().equals(((OpenWaveletChannelStreamProtoImpl) o).getPB());
    } else {
      return false;
    }
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (equals(o)) {
      return true;
    } else if (o instanceof OpenWaveletChannelStream) {
      return OpenWaveletChannelStreamUtil.isEqual(this, (OpenWaveletChannelStream) o);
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