/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07034_ci;

public class C04188_aks
extends C04184_ako {
    private final List<C02367_UJ> brv = new ArrayList<C02367_UJ>();

    public C04188_aks() {
        super(C04186_akq.DISCIPLINE);
    }

    @Override
    public void aIp() {
    }

    @Override
    public void aIq() {
        this.brv.clear();
    }

    @Override
    public void KO() {
        this.brv.clear();
        N05335_a n05335_a = N05335_a.getHeldColor();
        if (n05335_a == null) {
            return;
        }
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!n05335_a.matchesEntity(c02367_UJ)) continue;
            this.brv.add(c02367_UJ);
        }
    }

    @Override
    public void cM(float f2) {
        N05335_a n05335_a = N05335_a.getHeldColor();
        if (n05335_a == null) {
            return;
        }
        for (C02367_UJ c02367_UJ : this.brv) {
            C07034_ci.a(c02367_UJ, 0.8, -2.0, n05335_a.getColor(), 2.0f, false, true, f2);
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.dojoDisciplineHelper.isTrue();
    }

    public static enum N05335_a {
        WOOD(196, 100, 0),
        IRON(194, 194, 194),
        GOLD(235, 182, 0),
        DIAMOND(0, 198, 229);

        private C02797_aCO color;

        private N05335_a(int n2, int n3, int n4) {
            this.color = new C02797_aCO((float)n2 / 255.0f, (float)n3 / 255.0f, (float)n4 / 255.0f, 1.0f);
        }

        public static N05335_a getHeldColor() {
            C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
            if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null || !c02444_Vh.kC().aak()) {
                return null;
            }
            String string = c02444_Vh.kC().aax();
            if (string == null) {
                return null;
            }
            if (string.equals("WOOD")) {
                return WOOD;
            }
            if (string.equals("IRON")) {
                return IRON;
            }
            if (string.equals("GOLD")) {
                return GOLD;
            }
            if (string.equals("DIAMOND") || string.equals("EMERALD")) {
                return DIAMOND;
            }
            return null;
        }

        public C02797_aCO getColor() {
            return this.color;
        }

        public boolean matchesEntity(C02367_UJ c02367_UJ) {
            if (c02367_UJ.isDead()) {
                return false;
            }
            if (!c02367_UJ.WP()) {
                return false;
            }
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.getName()).trim();
            switch (this) {
                case WOOD: {
                    return string.equals("Wood");
                }
                case IRON: {
                    return string.equals("Iron");
                }
                case GOLD: {
                    return string.equals("Gold");
                }
                case DIAMOND: {
                    return string.equals("Diamond");
                }
            }
            return false;
        }
    }
}

