/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02318_TN;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

class C02320_TP {
    private C02508_Ws aKu;

    C02320_TP(C02508_Ws c02508_Ws, C02318_TN c02318_TN, boolean bl2) {
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("selectWorld.create", new Object[0]));
        c02108_PP.a(c02391_Uh.translate("selectWorld.enterSeed", new Object[0]), -6250336, new C02172_Qa(-100, 38).TD());
        c02108_PP.a(new C02172_Qa(0, 50).TD().TA(), C02108_PP.N02956_a.aGJ, c02318_TN::dD, c02318_TN.Uo());
        c02108_PP.a(() -> c02391_Uh.translate("selectWorld.seedInfo", new Object[0]), -6250336, true, new C02172_Qa(-100, 75).TD());
        ((C02175_Qd)c02108_PP.b(new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 140).TA().TD(), C02108_PP.N02956_a.aGI, new Boolean[]{Boolean.TRUE, Boolean.FALSE}, bl -> this.a(c02391_Uh, "selectWorld.bonusItems", c02391_Uh.translate("options." + (bl != false ? "on" : "off"), new Object[0])), c02318_TN::du).Tq()).s(c02318_TN.Um());
        C02175_Qd c02175_Qd = (C02175_Qd)c02108_PP.a(c02391_Uh.translate("selectWorld.customizeType", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 90 + C02108_PP.N02956_a.aGI.height + 1).TA().TD(), C02108_PP.N02956_a.aGI, string -> c02318_TN.e(this.aKu)).Tq();
        c02175_Qd.setDisabled(!c02318_TN.Ur());
        C02175_Qd c02175_Qd2 = (C02175_Qd)c02108_PP.b(new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 90).TA().TD(), C02108_PP.N02956_a.aGI, c02318_TN.Us(), string -> this.a(c02391_Uh, "selectWorld.mapType", (String)string), string -> {
            c02318_TN.dE((String)string);
            c02175_Qd.setDisabled(!c02318_TN.Ur());
        }).Tq();
        c02175_Qd2.s(c02318_TN.Up());
        String string2 = c02391_Uh.translate("generator.minecraft.amplified.info", new Object[0]);
        c02175_Qd2.b(C02399_Up.t(() -> c02318_TN.Uq() ? string2 : null));
        ((C02175_Qd)c02108_PP.b(new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 90).TA().TD(), C02108_PP.N02956_a.aGI, new Boolean[]{Boolean.TRUE, Boolean.FALSE}, bl -> this.a(c02391_Uh, "selectWorld.mapFeatures", c02391_Uh.translate("options." + (bl != false ? "on" : "off"), new Object[0])), c02318_TN::dv).Tq()).s(c02318_TN.Un());
        c02108_PP.a(() -> c02391_Uh.translate("selectWorld.mapFeatures.info", new Object[0]), -6250336, true, new C02172_Qa(-C02108_PP.N02956_a.aGI.width, 112).TD());
        c02108_PP.a(c02391_Uh.translate("selectWorld.experiments", new Object[0]), new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 175).TA().TD(), C02108_PP.N02956_a.aGI, string -> c02318_TN.h(this.aKu));
        c02108_PP.a(c02391_Uh.translate("selectWorld.create", new Object[0]), new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, -28).TA().TD().TH(), C02108_PP.N02956_a.aGI, string -> c02318_TN.finish()).Tq().setDisabled(bl2);
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 175).TA().TD(), C02108_PP.N02956_a.aGI, string -> C05125_db.minecraft.k(c02508_Ws));
        c02108_PP.a(c02391_Uh.translate("gui.cancel", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, -28).TA().TD().TH(), C02108_PP.N02956_a.aGI, string -> c02318_TN.Ut());
        this.aKu = c02108_PP.Tr().dd();
        C05125_db.minecraft.k(this.aKu);
    }

    private String a(@NotNull C02391_Uh c02391_Uh, String string, String string2) {
        return c02391_Uh.c(c02391_Uh.translate(string, new Object[0]), string2);
    }
}

