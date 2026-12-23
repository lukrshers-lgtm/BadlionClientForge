/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04682_auI;
import net.badlion.a.C04683_auJ;
import net.badlion.a.C04684_auK;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04692_auS;
import net.badlion.a.C04693_auT;
import net.badlion.a.C04694_auU;
import net.badlion.a.C04695_auV;
import net.badlion.a.C04696_auW;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;

public class C04681_auH
extends C06637_aO<C04696_auW> {
    private static final int cib = 20;
    private static final int cic = 60;
    private static final int cid = 96;
    private static final String cie = "{id:\"minecraft:splash_potion\",Count:1b,tag:{Potion:\"minecraft:strong_healing\"},Damage:0s}";
    @C02746_aBQ
    int childCounter;
    @C02746_aBQ
    private C05112_dO graphicModeSettings = new C05112_dO();

    public C04681_auH() {
        super(C01883_LC.cW("Item Counter"), C01883_LC.cW("Count how many items you have in your inventory"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(78, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931240-ItemCounter-Mod");
        this.names.add("Potion Counter");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        if (this.childMods.isEmpty()) {
            this.biJ();
            for (C06681_bF c06681_bF : this.childMods) {
                c06681_bF.init();
                c06681_bF.getDisableInF3().ao(this.getDisableInF3());
            }
        }
        super.init();
    }

    @Override
    public void reset() {
        this.graphicModeSettings = C05125_db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        this.childCounter = 0;
        for (C06681_bF c06681_bF : this.childMods) {
            this.a((C04696_auW)c06681_bF);
        }
        this.childMods.clear();
        this.biJ();
        for (C06681_bF c06681_bF : this.childMods) {
            c06681_bF.init();
            c06681_bF.getDisableInF3().ao(this.getDisableInF3());
        }
        super.reset();
    }

    public List<C04696_auW> biI() {
        ArrayList<C04696_auW> arrayList = new ArrayList<C04696_auW>();
        for (C04696_auW c04696_auW : this.childMods) {
            if (c04696_auW.biN().isTrue() && c04696_auW.biO() || !c04696_auW.isEnabled()) continue;
            arrayList.add(c04696_auW);
        }
        return arrayList;
    }

    public void gF(boolean bl) {
        C05203_f c05203_f = this.box;
        if (c05203_f == null) {
            return;
        }
        C05521_l c05521_l = c05203_f.getQuadrant();
        List<C04696_auW> list = this.biI();
        float f2 = c05203_f.getXPercentage();
        float f3 = c05203_f.getYPercentage();
        boolean bl2 = false;
        float f4 = 0.0f;
        float f5 = 0.0f;
        if (bl && !list.isEmpty() || list.size() > 1) {
            C04696_auW c04696_auW = list.get(0);
            f4 = c04696_auW.getHeight();
            f5 = c04696_auW.getWidth() * list.size();
            bl2 = true;
        }
        this.updateBox();
        if (this.box == null) {
            return;
        }
        c05203_f = this.box;
        c05203_f.setPosition(c05521_l, f2, f3);
        if (bl2) {
            c05203_f.setSize(f5, f4);
        }
    }

    @Override
    public C05309_h createDefaultBox() {
        if (!this.isEnabled()) {
            return null;
        }
        List<C04696_auW> list = this.biI();
        ArrayList<C05362_i> arrayList = new ArrayList<C05362_i>();
        float f2 = 1.0f / (float)list.size();
        float f3 = 0.0f;
        for (C06681_bF c06681_bF : list) {
            C05362_i c05362_i = new C05362_i(f3, 0.0f, f2, 1.0f);
            c05362_i.setIdentifier(c06681_bF.getBoxId());
            arrayList.add(c05362_i);
            c06681_bF.g(c05362_i);
            f3 += f2;
        }
        C05309_h c05309_h = new C05309_h(arrayList, C05521_l.BOTTOM_CENTER, 0.90625f, 1.0f, 60 * list.size(), 96.0f, 1920, 1080);
        c05309_h.setIdentifier(this.getBoxId());
        c05309_h.setEditable(false);
        return c05309_h;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        c02587_YR.a(C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C04683_auJ(this)), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C04682_auI(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo(), mutableBoolean -> {
            for (C04696_auW c04696_auW : this.childMods) {
                c04696_auW.getGraphicModeSettings().jo().setValue(mutableBoolean.getValue());
            }
        }));
        c02587_YR2.a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoM(), new C02668_Zt(C01883_LC.b("Text", new Object[0]), this.graphicModeSettings.ji()), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoM());
        C01565_FC c01565_FC = new C01565_FC(this, f2, this.childMods, new C04684_auK(this), new C04685_auL(this));
        c01565_FC.E(new C04692_auS(this));
        c02585_YP.fg(C01883_LC.b("Edit Items", new Object[0])).K(c01565_FC).K((C06310_zu<?>)((C01312_AO)new C01312_AO(C01883_LC.b("Add Item Counter", new Object[0])).bT("mod-option-button")).f(new C04693_auT(this)));
        c02585_YP.a(C02580_YK.ADVANCED).a(C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C04695_auV(this)), new C02657_Zi(C01883_LC.b("Lock Counters", new Object[0]), this.locked, new C04694_auU(this)));
        return c02585_YP.r(this);
    }

    private void a(C04696_auW c04696_auW) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        c02608_Ym.forceRemove(c04696_auW);
        if (!this.isLocked()) {
            c02608_Ym.unregisterBox(c04696_auW.mz());
            c02608_Ym.removeBox(c04696_auW.mz());
        }
    }

    private void biJ() {
        C02444_Vh c02444_Vh = C05125_db.getInstance().fr().is1_12AndUp() ? C05125_db.minecraft.UX().dQ(cie) : C05125_db.minecraft.UX().a(C02449_Vm.POTION, 1, 16421);
        this.childMods.add(new C04696_auW(C05125_db.minecraft.UX().b(C02449_Vm.ARROW)));
        this.childMods.add(new C04696_auW(c02444_Vh));
        this.childMods.add(new C04696_auW(C05125_db.minecraft.UX().b(C02449_Vm.GOLDEN_APPLE)));
    }

    private void biK() {
        if (this.childMods.size() >= 20) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Item Counter", new Object[0])).lN(C01883_LC.b("Max Number of counters reached!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        C04696_auW c04696_auW = new C04696_auW(C05125_db.minecraft.UX().b(C02382_UY.STONE));
        if (this.locked.isFalse()) {
            C04991_b c04991_b;
            if (this.childMods.isEmpty()) {
                c04991_b = new C04991_b(C05521_l.BOTTOM_RIGHT, 0.5f, 1.0f, 60.0f, 96.0f, 1920, 1080);
            } else {
                C04696_auW c04696_auW2 = (C04696_auW)this.childMods.get(this.childMods.size() - 1);
                float f2 = Math.min(c04696_auW2.getX() + c04696_auW2.getWidth(), C05125_db.minecraft.UI() - c04696_auW2.getWidth());
                float f3 = Math.min(c04696_auW2.getY(), C05125_db.minecraft.UJ() - c04696_auW2.getHeight());
                C05521_l c05521_l = C05521_l.fromDisplay(f2, f3);
                c04991_b = new C04991_b(c05521_l, c05521_l.getRelativeX(f2, c04696_auW2.getWidth()), c05521_l.getRelativeY(f3, c04696_auW2.getHeight()), c04696_auW2.getWidth(), c04696_auW2.getHeight(), C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
            }
            c04696_auW.g(c04991_b);
            this.addChild(c04696_auW);
            c04991_b.setIdentifier(c04696_auW.getBoxId());
            c04696_auW.setEnabled(this.isEnabled());
        } else {
            this.addChild(c04696_auW);
            this.gF(false);
        }
        ((C04696_auW)this.childMods.getLast()).getGraphicModeSettings().jo().setValue(this.graphicModeSettings.jo().getValue());
        this.refreshSettingsPage();
    }

    public C05112_dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    static /* synthetic */ C05112_dO a(C04681_auH c04681_auH) {
        return c04681_auH.graphicModeSettings;
    }

    static /* synthetic */ LinkedList b(C04681_auH c04681_auH) {
        return c04681_auH.childMods;
    }

    static /* synthetic */ void a(C04681_auH c04681_auH, C04696_auW c04696_auW) {
        c04681_auH.a(c04696_auW);
    }

    static /* synthetic */ LinkedList c(C04681_auH c04681_auH) {
        return c04681_auH.childMods;
    }

    static /* synthetic */ void d(C04681_auH c04681_auH) {
        c04681_auH.biK();
    }

    static /* synthetic */ LinkedList e(C04681_auH c04681_auH) {
        return c04681_auH.childMods;
    }
}

