/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02535_XS;
import net.badlion.a.C05125_db;

public class C02028_Np {
    private final Map<String, Object> aAM = new HashMap<String, Object>();

    public <T> C02028_Np d(String string, T t) {
        this.aAM.put(string, t);
        return this;
    }

    public JsonObject Qr() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mcVersion", C05125_db.minecraft.getVersionName());
        jsonObject.addProperty("operatingSystem", C02535_XS.akl().name());
        for (String string : this.aAM.keySet()) {
            jsonObject.addProperty(string, String.valueOf(this.aAM.get(string)));
        }
        return jsonObject;
    }
}

