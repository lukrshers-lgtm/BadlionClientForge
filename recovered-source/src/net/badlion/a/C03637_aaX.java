/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02663_Zo;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03638_aaY;
import net.badlion.a.C03639_aaZ;
import net.badlion.a.C03693_aba;
import net.badlion.a.C03694_abb;
import net.badlion.a.C03695_abc;
import net.badlion.a.C03696_abd;
import net.badlion.a.C03697_abe;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04493_aqf;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.crosshair.C06776_b;
import net.badlion.clientcommon.util.C06891_F;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@C02754_aBY(bpX="3.7")
public class C03637_aaX
extends C02615_Yt {
    private static final boolean aUx = C05125_db.getInstance().fr().is1_17AndUp();
    private static final N04709_b aUy = new N04709_b();
    public static N04710_c aUz = null;
    public static N04708_a aUA;
    @C02746_aBQ
    private final MutableInt hotbarScale = new MutableInt(0);
    @C02746_aBQ
    private final MutableDouble hotbarBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableInt crosshairScale = new MutableInt(0);
    @C02746_aBQ
    private final MutableDouble crosshairBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableInt inventoryScale = new MutableInt(0);
    @C02746_aBQ
    private final MutableDouble inventoryBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableInt miscInventoryScale = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableDouble miscInventoryBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableInt chestScale = new MutableInt(0);
    @C02746_aBQ
    private final MutableDouble chestBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableInt craftingTableScale = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableDouble craftingTableBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableInt miscContainerScale = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableDouble miscContainerBonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    @Deprecated
    private final boolean migrated = false;
    @C02746_aBQ
    private boolean firstTime = true;

    public C03637_aaX() {
        super(C01883_LC.cW("GUI"), C01883_LC.cW("Allows you to change scale of GUI components"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(96, 95);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        super.init();
        if (this.firstTime) {
            this.setDefaultValues();
            this.firstTime = false;
        }
    }

    @Override
    public void reset() {
        this.hotbarBonusScaling.setValue(0.0);
        this.crosshairBonusScaling.setValue(0.0);
        this.inventoryBonusScaling.setValue(0.0);
        this.chestBonusScaling.setValue(0.0);
        this.craftingTableBonusScaling.setValue(0.0);
        this.miscInventoryBonusScaling.setValue(0.0);
        this.miscContainerBonusScaling.setValue(0.0);
        this.setDefaultValues();
        super.reset();
    }

    private void setDefaultValues() {
        int n = C05125_db.minecraft.getGameSettings().ahp();
        if (n < 0 || n > 3) {
            n = 3;
        }
        this.hotbarScale.setValue(n);
        this.crosshairScale.setValue(n);
        this.inventoryScale.setValue(n);
        this.chestScale.setValue(n);
        this.miscInventoryScale.setValue(n);
        this.miscContainerScale.setValue(n);
        this.craftingTableScale.setValue(n);
    }

    private C06776_b ed(int n) {
        return C06776_b.values()[n];
    }

    private int c(C06776_b c06776_b) {
        return c06776_b.ordinal();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02663_Zo(C01883_LC.b("Hotbar Scale", new Object[0]), this.hotbarBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.hotbarScale.getValue())).N(new C03638_aaY(this)), new C02663_Zo(C01883_LC.b("Vanilla Crosshair Scale", new Object[0]), this.crosshairBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.crosshairScale.getValue())).N(new C03639_aaZ(this)), new C02663_Zo(C01883_LC.b("Inventory Scale", new Object[0]), this.inventoryBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.inventoryScale.getValue())).N(new C03693_aba(this)), new C02663_Zo(C01883_LC.b("Misc. Inventory Scale", new Object[0]), this.miscInventoryBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.miscInventoryScale.getValue())).N(new C03694_abb(this)), new C02663_Zo(C01883_LC.b("Chest Scale", new Object[0]), this.chestBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.chestScale.getValue())).N(new C03695_abc(this)), new C02663_Zo(C01883_LC.b("Crafting Table Scale", new Object[0]), this.craftingTableBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.craftingTableScale.getValue())).N(new C03696_abd(this)), new C02663_Zo(C01883_LC.b("Misc. Container Scale", new Object[0]), this.miscContainerBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.miscContainerScale.getValue())).N(new C03697_abe(this)));
        return c02585_YP.r(this);
    }

    public int aqf() {
        return this.hotbarScale.intValue();
    }

    public double aqg() {
        return this.hotbarBonusScaling.doubleValue();
    }

    public int aqh() {
        return this.crosshairScale.intValue();
    }

    public double aqi() {
        return this.crosshairBonusScaling.doubleValue();
    }

    public int aqj() {
        return this.inventoryScale.intValue();
    }

    public double aqk() {
        return this.inventoryBonusScaling.doubleValue();
    }

    public int aql() {
        return this.chestScale.intValue();
    }

    public double aqm() {
        return this.chestBonusScaling.doubleValue();
    }

    public int aqn() {
        return this.craftingTableScale.intValue();
    }

    public double aqo() {
        return this.craftingTableBonusScaling.doubleValue();
    }

    public int aqp() {
        return this.miscInventoryScale.intValue();
    }

    public double aqq() {
        return this.miscInventoryBonusScaling.doubleValue();
    }

    public int aqr() {
        return this.miscContainerScale.intValue();
    }

    public double aqs() {
        return this.miscContainerBonusScaling.doubleValue();
    }

    public void bf(int n, int n2) {
        int n3 = C06891_F.ig(this.aqp());
        float f2 = (float)C05125_db.minecraft.UI() / (float)n;
        int n4 = (n - 320) / 2 * n3;
        int n5 = (n2 - 240) / 2 * n3;
        int n6 = 320 * n3;
        int n7 = 240 * n3;
        n4 = (int)((float)n4 * f2);
        n5 = (int)((float)n5 * f2);
        n6 = (int)((float)n6 * f2);
        n7 = (int)((float)n7 * f2);
        C05125_db.iW.viewport(n4 /= n3, n5 /= n3, n6 /= n3, n7 /= n3);
    }

    public static boolean a(N04710_c n04710_c) {
        N04709_b n04709_b = C03637_aaX.d(n04710_c);
        boolean bl = C03637_aaX.b(n04709_b);
        if (!bl) {
            return false;
        }
        aUz = n04710_c;
        C03637_aaX.a(n04709_b);
        return true;
    }

    public static void a(N04709_b n04709_b) {
        if (aUx) {
            aUA.c(n04709_b);
        } else {
            C06891_F c06891_F = new C06891_F(n04709_b.aUD, n04709_b.scale);
            C05125_db.iW.matrixMode(5889);
            C05125_db.iW.aes();
            C05125_db.iW.c(0.0, (int)c06891_F.bAH(), (int)c06891_F.bAG(), 0.0, 1000.0, 3000.0);
            C05125_db.iW.matrixMode(5888);
            C05125_db.iW.aes();
            C05125_db.iW.s(0.0f, 0.0f, -2000.0f);
        }
    }

    public static void eG(boolean bl) {
        if (!bl) {
            return;
        }
        aUz = null;
        if (aUx) {
            aUA.adK();
        } else {
            C05125_db.iW.matrixMode(5889);
            C05125_db.iW.aes();
            C05125_db.iW.c(0.0, C07027_cb.bCW(), C07027_cb.bCY(), 0.0, 1000.0, 3000.0);
            C05125_db.iW.matrixMode(5888);
            C05125_db.iW.aes();
            C05125_db.iW.s(0.0f, 0.0f, -2000.0f);
        }
    }

    public static int b(N04710_c n04710_c) {
        int n;
        int n2;
        N04709_b n04709_b = C03637_aaX.d(n04710_c);
        double d2 = n04709_b.aUD;
        int n3 = n04709_b.scale;
        if (n3 == 0) {
            n3 = C06891_F.ig(n3);
        }
        double d3 = (double)(n2 = C05125_db.minecraft.UI()) / (double)n3 > (double)(n = (int)((double)n2 / (double)n3)) ? (double)(n + 1) : (double)n;
        return (int)(d3 - (double)((int)(d3 * d2)));
    }

    public static int c(N04710_c n04710_c) {
        int n;
        int n2;
        N04709_b n04709_b = C03637_aaX.d(n04710_c);
        double d2 = n04709_b.aUD;
        int n3 = n04709_b.scale;
        if (n3 == 0) {
            n3 = C06891_F.ig(n3);
        }
        double d3 = (double)(n2 = C05125_db.minecraft.UJ()) / (double)n3 > (double)(n = (int)((double)n2 / (double)n3)) ? (double)(n + 1) : (double)n;
        return (int)(d3 - (double)((int)(d3 * d2)));
    }

    public static N04709_b d(N04710_c n04710_c) {
        int n;
        C03637_aaX c03637_aaX = C05125_db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        double d2 = 0.0;
        int n2 = n = C05125_db.minecraft.getGameSettings().ahp();
        N04709_b n04709_b = aUy;
        if (!c03637_aaX.isEnabled() || !C04493_aqf.bNw && C04083_ait.bib.aVV() && n04710_c != N04710_c.HOTBAR && n04710_c != N04710_c.CROSSHAIR) {
            n04709_b.aUD = d2;
            n04709_b.scale = n;
            return n04709_b;
        }
        switch (n04710_c) {
            case CHEST: {
                d2 = c03637_aaX.aqm();
                n2 = c03637_aaX.aql();
                break;
            }
            case CROSSHAIR: {
                d2 = c03637_aaX.aqi();
                n2 = c03637_aaX.aqh();
                break;
            }
            case INVENTORY: {
                d2 = c03637_aaX.aqk();
                n2 = c03637_aaX.aqj();
                break;
            }
            case CRAFTING_TABLE: {
                d2 = c03637_aaX.aqo();
                n2 = c03637_aaX.aqn();
                break;
            }
            case HOTBAR: {
                d2 = c03637_aaX.aqg();
                n2 = c03637_aaX.aqf();
                break;
            }
            case MISC_INVENTORY: {
                d2 = c03637_aaX.aqq();
                n2 = c03637_aaX.aqp();
                break;
            }
            case MISC_CONTAINER: {
                d2 = c03637_aaX.aqs();
                n2 = c03637_aaX.aqr();
            }
        }
        n04709_b.aUD = d2;
        n04709_b.scale = n2;
        return n04709_b;
    }

    public static int ee(int n) {
        C03637_aaX c03637_aaX = C05125_db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (!c03637_aaX.isEnabled() || aUz == null) {
            return n;
        }
        return C03637_aaX.b(aUz);
    }

    public static int ef(int n) {
        C03637_aaX c03637_aaX = C05125_db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (!c03637_aaX.isEnabled() || aUz == null) {
            return n;
        }
        return C03637_aaX.c(aUz);
    }

    public static boolean e(N04710_c n04710_c) {
        return C03637_aaX.b(C03637_aaX.d(n04710_c));
    }

    public static boolean b(N04709_b n04709_b) {
        return n04709_b.aUD != 0.0 || n04709_b.scale != C05125_db.minecraft.getGameSettings().ahp();
    }

    static /* synthetic */ int a(C03637_aaX c03637_aaX, C06776_b c06776_b) {
        return c03637_aaX.c(c06776_b);
    }

    static /* synthetic */ MutableInt a(C03637_aaX c03637_aaX) {
        return c03637_aaX.hotbarScale;
    }

    static /* synthetic */ MutableInt b(C03637_aaX c03637_aaX) {
        return c03637_aaX.crosshairScale;
    }

    static /* synthetic */ MutableInt c(C03637_aaX c03637_aaX) {
        return c03637_aaX.inventoryScale;
    }

    static /* synthetic */ MutableInt d(C03637_aaX c03637_aaX) {
        return c03637_aaX.miscInventoryScale;
    }

    static /* synthetic */ MutableInt e(C03637_aaX c03637_aaX) {
        return c03637_aaX.chestScale;
    }

    static /* synthetic */ MutableInt f(C03637_aaX c03637_aaX) {
        return c03637_aaX.craftingTableScale;
    }

    static /* synthetic */ MutableInt g(C03637_aaX c03637_aaX) {
        return c03637_aaX.miscContainerScale;
    }

    public static final class N04709_b {
        public double aUD;
        public int scale;
    }

    public static interface N04708_a {
        public void c(N04709_b var1);

        public void adK();
    }

    public static enum N04710_c {
        CHEST,
        CROSSHAIR,
        CRAFTING_TABLE,
        INVENTORY,
        MISC_INVENTORY,
        MISC_CONTAINER,
        HOTBAR;

    }
}

