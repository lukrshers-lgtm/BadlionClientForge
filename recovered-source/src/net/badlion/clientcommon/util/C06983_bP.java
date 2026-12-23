/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

final class C06983_bP
implements ParameterizedType {
    final /* synthetic */ Type[] cID;
    final /* synthetic */ Type cIE;

    C06983_bP(Type[] typeArray, Type type) {
        this.cID = typeArray;
        this.cIE = type;
    }

    @Override
    public Type[] getActualTypeArguments() {
        return this.cID;
    }

    @Override
    public Type getRawType() {
        return this.cIE;
    }

    @Override
    public Type getOwnerType() {
        return null;
    }
}

