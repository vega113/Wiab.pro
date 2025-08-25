/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.waveprotocol.box.server.authentication;

import org.waveprotocol.box.server.account.AccountData;
import org.waveprotocol.wave.model.wave.ParticipantId;

import jakarta.servlet.http.HttpSession;

/**
 * Utility class for managing the session's authentication status.
 */
public interface SessionManager {
  static final String USER_FIELD = "user";

  static final String SIGN_IN_URL = "/auth/signin";
  static final String SIGN_IN_GOOGLE_URL = "/auth/signin_google";
  static final String SIGN_IN_GOOGLE_CALLBACK_URL = "/auth/signin_google_callback";

  ParticipantId getLoggedInUser(HttpSession session);

  AccountData getLoggedInAccount(HttpSession session);

  void setLoggedInUser(HttpSession session, ParticipantId id);

  void logout(HttpSession session);

  String getLoginUrl(String redirect);

  HttpSession getSessionFromToken(String token);
}

