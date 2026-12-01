package net.hachimi.client.api;

import com.google.gson.JsonObject;

public interface ToJsonInterface<T> {
   JsonObject toJson();

   T fromJson(JsonObject var1);
}
