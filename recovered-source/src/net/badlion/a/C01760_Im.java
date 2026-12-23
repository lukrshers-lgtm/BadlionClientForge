/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.util.C07040_co;
import org.jetbrains.annotations.NotNull;

public class C01760_Im
extends C01325_Ab<C01760_Im> {
    private static final C02797_aCO WR = new C02797_aCO(0x660F0F0F);
    private boolean akE;
    @NotNull
    private final C02444_Vh itemStack;
    private C06272_zI WU;
    private boolean Hx;
    private C01316_AS akF;
    private C07040_co<String> akG;
    private C01343_At.N02094_a Yw;

    public C01760_Im(@NotNull C02444_Vh c02444_Vh) {
        this(c02444_Vh, "sba-profile-viewer-item-item");
    }

    public C01760_Im(@NotNull C02444_Vh c02444_Vh, String string) {
        this.itemStack = c02444_Vh;
        this.akE = false;
        if (!c02444_Vh.isEmpty()) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.WU = ((C06272_zI)new C06272_zI(c02444_Vh).bT(string)).bs(true);
            c06310_zuArray[0] = this.WU;
            this.d(c06310_zuArray);
        }
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_SCROLL, C01856_Kc.KEY_PRESS, C01856_Kc.KEY_RELEASE, C01856_Kc.TICK);
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        if (this.akE) {
            return WR;
        }
        return super.d(c05269_gM);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.Yw != null && this.H(n, n2)) {
            this.Yw.onClick();
            return true;
        }
        return false;
    }

    @Override
    public boolean aj(int n) {
        if (this.akF != null && this.akF.Bj() != null) {
            this.akF.Bj().Bz().a(false, true, n);
            return true;
        }
        return super.aj(n);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    @Override
    public boolean d(char c2, int n) {
        if (this.bs(n)) {
            this.Gm();
        }
        return super.d(c2, n);
    }

    @Override
    public boolean e(char c2, int n) {
        if (this.bs(n)) {
            this.Gm();
        }
        return super.e(c2, n);
    }

    private void Gm() {
        if (this.akF != null) {
            this.akF.rE();
            this.x(this.akF);
            this.akF = null;
            this.Bl();
        }
    }

    private boolean bs(int n) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return this.Hx && C04617_asx.isOnSkyblock() && !this.itemStack.isEmpty() && this.itemStack.getStackSize() > 1 && c04083_ait.showItemPriceInfo.isTrue() && c04083_ait.itemStackPriceMode == C06439_K.N07880_a.KEYBIND && c04083_ait.showItemStackPrice.aa(n);
    }

    @Override
    public void tick() {
        Object object;
        List<String> list;
        if (!this.Hx || this.itemStack.isEmpty()) {
            this.Gm();
            return;
        }
        if (this.akF != null) {
            return;
        }
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (betterFramesConfig.getScrollableTooltip().isTrue()) {
            float f2 = C05125_db.minecraft.UJ();
            if (betterFramesConfig.getScrollableSizeLimit().isTrue()) {
                f2 = betterFramesConfig.getScrollableMaxHeight().floatValue() * 25.0f;
            }
            this.akF = new C01316_AS(f2);
        } else {
            this.akF = new C01316_AS();
        }
        if (this.akG == null) {
            list = this.itemStack.dB(false);
        } else {
            object = this.akG.get();
            list = new ArrayList<String>();
            if (object != null) {
                list.addAll(Arrays.asList(((String)object).split("\n")));
            }
        }
        object = C04574_asG.fromLore(list);
        if (object != null) {
            this.akF.a(new C01807_Jg(new C02797_aCO(Integer.MIN_VALUE | ((C04574_asG)((Object)object)).getColorCode().getColor())));
        } else {
            this.akF.a(new C01807_Jg(new C02797_aCO(Integer.MIN_VALUE)));
        }
        this.akF.op().cM(true);
        C04083_ait.bhn.a(this.itemStack, list);
        for (String string : list) {
            this.akF.y(((C01331_Ah)new C01331_Ah(string).bT("sba-profile-viewer-item-lore")).c(this.itemStack));
        }
        C04083_ait.bhn.aHg();
        if (this.akF.getLayer() == 0) {
            this.akF.aH(5);
        }
        this.y(this.akF);
        this.akF.k(this.Hv);
        this.Bl();
    }

    public void cy(boolean bl) {
        this.akE = bl;
    }

    public C01760_Im q(C07040_co<String> c07040_co) {
        this.akG = c07040_co;
        return this;
    }

    public C01760_Im m(C01343_At.N02094_a n02094_a) {
        this.Yw = n02094_a;
        if (!this.AW().contains((Object)C01856_Kc.MOUSE_CLICK)) {
            this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
        }
        return this;
    }

    public C06272_zI BC() {
        return this.WU;
    }
}

