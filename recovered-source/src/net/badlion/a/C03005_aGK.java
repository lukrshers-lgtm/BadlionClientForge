/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import net.badlion.a.C03006_aGL;
import net.badlion.a.C04705_auf;

public class C03005_aGK
implements TypeAdapterFactory {
    private static final Gson aTw = new Gson();

    public void k(JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (jsonObject.has("b")) {
                jsonObject.add("boxLines", jsonObject.get("b"));
                jsonObject.remove("b");
                JsonElement jsonElement2 = jsonObject.get("boxLines");
                if (jsonElement2.isJsonArray()) {
                    JsonArray jsonArray = jsonElement2.getAsJsonArray();
                    for (JsonElement jsonElement3 : jsonArray) {
                        JsonObject jsonObject2;
                        if (!jsonElement3.isJsonObject() || !(jsonObject2 = jsonElement3.getAsJsonObject()).has("a")) continue;
                        jsonObject2.add("boxes", jsonObject2.get("a"));
                        jsonObject2.remove("a");
                        JsonElement jsonElement4 = jsonObject2.get("boxes");
                        if (!jsonElement4.isJsonArray()) continue;
                        JsonArray jsonArray2 = jsonElement4.getAsJsonArray();
                        for (JsonElement jsonElement5 : jsonArray2) {
                            if (!jsonElement5.isJsonObject()) continue;
                            JsonObject jsonObject3 = jsonElement5.getAsJsonObject();
                            if (jsonObject3.has("a")) {
                                jsonObject3.add("text", jsonObject3.get("a"));
                                jsonObject3.remove("a");
                            }
                            if (jsonObject3.has("b")) {
                                jsonObject3.add("variable", jsonObject3.get("b"));
                                jsonObject3.remove("b");
                            }
                            if (!jsonObject3.has("c")) continue;
                            jsonObject3.add("modColor", jsonObject3.get("c"));
                            jsonObject3.remove("c");
                        }
                    }
                }
            }
            if (jsonObject.has("c")) {
                jsonObject.add("widthOffset", jsonObject.get("c"));
                jsonObject.remove("c");
            }
            if (jsonObject.has("d")) {
                jsonObject.add("currentWidth", jsonObject.get("d"));
                jsonObject.remove("d");
            }
            if (jsonObject.has("e")) {
                jsonObject.add("currentHeight", jsonObject.get("e"));
                jsonObject.remove("e");
            }
            if (jsonObject.has("f")) {
                jsonObject.add("lastState", jsonObject.get("f"));
                jsonObject.remove("f");
            }
        }
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (!C04705_auf.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        TypeAdapter typeAdapter = gson.getDelegateAdapter((TypeAdapterFactory)this, typeToken);
        return new C03006_aGL(this, typeAdapter);
    }

    static /* synthetic */ Gson bxQ() {
        return aTw;
    }
}

