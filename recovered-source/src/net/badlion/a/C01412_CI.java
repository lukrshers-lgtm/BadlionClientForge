/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01412_CI
extends C05794_qH {
    public C01412_CI(C01343_At.N02094_a n02094_a, C01343_At.N02094_a n02094_a2) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("save-discard-body")).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah("You have unsaved changes.").c("center-text", "parent-width")).b(new C01869_Kp(30.0f)), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01869_Kp(300.0f), new C01869_Kp(50.0f))).bT("flex-row-start")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().p(50.0f, 50.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vJ).p(40.0f, 40.0f)).a(C01872_Ks.N02669_a.CENTER, C01872_Ks.N02669_a.CENTER)), ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(230.0f, 50.0f)).R(20.0f)).d(new C06310_zu[]{new C01331_Ah("Save").c("center-text", "parent-size")})).f(() -> {
            this.close(false);
            n02094_a.onClick();
        })}), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01869_Kp(300.0f), new C01869_Kp(50.0f))).bT("flex-row-start")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().p(50.0f, 50.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vk).p(40.0f, 40.0f)).a(C01872_Ks.N02669_a.CENTER, C01872_Ks.N02669_a.CENTER)), ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(230.0f, 50.0f)).R(20.0f)).d(new C06310_zu[]{new C01331_Ah("Discard").c("center-text", "parent-size")})).f(() -> {
            this.close(false);
            n02094_a2.onClick();
        })})});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

