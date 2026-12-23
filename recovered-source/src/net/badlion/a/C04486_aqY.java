/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04487_aqZ;
import net.badlion.a.C04541_ara;
import net.badlion.a.C04543_arc;
import net.badlion.a.C04544_ard;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C04486_aqY
extends C04054_aiQ {
    @C04056_aiS
    @C02746_aBQ
    private final C04487_aqZ countingTerminal = new C04487_aqZ();
    @C04056_aiS
    @C02746_aBQ
    private final C04544_ard startsWithTerminal = new C04544_ard();
    @C04056_aiS
    @C02746_aBQ
    private final C04541_ara sameColorTerminal = new C04541_ara();
    @C04056_aiS
    @C02746_aBQ
    private final C04543_arc selectColorTerminal = new C04543_arc();

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04054_aiQ.getSkyblockAddons().enableTerminalSolver.isTrue() && C04617_asx.isInDungeon();
    }

    public boolean aUL() {
        return this.countingTerminal.aUL() || this.startsWithTerminal.aUL() || this.sameColorTerminal.aUL() || this.selectColorTerminal.aUL();
    }

    public static void a(C02448_Vl c02448_Vl, C02797_aCO c02797_aCO, int n) {
        int n2 = C05125_db.minecraft.UT().getGuiLeft();
        int n3 = C05125_db.minecraft.UT().afU();
        C05125_db.iW.aet();
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        if (c02797_aCO != null) {
            C05125_db.iY.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n3, c02448_Vl.getX() + n2 + 16, c02448_Vl.getY() + n3 + 16, c02797_aCO);
        }
        if (n != 0) {
            String string = String.valueOf(n);
            int n4 = 0;
            for (int i = 0; i < string.length(); ++i) {
                n4 += C05125_db.minecraft.UP().h(string.charAt(i));
            }
            int n5 = n4 = string.length() >= 2 ? n4 / string.length() / 2 : n4;
            if (C05125_db.getInstance().fr().is1_15AndUp()) {
                C05125_db.iW.s(0.0f, 0.0f, 500.0f);
            }
            C05125_db.minecraft.UP().c(string, c02448_Vl.getX() + n2 + n4, c02448_Vl.getY() + n3 + 4, C02489_WZ.BLACK.getColor(), false);
            if (C05125_db.getInstance().fr().is1_15AndUp()) {
                C05125_db.iW.s(0.0f, 0.0f, -500.0f);
            }
        }
        C05125_db.iW.adT();
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }
}

