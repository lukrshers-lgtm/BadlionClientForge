/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02318_TN;
import net.badlion.a.C02320_TP;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import org.jetbrains.annotations.NotNull;

public class C02319_TO {
    private C02318_TN.N03174_a aKs = C02318_TN.N03174_a.NORMAL;
    private Boolean aKt = null;
    private C02508_Ws aKu;

    private C02319_TO(C02318_TN c02318_TN) {
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("selectWorld.create", new Object[0]));
        C02117_PY c02117_PY = c02108_PP.a(c02391_Uh.translate("selectWorld.create", new Object[0]), new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, -28).TA().TD().TH(), C02108_PP.N02956_a.aGI, (String string) -> c02318_TN.finish()).Tq();
        c02108_PP.a(c02391_Uh.translate("selectWorld.enterName", new Object[0]), -6250336, new C02172_Qa(-100, 38).TD());
        c02108_PP.a(new C02172_Qa(0, 50).TD().TA(), C02108_PP.N02956_a.aGJ, (String string) -> {
            c02318_TN.dC((String)string);
            c02117_PY.setDisabled(c02318_TN.Uh() == null || c02318_TN.Uh().trim().isEmpty() || c02318_TN.Ui() == null || c02318_TN.Ui().trim().isEmpty());
        }, c02318_TN.Uh());
        c02108_PP.a(() -> c02391_Uh.translate("selectWorld.resultFolder", new Object[0]) + " " + c02318_TN.Ui(), -6250336, true, new C02172_Qa(-100, 75).TD());
        C02175_Qd c02175_Qd = (C02175_Qd)c02108_PP.b(new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 140).TA().TD(), C02108_PP.N02956_a.aGI, new Boolean[]{Boolean.TRUE, Boolean.FALSE}, bl -> this.a(c02391_Uh, "selectWorld.allowCommands", c02391_Uh.translate("options." + (bl != false ? "on" : "off"), new Object[0])), bl -> {
            c02318_TN.dt((boolean)bl);
            this.aKt = bl;
        }).Tq();
        c02175_Qd.s(c02318_TN.Ul());
        C02175_Qd c02175_Qd2 = (C02175_Qd)c02108_PP.b(new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 90).TA().TD(), C02108_PP.N02956_a.aGI, C02318_TN.N03174_a.values(), n03174_a -> this.a(c02391_Uh, "options.difficulty", c02391_Uh.translate(n03174_a.getTranslationKey(), new Object[0])), n03174_a -> {
            c02318_TN.a((C02318_TN.N03174_a)((Object)n03174_a));
            this.aKs = n03174_a;
        }).Tq();
        c02175_Qd2.s(c02318_TN.Uj());
        ((C02175_Qd)c02108_PP.b(new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 90).TA().TD(), C02108_PP.N02956_a.aGI, C02318_TN.N03175_b.values(), n03175_b -> this.a(c02391_Uh, "selectWorld.gameMode", c02391_Uh.translate(n03175_b.getTranslationKey(), new Object[0])), n03175_b -> {
            c02318_TN.a((C02318_TN.N03175_b)((Object)n03175_b));
            if (n03175_b == C02318_TN.N03175_b.HARDCORE) {
                this.a(c02318_TN::dt, c02175_Qd, false);
            } else if (this.aKt != null) {
                this.a(c02318_TN::dt, c02175_Qd, this.aKt);
            } else {
                this.a(c02318_TN::dt, c02175_Qd, n03175_b == C02318_TN.N03175_b.CREATIVE);
            }
            this.a(c02318_TN::a, c02175_Qd2, n03175_b == C02318_TN.N03175_b.HARDCORE ? C02318_TN.N03174_a.HARD : this.aKs);
            c02175_Qd.setDisabled(n03175_b == C02318_TN.N03175_b.HARDCORE);
            c02175_Qd2.setDisabled(n03175_b == C02318_TN.N03175_b.HARDCORE);
        }).Tq()).s(c02318_TN.Uk());
        c02108_PP.a(() -> c02391_Uh.translate(c02318_TN.Uk().getTranslationKey() + ".line1", new Object[0]), -6250336, true, new C02172_Qa(-C02108_PP.N02956_a.aGI.width, 112).TD());
        c02108_PP.a(() -> c02391_Uh.translate(c02318_TN.Uk().getTranslationKey() + ".line2", new Object[0]), -6250336, true, new C02172_Qa(-C02108_PP.N02956_a.aGI.width, 123).TD());
        c02108_PP.a(c02391_Uh.translate("selectWorld.dataPacks", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 140).TA().TD(), C02108_PP.N02956_a.aGI, (String string) -> c02318_TN.f(this.aKu));
        c02108_PP.b(c02391_Uh.translate("selectWorld.allowCommands.info", new Object[0]), -6250336, new C02172_Qa(-C02108_PP.N02956_a.aGI.width, 162).TD());
        c02108_PP.a(c02391_Uh.translate("selectWorld.gameRules", new Object[0]), new C02172_Qa(-C02108_PP.N02956_a.aGI.width / 2 - 5, 175).TA().TD(), C02108_PP.N02956_a.aGI, (String string) -> c02318_TN.g(this.aKu));
        c02108_PP.a(c02391_Uh.translate("selectWorld.moreWorldOptions", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, 175).TA().TD(), C02108_PP.N02956_a.aGI, (String string) -> new C02320_TP(this.aKu, c02318_TN, c02117_PY.Tx()));
        c02108_PP.a(c02391_Uh.translate("gui.cancel", new Object[0]), new C02172_Qa(C02108_PP.N02956_a.aGI.width / 2 + 5, -28).TA().TD().TH(), C02108_PP.N02956_a.aGI, (String string) -> c02318_TN.Ut());
        this.aKu = c02108_PP.Tr().dd();
        C05125_db.minecraft.k(this.aKu);
    }

    private <V> void a(C06943_ac<V> c06943_ac, C02175_Qd<V> c02175_Qd, V v) {
        c06943_ac.accept(v);
        c02175_Qd.s(v);
        c02175_Qd.t(v);
    }

    private String a(@NotNull C02391_Uh c02391_Uh, String string, String string2) {
        return c02391_Uh.c(c02391_Uh.translate(string, new Object[0]), string2);
    }

    public static void a(C02318_TN c02318_TN) {
        new C02319_TO(c02318_TN);
    }
}

