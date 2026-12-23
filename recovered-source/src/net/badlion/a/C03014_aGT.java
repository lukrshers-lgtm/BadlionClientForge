/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonToken
 */
package net.badlion.a;

import com.google.gson.stream.JsonToken;

class C03014_aGT {
    static final /* synthetic */ int[] czN;

    static {
        czN = new int[JsonToken.values().length];
        try {
            C03014_aGT.czN[JsonToken.BEGIN_OBJECT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C03014_aGT.czN[JsonToken.NULL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C03014_aGT.czN[JsonToken.BOOLEAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C03014_aGT.czN[JsonToken.NAME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

