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
import org.waveprotocol.wave.clientserver.SegmentSnapshot;
import org.waveprotocol.wave.clientserver.SegmentOperation;
import org.waveprotocol.wave.clientserver.jso.SegmentSnapshotJsoImpl;
import org.waveprotocol.wave.clientserver.jso.SegmentOperationJsoImpl;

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
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of SegmentFragment backed by a GWT JavaScriptObject.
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
public final class SegmentFragmentJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements SegmentFragment {
  private static final String keySegmentId = "1";
  private static final String keySegmentSnapshot = "2";
  private static final String keyAdjustOperation = "3";
  private static final String keyDiffOperation = "4";
  protected SegmentFragmentJsoImpl() {
  }

  public static SegmentFragmentJsoImpl create() {
    SegmentFragmentJsoImpl instance = (SegmentFragmentJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearAdjustOperation();
    instance.clearDiffOperation();
    return instance;
  }

  @Override
  public void copyFrom(SegmentFragment message) {
    super.copyFrom((SegmentFragmentJsoImpl) message);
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
    return hasProperty(this, keySegmentId) ? getPropertyAsString(this, keySegmentId) : null;
  }

  @Override
  public void setSegmentId(String value) {
    setPropertyAsString(this, keySegmentId, value);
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
    return hasProperty(this, keySegmentSnapshot);
  }

  @Override
  public void clearSegmentSnapshot() {
    if (hasProperty(this, keySegmentSnapshot)) {
      deleteProperty(this, keySegmentSnapshot);
    }
  }

  @Override
  public SegmentSnapshot getSegmentSnapshot() {
    return hasProperty(this, keySegmentSnapshot) ? ((SegmentSnapshotJsoImpl) getPropertyAsObject(this, keySegmentSnapshot)) : null;
  }

  @Override
  public void setSegmentSnapshot(SegmentSnapshot model) {
    setPropertyAsObject(this, keySegmentSnapshot, (SegmentSnapshotJsoImpl) model);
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
  public List<SegmentOperationJsoImpl> getAdjustOperation() {
    initArray(this, keyAdjustOperation);
    List<SegmentOperationJsoImpl> list = new ArrayList<SegmentOperationJsoImpl>();
    for (int i = 0; i < getAdjustOperationSize(); i++) {
      list.add(getAdjustOperation(i));
    }
    return list;
  }

  @Override
  public void addAllAdjustOperation(List<? extends SegmentOperation> models) {
    for (SegmentOperation model : models) {
      addAdjustOperation(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public SegmentOperationJsoImpl getAdjustOperation(int n) {
    initArray(this, keyAdjustOperation);
    JsArray<SegmentOperationJsoImpl> array = getPropertyAsObject(this, keyAdjustOperation).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setAdjustOperation(int n, SegmentOperation model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyAdjustOperation);
    ((JsArray<SegmentOperationJsoImpl>) getPropertyAsObject(this, keyAdjustOperation)).set(n, (SegmentOperationJsoImpl) model);
  }

  @Override
  public int getAdjustOperationSize() {
    return hasProperty(this, keyAdjustOperation) ? ((JsArray<?>) getPropertyAsObject(this, keyAdjustOperation)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addAdjustOperation(SegmentOperation model) {
    initArray(this, keyAdjustOperation);
    ((JsArray<SegmentOperationJsoImpl>) getPropertyAsObject(this, keyAdjustOperation)).push((SegmentOperationJsoImpl) model);
  }

  @Override
  public void clearAdjustOperation() {
    clearArray(this, keyAdjustOperation);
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
  public List<SegmentOperationJsoImpl> getDiffOperation() {
    initArray(this, keyDiffOperation);
    List<SegmentOperationJsoImpl> list = new ArrayList<SegmentOperationJsoImpl>();
    for (int i = 0; i < getDiffOperationSize(); i++) {
      list.add(getDiffOperation(i));
    }
    return list;
  }

  @Override
  public void addAllDiffOperation(List<? extends SegmentOperation> models) {
    for (SegmentOperation model : models) {
      addDiffOperation(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public SegmentOperationJsoImpl getDiffOperation(int n) {
    initArray(this, keyDiffOperation);
    JsArray<SegmentOperationJsoImpl> array = getPropertyAsObject(this, keyDiffOperation).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setDiffOperation(int n, SegmentOperation model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyDiffOperation);
    ((JsArray<SegmentOperationJsoImpl>) getPropertyAsObject(this, keyDiffOperation)).set(n, (SegmentOperationJsoImpl) model);
  }

  @Override
  public int getDiffOperationSize() {
    return hasProperty(this, keyDiffOperation) ? ((JsArray<?>) getPropertyAsObject(this, keyDiffOperation)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addDiffOperation(SegmentOperation model) {
    initArray(this, keyDiffOperation);
    ((JsArray<SegmentOperationJsoImpl>) getPropertyAsObject(this, keyDiffOperation)).push((SegmentOperationJsoImpl) model);
  }

  @Override
  public void clearDiffOperation() {
    clearArray(this, keyDiffOperation);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof SegmentFragmentJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof SegmentFragment) {
      return SegmentFragmentUtil.isEqual(this, (SegmentFragment) o);
    } else {
      return false;
    }
  }

}