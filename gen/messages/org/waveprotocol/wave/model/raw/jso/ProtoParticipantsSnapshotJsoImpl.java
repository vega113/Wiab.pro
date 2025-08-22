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
import org.waveprotocol.wave.model.raw.ProtoParticipantsSnapshot;
import org.waveprotocol.wave.model.raw.ProtoParticipantsSnapshotUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of ProtoParticipantsSnapshot backed by a GWT JavaScriptObject.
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
public final class ProtoParticipantsSnapshotJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements ProtoParticipantsSnapshot {
  private static final String keyCreator = "1";
  private static final String keyParticipants = "2";
  protected ProtoParticipantsSnapshotJsoImpl() {
  }

  public static ProtoParticipantsSnapshotJsoImpl create() {
    ProtoParticipantsSnapshotJsoImpl instance = (ProtoParticipantsSnapshotJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearParticipants();
    return instance;
  }

  @Override
  public void copyFrom(ProtoParticipantsSnapshot message) {
    super.copyFrom((ProtoParticipantsSnapshotJsoImpl) message);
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
  public String getCreator() {
    return hasProperty(this, keyCreator) ? getPropertyAsString(this, keyCreator) : null;
  }

  @Override
  public void setCreator(String value) {
    setPropertyAsString(this, keyCreator, value);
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
  public List<String> getParticipants() {
    initArray(this, keyParticipants);
    List<String> list = new ArrayList<String>();
    for (int i = 0; i < getParticipantsSize(); i++) {
      list.add(getParticipants(i));
    }
    return list;
  }

  @Override
  public void addAllParticipants(List<String> values) {
    for (String value : values) {
      addParticipants(value);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public String getParticipants(int n) {
    initArray(this, keyParticipants);
    JsArrayString array = getPropertyAsObject(this, keyParticipants).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  public void setParticipants(int n, String value) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyParticipants);
    ((JsArrayString) getPropertyAsObject(this, keyParticipants)).set(n, value);
  }

  @Override
  public int getParticipantsSize() {
    return hasProperty(this, keyParticipants) ? ((JsArray<?>) getPropertyAsObject(this, keyParticipants)).length() : 0;
  }

  @Override
  public void addParticipants(String value) {
    initArray(this, keyParticipants);
    ((JsArrayString) getPropertyAsObject(this, keyParticipants)).push(value);
  }

  @Override
  public void clearParticipants() {
    clearArray(this, keyParticipants);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof ProtoParticipantsSnapshotJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof ProtoParticipantsSnapshot) {
      return ProtoParticipantsSnapshotUtil.isEqual(this, (ProtoParticipantsSnapshot) o);
    } else {
      return false;
    }
  }

}