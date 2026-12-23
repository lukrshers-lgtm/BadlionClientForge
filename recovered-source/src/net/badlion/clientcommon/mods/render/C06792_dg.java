/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Map;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02498_Wi;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05174_eX;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06792_dg
extends C02615_Yt
implements C02616_Yu {
    public static boolean ceQ = false;
    @C02746_aBQ
    @Deprecated
    private C06604_I.N08123_e textColor = C06604_I.N08123_e.WHITE;
    @C02746_aBQ
    private C02797_aCO tagTextColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableBoolean dynamicMode = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private MutableBoolean allowModApi = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean roundedCorners = new MutableBoolean();
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.4")
    private MutableBoolean showBackgroundColor = new MutableBoolean(true);
    private transient int ceR;
    private transient long ceS;
    private transient boolean ceT;
    private transient HashSet<Integer> ceU = new HashSet();
    private final transient C02797_aCO ceV = new C02797_aCO(-5636096);
    private final transient C02797_aCO ceW = new C02797_aCO(-43691);
    private final transient C02797_aCO ceX = new C02797_aCO(-171);
    private final transient C02797_aCO ceY = new C02797_aCO(-11141291);
    private transient int ceZ = 0;

    public C06792_dg() {
        super(C01883_LC.cW("TNT Time"), C01883_LC.cW("Shows the remaining time before tnt detonates."), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(100, 100);
        this.names.add("Hypixel");
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.ENTITY_DEATH);
    }

    @Override
    public void reset() {
        this.tagTextColor.setColor(-1);
        this.tagTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.dynamicMode.setValue(false);
        this.allowModApi.setValue(true);
        this.roundedCorners.setValue(false);
        this.showBackgroundColor.setTrue();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        Map<String, Map<C06310_zu<?>, String>> map = super.getSettings(c01739_IR, f2);
        Map<C06310_zu<?>, String> map2 = C02615_Yt.addOrSetCategory(map, C02580_YK.GENERAL);
        String string = C01883_LC.b("Text Color", new Object[0]);
        map2.put(new C01570_FH(f2, string, new C01322_AY(this.tagTextColor)), string);
        String string2 = C01883_LC.b("Dynamic Color", new Object[0]);
        map2.put(new C01570_FH(f2, string2, new C01346_Aw(this.dynamicMode)), string2);
        String string3 = C01883_LC.b("Allow Mod API", new Object[0]);
        String string4 = C01883_LC.b("Allow for other servers to hook into this mod to make it more accurate.", new Object[0]);
        map2.put(new C01570_FH(f2, string3, string4, this, "allowModApi", new C01346_Aw(this.allowModApi)), string3);
        String string5 = C01883_LC.b("Rounded Corners", new Object[0]);
        map2.put(new C01570_FH(f2, string5, new C01346_Aw(this.roundedCorners)), string5);
        String string6 = C01883_LC.b("Show Background", new Object[0]);
        map2.put(new C01570_FH(f2, string6, C01883_LC.b("If this is turned off, no background is rendered,{0}otherwise the setting in nametags mod (if enabled){0}is used.", "\n"), new C01346_Aw(this.showBackgroundColor)), string6);
        return map;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            this.KO();
        } else if (event instanceof C05228_fY) {
            this.tagTextColor.awr();
            try {
                ceQ = true;
                this.dw(C05125_db.minecraft.US().akf());
            }
            finally {
                ceQ = false;
            }
        } else if (event instanceof C05174_eX) {
            C05174_eX c05174_eX = (C05174_eX)event;
            int n = c05174_eX.kw().WC();
            this.ceU.remove(n);
        }
        super.onEvent(event);
    }

    private void KO() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            C02444_Vh c02444_Vh = c02374_UQ.YM();
            if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null) {
                return;
            }
            if (!c02444_Vh.aaH()) {
                return;
            }
            String string = c02444_Vh.getDisplayName();
            if (string.contains("Superboom TNT") && this.ceT) {
                if (c02444_Vh.getStackSize() != this.ceR) {
                    this.ceT = false;
                    this.ceS = System.currentTimeMillis();
                } else {
                    this.ceR = c02444_Vh.getStackSize();
                }
            }
        }
        if (this.ceS > 250L) {
            this.ceT = true;
        }
    }

    private void dw(float f2) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
            if (c02367_UJ.XB() == -1) continue;
            if (c02367_UJ.XB() == 80 && !this.ceT) {
                this.ceU.add(c02367_UJ.WC());
            }
            C02797_aCO c02797_aCO = this.bD(c02367_UJ.XB(), c02367_UJ.WC());
            String string = this.O((float)(c02367_UJ.XB() + this.getOffset(c02367_UJ.WC())) / 20.0f);
            if (C05125_db.kG.a(null) && !this.roundedCorners.getValue().booleanValue()) {
                double d2 = C05125_db.minecraft.getRenderManager().act();
                double d3 = C05125_db.minecraft.getRenderManager().acu();
                double d4 = C05125_db.minecraft.getRenderManager().acv();
                double d5 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
                double d6 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2;
                double d7 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
                if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
                    d6 += 0.5;
                }
                C05125_db.kG.a(c02367_UJ.WM(), c02367_UJ.XJ().aBu, C06942_ab.mp(string), d5 - d2, d6 - d3 + (double)c02367_UJ.getHeight(), d7 - d4, c02797_aCO.brd(), false, this.tagTextColor.brk());
                continue;
            }
            C06920_aF.glPushMatrix();
            C02498_Wi.k(c02367_UJ);
            int n = C05125_db.minecraft.getRenderManager().i(c02367_UJ);
            C02797_aCO c02797_aCO2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic();
            if (this.showBackgroundColor.isFalse()) {
                c02797_aCO2 = C02797_aCO.csr;
            }
            C02498_Wi.a(C06942_ab.mp(string), 0, 0, false, c02797_aCO.brd(), c02797_aCO.brd(), n, this.roundedCorners.isTrue() ? 1.0f : 0.0f, false, c02797_aCO2);
            C06920_aF.glPopMatrix();
        }
    }

    private C02797_aCO bD(int n, int n2) {
        if (this.dynamicMode.isFalse()) {
            return this.tagTextColor;
        }
        if (n < 10) {
            return this.ceV;
        }
        int n3 = 80 + this.getOffset(n2);
        double d2 = (double)n / (double)n3;
        if (d2 < 0.33) {
            return this.ceW;
        }
        if (d2 < 0.66) {
            return this.ceX;
        }
        return this.ceY;
    }

    private int getOffset(int n) {
        C03255_aKw.N04287_b n04287_b;
        if (this.ceZ != 0) {
            return this.ceZ;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        if (c02374_UQ != null && c03255_aKw.atB() && (n04287_b = c03255_aKw.bEc()) != null) {
            if (n04287_b.bEl() != null) {
                if (n04287_b.bEl().equalsIgnoreCase("BEDWARS") && !C05125_db.getInstance().fr().is1_8AndUp()) {
                    return -29;
                }
                if (n04287_b.bEl().equalsIgnoreCase("SKYBLOCK") && this.ceU.contains(n)) {
                    return -38;
                }
            }
            if (n04287_b.getMode() != null && n04287_b.getMode().equalsIgnoreCase("PVP_CTW")) {
                return -38;
            }
        }
        return 0;
    }

    private String O(double d2) {
        long l = (int)Math.round(d2 * 100.0);
        long l2 = l % 100L;
        if (l2 == 0L) {
            return l / 100L + ".00";
        }
        if (l2 % 10L == 0L) {
            return l / 100L + "." + l2;
        }
        StringBuilder stringBuilder = new StringBuilder(l / 100L + ".");
        if (l2 < 10L) {
            stringBuilder.append("0").append(l2);
        } else {
            stringBuilder.append(l2);
        }
        return stringBuilder.toString();
    }

    @Override
    public void h(JsonObject jsonObject) {
        if (this.allowModApi.isTrue()) {
            this.ceZ = jsonObject.get("fuseOffset").getAsInt();
        }
    }

    @Override
    public void anE() {
        this.ceZ = 0;
    }

    public MutableBoolean bgu() {
        return this.showBackgroundColor;
    }

    public static C06792_dg bgv() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getTntTime();
    }
}

