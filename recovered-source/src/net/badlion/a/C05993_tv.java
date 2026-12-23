/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05988_tq;
import net.badlion.a.C05994_tw;
import net.badlion.a.C06310_zu;

public class C05993_tv
extends C05988_tq {
    private final long currentTime;
    private final long Oe;

    public C05993_tv(long l, long l2) {
        this.currentTime = l;
        this.Oe = l2;
        this.setup();
    }

    @Override
    protected Collection<C06310_zu<?>> wE() {
        return Collections.singletonList(((C01312_AO)new C01312_AO(C01883_LC.b("Circle Path", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new C05994_tw(this)));
    }

    static /* synthetic */ long a(C05993_tv c05993_tv) {
        return c05993_tv.currentTime;
    }

    static /* synthetic */ long b(C05993_tv c05993_tv) {
        return c05993_tv.Oe;
    }
}

