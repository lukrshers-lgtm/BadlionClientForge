/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06980_bM;

public final class C06981_bN {
    private C06981_bN() {
    }

    public static void recycle(Object object) {
        if (object instanceof C06980_bM) {
            ((C06980_bM)object).recycle();
        }
    }
}

