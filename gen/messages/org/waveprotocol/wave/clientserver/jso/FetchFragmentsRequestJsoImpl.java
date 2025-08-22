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
import org.waveprotocol.wave.clientserver.FetchFragmentsRequest.SegmentRequest;
import org.waveprotocol.wave.clientserver.jso.FetchFragmentsRequestJsoImpl.SegmentRequestJsoImpl;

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
import org.waveprotocol.wave.clientserver.FetchFragmentsRequest;
import org.waveprotocol.wave.clientserver.FetchFragmentsRequestUtil;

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
import org.waveprotocol.wave.clientserver.FetchFragmentsRequest.SegmentRequest;
import org.waveprotocol.wave.clientserver.FetchFragmentsRequestUtil.SegmentRequestUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of FetchFragmentsRequest backed by a GWT JavaScriptObject.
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
public final class FetchFragmentsRequestJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements FetchFragmentsRequest {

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
  public static final class SegmentRequestJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
      implements SegmentRequest {
    private static final String keySegmentId = "1";
    private static final String keyStartVersion = "2";
    protected SegmentRequestJsoImpl() {
    }

    public static SegmentRequestJsoImpl create() {
      SegmentRequestJsoImpl instance = (SegmentRequestJsoImpl) JsonMessage.createJsonMessage();
      // Force all lists to start with an empty list rather than no property for
      // the list. This is so that the native JS equality works, since (obviously)
      // {} != {"foo": []} while in the context of messages they should be.
      return instance;
    }

    @Override
    public void copyFrom(SegmentRequest message) {
      super.copyFrom((SegmentRequestJsoImpl) message);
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
    public long getStartVersion() {
      return hasProperty(this, keyStartVersion) ? getPropertyAsLong(this, keyStartVersion) : 0L;
    }

    @Override
    public void setStartVersion(long value) {
      setPropertyAsLong(this, keyStartVersion, value);
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (o instanceof SegmentRequestJsoImpl) {
        return nativeIsEqualTo(o);
      } else if (o instanceof SegmentRequest) {
        return SegmentRequestUtil.isEqual(this, (SegmentRequest) o);
      } else {
        return false;
      }
    }

  }

  private static final String keyWaveletName = "1";
  private static final String keySegment = "2";
  private static final String keyEndVersion = "3";
  private static final String keyMinReplySize = "4";
  private static final String keyMaxReplySize = "5";
  protected FetchFragmentsRequestJsoImpl() {
  }

  public static FetchFragmentsRequestJsoImpl create() {
    FetchFragmentsRequestJsoImpl instance = (FetchFragmentsRequestJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearSegment();
    return instance;
  }

  @Override
  public void copyFrom(FetchFragmentsRequest message) {
    super.copyFrom((FetchFragmentsRequestJsoImpl) message);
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
  public List<SegmentRequestJsoImpl> getSegment() {
    initArray(this, keySegment);
    List<SegmentRequestJsoImpl> list = new ArrayList<SegmentRequestJsoImpl>();
    for (int i = 0; i < getSegmentSize(); i++) {
      list.add(getSegment(i));
    }
    return list;
  }

  @Override
  public void addAllSegment(List<? extends SegmentRequest> models) {
    for (SegmentRequest model : models) {
      addSegment(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public SegmentRequestJsoImpl getSegment(int n) {
    initArray(this, keySegment);
    JsArray<SegmentRequestJsoImpl> array = getPropertyAsObject(this, keySegment).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setSegment(int n, SegmentRequest model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keySegment);
    ((JsArray<SegmentRequestJsoImpl>) getPropertyAsObject(this, keySegment)).set(n, (SegmentRequestJsoImpl) model);
  }

  @Override
  public int getSegmentSize() {
    return hasProperty(this, keySegment) ? ((JsArray<?>) getPropertyAsObject(this, keySegment)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addSegment(SegmentRequest model) {
    initArray(this, keySegment);
    ((JsArray<SegmentRequestJsoImpl>) getPropertyAsObject(this, keySegment)).push((SegmentRequestJsoImpl) model);
  }

  @Override
  public void clearSegment() {
    clearArray(this, keySegment);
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
  public long getEndVersion() {
    return hasProperty(this, keyEndVersion) ? getPropertyAsLong(this, keyEndVersion) : 0L;
  }

  @Override
  public void setEndVersion(long value) {
    setPropertyAsLong(this, keyEndVersion, value);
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
  public int getMinReplySize() {
    return hasProperty(this, keyMinReplySize) ? getPropertyAsInteger(this, keyMinReplySize) : 0;
  }

  @Override
  public void setMinReplySize(int value) {
    setPropertyAsInteger(this, keyMinReplySize, value);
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
  public int getMaxReplySize() {
    return hasProperty(this, keyMaxReplySize) ? getPropertyAsInteger(this, keyMaxReplySize) : 0;
  }

  @Override
  public void setMaxReplySize(int value) {
    setPropertyAsInteger(this, keyMaxReplySize, value);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof FetchFragmentsRequestJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof FetchFragmentsRequest) {
      return FetchFragmentsRequestUtil.isEqual(this, (FetchFragmentsRequest) o);
    } else {
      return false;
    }
  }

}