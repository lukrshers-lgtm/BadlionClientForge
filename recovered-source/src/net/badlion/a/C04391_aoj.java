/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C01343_At;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05265_gI;

public class C04391_aoj
extends C04054_aiQ {
    private static final char[] bDF = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
    private final C01343_At.N02094_a bDG = () -> {
        if (!this.aRg() || !this.aay()) {
            return;
        }
        C05125_db.minecraft.UQ().dP("/pc BLC 2P SOUL: " + this.aRf());
    };
    private final Set<Integer> bDH = new HashSet<Integer>();
    @C04045_aiH
    private final C04170_aka.N05315_a bDI = new C04170_aka.N05315_a().aHV().aHX().a(C04175_akf.CONTAINS, "BLC 2P SOUL: ").a((c04171_akb, matcher) -> {
        String[] stringArray;
        this.bDH.clear();
        String string = c04171_akb.bqA.split("BLC 2P SOUL: ")[1];
        for (String string2 : stringArray = string.split("\\|")) {
            if (string2.length() != 2) continue;
            char c2 = string2.charAt(0);
            char c3 = string2.charAt(1);
            int n = -1;
            int n2 = -1;
            for (int i = 0; i < bDF.length; ++i) {
                if (c2 != bDF[i]) continue;
                n = i;
            }
            try {
                n2 = Integer.parseInt(String.valueOf(c3));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n == -1 || n2 == -1) continue;
            this.bDH.add(n + 1 + n2 * 9);
        }
    });

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (!this.aRg()) {
            return;
        }
        if (this.aay()) {
            C04083_ait.bib.aVZ().d("Send Solution To Party Chat", this.bDG);
        }
    }

    private String aRf() {
        StringBuilder stringBuilder = new StringBuilder();
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        boolean bl = true;
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 5; ++j) {
                C02444_Vh c02444_Vh = c02437_Va.cJ(i + 1 + (j + 1) * 9);
                if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).startsWith("Button")) continue;
                if (!bl) {
                    stringBuilder.append("|");
                }
                stringBuilder.append(bDF[i]).append(j + 1);
                bl = false;
            }
        }
        return stringBuilder.toString();
    }

    private boolean aRg() {
        if (C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return false;
        }
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (c04083_ait.twoPlayerEnigmaPuzzleEnabled.isFalse()) {
            return false;
        }
        String string = C04569_asB.bbc().orElse(null);
        return string != null && string.startsWith("2 Players Soul");
    }

    private boolean aay() {
        return C04569_asB.bbc().get().endsWith("Beacon");
    }

    public void a(int n, float f2, float f3, C02444_Vh c02444_Vh) {
        C04083_ait.bik.a(n, f2, f3, c02444_Vh);
        C04083_ait.bil.a(n, f2, f3, c02444_Vh);
        C04083_ait.biu.a(f2, f3, n);
        C04054_aiQ.getSkyblockAddons().aDE().a(n, f2, f3, c02444_Vh);
        C04054_aiQ.getSkyblockAddons().riftWizardman4InARow.a(n, f2, f3, c02444_Vh);
        if (c02444_Vh == null || c02444_Vh.isEmpty() || c02444_Vh.kC() == null || !c02444_Vh.kC().aae()) {
            return;
        }
        if (!this.bDH.contains(n)) {
            return;
        }
        if (!this.aRg() || this.aay()) {
            return;
        }
        C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f));
    }
}

