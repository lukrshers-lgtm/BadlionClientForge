/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04319_anQ;
import net.badlion.a.C04320_anR;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06525_ac
extends C04084_aiu {
    public static final C02797_aCO baU = new C02797_aCO();
    private static final DecimalFormat bJl = new DecimalFormat("#,###.##");
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C06525_ac() {
        super("PowerOrbStatus", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.1f, 0.1f, 196.0f, 75.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C04320_anR.N05491_a n05491_a = C04083_ait.bhs.aQJ();
        if (event instanceof C05206_fC && this.isEnabled()) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            C04319_anQ c04319_anQ = null;
            int n = 0;
            if (bl) {
                c04319_anQ = C04320_anR.bCz.aQK();
                n = C04320_anR.bCz.getSeconds();
            } else if (n05491_a != null) {
                c04319_anQ = n05491_a.aQK();
                n = n05491_a.getSeconds();
            }
            if (c04319_anQ == null) {
                return;
            }
            String string = String.format(Locale.ROOT, "\u00a7e%ss", n);
            int n2 = 1;
            int n3 = 9;
            int n4 = n3 * 3;
            int n5 = n4 + n3;
            int n6 = C04083_ait.bhf.aEy();
            double d2 = (double)n6 * c04319_anQ.getHealthRegen();
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            int n7 = 0;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(c04319_anQ.getResourceLocation());
            C05125_db.iY.b(0, 0, 0.0f, 0.0f, n4, n4, n4, n4);
            C06920_aF.glPopMatrix();
            if (c04083_ait.powerOrbDetailedMode.isTrue()) {
                int n8;
                LinkedList<String> linkedList = new LinkedList<String>();
                if (d2 > 0.0) {
                    linkedList.add(String.format(Locale.ROOT, "\u00a7c+%s \u2764/s", C06525_ac.af(d2)));
                }
                if (c04319_anQ.getManaRegen() > 0.0) {
                    n8 = C04083_ait.bhf.aEw();
                    double d3 = (double)n8 / 50.0;
                    d3 += d3 * c04319_anQ.getManaRegen();
                    linkedList.add(String.format(Locale.ROOT, "\u00a7b+%s \u270e/s", C06525_ac.af(d3)));
                }
                linkedList.addAll(c04319_anQ.getDisplayLines());
                n8 = (n3 + n2) * linkedList.size();
                if (!c04319_anQ.isFlare()) {
                    this.drawString(string, Math.round((float)n4 / 2.0f - (float)this.cq(string) / 2.0f), n4, n7);
                }
                int n9 = Math.round((float)n5 / 2.0f - (float)n8 / 2.0f);
                for (int i = 0; i < linkedList.size(); ++i) {
                    this.drawString((String)linkedList.get(i), n4 + 3, n9 + i * (n3 + n2), ++n7);
                }
            } else if (!c04319_anQ.isFlare()) {
                this.drawString(string, n4, Math.round((float)n4 / 2.0f - (float)n3 / 2.0f), n7);
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showPowerOrbStatus.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showPowerOrbStatus.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Power Orb Status", new Object[0]);
    }

    public static String af(double d2) {
        return bJl.format(d2);
    }

    private void drawString(String string, int n, int n2, int n3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.bFZ[n3], (float)n, (float)n2, string, c04083_ait.fancyFont.isTrue(), baU);
    }

    private int cq(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            return C05125_db.badlionFontRenderer.a(string, 12.0f, C07056_h.N08647_a.TEXT);
        }
        return C05125_db.minecraft.UP().cq(string);
    }
}

