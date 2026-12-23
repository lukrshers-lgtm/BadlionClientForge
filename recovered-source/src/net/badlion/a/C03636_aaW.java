/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02666_Zr;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03636_aaW
extends C02615_Yt {
    private static final float aUh = 70.0f;
    private static final float aUi = 73.0f;
    private static final float aUj = 67.525f;
    private static final float aUk = 83.95f;
    private static final float aUl = 80.3f;
    private static final float aUm = 80.3f;
    private static final float aUn = 10.0f;
    private static final float aUo = 150.0f;
    public static final float aUp = 1.15f;
    public static final float aUq = 0.925f;
    public static final float aUr = 1.1f;
    public static final float aUs = 1.1f;
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean newFov = new MutableBoolean(false);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean dynamicSwiftness = new MutableBoolean(true);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean defaultB = new MutableBoolean(false);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean sprintingB = new MutableBoolean(false);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean swiftnessB = new MutableBoolean(false);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean slownessB = new MutableBoolean(false);
    @Deprecated
    @C02746_aBQ
    private final MutableBoolean flyingB = new MutableBoolean(false);
    @C02746_aBQ
    private float defaultFov = 73.0f;
    @C02746_aBQ
    private float sprinting = 83.95f;
    @C02746_aBQ
    private float swiftness = 80.3f;
    @C02746_aBQ
    private float slowness = 67.525f;
    @C02746_aBQ
    private float flying = 80.3f;
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    private final MutableBoolean dynamicSprint = new MutableBoolean(true);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    private final MutableBoolean dynamicStatusEffect = new MutableBoolean(true);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    private final MutableBoolean dynamicBowFOV = new MutableBoolean(true);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    private N04706_a fovType = N04706_a.VANILLA;
    @C02746_aBQ
    private boolean migrated = false;
    private transient float aUt;
    private transient float aUu = -1.0f;
    private transient float aUv = -1.0f;
    private transient float aUw = -1.0f;

    public C03636_aaW() {
        super(C01883_LC.cW("FOV Changer"), C01883_LC.cW("Change your field of view"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991719-FOV-Changer-Mod");
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        if (!this.migrated) {
            this.fovType = this.newFov.booleanValue() ? N04706_a.SMOOTH : N04706_a.VANILLA;
            this.migrated = true;
        }
        if (this.apW()) {
            this.setDefaultValues();
        }
        super.init();
    }

    @Override
    public void reset() {
        this.fovType = N04706_a.VANILLA;
        this.dynamicSprint.setValue(true);
        this.dynamicStatusEffect.setValue(true);
        this.dynamicBowFOV.setValue(true);
        this.setDefaultValues();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N04706_a>(C01883_LC.b("FOV Changer", new Object[0]), this.fovType, N04706_a.values(), n04706_a -> {
            this.fovType = n04706_a;
        }), new C02666_Zr(C01883_LC.b("Default FOV", new Object[0]), (c01764_Iq, f2) -> {
            this.defaultFov = f2;
        }, this.defaultFov, 10.0f, 150.0f, 0.1f).r(() -> {
            this.defaultFov = C05125_db.minecraft.getGameSettings().ahn();
            this.refreshSettingsPage();
        }), new C02666_Zr(C01883_LC.b("Sprinting FOV", new Object[0]), C01883_LC.b("FOV x {0}", Float.valueOf(1.15f)), (c01764_Iq, f2) -> {
            this.sprinting = f2;
        }, this.sprinting, 10.0f, 150.0f, 0.1f).r(() -> {
            this.sprinting = C05125_db.minecraft.getGameSettings().ahn() * 1.15f;
            this.refreshSettingsPage();
        }), new C02666_Zr(C01883_LC.b("Speed FOV", new Object[0]), C01883_LC.b("FOV x {0}", Float.valueOf(1.1f)), (c01764_Iq, f2) -> {
            this.swiftness = f2;
        }, this.swiftness, 10.0f, 150.0f, 0.1f).r(() -> {
            this.swiftness = C05125_db.minecraft.getGameSettings().ahn() * 1.1f;
            this.refreshSettingsPage();
        }), new C02666_Zr(C01883_LC.b("Slowness FOV", new Object[0]), C01883_LC.b("FOV x {0}", Float.valueOf(0.925f)), (c01764_Iq, f2) -> {
            this.slowness = f2;
        }, this.slowness, 10.0f, 150.0f, 0.1f).r(() -> {
            this.slowness = C05125_db.minecraft.getGameSettings().ahn() * 0.925f;
            this.refreshSettingsPage();
        }), new C02666_Zr(C01883_LC.b("Flying FOV", new Object[0]), C01883_LC.b("FOV x {0}", Float.valueOf(1.1f)), (c01764_Iq, f2) -> {
            this.flying = f2;
        }, this.flying, 10.0f, 150.0f, 0.1f).r(() -> {
            this.flying = C05125_db.minecraft.getGameSettings().ahn() * 1.1f;
            this.refreshSettingsPage();
        }), new C02657_Zi(C01883_LC.b("Dynamic Sprint", new Object[0]), C01883_LC.b("Removes FOV Change when sprinting{0}when this option is off", "\n"), this.dynamicSprint), new C02657_Zi(C01883_LC.b("Dynamic Status Effect", new Object[0]), C01883_LC.b("Removes FOV Change when afflicted with speed/slowness when this option is off", new Object[0]), this.dynamicStatusEffect), new C02657_Zi(C01883_LC.b("Dynamic Bow", new Object[0]), C01883_LC.b("Removes FOV Change when using a bow{0}when this option is off", "\n"), this.dynamicBowFOV));
        return c02585_YP.r(this);
    }

    private void setDefaultValues() {
        float f2;
        this.defaultFov = f2 = C05125_db.minecraft.getGameSettings().ahn();
        this.flying = f2 * 1.1f;
        this.sprinting = f2 * 1.15f;
        this.slowness = f2 * 0.925f;
        this.swiftness = f2 * 1.1f;
    }

    private boolean apW() {
        return this.defaultFov == 73.0f && this.sprinting == 83.95f && this.swiftness == 80.3f && this.slowness == 67.525f && this.flying == 80.3f;
    }

    public float cF(float f2) {
        return this.flying - f2;
    }

    public float apX() {
        return this.defaultFov;
    }

    public float apY() {
        return this.slowness;
    }

    public float cG(float f2) {
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        C02447_Vk c02447_Vk = c02402_Us.Vf().acl();
        C02447_Vk c02447_Vk2 = c02402_Us.Vf().acm();
        int n = 0;
        if (this.fovType == N04706_a.SMOOTH) {
            boolean bl = c02374_UQ.a(c02447_Vk);
            for (C02568_Xz c02568_Xz : c02374_UQ.YR()) {
                if (c02568_Xz.ajZ() == c02447_Vk.getID()) {
                    n += c02568_Xz.aka() + 1;
                    continue;
                }
                if (c02568_Xz.ajZ() != c02447_Vk2.getID()) continue;
                n -= c02568_Xz.aka() + 1;
            }
            if (bl) {
                return (this.swiftness - f2) * (float)n;
            }
            return (f2 - this.slowness) * (float)n;
        }
        for (C02568_Xz c02568_Xz : c02374_UQ.YR()) {
            if (c02568_Xz.ajZ() != c02447_Vk.getID()) continue;
            n = c02568_Xz.aka() + 1;
            break;
        }
        return f2 + (this.swiftness - f2) * (float)n;
    }

    public float cH(float f2) {
        return this.sprinting - f2;
    }

    public float d(C02374_UQ c02374_UQ) {
        float f2 = 1.0f;
        int n = c02374_UQ.YZ();
        float f3 = (float)n / 20.0f;
        f3 = f3 > 1.0f ? 1.0f : (f3 *= f3);
        return f2 *= 1.0f - f3 * 0.15f;
    }

    @C02746_aBQ
    public static float getDefaultFOV(float f2) {
        C03636_aaW c03636_aaW = C05125_db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (c03636_aaW.isEnabled() && c03636_aaW.fovType == N04706_a.VANILLA) {
            return 70.0f;
        }
        return f2;
    }

    @C02746_aBQ
    public static float getFOVModifier(float f2, boolean bl) {
        C03636_aaW c03636_aaW = C05125_db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        bl &= c03636_aaW.dynamicBowFOV.booleanValue();
        if (!c03636_aaW.isEnabled() || c03636_aaW.fovType != N04706_a.VANILLA) {
            return f2;
        }
        if (bl) {
            float f3 = c03636_aaW.apX();
            float f4 = f3 / 70.0f;
            return f4 * f2;
        }
        float f5 = 1.0f;
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        boolean bl2 = true;
        if (c02374_UQ.YT()) {
            bl2 = false;
            f5 += c03636_aaW.flying / 70.0f - 1.0f;
        }
        if (c02374_UQ.YS() && c03636_aaW.dynamicSprint.booleanValue()) {
            bl2 = false;
            f5 += c03636_aaW.sprinting / 70.0f - 1.0f;
        }
        if (c02374_UQ.a(c02402_Us.Vf().acl()) && c03636_aaW.dynamicStatusEffect.booleanValue()) {
            bl2 = false;
            f5 += c03636_aaW.swiftness / 70.0f - 1.0f;
        }
        if (c02374_UQ.a(c02402_Us.Vf().acm()) && c03636_aaW.dynamicStatusEffect.booleanValue()) {
            bl2 = false;
            f5 += c03636_aaW.slowness / 70.0f - 1.0f;
        }
        if (bl2) {
            float f6 = c03636_aaW.apX();
            f5 = f6 / 70.0f;
        }
        return f5;
    }

    @C02746_aBQ
    public static float getFov(float f2, float f3) {
        C03636_aaW c03636_aaW = C05125_db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (!c03636_aaW.isEnabled() || c03636_aaW.fovType == N04706_a.VANILLA) {
            return f2;
        }
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        float f4 = f2 = c03636_aaW.apX();
        if (c03636_aaW.fovType == N04706_a.SMOOTH) {
            if ((c02374_UQ.a(c02402_Us.Vf().acl()) || c02374_UQ.a(c02402_Us.Vf().acm())) && c03636_aaW.dynamicStatusEffect.booleanValue()) {
                f4 += c03636_aaW.cG(f2);
            }
            if (c02374_UQ.YT()) {
                f4 += c03636_aaW.cF(f2);
            }
            if (c02374_UQ.YS() && c03636_aaW.dynamicSprint.booleanValue()) {
                f4 += c03636_aaW.cH(f2);
            }
            if (c02374_UQ.YU() && c03636_aaW.dynamicBowFOV.booleanValue()) {
                f4 *= c03636_aaW.d(c02374_UQ);
            }
            if (c03636_aaW.aUv == -1.0f) {
                c03636_aaW.aUu = f4;
                c03636_aaW.aUt = f4;
            }
            c03636_aaW.aUv = Math.min(Math.max(f4, 10.0f), 150.0f);
            if (c02402_Us.Vt()) {
                C03636_aaW.tickFov();
            }
            return c03636_aaW.aUt + (c03636_aaW.aUu - c03636_aaW.aUt) * f3;
        }
        float f5 = f2;
        f2 = c03636_aaW.defaultFov;
        if (c02374_UQ.YS() && c03636_aaW.dynamicSprint.booleanValue()) {
            f2 += c03636_aaW.sprinting - f5;
        }
        if (c02374_UQ.a(c02402_Us.Vf().acl()) && c03636_aaW.dynamicStatusEffect.booleanValue()) {
            f2 += c03636_aaW.cG(f5) - f5;
        }
        if (c02374_UQ.a(c02402_Us.Vf().acm()) && c03636_aaW.dynamicStatusEffect.booleanValue()) {
            f2 += c03636_aaW.slowness - f5;
        }
        if (c02374_UQ.YT()) {
            f2 += c03636_aaW.flying - f5;
        }
        if (c02374_UQ.YU() && c03636_aaW.dynamicBowFOV.booleanValue()) {
            f2 = (float)((double)f2 - ((double)f2 - (double)f5 * 0.85));
        }
        f2 = Math.min(Math.max(10.0f, f2), 150.0f);
        if (c03636_aaW.aUu == -1.0f) {
            c03636_aaW.aUu = f2;
        }
        if (c03636_aaW.aUv != f2) {
            c03636_aaW.aUw = -1.0f;
        }
        if (c03636_aaW.aUw == -1.0f) {
            c03636_aaW.aUw = f2 - c03636_aaW.aUu;
            c03636_aaW.aUv = f2;
        }
        c03636_aaW.aUu = (float)((double)c03636_aaW.aUu + (double)(c03636_aaW.aUw / 15.0f) * (60.0 / (double)Math.max(1, C05125_db.minecraft.UM())));
        if (c03636_aaW.aUw < 0.0f) {
            if (c03636_aaW.aUu < f2) {
                c03636_aaW.aUu = f2;
            }
        } else {
            if (c03636_aaW.aUu > f2) {
                c03636_aaW.aUu = f2;
            }
            f2 = c03636_aaW.flying;
        }
        if (c03636_aaW.aUu < 10.0f || c03636_aaW.aUu > 150.0f) {
            return f2;
        }
        return c03636_aaW.aUu;
    }

    @C02746_aBQ
    public static void tickFov() {
        C03636_aaW c03636_aaW = C05125_db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (c03636_aaW.fovType == N04706_a.SMOOTH) {
            c03636_aaW.aUt = c03636_aaW.aUu;
            c03636_aaW.aUu = (float)((double)c03636_aaW.aUu + (double)(c03636_aaW.aUv - c03636_aaW.aUu) * 0.5);
        }
    }

    public static float apZ() {
        C03636_aaW c03636_aaW;
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null && (c03636_aaW = c02608_Ym.getFovChanger()) != null && c03636_aaW.isEnabled() && c03636_aaW.fovType == N04706_a.VANILLA) {
            return 2.142857f;
        }
        return 1.5f;
    }

    private static enum N04706_a {
        VANILLA,
        SMOOTH,
        OLD;

    }
}

