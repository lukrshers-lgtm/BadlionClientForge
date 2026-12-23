/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.Collection;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05988_tq;
import net.badlion.a.C05991_tt;
import net.badlion.a.C05992_tu;
import net.badlion.a.C06310_zu;

public class C05990_ts
extends C05988_tq {
    private final C05893_sA Oc;

    public C05990_ts(C05893_sA c05893_sA) {
        this.Oc = c05893_sA;
        this.setup();
    }

    @Override
    protected Collection<C06310_zu<?>> wE() {
        return Lists.newArrayList((Object[])new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Presets", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new C05991_tt(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Path Smoothing", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new C05992_tu(this))});
    }

    static /* synthetic */ C05893_sA a(C05990_ts c05990_ts) {
        return c05990_ts.Oc;
    }
}

