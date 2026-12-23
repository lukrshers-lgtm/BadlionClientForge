/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06908_U;

public class C03642_aac
implements C02641_ZS {
    private final Gson ce = new Gson();

    @Override
    public JsonObject j(JsonObject jsonObject) {
        JsonObject jsonObject2;
        JsonElement jsonElement;
        if (jsonObject.has("tntTime") && (jsonElement = (jsonObject2 = jsonObject.get("tntTime").getAsJsonObject()).remove("textColor")) != null) {
            jsonObject2.add("tagTextColor", this.c(jsonElement));
        }
        if (jsonObject.has("levelHead")) {
            JsonElement jsonElement2;
            jsonObject2 = jsonObject.get("levelHead").getAsJsonObject();
            jsonElement = jsonObject2.remove("prefixColor");
            if (jsonElement != null) {
                jsonObject2.add("prefixModColor", this.c(jsonElement));
            }
            if ((jsonElement2 = jsonObject2.remove("suffixColor")) != null) {
                jsonObject2.add("suffixModColor", this.c(jsonElement2));
            }
        }
        return jsonObject;
    }

    private JsonElement c(JsonElement jsonElement) {
        int n;
        switch (jsonElement.getAsString()) {
            case "BLACK": {
                n = 0;
                break;
            }
            case "DARK_BLUE": {
                n = 170;
                break;
            }
            case "DARK_GREEN": {
                n = 43520;
                break;
            }
            case "DARK_AQUA": {
                n = 43690;
                break;
            }
            case "DARK_RED": {
                n = 0xAA0000;
                break;
            }
            case "DARK_PURPLE": {
                n = 0xAA00AA;
                break;
            }
            case "GOLD": {
                n = 0xFFAA00;
                break;
            }
            case "GRAY": {
                n = 0xAAAAAA;
                break;
            }
            case "DARK_GRAY": {
                n = 0x555555;
                break;
            }
            case "BLUE": {
                n = 0x5555FF;
                break;
            }
            case "GREEN": {
                n = 0x55FF55;
                break;
            }
            case "AQUA": {
                n = 0x55FFFF;
                break;
            }
            case "RED": {
                n = 0xFF5555;
                break;
            }
            case "LIGHT_PURPLE": {
                n = 0xFF55FF;
                break;
            }
            case "YELLOW": {
                n = 0xFFFF55;
                break;
            }
            default: {
                n = -1;
            }
        }
        Object object = new C06908_U(0xFF000000 | n);
        return this.ce.toJsonTree((Object)new C02797_aCO((C06908_U)object));
    }
}

