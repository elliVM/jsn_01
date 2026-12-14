/*
 * Teragrep Jsonable interface for Java
 * Copyright (C) 2026 Suomen Kanuuna Oy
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
package com.teragrep.jsn_01;

import jakarta.json.Json;
import jakarta.json.JsonObject;

public final class JsonableFake implements Jsonable {

    private static final String header = "header";
    private static final String body = "body";

    @Override
    public JsonObject asJsonObject() {
        return Json.createObjectBuilder().add("header", header).add("body", body).build();
    }
}
