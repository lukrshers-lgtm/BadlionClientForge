/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;
import net.badlion.a.C05063_cS;

class C05064_cT
implements PrivilegedAction {
    final /* synthetic */ Field iC;
    final /* synthetic */ C05063_cS iD;

    C05064_cT(C05063_cS c05063_cS, Field field) {
        this.iD = c05063_cS;
        this.iC = field;
    }

    public Object run() {
        this.iC.setAccessible(true);
        return null;
    }
}

