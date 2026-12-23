/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04329_ana {
    private static final Logger LOGGER = LogManager.getLogger(C04329_ana.class);
    private static final C02797_aCO brp = new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f);
    private static final C02797_aCO bzD = new C02797_aCO(1.0f, 0.5f, 0.0f, 1.0f);
    private static final C02797_aCO bzE = new C02797_aCO(1.0f, 1.0f, 0.0f, 1.0f);
    private static final C02797_aCO brq = new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f);
    private static final int Y = 79;
    private final int x;
    private final int z;
    private N05503_a bzF = N05503_a.EMPTY;
    private int bzG = 0;

    public C04329_ana(int n, int n2) {
        this.x = n;
        this.z = n2;
    }

    public void reset() {
        this.bzF = N05503_a.EMPTY;
        this.bzG = 0;
    }

    public void update() {
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!c02367_UJ.zM() || !c02367_UJ.WP() || c02367_UJ.isDead() || c02367_UJ.WR() == null || Math.abs(c02367_UJ.lO() - (double)this.x) + Math.abs(c02367_UJ.lQ() - (double)this.z) > 1.0) continue;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
            if (string.equals("PROGRESS: COMPLETE")) {
                this.bzF = N05503_a.BUILDING;
                this.bzG = 100;
            } else if (string.startsWith("PROGRESS: ")) {
                this.bzF = N05503_a.BUILDING;
                String string2 = string.split(" ")[1].replace("%", "");
                try {
                    this.bzG = Integer.parseInt(string2);
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.error("Failed to parse building progress!");
                }
            }
            if (!string.equals("\u2713 SUPPLIES RECEIVED \u2713")) continue;
            this.bzF = N05503_a.FULL;
        }
    }

    public void cM(float f2) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().showKuudraSupplyPiles.isFalse() || this.bzF == N05503_a.FULL || this.bzF == N05503_a.BUILDING && this.bzG == 100) {
            return;
        }
        C02797_aCO c02797_aCO = this.bzF == N05503_a.BUILDING && this.bzG > 90 ? brq : (this.bzF == N05503_a.BUILDING && this.bzG > 65 ? bzE : (this.bzF == N05503_a.BUILDING && this.bzG > 50 ? bzD : brp));
        C07034_ci.a((double)this.x - 0.5, 0.0, (double)this.z - 0.5, c02797_aCO, true, f2);
    }

    public void dg(float f2) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
            return;
        }
        if (this.bzF != N05503_a.BUILDING) {
            return;
        }
        if (this.bzG == 100) {
            return;
        }
        String string = this.bzG > 90 ? C02489_WZ.GREEN.toString() : (this.bzG > 65 ? C02489_WZ.YELLOW.toString() : (this.bzG > 50 ? C02489_WZ.GOLD.toString() : C02489_WZ.RED.toString()));
        C07034_ci.a(this.x, 80.0, (double)this.z, string + this.bzG + "%", false, true, false, f2);
    }

    public boolean aOJ() {
        return this.bzF == N05503_a.FULL;
    }

    public int aOK() {
        return this.bzG;
    }

    public double g(double d2, double d3) {
        return Math.pow((double)this.x - d2, 2.0) + Math.pow((double)this.z - d3, 2.0);
    }

    public double getX() {
        return this.x;
    }

    public double lg() {
        return this.z;
    }

    private static enum N05503_a {
        EMPTY,
        FULL,
        BUILDING;

    }
}

