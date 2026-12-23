/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06447_e;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06573_e
extends C04084_aiu {
    private transient int bFY = -1;
    private transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1)};

    public C06573_e() {
        super("BaitList", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0234f, 0.5f, 55.0f, 101.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof C05233_fd || event instanceof C05230_fa) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null || !(c02374_UQ.Zi() instanceof C02437_Va)) {
                return;
            }
            C02437_Va c02437_Va = (C02437_Va)c02374_UQ.Zi();
            if (c02437_Va.ZR() != null && C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equals("Fishing Bag")) {
                C04083_ait.bhx.bjR = false;
            }
        } else if (this.isEnabled() && event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!C04083_ait.bhx.aEn() && !bl) {
                return;
            }
            Map<C06447_e.N07896_a, Integer> map = C04083_ait.bhx.aEs();
            if (bl) {
                map = C06447_e.bjN;
            }
            int n = 16;
            this.aDZ();
            this.bFY = -1;
            C05125_db.iW.adY();
            C05125_db.iW.aea();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            int n2 = 0;
            for (Map.Entry<C06447_e.N07896_a, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 0) continue;
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                C05125_db.jl.a(entry.getKey().getResourceLocation());
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iY.b(0, n2, 0.0f, 0.0f, n, n, n, n);
                C06920_aF.glPopMatrix();
                this.a(18, n2, (int)(32.0 * this.getScaleY()), c04083_ait.fancyFont.isTrue(), new C07042_cq(this.gn(++this.bFY), String.valueOf(entry.getValue()), 1.0f, c04083_ait.baitListColor));
                n2 += n;
            }
            this.aEa();
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableBaitList.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableBaitList.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Bait List", new Object[0]);
    }

    private MutableInt gn(int n) {
        while (n >= this.bFZ.length) {
            this.bFZ = (MutableInt[])ArrayUtils.add((Object[])this.bFZ, (Object)new MutableInt(-1));
        }
        return this.bFZ[n];
    }
}

