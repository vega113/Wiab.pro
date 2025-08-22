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
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.ChannelOpen;
import org.waveprotocol.wave.clientserver.OpenWaveletChannelStream.WaveletUpdate;
import org.waveprotocol.wave.federation.ProtocolHashedVersion;
import org.waveprotocol.wave.clientserver.WaveletChannelTerminator;
import org.waveprotocol.wave.clientserver.SegmentFragment;
import org.waveprotocol.wave.federation.ProtocolWaveletDelta;
import org.waveprotocol.wave.clientserver.jso.OpenWaveletChannelStreamJsoImpl.ChannelOpenJsoImpl;
import org.waveprotocol.wave.clientserver.jso.OpenWaveletChannelStreamJsoImpl.WaveletUpdateJsoImpl;
import org.waveprotocol.wave.federation.jso.ProtocolHashedVersionJsoImpl;
import org.waveprotocol.wave.clientserver.jso.WaveletChannelTerminatorJsoImpl;
import org.waveprotocol.wave.clientserver.jso.SegmentFragmentJsoImpl;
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
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of OpenWaveletChannelStream backed by a GWT JavaScriptObject.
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
public final class OpenWaveletChannelStreamJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements OpenWaveletChannelStream {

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
  public static final class ChannelOpenJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
      implements ChannelOpen {
    private static final String keyConnectVersion = "1";
    private static final String keyFragment = "2";
    private static final String keyLastModifiedVersion = "3";
    private static final String keyLastModifiedTime = "4";
    private static final String keyUnacknowledgedDeltaVersion = "5";
    protected ChannelOpenJsoImpl() {
    }

    public static ChannelOpenJsoImpl create() {
      ChannelOpenJsoImpl instance = (ChannelOpenJsoImpl) JsonMessage.createJsonMessage();
      // Force all lists to start with an empty list rather than no property for
      // the list. This is so that the native JS equality works, since (obviously)
      // {} != {"foo": []} while in the context of messages they should be.
      instance.clearFragment();
      return instance;
    }

    @Override
    public void copyFrom(ChannelOpen message) {
      super.copyFrom((ChannelOpenJsoImpl) message);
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
    public ProtocolHashedVersion getConnectVersion() {
      return hasProperty(this, keyConnectVersion) ? ((ProtocolHashedVersionJsoImpl) getPropertyAsObject(this, keyConnectVersion)) : null;
    }

    @Override
    public void setConnectVersion(ProtocolHashedVersion model) {
      setPropertyAsObject(this, keyConnectVersion, (ProtocolHashedVersionJsoImpl) model);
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
    public List<SegmentFragmentJsoImpl> getFragment() {
      initArray(this, keyFragment);
      List<SegmentFragmentJsoImpl> list = new ArrayList<SegmentFragmentJsoImpl>();
      for (int i = 0; i < getFragmentSize(); i++) {
        list.add(getFragment(i));
      }
      return list;
    }

    @Override
    public void addAllFragment(List<? extends SegmentFragment> models) {
      for (SegmentFragment model : models) {
        addFragment(model);
      }
    }

    @Override
    @SuppressWarnings("unchecked")
        public SegmentFragmentJsoImpl getFragment(int n) {
      initArray(this, keyFragment);
      JsArray<SegmentFragmentJsoImpl> array = getPropertyAsObject(this, keyFragment).cast();
      if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
      if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
      return array.get(n);
    }

    @Override
    @SuppressWarnings("unchecked")
        public void setFragment(int n, SegmentFragment model) {
      if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
      initArray(this, keyFragment);
      ((JsArray<SegmentFragmentJsoImpl>) getPropertyAsObject(this, keyFragment)).set(n, (SegmentFragmentJsoImpl) model);
    }

    @Override
    public int getFragmentSize() {
      return hasProperty(this, keyFragment) ? ((JsArray<?>) getPropertyAsObject(this, keyFragment)).length() : 0;
    }

    @Override
    @SuppressWarnings("unchecked")
        public void addFragment(SegmentFragment model) {
      initArray(this, keyFragment);
      ((JsArray<SegmentFragmentJsoImpl>) getPropertyAsObject(this, keyFragment)).push((SegmentFragmentJsoImpl) model);
    }

    @Override
    public void clearFragment() {
      clearArray(this, keyFragment);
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
    public ProtocolHashedVersion getLastModifiedVersion() {
      return hasProperty(this, keyLastModifiedVersion) ? ((ProtocolHashedVersionJsoImpl) getPropertyAsObject(this, keyLastModifiedVersion)) : null;
    }

    @Override
    public void setLastModifiedVersion(ProtocolHashedVersion model) {
      setPropertyAsObject(this, keyLastModifiedVersion, (ProtocolHashedVersionJsoImpl) model);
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
      return hasProperty(this, keyLastModifiedTime) ? getPropertyAsLong(this, keyLastModifiedTime) : 0L;
    }

    @Override
    public void setLastModifiedTime(long value) {
      setPropertyAsLong(this, keyLastModifiedTime, value);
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
      return hasProperty(this, keyUnacknowledgedDeltaVersion);
    }

    @Override
    public void clearUnacknowledgedDeltaVersion() {
      if (hasProperty(this, keyUnacknowledgedDeltaVersion)) {
        deleteProperty(this, keyUnacknowledgedDeltaVersion);
      }
    }

    @Override
    public ProtocolHashedVersion getUnacknowledgedDeltaVersion() {
      return hasProperty(this, keyUnacknowledgedDeltaVersion) ? ((ProtocolHashedVersionJsoImpl) getPropertyAsObject(this, keyUnacknowledgedDeltaVersion)) : null;
    }

    @Override
    public void setUnacknowledgedDeltaVersion(ProtocolHashedVersion model) {
      setPropertyAsObject(this, keyUnacknowledgedDeltaVersion, (ProtocolHashedVersionJsoImpl) model);
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (o instanceof ChannelOpenJsoImpl) {
        return nativeIsEqualTo(o);
      } else if (o instanceof ChannelOpen) {
        return ChannelOpenUtil.isEqual(this, (ChannelOpen) o);
      } else {
        return false;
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

  /** We have to use fully-qualified name of the GsonSerializable class here in order to make it
   * visible in case of nested classes.
   */
  public static final class WaveletUpdateJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
      implements WaveletUpdate {
    private static final String keyDelta = "1";
    private static final String keyResultingVersion = "2";
    private static final String keyApplicationTimestamp = "3";
    protected WaveletUpdateJsoImpl() {
    }

    public static WaveletUpdateJsoImpl create() {
      WaveletUpdateJsoImpl instance = (WaveletUpdateJsoImpl) JsonMessage.createJsonMessage();
      // Force all lists to start with an empty list rather than no property for
      // the list. This is so that the native JS equality works, since (obviously)
      // {} != {"foo": []} while in the context of messages they should be.
      return instance;
    }

    @Override
    public void copyFrom(WaveletUpdate message) {
      super.copyFrom((WaveletUpdateJsoImpl) message);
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
    public ProtocolWaveletDelta getDelta() {
      return hasProperty(this, keyDelta) ? ((ProtocolWaveletDeltaJsoImpl) getPropertyAsObject(this, keyDelta)) : null;
    }

    @Override
    public void setDelta(ProtocolWaveletDelta model) {
      setPropertyAsObject(this, keyDelta, (ProtocolWaveletDeltaJsoImpl) model);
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
    public ProtocolHashedVersion getResultingVersion() {
      return hasProperty(this, keyResultingVersion) ? ((ProtocolHashedVersionJsoImpl) getPropertyAsObject(this, keyResultingVersion)) : null;
    }

    @Override
    public void setResultingVersion(ProtocolHashedVersion model) {
      setPropertyAsObject(this, keyResultingVersion, (ProtocolHashedVersionJsoImpl) model);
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
      return hasProperty(this, keyApplicationTimestamp) ? getPropertyAsLong(this, keyApplicationTimestamp) : 0L;
    }

    @Override
    public void setApplicationTimestamp(long value) {
      setPropertyAsLong(this, keyApplicationTimestamp, value);
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (o instanceof WaveletUpdateJsoImpl) {
        return nativeIsEqualTo(o);
      } else if (o instanceof WaveletUpdate) {
        return WaveletUpdateUtil.isEqual(this, (WaveletUpdate) o);
      } else {
        return false;
      }
    }

  }

  private static final String keyChannelId = "1";
  private static final String keyChannelOpen = "2";
  private static final String keyDelta = "3";
  private static final String keyCommitVersion = "4";
  private static final String keyTerminator = "5";
  protected OpenWaveletChannelStreamJsoImpl() {
  }

  public static OpenWaveletChannelStreamJsoImpl create() {
    OpenWaveletChannelStreamJsoImpl instance = (OpenWaveletChannelStreamJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearDelta();
    return instance;
  }

  @Override
  public void copyFrom(OpenWaveletChannelStream message) {
    super.copyFrom((OpenWaveletChannelStreamJsoImpl) message);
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
    return hasProperty(this, keyChannelId);
  }

  @Override
  public void clearChannelId() {
    if (hasProperty(this, keyChannelId)) {
      deleteProperty(this, keyChannelId);
    }
  }

  @Override
  public String getChannelId() {
    return hasProperty(this, keyChannelId) ? getPropertyAsString(this, keyChannelId) : null;
  }

  @Override
  public void setChannelId(String value) {
    setPropertyAsString(this, keyChannelId, value);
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
    return hasProperty(this, keyChannelOpen);
  }

  @Override
  public void clearChannelOpen() {
    if (hasProperty(this, keyChannelOpen)) {
      deleteProperty(this, keyChannelOpen);
    }
  }

  @Override
  public ChannelOpen getChannelOpen() {
    return hasProperty(this, keyChannelOpen) ? ((ChannelOpenJsoImpl) getPropertyAsObject(this, keyChannelOpen)) : null;
  }

  @Override
  public void setChannelOpen(ChannelOpen model) {
    setPropertyAsObject(this, keyChannelOpen, (ChannelOpenJsoImpl) model);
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
  public List<WaveletUpdateJsoImpl> getDelta() {
    initArray(this, keyDelta);
    List<WaveletUpdateJsoImpl> list = new ArrayList<WaveletUpdateJsoImpl>();
    for (int i = 0; i < getDeltaSize(); i++) {
      list.add(getDelta(i));
    }
    return list;
  }

  @Override
  public void addAllDelta(List<? extends WaveletUpdate> models) {
    for (WaveletUpdate model : models) {
      addDelta(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public WaveletUpdateJsoImpl getDelta(int n) {
    initArray(this, keyDelta);
    JsArray<WaveletUpdateJsoImpl> array = getPropertyAsObject(this, keyDelta).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setDelta(int n, WaveletUpdate model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyDelta);
    ((JsArray<WaveletUpdateJsoImpl>) getPropertyAsObject(this, keyDelta)).set(n, (WaveletUpdateJsoImpl) model);
  }

  @Override
  public int getDeltaSize() {
    return hasProperty(this, keyDelta) ? ((JsArray<?>) getPropertyAsObject(this, keyDelta)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addDelta(WaveletUpdate model) {
    initArray(this, keyDelta);
    ((JsArray<WaveletUpdateJsoImpl>) getPropertyAsObject(this, keyDelta)).push((WaveletUpdateJsoImpl) model);
  }

  @Override
  public void clearDelta() {
    clearArray(this, keyDelta);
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
    return hasProperty(this, keyCommitVersion);
  }

  @Override
  public void clearCommitVersion() {
    if (hasProperty(this, keyCommitVersion)) {
      deleteProperty(this, keyCommitVersion);
    }
  }

  @Override
  public ProtocolHashedVersion getCommitVersion() {
    return hasProperty(this, keyCommitVersion) ? ((ProtocolHashedVersionJsoImpl) getPropertyAsObject(this, keyCommitVersion)) : null;
  }

  @Override
  public void setCommitVersion(ProtocolHashedVersion model) {
    setPropertyAsObject(this, keyCommitVersion, (ProtocolHashedVersionJsoImpl) model);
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
    return hasProperty(this, keyTerminator);
  }

  @Override
  public void clearTerminator() {
    if (hasProperty(this, keyTerminator)) {
      deleteProperty(this, keyTerminator);
    }
  }

  @Override
  public WaveletChannelTerminator getTerminator() {
    return hasProperty(this, keyTerminator) ? ((WaveletChannelTerminatorJsoImpl) getPropertyAsObject(this, keyTerminator)) : null;
  }

  @Override
  public void setTerminator(WaveletChannelTerminator model) {
    setPropertyAsObject(this, keyTerminator, (WaveletChannelTerminatorJsoImpl) model);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof OpenWaveletChannelStreamJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof OpenWaveletChannelStream) {
      return OpenWaveletChannelStreamUtil.isEqual(this, (OpenWaveletChannelStream) o);
    } else {
      return false;
    }
  }

}