/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;

public class C04678_auE {
    JsonElement[] chZ;

    public C04678_auE(JsonElement[] jsonElementArray) {
        this.chZ = jsonElementArray;
    }

    public int getInt(int n) {
        return this.chZ[n].getAsInt();
    }

    public int c(Enum<?> enum_) {
        return this.getInt(enum_.ordinal());
    }

    public float getFloat(int n) {
        return this.chZ[n].getAsFloat();
    }

    public float d(Enum<?> enum_) {
        return this.getFloat(enum_.ordinal());
    }

    public Number e(Enum<?> enum_) {
        return this.chZ[enum_.ordinal()].getAsNumber();
    }
}

