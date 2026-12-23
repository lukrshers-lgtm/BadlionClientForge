/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04448_apn;
import net.badlion.a.C04449_apo;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06538_ap
extends C04084_aiu {
    private transient int bFY = -1;
    private transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1)};

    public C06538_ap() {
        super("TabEffectTimers", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 327.0f, 80.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            String string;
            String string2;
            int n;
            boolean bl = C05125_db.getInstance().fD().isOpen();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            List<C04448_apn> list = C04083_ait.bht.aSR();
            List<C04448_apn> list2 = C04083_ait.bht.aSS();
            if (list.isEmpty() && list2.isEmpty()) {
                if (!bl && C04083_ait.bht.aSW() == 0) {
                    return;
                }
                list = C04449_apo.aST();
                list2 = C04449_apo.aSU();
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = c04083_ait.fancyFont.isTrue() || !C05125_db.jn.Mm();
            this.fd(bl2);
            int n2 = C05125_db.minecraft.UJ();
            int n3 = C05125_db.minecraft.UI();
            boolean bl3 = false;
            boolean bl4 = false;
            if ((float)this.getY() < (float)n2 / 2.0f) {
                bl3 = true;
            }
            if ((float)this.getX() > (float)n3 / 2.0f) {
                bl4 = true;
            }
            int n4 = !list.isEmpty() && !list2.isEmpty() ? 3 : 0;
            int n5 = 156;
            this.bFY = -1;
            int n6 = C04083_ait.bht.aSW();
            String string3 = n6 == 1 ? "1 Effect Active" : n6 + " Effects Active";
            int n7 = n = bl3 ? 0 : n4;
            if (bl4) {
                this.drawString(string3, (float)n5 - this.iC(string3), n);
            } else {
                this.drawString(string3, 0.0f, n);
            }
            int n8 = 1;
            for (C04448_apn c04448_apn : list) {
                n = (bl3 ? 0 : n4) + n8 * 9;
                string2 = c04448_apn.aSN();
                string = c04448_apn.aSO();
                if (bl4) {
                    this.drawString(string + " ", (float)n5 - this.iC(string + " ") - this.iC(string2.trim()), n);
                    this.drawString(string2.trim(), (float)n5 - this.iC(string2.trim()), n);
                } else {
                    this.drawString(string2, 0.0f, n);
                    this.drawString(string, this.iC(string2), n);
                }
                n8 += bl3 ? 1 : -1;
            }
            for (C04448_apn c04448_apn : list2) {
                n = (bl3 ? n4 : 0) + n8 * 9;
                string2 = c04448_apn.aSN();
                string = c04448_apn.aSO();
                if (bl4) {
                    this.drawString(string + " ", (float)n5 - this.iC(string + " ") - this.iC(string2.trim()), n);
                    this.drawString(string2, (float)n5 - this.iC(string2.trim()), n);
                } else {
                    this.drawString(string2, 0.0f, n);
                    this.drawString(string, this.iC(string2), n);
                }
                n8 += bl3 ? 1 : -1;
            }
            this.fe(bl2);
        }
        super.onEvent(event);
    }

    private MutableInt gn(int n) {
        while (n >= this.bFZ.length) {
            this.bFZ = (MutableInt[])ArrayUtils.add((Object[])this.bFZ, (Object)new MutableInt(-1));
        }
        return this.bFZ[n];
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showTabEffectTimers.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showTabEffectTimers.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Tab Effect Timers", new Object[0]);
    }

    private void drawString(String string, float f2, float f3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.gn(++this.bFY), f2, f3, string, c04083_ait.fancyFont.isTrue(), c04083_ait.tabEffectTimersColor);
    }

    private float iC(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2;
        }
        return C05125_db.minecraft.UP().cq(string);
    }
}

