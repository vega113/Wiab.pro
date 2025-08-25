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

package com.google.wave.api.robot;

import com.google.common.base.Charsets;
import com.google.common.io.ByteStreams;

import java.io.IOException;
import java.io.InputStream;

/**
 * Jakarta-mode variant that avoids javax.servlet dependency.
 */
public class RobotConnectionUtil {

  private static final int HTTP_OK = 200;

  public static String validateAndReadResponse(String url, int statusCode, byte[] response)
      throws RobotConnectionException {
    if (statusCode != HTTP_OK) {
      String msg = "Robot fetch http failure: " + url + ": " + statusCode;
      throw new RobotConnectionException(msg, statusCode);
    }
    return new String(response, Charsets.UTF_8);
  }

  public static String validateAndReadResponse(String url, int statusCode, InputStream response)
      throws RobotConnectionException {
    try {
      return validateAndReadResponse(url, statusCode, ByteStreams.toByteArray(response));
    } catch (IOException e) {
      String msg = "Robot fetch http failure: " + url + ".";
      throw new RobotConnectionException(msg, statusCode);
    }
  }
}

