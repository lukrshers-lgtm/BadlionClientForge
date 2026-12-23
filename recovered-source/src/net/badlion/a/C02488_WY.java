/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02487_WX;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.clientcommon.util.C06942_ab;

public final class C02488_WY
extends C02487_WX {
    private final List<C02487_WX> aNt = new LinkedList<C02487_WX>();
    private C02555_Xm qE;

    @Override
    public void r(C02555_Xm c02555_Xm) {
        this.qE = c02555_Xm;
    }

    @Override
    public void eD(String string) {
        this.qE = C06942_ab.mp(string);
    }

    @Override
    public void g(String string, Object ... objectArray) {
        this.qE = C06942_ab.p(string, C06942_ab.n(objectArray));
    }

    @Override
    public void eE(String string) {
        this.qE = C06942_ab.mq(string);
    }

    @Override
    public void q(String string, String string2) {
        this.qE = C06942_ab.p(string, string2);
    }

    @Override
    public void d(String string, C02555_Xm c02555_Xm) {
        this.qE = C06942_ab.f(string, c02555_Xm);
    }

    @Override
    public void b(C02564_Xv c02564_Xv) {
        Objects.requireNonNull(this.qE).c(c02564_Xv);
    }

    @Override
    public C02487_WX ajc() {
        C02488_WY c02488_WY = new C02488_WY();
        this.aNt.add(c02488_WY);
        return c02488_WY;
    }

    @Override
    public void visitEnd() {
    }

    @Override
    public C02555_Xm kE() {
        C02555_Xm c02555_Xm = this.qE;
        for (C02487_WX c02487_WX : this.aNt) {
            C02555_Xm c02555_Xm2 = c02487_WX.kE();
            if (c02555_Xm2 == null) continue;
            c02555_Xm.s(c02555_Xm2);
        }
        return c02555_Xm;
    }
}

