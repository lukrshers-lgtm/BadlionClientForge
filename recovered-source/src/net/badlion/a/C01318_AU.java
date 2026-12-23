/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01313_AP;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02819_aCk;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06310_zu;

public class C01318_AU
extends C01313_AP {
    public C01318_AU(C05367_iE c05367_iE, C02819_aCk c02819_aCk, C03022_aGb c03022_aGb) {
        super(c05367_iE, c02819_aCk);
        C02797_aCO c02797_aCO;
        C02797_aCO c02797_aCO2;
        String string;
        UUID uUID;
        if (c03022_aGb != null) {
            uUID = c03022_aGb.getUuid();
            string = c03022_aGb.getUsername();
            c02797_aCO2 = c03022_aGb.bxp().getIconColor();
            c02797_aCO = c03022_aGb.bxp().getTextColor();
        } else {
            uUID = c02819_aCk.getUuid();
            string = c02819_aCk.getName();
            c02797_aCO2 = C03026_aGf.OFFLINE.getIconColor();
            c02797_aCO = C03026_aGf.OFFLINE.getTextColor();
        }
        this.b((C06310_zu<?>)new C01482_DZ(uUID, c02797_aCO2).bT("chat-dm-menu-open-chat-head"), string);
        this.YP.a(new C01813_Jm(C01739_IR.N02514_a.NORMAL, c02797_aCO));
    }
}

