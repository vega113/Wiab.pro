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
import org.waveprotocol.wave.clientserver.ResponseStatus;
import org.waveprotocol.wave.clientserver.SegmentFragment;
import org.waveprotocol.wave.clientserver.jso.ResponseStatusJsoImpl;
import org.waveprotocol.wave.clientserver.jso.SegmentFragmentJsoImpl;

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
import org.waveprotocol.wave.clientserver.FetchFragmentsResponse;
import org.waveprotocol.wave.clientserver.FetchFragmentsResponseUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of FetchFragmentsResponse backed by a GWT JavaScriptObject.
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
public final class FetchFragmentsResponseJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements FetchFragmentsResponse {
  private static final String keyStatus = "1";
  private static final String keyFragment = "2";
  protected FetchFragmentsResponseJsoImpl() {
  }

  public static FetchFragmentsResponseJsoImpl create() {
    FetchFragmentsResponseJsoImpl instance = (FetchFragmentsResponseJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearFragment();
    return instance;
  }

  @Override
  public void copyFrom(FetchFragmentsResponse message) {
    super.copyFrom((FetchFragmentsResponseJsoImpl) message);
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
  public ResponseStatus getStatus() {
    return hasProperty(this, keyStatus) ? ((ResponseStatusJsoImpl) getPropertyAsObject(this, keyStatus)) : null;
  }

  @Override
  public void setStatus(ResponseStatus model) {
    setPropertyAsObject(this, keyStatus, (ResponseStatusJsoImpl) model);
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

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof FetchFragmentsResponseJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof FetchFragmentsResponse) {
      return FetchFragmentsResponseUtil.isEqual(this, (FetchFragmentsResponse) o);
    } else {
      return false;
    }
  }

}