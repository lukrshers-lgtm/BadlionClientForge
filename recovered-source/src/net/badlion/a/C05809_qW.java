/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01697_Hc;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05285_gc;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05670_nq;
import net.badlion.a.C05703_oW;
import net.badlion.a.C05852_rM;
import net.badlion.a.C05855_rP;
import net.badlion.a.C05873_rh;
import net.badlion.a.C05890_ry;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C05809_qW
extends C06223_yM {
    protected final String ED;

    public C05809_qW(String string) {
        this.aM(true);
        this.ED = string;
    }

    protected Collection<C06310_zu<?>> au(boolean bl) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        return Arrays.asList(((C06309_zt)new C06309_zt().bT("profile-menu-line" + (bl ? "-side" : ""))).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("New Profile", new Object[0])).f(() -> {
            C05125_db.getInstance().getModProfileManager().aoc();
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05809_qW.rb());
            c06223_yM.b(this.zH());
        })).bT("profile-menu-button" + (bl ? "-side" : "")), ((C01312_AO)new C01312_AO(C01883_LC.b("Presets", new Object[0])).f(() -> {
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05890_ry.class, true);
            c06223_yM.g(C05809_qW.rb());
        })).bT("profile-menu-button" + (bl ? "-side" : "")), ((C01312_AO)new C01312_AO(C01883_LC.b("Search", new Object[0])).f(() -> {
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05852_rM.class, true);
            c06223_yM.g(C05809_qW.rb());
        })).bT("profile-menu-button" + (bl ? "-side" : "")), ((C01312_AO)new C01312_AO(C01883_LC.b("Uploaded", new Object[0])).f(() -> {
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05855_rP.class, true);
            c06223_yM.g(C05809_qW.rb());
        })).bT("profile-menu-button" + (bl ? "-side" : "")), ((C01312_AO)new C01312_AO(C01883_LC.b("Open Folder", new Object[0])).f(() -> C05125_db.minecraft.k(C05125_db.getInstance().getModProfileManager().aop()))).bT("profile-menu-button" + (bl ? "-side" : ""))}), ((C06309_zt)new C06309_zt().bT("profile-menu-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Default Mod Mode", new Object[0])).bT("profile-menu-text"), ((C06309_zt)new C06309_zt().bT("profile-menu-select-button-container")).d(new C06310_zu[]{((C01729_IH)new C01729_IH(C01883_LC.b("Graphics", new Object[0])).s(() -> c02608_Ym.getDefaultModMode() == C05284_gb.GRAPHICS).f(() -> c02608_Ym.setDefaultModMode(C05284_gb.GRAPHICS))).bT("profile-menu-select-button"), ((C01729_IH)new C01729_IH(C01883_LC.b("Text", new Object[0])).s(() -> c02608_Ym.getDefaultModMode() == C05284_gb.TEXT).f(() -> c02608_Ym.setDefaultModMode(C05284_gb.TEXT))).bT("profile-menu-select-button")})}), ((C06309_zt)new C06309_zt().bT("profile-menu-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Hide Mods in F3", new Object[0])).bT("profile-menu-text"), new C01346_Aw(c02608_Ym.getHideModsInF3()).bT("profile-menu-switch")}), this.a(c02608_Ym));
    }

    protected final Collection<C06285_zV.N07683_a> vJ() {
        return this.bo(null);
    }

    protected Collection<C06285_zV.N07683_a> bo(String string) {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
        for (C02572_YC c02572_YC : c02573_YD.wa()) {
            arrayList.add(new C06285_zV.N07683_a(c02572_YC.getName(), this.a(c02572_YC, string)));
        }
        return arrayList;
    }

    protected C01697_Hc<?> a(C02572_YC c02572_YC, String string) {
        C05125_db.getInstance().getModProfileManager().n(c02572_YC);
        C01697_Hc c01697_Hc = new C01697_Hc(c02572_YC);
        if (string != null) {
            c01697_Hc.bT(string);
        }
        return c01697_Hc;
    }

    public C06310_zu<?> a(C02608_Ym c02608_Ym) {
        C05184_eh c05184_eh = c02608_Ym.getTextModeSettings();
        C05112_dO c05112_dO = c02608_Ym.getGraphicModeSettings();
        return ((C06309_zt)new C06309_zt().bT("profile-menu-settings-container")).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().c("profile-menu-settings-sub-container", this.ED + "-sub-container")).bT("profile-menu-settings-sub-container-first")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("profile-menu-settings-sub-container-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Mode", new Object[0])).c("profile-menu-text", this.ED + "-label")}), ((C06309_zt)new C06309_zt().bT("profile-menu-settings-sub-container-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Shadow", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05184_eh.jp(), mutableBoolean -> C05125_db.jn.clearCache()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Badlion Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05184_eh.iG()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Vanilla Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05184_eh.jq(), mutableBoolean -> C05125_db.jn.clearCache()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
            c05184_eh.jQ().setEnabled((boolean)bl);
            return bl;
        }), c05184_eh.jQ().isEnabled()).bT("profile-menu-checkbox"), new C01322_AY(c05184_eh.jQ()).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Prefix", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01322_AY(c05184_eh.jJ()).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Prefix Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
            c05184_eh.jj().setEnabled((boolean)bl);
            return bl;
        }), c05184_eh.jj().isEnabled()).bT("profile-menu-checkbox"), new C01322_AY(c05184_eh.jj()).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Value", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01322_AY(c05184_eh.jK()).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01508_Dz<C05285_gc>(c05184_eh.jO().getValue(), C05285_gc.values(), c05285_gc -> c05184_eh.jO().setValue((C05285_gc)((Object)c05285_gc)), c05285_gc -> c05285_gc.getExampleString()).bT("profile-menu-dropdown")})})}), ((C01325_Ab)new C01325_Ab().c("profile-menu-settings-sub-container", this.ED + "-sub-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("profile-menu-settings-sub-container-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Graphics", new Object[0])).c("profile-menu-text", this.ED + "-label")}), ((C06309_zt)new C06309_zt().bT("profile-menu-settings-sub-container-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Shadow", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05112_dO.jp(), mutableBoolean -> C05125_db.jn.clearCache()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Badlion Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05112_dO.iG()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Vanilla Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01346_Aw(c05112_dO.jq(), mutableBoolean -> C05125_db.jn.clearCache()).bT("profile-menu-switch")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Background", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01322_AY(c05112_dO.jg(), true, true, true).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line", this.ED + "-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01322_AY(c05112_dO.ji()).bT("profile-menu-color-picker")}), ((C06309_zt)new C06309_zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
            c05112_dO.jj().setEnabled((boolean)bl);
            return bl;
        }), c05112_dO.jj().isEnabled()).bT("profile-menu-checkbox"), new C01322_AY(c05112_dO.jj()).bT("profile-menu-color-picker")})})})});
    }

    public static Class<? extends C05809_qW> rb() {
        if (C05125_db.minecraft.kA() != null) {
            if (C04083_ait.aDA()) {
                return C05703_oW.class;
            }
            C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
            if (c05657_nd != null) {
                return c05657_nd == C05657_nd.CENTER ? C05670_nq.class : C05873_rh.class;
            }
        }
        return C05670_nq.class;
    }

    public void sF() {
    }
}

