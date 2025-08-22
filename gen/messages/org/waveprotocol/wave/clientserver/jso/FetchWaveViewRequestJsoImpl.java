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
import org.waveprotocol.wave.clientserver.FetchWaveViewRequest;
import org.waveprotocol.wave.clientserver.FetchWaveViewRequestUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of FetchWaveViewRequest backed by a GWT JavaScriptObject.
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
public final class FetchWaveViewRequestJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements FetchWaveViewRequest {
  private static final String keyWaveId = "1";
  private static final String keyWaveletId = "2";
  private static final String keyWaveletIdPrefix = "3";
  private static final String keyMinBlipReplySize = "4";
  private static final String keyMaxBlipReplySize = "5";
  private static final String keyMaxBlipCount = "6";
  private static final String keyFromLastRead = "7";
  protected FetchWaveViewRequestJsoImpl() {
  }

  public static FetchWaveViewRequestJsoImpl create() {
    FetchWaveViewRequestJsoImpl instance = (FetchWaveViewRequestJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearWaveletId();
    instance.clearWaveletIdPrefix();
    return instance;
  }

  @Override
  public void copyFrom(FetchWaveViewRequest message) {
    super.copyFrom((FetchWaveViewRequestJsoImpl) message);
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
  public String getWaveId() {
    return hasProperty(this, keyWaveId) ? getPropertyAsString(this, keyWaveId) : null;
  }

  @Override
  public void setWaveId(String value) {
    setPropertyAsString(this, keyWaveId, value);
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
  public List<String> getWaveletId() {
    initArray(this, keyWaveletId);
    List<String> list = new ArrayList<String>();
    for (int i = 0; i < getWaveletIdSize(); i++) {
      list.add(getWaveletId(i));
    }
    return list;
  }

  @Override
  public void addAllWaveletId(List<String> values) {
    for (String value : values) {
      addWaveletId(value);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public String getWaveletId(int n) {
    initArray(this, keyWaveletId);
    JsArrayString array = getPropertyAsObject(this, keyWaveletId).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  public void setWaveletId(int n, String value) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyWaveletId);
    ((JsArrayString) getPropertyAsObject(this, keyWaveletId)).set(n, value);
  }

  @Override
  public int getWaveletIdSize() {
    return hasProperty(this, keyWaveletId) ? ((JsArray<?>) getPropertyAsObject(this, keyWaveletId)).length() : 0;
  }

  @Override
  public void addWaveletId(String value) {
    initArray(this, keyWaveletId);
    ((JsArrayString) getPropertyAsObject(this, keyWaveletId)).push(value);
  }

  @Override
  public void clearWaveletId() {
    clearArray(this, keyWaveletId);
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
  public List<String> getWaveletIdPrefix() {
    initArray(this, keyWaveletIdPrefix);
    List<String> list = new ArrayList<String>();
    for (int i = 0; i < getWaveletIdPrefixSize(); i++) {
      list.add(getWaveletIdPrefix(i));
    }
    return list;
  }

  @Override
  public void addAllWaveletIdPrefix(List<String> values) {
    for (String value : values) {
      addWaveletIdPrefix(value);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public String getWaveletIdPrefix(int n) {
    initArray(this, keyWaveletIdPrefix);
    JsArrayString array = getPropertyAsObject(this, keyWaveletIdPrefix).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  public void setWaveletIdPrefix(int n, String value) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyWaveletIdPrefix);
    ((JsArrayString) getPropertyAsObject(this, keyWaveletIdPrefix)).set(n, value);
  }

  @Override
  public int getWaveletIdPrefixSize() {
    return hasProperty(this, keyWaveletIdPrefix) ? ((JsArray<?>) getPropertyAsObject(this, keyWaveletIdPrefix)).length() : 0;
  }

  @Override
  public void addWaveletIdPrefix(String value) {
    initArray(this, keyWaveletIdPrefix);
    ((JsArrayString) getPropertyAsObject(this, keyWaveletIdPrefix)).push(value);
  }

  @Override
  public void clearWaveletIdPrefix() {
    clearArray(this, keyWaveletIdPrefix);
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
  public int getMinBlipReplySize() {
    return hasProperty(this, keyMinBlipReplySize) ? getPropertyAsInteger(this, keyMinBlipReplySize) : 0;
  }

  @Override
  public void setMinBlipReplySize(int value) {
    setPropertyAsInteger(this, keyMinBlipReplySize, value);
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
  public int getMaxBlipReplySize() {
    return hasProperty(this, keyMaxBlipReplySize) ? getPropertyAsInteger(this, keyMaxBlipReplySize) : 0;
  }

  @Override
  public void setMaxBlipReplySize(int value) {
    setPropertyAsInteger(this, keyMaxBlipReplySize, value);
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
  public int getMaxBlipCount() {
    return hasProperty(this, keyMaxBlipCount) ? getPropertyAsInteger(this, keyMaxBlipCount) : 0;
  }

  @Override
  public void setMaxBlipCount(int value) {
    setPropertyAsInteger(this, keyMaxBlipCount, value);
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
  public boolean hasFromLastRead() {
    return hasProperty(this, keyFromLastRead);
  }

  @Override
  public void clearFromLastRead() {
    if (hasProperty(this, keyFromLastRead)) {
      deleteProperty(this, keyFromLastRead);
    }
  }

  @Override
  public boolean getFromLastRead() {
    return hasProperty(this, keyFromLastRead) ? getPropertyAsBoolean(this, keyFromLastRead) : false;
  }

  @Override
  public void setFromLastRead(boolean value) {
    setPropertyAsBoolean(this, keyFromLastRead, value);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof FetchWaveViewRequestJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof FetchWaveViewRequest) {
      return FetchWaveViewRequestUtil.isEqual(this, (FetchWaveViewRequest) o);
    } else {
      return false;
    }
  }

}