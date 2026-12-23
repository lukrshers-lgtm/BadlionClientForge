/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01314_AQ;
import net.badlion.a.C01315_AR;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01890_LJ;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06310_zu;

public class C01313_AP
extends C01348_Ay<C01313_AP> {
    private final C05367_iE YN;
    private final C02813_aCe YO;
    protected C01331_Ah<?> YP;

    public C01313_AP(C05367_iE c05367_iE, C02813_aCe c02813_aCe) {
        this.YN = c05367_iE;
        this.YO = c02813_aCe;
    }

    public void b(C06310_zu<?> c06310_zu, String string) {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = c06310_zu;
        this.YP = (C01331_Ah)new C01331_Ah(string).bT("chat-dm-menu-open-chat-user");
        c06310_zuArray[1] = this.YP;
        c06310_zuArray[2] = new C01299_AB("chat-dm-menu-open-chat").f(new C01314_AQ(this));
        ((C01313_AP)this.bT("chat-dm-menu-open-chat")).d(c06310_zuArray);
        if (this.YO.isSelected()) {
            this.bT("chat-dm-menu-open-selected");
        } else if (this.YO.getNumberOfUnreadMessages() > 0) {
            this.bT("chat-dm-menu-open-unread");
        }
        this.f(new C01315_AR(this));
    }

    private void Cf() {
        if (!this.YO.equals(C05125_db.jF.MI().getSelectedChat())) {
            this.YO.bqa().setSelectedChat(this.YO);
            this.YN.pE();
            this.YN.pF();
            this.YN.pB();
        }
    }

    private void Cg() {
        this.YO.setHidden(true);
        C01890_LJ c01890_LJ = C05125_db.jF;
        C02809_aCa c02809_aCa = c01890_LJ.MI();
        if (c02809_aCa == C02809_aCa.BLC) {
            c01890_LJ.b(this.YO);
        }
        if (this.YO.isSelected()) {
            boolean bl = false;
            for (C02813_aCe c02813_aCe : c01890_LJ.MM().get((Object)c02809_aCa)) {
                if (c02813_aCe.isHidden()) continue;
                c02809_aCa.setSelectedChat(c02813_aCe);
                bl = true;
                break;
            }
            if (!bl) {
                c02809_aCa.setSelectedChat(null);
            }
        }
        this.YN.pE();
        this.YN.pF();
    }

    static /* synthetic */ void a(C01313_AP c01313_AP) {
        c01313_AP.Cg();
    }

    static /* synthetic */ void b(C01313_AP c01313_AP) {
        c01313_AP.Cf();
    }
}

