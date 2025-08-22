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

package org.waveprotocol.box.contact.jso;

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
import org.waveprotocol.box.contact.ContactResponse.Contact;
import org.waveprotocol.box.contact.jso.ContactResponseJsoImpl.ContactJsoImpl;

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
import org.waveprotocol.box.contact.ContactResponse;
import org.waveprotocol.box.contact.ContactResponseUtil;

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
import org.waveprotocol.box.contact.ContactResponse.Contact;
import org.waveprotocol.box.contact.ContactResponseUtil.ContactUtil;
import org.waveprotocol.wave.communication.Blob;
import org.waveprotocol.wave.communication.ProtoEnums;
import org.waveprotocol.wave.communication.gwt.*;
import org.waveprotocol.wave.communication.json.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Client implementation of ContactResponse backed by a GWT JavaScriptObject.
 *
 * Generated from org/waveprotocol/box/contact/contacts.proto. Do not edit.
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
public final class ContactResponseJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
    implements ContactResponse {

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
  public static final class ContactJsoImpl extends org.waveprotocol.wave.communication.gwt.JsonMessage
      implements Contact {
    private static final String keyParticipant = "1";
    private static final String keyScore = "2";
    protected ContactJsoImpl() {
    }

    public static ContactJsoImpl create() {
      ContactJsoImpl instance = (ContactJsoImpl) JsonMessage.createJsonMessage();
      // Force all lists to start with an empty list rather than no property for
      // the list. This is so that the native JS equality works, since (obviously)
      // {} != {"foo": []} while in the context of messages they should be.
      return instance;
    }

    @Override
    public void copyFrom(Contact message) {
      super.copyFrom((ContactJsoImpl) message);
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
    public String getParticipant() {
      return hasProperty(this, keyParticipant) ? getPropertyAsString(this, keyParticipant) : null;
    }

    @Override
    public void setParticipant(String value) {
      setPropertyAsString(this, keyParticipant, value);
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
    public double getScore() {
      return hasProperty(this, keyScore) ? getPropertyAsDouble(this, keyScore) : 0.0;
    }

    @Override
    public void setScore(double value) {
      setPropertyAsDouble(this, keyScore, value);
    }

    @Override
    public boolean isEqualTo(Object o) {
      if (o instanceof ContactJsoImpl) {
        return nativeIsEqualTo(o);
      } else if (o instanceof Contact) {
        return ContactUtil.isEqual(this, (Contact) o);
      } else {
        return false;
      }
    }

  }

  private static final String keyTimestamp = "1";
  private static final String keyContact = "2";
  protected ContactResponseJsoImpl() {
  }

  public static ContactResponseJsoImpl create() {
    ContactResponseJsoImpl instance = (ContactResponseJsoImpl) JsonMessage.createJsonMessage();
    // Force all lists to start with an empty list rather than no property for
    // the list. This is so that the native JS equality works, since (obviously)
    // {} != {"foo": []} while in the context of messages they should be.
    instance.clearContact();
    return instance;
  }

  @Override
  public void copyFrom(ContactResponse message) {
    super.copyFrom((ContactResponseJsoImpl) message);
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
  public long getTimestamp() {
    return hasProperty(this, keyTimestamp) ? getPropertyAsLong(this, keyTimestamp) : 0L;
  }

  @Override
  public void setTimestamp(long value) {
    setPropertyAsLong(this, keyTimestamp, value);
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
  public List<ContactJsoImpl> getContact() {
    initArray(this, keyContact);
    List<ContactJsoImpl> list = new ArrayList<ContactJsoImpl>();
    for (int i = 0; i < getContactSize(); i++) {
      list.add(getContact(i));
    }
    return list;
  }

  @Override
  public void addAllContact(List<? extends Contact> models) {
    for (Contact model : models) {
      addContact(model);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
      public ContactJsoImpl getContact(int n) {
    initArray(this, keyContact);
    JsArray<ContactJsoImpl> array = getPropertyAsObject(this, keyContact).cast();
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    if (array.length() <= n) throw new IllegalArgumentException("index " + n + ">= array length " + array.length());
    return array.get(n);
  }

  @Override
  @SuppressWarnings("unchecked")
      public void setContact(int n, Contact model) {
    if (n < 0) throw new IllegalArgumentException("index " + n + " < 0");
    initArray(this, keyContact);
    ((JsArray<ContactJsoImpl>) getPropertyAsObject(this, keyContact)).set(n, (ContactJsoImpl) model);
  }

  @Override
  public int getContactSize() {
    return hasProperty(this, keyContact) ? ((JsArray<?>) getPropertyAsObject(this, keyContact)).length() : 0;
  }

  @Override
  @SuppressWarnings("unchecked")
      public void addContact(Contact model) {
    initArray(this, keyContact);
    ((JsArray<ContactJsoImpl>) getPropertyAsObject(this, keyContact)).push((ContactJsoImpl) model);
  }

  @Override
  public void clearContact() {
    clearArray(this, keyContact);
  }

  @Override
  public boolean isEqualTo(Object o) {
    if (o instanceof ContactResponseJsoImpl) {
      return nativeIsEqualTo(o);
    } else if (o instanceof ContactResponse) {
      return ContactResponseUtil.isEqual(this, (ContactResponse) o);
    } else {
      return false;
    }
  }

}