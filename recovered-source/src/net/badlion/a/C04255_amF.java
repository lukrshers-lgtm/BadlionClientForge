/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04256_amG;
import net.badlion.a.C04260_amK;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05240_fk;

public class C04255_amF {
    private String byh = "";

    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.easyVisitorBzGrabEnabled.isTrue() && C04617_asx.isOnSkyblock();
    }

    public void ai(List<String> list) {
        for (String string : list) {
            if (!C02489_WZ.getTextWithoutFormattingCodes(string).trim().equals("Click to give!")) continue;
            return;
        }
        String string = this.aNC();
        if (string == null) {
            return;
        }
        list.add((Object)((Object)C02489_WZ.RED) + C02489_WZ.BOLD.toString() + C01883_LC.b("Click to run: ", new Object[0]));
        list.add((Object)((Object)C02489_WZ.YELLOW) + (String)string);
    }

    public void b(C05240_fk c05240_fk) {
        C02444_Vh c02444_Vh = c05240_fk.kS().la();
        if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).trim().startsWith("Accept Offer")) {
            return;
        }
        List<String> list = c02444_Vh.dB(false);
        for (String string : list) {
            if (!C02489_WZ.getTextWithoutFormattingCodes(string).trim().equals("Click to give!")) continue;
            return;
        }
        String string = this.aNC();
        if (string == null) {
            return;
        }
        c05240_fk.setCancelled(true);
        C05125_db.minecraft.UQ().dP(string);
        this.aND();
    }

    public void KO() {
        boolean bl;
        if (C05125_db.minecraft.UT() == null) {
            return;
        }
        C04256_amG.N05410_a n05410_a = C04083_ait.bid.aNG();
        if (n05410_a == null || n05410_a.aNJ().isEmpty()) {
            return;
        }
        C02507_Wr c02507_Wr = C05125_db.minecraft.UT().afR();
        if (c02507_Wr == null) {
            return;
        }
        C02555_Xm[] c02555_XmArray = c02507_Wr.afI();
        boolean bl2 = bl = c02555_XmArray[1].ajp().equals("^^^^^^^^^^^^^^^") && c02555_XmArray[2].ajp().equals("Enter amount") && c02555_XmArray[3].ajp().equals("to order");
        if (!bl) {
            return;
        }
        String string = C04569_asB.bbc().orElse(null);
        if (string == null) {
            return;
        }
        for (C04260_amK c04260_amK : n05410_a.aNJ()) {
            if (!string.startsWith(c04260_amK.getName()) || c04260_amK.aNU() == 0) continue;
            C04083_ait.bib.aVY().K(this.byh + " wants " + c04260_amK.getCount() + "\n" + c04260_amK.getName(), String.valueOf(c04260_amK.getCount()));
        }
    }

    private String aNC() {
        C04256_amG.N05410_a n05410_a = C04083_ait.bid.aNG();
        if (n05410_a != null) {
            for (C04260_amK c04260_amK : n05410_a.aNJ()) {
                if (!c04260_amK.aNT() || c04260_amK.aNU() == 0) continue;
                return "/bz " + c04260_amK.getName();
            }
        }
        return null;
    }

    private void aND() {
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        this.byh = c02437_Va.ZR();
    }
}

