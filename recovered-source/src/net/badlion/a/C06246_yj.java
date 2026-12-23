/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C06242_yf;
import net.badlion.clientcommon.util.C07049_cx;

class C06246_yj
implements C07049_cx<Boolean> {
    final /* synthetic */ C06242_yf SU;

    C06246_yj(C06242_yf c06242_yf) {
        this.SU = c06242_yf;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C05125_db.minecraft.dI("https://www.badlion.net/account/codes");
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

