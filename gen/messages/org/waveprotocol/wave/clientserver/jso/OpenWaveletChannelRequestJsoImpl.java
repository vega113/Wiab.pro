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

package org.waveprotocol.wave.clientserver.jso;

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
import org.waveprotocol.wave.federation.ProtocolHashedVersion;
import org.waveprotocol.wave.federation.ProtocolWaveletDelta;
import org.waveprotocol.wave.federation.jso.ProtocolHashedVersionJsoImpl;
import org.waveprotocol.wave.federation.jso.ProtocolWaveletDeltaJsoImpl;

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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelRequest;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelRequestUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of OpenWaveletChannelRequest backed by a GWT JavaScriptObject.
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

/** We have to use fully-qualified name of the GsonSerializable class here in order to make it
 * visible in case of nested classes.
 */
public final class OpenWaveletChannelRequestJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements OpenWaveletChannelRequest {
  private static final String keyWaveletName = "1";
  private static final String keySegmentId = "2";
  private static final String keyKnownVersion = "3";
  private static final String keyUnacknowledgedDelta = "4";
  protected OpenWaveletChannelRequestJsoImpl() {
  }

  public static OpenWaveletChannelRequestJsoImpl create() {
    OpenWaveletChannelRequestJsoImpl instance = (OpenWaveletChannelRequestJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearSegmentId();
    instance.clearKnownVersion();
    return instance;
  }

  @Override
  public void copyFrom(OpenWaveletChannelRequest message) {
    super.copyFrom((OpenWaveletChannelRequestJsoImpl) message);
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
  public String getWaveletName() {
    return hasProperty(this, keyWaveletName) ? getPropertyAsString(this, keyWaveletName) : null;
  }

  @Override
  public void setWaveletName(String value) {
    setPropertyAsString(this, keyWaveletName, value);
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
  public List<String> getSegmentId() {
    initArray(this, keySegmentId);
    List<String> list = new ArrayList<String>();
    for (int i = 0; i < getSegmentIdSize(); i++) {
      list.add(getSegmentId(i));
    }
    return list;
  }

  @Override
  public void addAllSegmentId(List<String> values) {
    for (String value : values) {
      addSegmentId(value);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public String getSegmentId(int n) {
    initArray(this, keySegmentId);
    JsArrayString array = getPropertyAsObject(this, keySegmentId).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  public void setSegmentId(int n, String value) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keySegmentId);
    ((JsArrayString) getPropertyAsObject(this, keySegmentId)).set(n, value);
  }

  @Override
  public int getSegmentIdSize() {
    return hasProperty(this, keySegmentId) ? ((JsArray<?>) getPropertyAsObject(this, keySegmentId)).length() : 0;
  }

  @Override
  public void addSegmentId(String value) {
    initArray(this, keySegmentId);
    ((JsArrayString) getPropertyAsObject(this, keySegmentId)).push(value);
  }

  @Override
  public void clearSegmentId() {
    clearArray(this, keySegmentId);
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
  public List<ProtocolHashedVersionJsoImpl> getKnownVersion() {
    initArray(this, keyKnownVersion);
    List<ProtocolHashedVersionJsoImpl> list = new ArrayList<ProtocolHashedVersionJsoImpl>();
    for (int i = 0; i < getKnownVersionSize(); i++) {
      list.add(getKnownVersion(i));
    }
    return list;
  }

  @Override
  public void addAllKnownVersion(List<? extends ProtocolHashedVersion> models) {
    for (ProtocolHashedVersion model : models) {
      addKnownVersion(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public ProtocolHashedVersionJsoImpl getKnownVersion(int n) {
    initArray(this, keyKnownVersion);
    JsArray<ProtocolHashedVersionJsoImpl> array = getPropertyAsObject(this, keyKnownVersion).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setKnownVersion(int n, ProtocolHashedVersion model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyKnownVersion);
    ((JsArray<ProtocolHashedVersionJsoImpl>) getPropertyAsObject(this, keyKnownVersion)).set(n, (ProtocolHashedVersionJsoImpl) model);
  }

  @Override
  public int getKnownVersionSize() {
    return hasProperty(this, keyKnownVersion) ? ((JsArray<?>) getPropertyAsObject(this, keyKnownVersion)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addKnownVersion(ProtocolHashedVersion model) {
    initArray(this, keyKnownVersion);
    ((JsArray<ProtocolHashedVersionJsoImpl>) getPropertyAsObject(this, keyKnownVersion)).push((ProtocolHashedVersionJsoImpl) model);
  }

  @Override
  public void clearKnownVersion() {
    clearArray(this, keyKnownVersion);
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
  public boolean hasUnacknowledgedDelta() {
    return hasProperty(this, keyUnacknowledgedDelta);
  }

  @Override
  public void clearUnacknowledgedDelta() {
    if (hasProperty(this, keyUnacknowledgedDelta)) {
      deleteProperty(this, keyUnacknowledgedDelta);
    }
  }

  @Override
  public ProtocolWaveletDelta getUnacknowledgedDelta() {
    return hasProperty(this, keyUnacknowledgedDelta) ? ((ProtocolWaveletDeltaJsoImpl) getPropertyAsObject(this, keyUnacknowledgedDelta)) : null;
  }

  @Override
  public void setUnacknowledgedDelta(ProtocolWaveletDelta model) {
    setPropertyAsObject(this, keyUnacknowledgedDelta, (ProtocolWaveletDeltaJsoImpl) model);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof OpenWaveletChannelRequestJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof OpenWaveletChannelRequest) {
      return OpenWaveletChannelRequestUtil.isEqual(this, (OpenWaveletChannelRequest) o);
    } else {
      return false;
    }
  }

}