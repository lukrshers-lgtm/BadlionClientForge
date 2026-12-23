/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03914_afj;

public class C02647_ZY
implements C02641_ZS {
    @Override
    public JsonObject j(JsonObject jsonObject) {
        if (!jsonObject.has("notEnoughUpdates") || !jsonObject.has("skyblockAddons")) {
            return jsonObject;
        }
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("notEnoughUpdates");
        JsonObject jsonObject3 = jsonObject.getAsJsonObject("skyblockAddons");
        for (Field field : C03914_afj.class.getDeclaredFields()) {
            String string;
            if (field.getAnnotation(C02746_aBQ.class) == null || !jsonObject2.has(string = field.getName())) continue;
            if (jsonObject3.has(string)) {
                jsonObject3.remove(string);
            }
            jsonObject3.add(string, jsonObject2.get(string));
        }
        return jsonObject;
    }
}

