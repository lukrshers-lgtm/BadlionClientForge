/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01646_Ge;
import net.badlion.a.C01648_Gg;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02101_PI;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05773_pn;
import net.badlion.a.C05774_po;
import net.badlion.a.C05775_pp;
import net.badlion.a.C05776_pq;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05772_pm
extends C06223_yM {
    private static final String JQ = C05125_db.jl.ad("ts-teamspeak-icon", "blc/textures/slideout/mods/teamspeak/teamspeak_icon.png");
    private static final String JR = C05125_db.jl.ad("ts-server-default-icon", "blc/textures/gui/teamspeak/server.png");
    private static final String JT = C05125_db.jl.ad("ts-messages-icon", "blc/textures/gui/teamspeak/messages.png");
    public static final String JU = C05125_db.jl.ad("ts-unmute-mic-icon", "blc/textures/gui/teamspeak/unmute_mic.png");
    public static final String JV = C05125_db.jl.ad("ts-mute-mic-icon", "blc/textures/gui/teamspeak/mute_mic.png");
    public static final String JW = C05125_db.jl.ad("ts-mute-sound-icon", "blc/textures/gui/teamspeak/mute_speaker.png");
    public static final String JX = C05125_db.jl.ad("ts-unmute-sound-icon", "blc/textures/gui/teamspeak/unmute_speaker.png");
    private static final String JY = C05125_db.jl.ad("ts-connect-icon", "blc/textures/gui/teamspeak/connect.png");
    private static final String JZ = C05125_db.jl.ad("ts-disconnect-icon", "blc/textures/gui/teamspeak/disconnect.png");
    private final C01300_AC<?> Ka;
    private final C01300_AC<?> Kb;
    private final C06309_zt Kc;
    private final C01325_Ab<?> Kd;
    private C06309_zt Bm;

    public C05772_pm() {
        this.aM(true);
        C02102_PJ c02102_PJ = C05125_db.jJ.SW();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("ts-menu-header")).d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(JQ).bT("ts-menu-header-logo")).bx(true), new C01331_Ah("TEAMSPEAK 3").bT("ts-menu-header-text")});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        c06310_zuArray3[0] = ((C01300_AC)new C01300_AC("ts-menu-controls-icon", JY).f(new C05775_pp(this))).bT("ts-menu-controls-icon");
        c06310_zuArray3[1] = ((C01300_AC)new C01300_AC("ts-menu-controls-icon", JZ).f(new C05776_pq(this))).bT("ts-menu-controls-icon");
        this.Ka = (C01300_AC)((C01300_AC)new C01300_AC("ts-menu-controls-icon", c02102_PJ != null && !c02102_PJ.micMuted ? JV : JU).f(new C05773_pn(this))).bT("ts-menu-controls-icon");
        c06310_zuArray3[2] = this.Ka;
        this.Kb = (C01300_AC)((C01300_AC)new C01300_AC("ts-menu-controls-icon", c02102_PJ != null && !c02102_PJ.soundMuted ? JW : JX).f(new C05774_po(this))).bT("ts-menu-controls-icon");
        c06310_zuArray3[3] = this.Kb;
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("ts-menu-controls")).d(c06310_zuArray3);
        this.Kc = (C06309_zt)new C06309_zt().bT("ts-menu-channels");
        c06310_zuArray2[1] = this.Kc;
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = ((C06309_zt)new C06309_zt().bT("ts-menu-chat-header")).d(new C06310_zu[]{new C01328_Ae(JT).bT("ts-menu-chat-header-icon"), new C01331_Ah(C01883_LC.b("Recent Chat Messages", new Object[0])).bT("ts-menu-chat-header-title")});
        this.Kd = (C01325_Ab)new C01325_Ab().bT("ts-menu-chat-container");
        c06310_zuArray4[1] = this.Kd;
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("ts-menu-chat")).d(c06310_zuArray4);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("ts-menu-anchor")).d(c06310_zuArray2);
        Object t = ((C01325_Ab)new C01325_Ab().bT("ts-menu")).d(c06310_zuArray);
        C05268_gL c05268_gL = this.Kd.Bj().Bz();
        c05268_gL.a(C05268_gL.N06630_a.END);
        this.p((C06310_zu<?>)t);
        this.vd();
        this.ve();
        C05125_db.jJ.Te();
        C05125_db.jJ.Tg();
        C05125_db.jJ.Ti();
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        if (C05125_db.jJ.Te()) {
            this.uZ();
        }
        if (C05125_db.jJ.Tg()) {
            this.vb();
        }
        if (C05125_db.jJ.Ti()) {
            this.vc();
        }
    }

    private void uZ() {
        C02102_PJ c02102_PJ = C05125_db.jJ.SW();
        if (c02102_PJ != null) {
            this.Ka.Ca().cb(!c02102_PJ.micMuted ? JV : JU);
            this.Kb.Ca().cb(!c02102_PJ.soundMuted ? JW : JX);
        }
    }

    public void va() {
        this.Kc.Bl();
    }

    private void vb() {
        float f2 = this.Bm.Bj().Bz().nC();
        for (C06310_zu<?> c06310_zu : this.Kc.getChildren()) {
            c06310_zu.rE();
        }
        this.Kc.getChildren().clear();
        this.vd();
        for (C06310_zu<?> c06310_zu : this.Kc.getChildren()) {
            c06310_zu.k(this);
        }
        this.Kc.Bl();
        this.Bm.Bj().Bz().y(f2);
    }

    private void vc() {
        for (C06310_zu<?> c06310_zu : this.Kd.getChildren()) {
            c06310_zu.rE();
        }
        this.Kd.getChildren().clear();
        this.ve();
        for (C06310_zu<?> c06310_zu : this.Kd.getChildren()) {
            c06310_zu.k(this);
        }
        this.Kd.Bl();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void vd() {
        this.Kc.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("ts-menu-channels-header")).d(new C06310_zu[]{new C01328_Ae(JR).bT("ts-menu-channels-header-icon"), new C01331_Ah(C05125_db.jJ.getName()).bT("ts-menu-channels-header-text")}));
        this.Bm = (C06309_zt)new C06309_zt().bT("ts-menu-channels-anchor");
        this.Kc.y(this.Bm);
        Object object = C05125_db.jJ.aGc;
        synchronized (object) {
            for (C02101_PI c02101_PI : C05125_db.jJ.ST()) {
                if (c02101_PI.aGp) {
                    this.Bm.y(new C01648_Gg(c02101_PI, this));
                    continue;
                }
                this.Bm.y(new C01646_Ge(c02101_PI, this));
            }
        }
    }

    private void ve() {
        List<String> list = C05125_db.jJ.SU();
        for (String string : list) {
            this.Kd.y((C06310_zu<?>)new C01331_Ah(string).bT("ts-menu-chat-message"));
        }
    }
}

