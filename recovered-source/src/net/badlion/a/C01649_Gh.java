/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02101_PI;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03768_acw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05772_pm;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01649_Gh
extends C06309_zt {
    private static final String ahu = C05125_db.jl.ad("ts-default-icon", "blc/textures/gui/teamspeak/user_default_icon.png");
    private final C02101_PI ahn;
    private final C02102_PJ ahv;
    private final C01328_Ae<?> CF;
    private final C01331_Ah<?> YP;
    private final C01328_Ae<?> ahw;
    private C02797_aCO color = new C02797_aCO(-1);

    public C01649_Gh(C02102_PJ c02102_PJ, C02101_PI c02101_PI) {
        this.ahn = c02101_PI;
        this.ahv = c02102_PJ;
        this.bT("ts-menu-user");
        this.CF = (C01328_Ae)((C05269_gM)((C01328_Ae)((C01328_Ae)new C01328_Ae(ahu).bT("ts-menu-user-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).a(this.color);
        String string = c02102_PJ.name;
        if (c02102_PJ.id == C05125_db.jJ.SV()) {
            string = (Object)((Object)C03768_acw.BOLD) + string;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = this.CF;
        this.YP = (C01331_Ah)new C01331_Ah(string).bT("ts-menu-user-name");
        c06310_zuArray[1] = this.YP;
        this.ahw = (C01328_Ae)new C01328_Ae(c02102_PJ.userTalkPower >= c02101_PI.aGq || c02102_PJ.aGu ? C05772_pm.JU : C05772_pm.JV).bT("ts-menu-user-mic-icon");
        c06310_zuArray[2] = this.ahw;
        this.d(c06310_zuArray);
        this.a(new C01856_Kc[]{C01856_Kc.TICK});
    }

    @Override
    public void tick() {
        super.tick();
        String string = this.ahv.name;
        if (this.ahv.id == C05125_db.jJ.SV()) {
            string = (Object)((Object)C03768_acw.BOLD) + string;
        }
        this.YP.ca(string);
        C02797_aCO c02797_aCO = this.Hv.zs().HH().getColor();
        if (this.ahv.soundMuted) {
            this.CF.cb(C05772_pm.JW);
        } else if (this.ahv.micMuted) {
            this.CF.cb(C05772_pm.JV);
        } else if (this.ahv.whispering) {
            this.CF.cb(C05772_pm.JX);
            c02797_aCO.setColor(-5564660);
        } else if (this.ahv.talking) {
            this.CF.cb(C05772_pm.JX);
            if (this.ahv.commander) {
                c02797_aCO.setColor(-1844192);
            }
        } else {
            this.CF.cb(ahu);
            if (this.ahv.commander) {
                c02797_aCO.setColor(-673520);
            }
        }
        this.color = c02797_aCO;
        this.ahw.cb(this.ahv.userTalkPower >= this.ahn.aGq || this.ahv.aGu ? C05772_pm.JU : C05772_pm.JV);
    }
}

