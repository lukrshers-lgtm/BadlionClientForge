/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02322_TR;
import net.badlion.a.C02323_TS;
import net.badlion.a.C02327_TW;
import net.badlion.a.C02329_TY;
import net.badlion.a.C02384_Ua;
import net.badlion.a.C02385_Ub;
import net.badlion.a.C02386_Uc;
import net.badlion.a.C02387_Ud;
import net.badlion.a.C02388_Ue;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C05125_db;

public class C02330_TZ
implements C02323_TS {
    private static final C02322_TR aKI = new C02384_Ua();
    private static final C02392_Ui<Integer> aKJ = new C02385_Ub();
    private static final C02396_Um<Integer> aKK = new C02386_Uc();
    private static final C02392_Ui<Boolean> aKL = new C02387_Ud();
    private static final C02396_Um<Boolean> aKM = new C02388_Ue();

    @Override
    public void a(C02327_TW c02327_TW) {
        C02108_PP c02108_PP = C05125_db.jd.abT();
        C02329_TY c02329_TY = c02327_TW.Uu();
        C02117_PY c02117_PY = c02108_PP.b(new C02172_Qa(c02329_TY.bounds.x, 0), C02108_PP.N02956_a.aGI, new Integer[]{0, 1, 2}, aKK, aKJ).Tq();
        c02117_PY.b(false, C02108_PP.h("of.options.CHAT_BACKGROUND", 4));
        C02117_PY c02117_PY2 = c02108_PP.b(new C02172_Qa(c02329_TY.bounds.x + c02329_TY.bounds.width + 10, 0), C02108_PP.N02956_a.aGI, new Boolean[]{false, true}, aKM, aKL).Tq();
        c02117_PY2.b(false, C02108_PP.h("of.options.CHAT_SHADOW", 3));
        C02329_TY c02329_TY2 = c02327_TW.b(aKI);
        c02329_TY2.d(c02117_PY, c02117_PY2);
        ((C02175_Qd)c02117_PY).cB(C05125_db.getInstance().fK().C("ofChatBackground", 0));
        ((C02175_Qd)c02117_PY2).cB(C05125_db.getInstance().fK().q("ofChatShadow", true) != false ? 1 : 0);
    }
}

