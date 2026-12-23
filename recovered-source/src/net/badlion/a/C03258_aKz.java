/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class C03258_aKz {
    private final JsonElement cKU;

    public C03258_aKz(JsonElement jsonElement) {
        this.cKU = jsonElement;
    }

    public C03258_aKz mN(String string) {
        if (this.cKU != null && this.cKU.isJsonObject()) {
            return new C03258_aKz(this.cKU.getAsJsonObject().get(string));
        }
        return new C03258_aKz(null);
    }

    public C03258_aKz iR(int n) {
        if (this.cKU != null && this.cKU.isJsonArray()) {
            return new C03258_aKz(this.cKU.getAsJsonArray().get(n));
        }
        return new C03258_aKz(null);
    }

    public Optional<JsonElement> bEn() {
        return Optional.ofNullable(this.cKU);
    }

    public Optional<JsonObject> bEo() {
        return this.bEn().filter(JsonElement::isJsonObject).map(JsonElement::getAsJsonObject);
    }

    public Optional<JsonArray> bEp() {
        return this.bEn().filter(JsonElement::isJsonArray).map(JsonElement::getAsJsonArray);
    }

    public Optional<JsonPrimitive> bEq() {
        return this.bEn().filter(JsonElement::isJsonPrimitive).map(JsonElement::getAsJsonPrimitive);
    }

    public Optional<Number> bEr() {
        return this.bEn().filter(JsonElement::isJsonPrimitive).map(JsonElement::getAsJsonPrimitive).filter(JsonPrimitive::isNumber).map(JsonPrimitive::getAsNumber);
    }

    public Optional<Float> bEs() {
        return this.bEr().map(Number::floatValue);
    }

    public Optional<Double> bEt() {
        return this.bEr().map(Number::doubleValue);
    }

    public Optional<Integer> bEu() {
        return this.bEr().map(Number::intValue);
    }

    public Optional<Long> bEv() {
        return this.bEr().map(Number::longValue);
    }

    public Optional<String> bEw() {
        return this.bEq().filter(JsonPrimitive::isString).map(JsonPrimitive::getAsString);
    }

    public Optional<Boolean> bEx() {
        return this.bEq().filter(JsonPrimitive::isBoolean).map(JsonPrimitive::getAsBoolean);
    }

    public Map<String, C03258_aKz> asMap() {
        HashMap<String, C03258_aKz> hashMap = new HashMap<String, C03258_aKz>();
        JsonObject jsonObject = this.bEo().orElse(null);
        if (jsonObject != null) {
            for (Map.Entry entry : jsonObject.entrySet()) {
                hashMap.put((String)entry.getKey(), new C03258_aKz((JsonElement)entry.getValue()));
            }
        }
        return hashMap;
    }

    public List<C03258_aKz> asList() {
        ArrayList<C03258_aKz> arrayList = new ArrayList<C03258_aKz>();
        JsonArray jsonArray = this.bEp().orElse(null);
        if (jsonArray != null) {
            for (JsonElement jsonElement : jsonArray) {
                arrayList.add(new C03258_aKz(jsonElement));
            }
        }
        return arrayList;
    }

    public boolean exists() {
        return this.cKU != null;
    }
}

