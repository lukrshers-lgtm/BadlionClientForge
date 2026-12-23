/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;

public class C04519_arE
extends C02615_Yt {
    private transient C02367_UJ bTU = null;
    private transient boolean bTV = false;

    public C04519_arE() {
        super("TotemOfCorruptionTimer", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    public void aZr() {
        C04083_ait c04083_ait = this.getSkyblockAddons();
        if (!C04617_asx.isOnSkyblock() || c04083_ait.corruptionTotemTimerEnabled.isFalse()) {
            return;
        }
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        C02599_Yd c02599_Yd = c02402_Us.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return;
        }
        if (!this.p(c02374_UQ)) {
            return;
        }
        Optional<C02367_UJ> optional = this.a(c02374_UQ, c02599_Yd);
        if (optional.isPresent()) {
            C02367_UJ c02367_UJ = optional.get();
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
            int n = C04569_asB.kf(string.replace("Remaining: ", ""));
            if (n <= c04083_ait.totemTimeLeftForAlert.intValue()) {
                if (!this.bTV) {
                    C04083_ait.bhb.a(C06479_u.N07948_a.TOTEM_OF_CORRUPTION_EXPIRING, System.currentTimeMillis());
                    this.bTV = true;
                }
            } else {
                this.bTV = false;
            }
        } else {
            this.bTV = false;
        }
    }

    private boolean p(C02374_UQ c02374_UQ) {
        return c02374_UQ.YN().getContents().stream().map(C04083_ait.bhy::K).anyMatch(string -> string != null && string.equalsIgnoreCase("TOTEM_OF_CORRUPTION"));
    }

    private Optional<C02367_UJ> a(C02374_UQ c02374_UQ, C02599_Yd c02599_Yd) {
        if (this.bTU == null || this.bTU.isDead() || c02599_Yd.ea(this.bTU.WC()) == null || this.bTU.WR() == null) {
            C02367_UJ c02367_UJ = null;
            for (C02367_UJ c02367_UJ2 : c02599_Yd.getEntities()) {
                String string;
                if (!c02367_UJ2.WP() || !c02367_UJ2.WQ() || c02374_UQ.f(c02367_UJ2) > 100.0 || !(string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ2.WR())).startsWith("Totem of Corruption")) continue;
                double d2 = c02367_UJ2.lO() - 0.5;
                double d3 = c02367_UJ2.lP();
                double d4 = c02367_UJ2.lQ() - 0.5;
                double d5 = 4.0;
                double d6 = 1.0;
                for (C02367_UJ c02367_UJ3 : c02599_Yd.e(d2, d3, d4, d2 + d5, d3 + d6, d4 + d5)) {
                    String string2;
                    String string3;
                    if (!c02367_UJ3.WP() || !c02367_UJ3.WQ() || c02367_UJ3.equals(c02367_UJ2) || !(string3 = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ3.WR())).startsWith(string2 = "Remaining: ")) continue;
                    c02367_UJ = c02367_UJ3;
                }
            }
            this.bTU = c02367_UJ;
        }
        return Optional.ofNullable(this.bTU);
    }

    private C04083_ait getSkyblockAddons() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public C02615_Yt getParentMod() {
        return this.getSkyblockAddons();
    }
}

