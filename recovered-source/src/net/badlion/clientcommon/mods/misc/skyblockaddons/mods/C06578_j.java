/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05175_eY;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06578_j
extends C04084_aiu {
    private static final C02444_Vh bGu = C05125_db.minecraft.UX().b(C02449_Vm.IRON_SWORD);
    private static final C02444_Vh bGv = C05125_db.minecraft.UX().b(C02449_Vm.NETHER_STAR);
    private static final C02474_WK bFW = C05125_db.jd.n("skyblockaddons", "icons/warp.png");
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private transient long bGw = -1L;

    public C06578_j() {
        super("CombatTimerDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.7688f, 0.1083f, 162.0f, 62.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.ENTITY_HURT_EFFECT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C02374_UQ c02374_UQ;
        C02367_UJ c02367_UJ;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            long l = this.bGw + 1000L;
            double d2 = (double)(l - System.currentTimeMillis()) / 1000.0;
            if (d2 <= 0.0) {
                if (bl) {
                    d2 = 5.0;
                } else {
                    return;
                }
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            int n = 15;
            int n2 = this.cq("IN COMBAT") + 16 + 2;
            String string = this.ad(d2) + "s";
            int n3 = this.cq(string);
            int n4 = 4;
            int n5 = 2;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(bGu, 0, 0);
            this.a(bGv, n2 / 2 - n3 - n4 / 2 - 16 - 2, n);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bFW);
            C05125_db.iY.b(n2 / 2 + n4 / 2, n + 2, 0.0f, 0.0f, 13, 13, 13.0f, 13.0f);
            C06920_aF.glPopMatrix();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.drawString("IN COMBAT", 18, 4, 0);
            this.drawString(string, n2 / 2 - n3 - n4 / 2, n + 4, 1);
            this.drawString(string, n2 / 2 + n4 / 2 + 13 + n5, n + 4, 2);
            this.aEa();
        } else if (event instanceof C05175_eY && (c02367_UJ = ((C05175_eY)event).kw()) == (c02374_UQ = C05125_db.minecraft.UQ())) {
            List<C02367_UJ> list = C05125_db.minecraft.kA().e(c02374_UQ.lO() - 3.0, c02374_UQ.lP() - 2.0, c02374_UQ.lQ() - 3.0, c02374_UQ.lO() + 3.0, c02374_UQ.lP() + 2.0, c02374_UQ.lQ() + 3.0);
            boolean bl = false;
            for (C02367_UJ c02367_UJ2 : list) {
                if (!c02367_UJ2.WG() && !c02367_UJ2.Xp() && !c02367_UJ2.Xs()) continue;
                bl = true;
                break;
            }
            if (bl) {
                this.bGw = System.currentTimeMillis();
            }
        }
        super.onEvent(event);
    }

    private void drawString(String string, int n, int n2, int n3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.bFZ[n3], (float)n, (float)n2, string, c04083_ait.fancyFont.isTrue(), true, c04083_ait.combatTimerDisplayColor);
    }

    private int cq(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    private String ad(double d2) {
        long l = (int)Math.round(d2 * 10.0);
        long l2 = l % 10L;
        if (l2 == 0L) {
            return l / 10L + ".0";
        }
        return l / 10L + "." + l2;
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showCombatTimerDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showCombatTimerDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Combat Timer Display", new Object[0]);
    }
}

