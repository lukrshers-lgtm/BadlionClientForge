/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04490_aqc;
import net.badlion.a.C04492_aqe;
import net.badlion.a.C05125_db;

public class C04493_aqf
extends C04490_aqc {
    public static boolean bNw = false;
    private boolean bNx;
    private String bNy;
    private long bNz = -1L;

    @Override
    public boolean p(C02508_Ws c02508_Ws) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().betterBzAhSearch.isFalse()) {
            return false;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02507_Wr c02507_Wr = c02508_Ws.afR();
        if (c02507_Wr == null) {
            bNw = false;
            return false;
        }
        String string = c02507_Wr.afI()[3].ajp();
        if (!string.equals("Enter query")) {
            return false;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        String string2 = !(c02438_Vb instanceof C02437_Va) ? this.bNy : C02489_WZ.getTextWithoutFormattingCodes(((C02437_Va)c02438_Vb).ZR());
        if (string2 != null && (string2.startsWith("Auctions") || string2.startsWith("Bazaar"))) {
            this.bNx = string2.startsWith("Auctions");
            return true;
        }
        return false;
    }

    @Override
    public void aVO() {
        C02438_Vb c02438_Vb;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            this.bNy = null;
            return;
        }
        if (C05125_db.minecraft.UT() != null) {
            this.bNz = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.bNz >= 1000L) {
            this.bNy = null;
        }
        if (!((c02438_Vb = c02374_UQ.Zi()) instanceof C02437_Va)) {
            return;
        }
        this.bNy = C02489_WZ.getTextWithoutFormattingCodes(((C02437_Va)c02438_Vb).ZR());
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, float f2) {
        this.aVT();
    }

    @Override
    public void aVP() {
        C05125_db.getInstance().fI().d(new C04492_aqe(C05125_db.minecraft.UT().afR(), this.bNx));
    }

    @Override
    public void uY() {
        C05125_db.getInstance().fI().o(C04492_aqe.class);
    }

    @Override
    public boolean a(C02508_Ws c02508_Ws, int n, char c2, boolean bl) {
        return C05125_db.getInstance().fI().a(n, c2, bl);
    }
}

