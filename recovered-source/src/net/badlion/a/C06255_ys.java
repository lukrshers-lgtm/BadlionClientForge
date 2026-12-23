/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C03372_aNG;
import net.badlion.a.C04908_ayW;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05367_iE;
import net.badlion.a.C05925_sg;
import net.badlion.a.C06119_wO;
import net.badlion.a.C06130_wZ;
import net.badlion.a.C06164_xG;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06242_yf;
import net.badlion.a.C06253_yq;
import net.badlion.a.C06254_yr;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;

public class C06255_ys
extends C06119_wO {
    @Override
    protected Collection<C06310_zu<?>> xJ() {
        C02509_Wt c02509_Wt = C05125_db.jd.abQ().u(C06227_yQ.Aj());
        C06310_zu[] c06310_zuArray = new C06310_zu[11];
        c06310_zuArray[0] = new C01729_IH("side-settings-tab", C05272_gP.uL, "Replays").f(() -> {
            C05125_db.getInstance().fI().l(C05925_sg.class);
            C05125_db.getInstance().fI().o(C06227_yQ.Aj());
        });
        c06310_zuArray[1] = new C01729_IH("side-settings-tab", C05272_gP.uM, "Skin Changer").f(() -> {
            C05125_db.getInstance().fI().l(C06130_wZ.class);
            C05125_db.getInstance().fI().o(C06227_yQ.Aj());
        });
        c06310_zuArray[2] = new C01729_IH("side-settings-tab", C05272_gP.LANGUAGE, "Language").f(() -> {
            C05125_db.getInstance().fI().zW();
            C05125_db.minecraft.k(C05125_db.jd.abQ().l(c02509_Wt));
        });
        c06310_zuArray[3] = new C01729_IH("side-settings-tab", C05272_gP.vO, "News").f(() -> C05125_db.getInstance().fI().l(C06227_yQ.Al()));
        c06310_zuArray[4] = new C01729_IH("side-settings-tab", C05272_gP.uK, "Patch Notes").f(() -> {
            if (!C05125_db.getInstance().fI().p(C06254_yr.class) && C05125_db.getInstance().fv().bpT() != null) {
                C05125_db.getInstance().fI().d(new C06254_yr(this));
            }
        });
        c06310_zuArray[5] = new C01729_IH("side-settings-tab", C05272_gP.yC, "Badlion Chat").f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().l(C05367_iE.class);
            if (c06223_yM != null) {
                c06223_yM.g(C06227_yQ.Aj());
            }
            C05125_db.getInstance().fI().o(C06227_yQ.Aj());
        });
        c06310_zuArray[6] = new C01729_IH("side-settings-tab", C05272_gP.uO, "Themes").f(() -> {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Themes").Qr());
            C05125_db.getInstance().fI().zW();
            new C06164_xG().yl();
            C05125_db.getInstance().fI().o(C06227_yQ.Aj());
        });
        c06310_zuArray[7] = new C01729_IH("side-settings-tab", C05272_gP.wf, "Voice").f(() -> {
            if (C04966_azb.bnB().bnh()) {
                this.close(false);
            }
        });
        c06310_zuArray[8] = new C01729_IH("side-settings-tab", C05272_gP.vv, "Optimize FPS").f(() -> C05125_db.getInstance().fI().f(new C06253_yq(this)));
        c06310_zuArray[9] = new C01729_IH("side-settings-tab", C05272_gP.vt, "Servers").f(() -> {
            if (C01940_MG.dh("ShowPixelhostButton") || !C06337_b.gE()) {
                C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_BROWSER, new JsonObject());
                C05125_db.minecraft.dI("https://badlion.pockethost.app/");
            } else {
                C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_SERVERMOD, new JsonObject());
                C05125_db.getInstance().fI().c(new C04908_ayW(null, "https://badlion.pockethost.app/"), true);
            }
        });
        c06310_zuArray[10] = !C03372_aNG.isAvailable() ? null : new C01729_IH("side-settings-tab", C05272_gP.vw, "Join Hosted World").f(C03372_aNG.bHx()::bHs);
        List<C06310_zu<?>> list = Arrays.asList(c06310_zuArray);
        return list;
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        Class clazz = C05125_db.eX() ? C06242_yf.class : C06239_yc.class;
        C06239_yc c06239_yc = C05125_db.getInstance().fI().r(clazz);
        if (c06239_yc != null) {
            c06239_yc.X(false);
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Advanced Settings").Qr());
    }
}

