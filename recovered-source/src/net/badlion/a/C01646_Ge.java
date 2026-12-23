/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01647_Gf;
import net.badlion.a.C01649_Gh;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02101_PI;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05772_pm;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01646_Ge
extends C06309_zt {
    private static final String ahl = C05125_db.jl.ad("ts-channel-icon", "blc/textures/gui/teamspeak/channel.png");
    private static final String ahm = C05125_db.jl.ad("ts-private-channel-icon", "blc/textures/slideout/mods/teamspeak/private_channel_icon.png");
    protected final C02101_PI ahn;
    protected final C05772_pm aho;
    private final C06309_zt ahp;
    private final C06309_zt ahq;
    private C01345_Av ahr;
    protected boolean ahs = true;

    public C01646_Ge(C02101_PI c02101_PI, C05772_pm c05772_pm) {
        this.ahn = c02101_PI;
        this.aho = c05772_pm;
        this.bT("ts-menu-channel");
        this.ahp = this.EQ();
        this.y(this.ahp);
        this.ahq = (C06309_zt)new C06309_zt().bT("ts-menu-channel-sub");
        if (c02101_PI.visible) {
            for (C02102_PJ object : c02101_PI.aGn) {
                this.ahq.y(new C01649_Gh(object, c02101_PI));
            }
        }
        for (C02101_PI c02101_PI2 : c02101_PI.aGm) {
            this.ahq.y(new C01646_Ge(c02101_PI2, this.aho));
        }
        if (!this.ahn.toggled) {
            this.y(this.ahq);
        }
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.ac(n, n2)) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("clid", String.valueOf(C05125_db.jJ.SV()));
            hashMap.put("cid", String.valueOf(this.ahn.channelId));
            C05125_db.jJ.a("clientmove", hashMap);
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.ac(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    private boolean ac(int n, int n2) {
        return this.ahs && this.ahp.H(n, n2) && (this.ahr == null || !this.ahr.H(n, n2));
    }

    protected C06309_zt EQ() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("ts-menu-name-anchor");
        this.a(c06309_zt);
        c06309_zt.d(new C06310_zu[]{new C01328_Ae(ahl).bT("ts-menu-name-channel-icon"), new C01331_Ah(this.ahn.name).bT("ts-menu-name-channel-name")});
        if (this.ahn.aGr) {
            c06309_zt.y((C06310_zu<?>)new C01328_Ae(ahm).bT("ts-menu-name-channel-pass-icon"));
        }
        return c06309_zt;
    }

    protected void a(C06309_zt c06309_zt) {
        if (this.ahn.aGm.size() > 0 || this.ahn.aGn.size() > 0) {
            this.ahr = (C01345_Av)new C01345_Av(-90.0f, new C01647_Gf(this)).bT("ts-menu-name-channel-toggle");
            c06309_zt.y(this.ahr);
            if (this.ahn.toggled) {
                this.ahr.toggle();
            }
        } else {
            c06309_zt.Z(31.0f);
        }
    }

    protected void ER() {
        if (this.ahn.toggled && this.ahq.isRegistered()) {
            this.ahq.rE();
            this.x(this.ahq);
        } else if (!this.ahn.toggled && !this.ahq.isRegistered()) {
            this.y(this.ahq);
            this.ahq.k(this.aho);
        }
    }
}

