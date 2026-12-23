/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import net.badlion.clientcommon.util.C06983_bP;

public final class C06982_bO {
    private C06982_bO() {
    }

    public static ParameterizedType a(Type type, Type ... typeArray) {
        return new C06983_bP(typeArray, type);
    }

    public static void b(Throwable throwable) {
        C06982_bO.c(throwable);
    }

    private static <T extends Throwable> T c(Throwable throwable) {
        throw throwable;
    }
}

