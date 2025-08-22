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
import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshot.SegmentInfo;
import org.waveprotocol.wave.model.raw.jso.ProtoSegmentIndexSnapshotJsoImpl.SegmentInfoJsoImpl;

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
import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshot;
import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshotUtil;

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
import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshot.SegmentInfo;
import org.waveprotocol.wave.model.raw.ProtoSegmentIndexSnapshotUtil.SegmentInfoUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of ProtoSegmentIndexSnapshot backed by a GWT JavaScriptObject.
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
public final class ProtoSegmentIndexSnapshotJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements ProtoSegmentIndexSnapshot {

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
  public static final class SegmentInfoJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
      implements SegmentInfo {
    private static final String keySegmentId = "1";
    private static final String keyCreationTime = "2";
    private static final String keyLastModificationVersion = "3";
    private static final String keyRemoved = "4";
    protected SegmentInfoJsoImpl() {
    }

    public static SegmentInfoJsoImpl create() {
      SegmentInfoJsoImpl instance = (SegmentInfoJsoImpl) JsonMessage.createJsonMessage();
      // Force all lists to start with an empty list rather than no property for
      // the list. This is so that the native JS equality works, since (obviously)
      // {} != {"foo": []} while in the context of messages they should be.
      return instance;
    }

    @Override
    public void copyFrom(SegmentInfo message) {
      super.copyFrom((SegmentInfoJsoImpl) message);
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
    public long getCreationTime() {
      return hasProperty(this, keyCreationTime) ? getPropertyAsLong(this, keyCreationTime) : 0L;
    }

    @Override
    public void setCreationTime(long value) {
      setPropertyAsLong(this, keyCreationTime, value);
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
    public long getLastModificationVersion() {
      return hasProperty(this, keyLastModificationVersion) ? getPropertyAsLong(this, keyLastModificationVersion) : 0L;
    }

    @Override
    public void setLastModificationVersion(long value) {
      setPropertyAsLong(this, keyLastModificationVersion, value);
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
    public boolean hasRemoved() {
      return hasProperty(this, keyRemoved);
    }

    @Override
    public void clearRemoved() {
      if (hasProperty(this, keyRemoved)) {
        deleteProperty(this, keyRemoved);
      }
    }

    @Override
    public boolean getRemoved() {
      return hasProperty(this, keyRemoved) ? getPropertyAsBoolean(this, keyRemoved) : false;
    }

    @Override
    public void setRemoved(boolean value) {
      setPropertyAsBoolean(this, keyRemoved, value);
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (o instanceof SegmentInfoJsoImpl) {
        return nativeIsEqualTo(o);
      } else if (o instanceof SegmentInfo) {
        return SegmentInfoUtil.isEqual(this, (SegmentInfo) o);
      } else {
        return false;
      }
    }

  }

  private static final String keyCreationTime = "1";
  private static final String keySegments = "2";
  private static final String keyBeingModifiedSegments = "3";
  private static final String keyLastModifiedSegmentId = "4";
  protected ProtoSegmentIndexSnapshotJsoImpl() {
  }

  public static ProtoSegmentIndexSnapshotJsoImpl create() {
    ProtoSegmentIndexSnapshotJsoImpl instance = (ProtoSegmentIndexSnapshotJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearSegments();
    instance.clearBeingModifiedSegments();
    return instance;
  }

  @Override
  public void copyFrom(ProtoSegmentIndexSnapshot message) {
    super.copyFrom((ProtoSegmentIndexSnapshotJsoImpl) message);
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
  public boolean hasCreationTime() {
    return hasProperty(this, keyCreationTime);
  }

  @Override
  public void clearCreationTime() {
    if (hasProperty(this, keyCreationTime)) {
      deleteProperty(this, keyCreationTime);
    }
  }

  @Override
  public long getCreationTime() {
    return hasProperty(this, keyCreationTime) ? getPropertyAsLong(this, keyCreationTime) : 0L;
  }

  @Override
  public void setCreationTime(long value) {
    setPropertyAsLong(this, keyCreationTime, value);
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
  public List<SegmentInfoJsoImpl> getSegments() {
    initArray(this, keySegments);
    List<SegmentInfoJsoImpl> list = new ArrayList<SegmentInfoJsoImpl>();
    for (int i = 0; i < getSegmentsSize(); i++) {
      list.add(getSegments(i));
    }
    return list;
  }

  @Override
  public void addAllSegments(List<? extends SegmentInfo> models) {
    for (SegmentInfo model : models) {
      addSegments(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public SegmentInfoJsoImpl getSegments(int n) {
    initArray(this, keySegments);
    JsArray<SegmentInfoJsoImpl> array = getPropertyAsObject(this, keySegments).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setSegments(int n, SegmentInfo model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keySegments);
    ((JsArray<SegmentInfoJsoImpl>) getPropertyAsObject(this, keySegments)).set(n, (SegmentInfoJsoImpl) model);
  }

  @Override
  public int getSegmentsSize() {
    return hasProperty(this, keySegments) ? ((JsArray<?>) getPropertyAsObject(this, keySegments)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addSegments(SegmentInfo model) {
    initArray(this, keySegments);
    ((JsArray<SegmentInfoJsoImpl>) getPropertyAsObject(this, keySegments)).push((SegmentInfoJsoImpl) model);
  }

  @Override
  public void clearSegments() {
    clearArray(this, keySegments);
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
  public List<String> getBeingModifiedSegments() {
    initArray(this, keyBeingModifiedSegments);
    List<String> list = new ArrayList<String>();
    for (int i = 0; i < getBeingModifiedSegmentsSize(); i++) {
      list.add(getBeingModifiedSegments(i));
    }
    return list;
  }

  @Override
  public void addAllBeingModifiedSegments(List<String> values) {
    for (String value : values) {
      addBeingModifiedSegments(value);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public String getBeingModifiedSegments(int n) {
    initArray(this, keyBeingModifiedSegments);
    JsArrayString array = getPropertyAsObject(this, keyBeingModifiedSegments).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  public void setBeingModifiedSegments(int n, String value) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyBeingModifiedSegments);
    ((JsArrayString) getPropertyAsObject(this, keyBeingModifiedSegments)).set(n, value);
  }

  @Override
  public int getBeingModifiedSegmentsSize() {
    return hasProperty(this, keyBeingModifiedSegments) ? ((JsArray<?>) getPropertyAsObject(this, keyBeingModifiedSegments)).length() : 0;
  }

  @Override
  public void addBeingModifiedSegments(String value) {
    initArray(this, keyBeingModifiedSegments);
    ((JsArrayString) getPropertyAsObject(this, keyBeingModifiedSegments)).push(value);
  }

  @Override
  public void clearBeingModifiedSegments() {
    clearArray(this, keyBeingModifiedSegments);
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
  public boolean hasLastModifiedSegmentId() {
    return hasProperty(this, keyLastModifiedSegmentId);
  }

  @Override
  public void clearLastModifiedSegmentId() {
    if (hasProperty(this, keyLastModifiedSegmentId)) {
      deleteProperty(this, keyLastModifiedSegmentId);
    }
  }

  @Override
  public String getLastModifiedSegmentId() {
    return hasProperty(this, keyLastModifiedSegmentId) ? getPropertyAsString(this, keyLastModifiedSegmentId) : null;
  }

  @Override
  public void setLastModifiedSegmentId(String value) {
    setPropertyAsString(this, keyLastModifiedSegmentId, value);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof ProtoSegmentIndexSnapshotJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof ProtoSegmentIndexSnapshot) {
      return ProtoSegmentIndexSnapshotUtil.isEqual(this, (ProtoSegmentIndexSnapshot) o);
    } else {
      return false;
    }
  }

}