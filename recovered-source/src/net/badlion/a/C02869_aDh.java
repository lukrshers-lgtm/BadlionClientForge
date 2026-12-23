/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.EnumUtils
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.C01883_LC;
import org.apache.commons.lang3.EnumUtils;

public enum C02869_aDh {
    ARM(C01883_LC.cW("Arm")),
    BACK(C01883_LC.cW("Back"));

    private String niceName;

    private C02869_aDh(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }

    public static C02869_aDh fromGlobalData(JsonObject jsonObject) {
        if (jsonObject == null) {
            return ARM;
        }
        JsonElement jsonElement = jsonObject.get("location");
        if (jsonElement == null) {
            return ARM;
        }
        String string = jsonElement.getAsString();
        return C02869_aDh.safeValueOf(string);
    }

    public static C02869_aDh safeValueOf(String string) {
        C02869_aDh c02869_aDh = (C02869_aDh)EnumUtils.getEnum(C02869_aDh.class, (String)string);
        return c02869_aDh == null ? ARM : c02869_aDh;
    }
}

