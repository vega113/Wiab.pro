/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements. See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership. The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.waveprotocol.box.server.rpc;

import com.google.gson.Gson;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import org.waveprotocol.box.server.CoreSettings;

@SuppressWarnings("serial")
@Singleton
public final class SocketStatusServlet extends HttpServlet {
  private final ServerRpcProvider provider;
  private final String wsPublic;
  private final String wsPresented;
  private final String httpPublic;

  @Inject
  public SocketStatusServlet(ServerRpcProvider provider,
      @Named(CoreSettings.HTTP_WEBSOCKET_PUBLIC_ADDRESS) String wsPublic,
      @Named(CoreSettings.HTTP_WEBSOCKET_PRESENTED_ADDRESS) String wsPresented,
      @Named(CoreSettings.HTTP_FRONTEND_PUBLIC_ADDRESS) String httpPublic) {
    this.provider = provider;
    this.wsPublic = wsPublic;
    this.wsPresented = wsPresented;
    this.httpPublic = httpPublic;
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    Map<String, Object> o = new HashMap<String, Object>();
    InetSocketAddress addr = (InetSocketAddress) provider.getWebSocketAddress();
    o.put("websocketEndpointBound", addr != null ? addr.getHostString() + ":" + addr.getPort() : "");
    o.put("websocketPublicAddress", wsPublic);
    o.put("websocketPresentedAddress", wsPresented);
    o.put("httpPublicAddress", httpPublic);
    resp.setStatus(HttpServletResponse.SC_OK);
    resp.setContentType("application/json; charset=utf-8");
    resp.getWriter().write(new Gson().toJson(o));
  }
}

