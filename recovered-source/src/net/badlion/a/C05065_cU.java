/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;
import net.badlion.a.C05063_cS;

class C05065_cU
implements PrivilegedAction {
    final /* synthetic */ Field iE;
    final /* synthetic */ Field iF;
    final /* synthetic */ C05063_cS iD;

    C05065_cU(C05063_cS c05063_cS, Field field, Field field2) {
        this.iD = c05063_cS;
        this.iE = field;
        this.iF = field2;
    }

    public Object run() {
        this.iE.setAccessible(true);
        this.iF.setAccessible(true);
        return null;
    }
}

