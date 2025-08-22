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

package org.waveprotocol.box.searches.jso;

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
import org.waveprotocol.box.searches.SearchesItem;
import org.waveprotocol.box.searches.jso.SearchesItemJsoImpl;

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
import org.waveprotocol.box.searches.Searches;
import org.waveprotocol.box.searches.SearchesUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of Searches backed by a GWT JavaScriptObject.
 *
 * Generated from org/waveprotocol/box/searches/searches.proto. Do not edit.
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
public final class SearchesJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements Searches {
  private static final String keySearch = "1";
  protected SearchesJsoImpl() {
  }

  public static SearchesJsoImpl create() {
    SearchesJsoImpl instance = (SearchesJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearSearch();
    return instance;
  }

  @Override
  public void copyFrom(Searches message) {
    super.copyFrom((SearchesJsoImpl) message);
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
  public List<SearchesItemJsoImpl> getSearch() {
    initArray(this, keySearch);
    List<SearchesItemJsoImpl> list = new ArrayList<SearchesItemJsoImpl>();
    for (int i = 0; i < getSearchSize(); i++) {
      list.add(getSearch(i));
    }
    return list;
  }

  @Override
  public void addAllSearch(List<? extends SearchesItem> models) {
    for (SearchesItem model : models) {
      addSearch(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public SearchesItemJsoImpl getSearch(int n) {
    initArray(this, keySearch);
    JsArray<SearchesItemJsoImpl> array = getPropertyAsObject(this, keySearch).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setSearch(int n, SearchesItem model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keySearch);
    ((JsArray<SearchesItemJsoImpl>) getPropertyAsObject(this, keySearch)).set(n, (SearchesItemJsoImpl) model);
  }

  @Override
  public int getSearchSize() {
    return hasProperty(this, keySearch) ? ((JsArray<?>) getPropertyAsObject(this, keySearch)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addSearch(SearchesItem model) {
    initArray(this, keySearch);
    ((JsArray<SearchesItemJsoImpl>) getPropertyAsObject(this, keySearch)).push((SearchesItemJsoImpl) model);
  }

  @Override
  public void clearSearch() {
    clearArray(this, keySearch);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof SearchesJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof Searches) {
      return SearchesUtil.isEqual(this, (Searches) o);
    } else {
      return false;
    }
  }

}