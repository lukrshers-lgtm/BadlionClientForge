/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03658_aas
extends C02615_Yt {
    @C02746_aBQ
    private MutableBoolean f5MenuOption = new MutableBoolean(false);
    @C02746_aBQ
    private C02565_Xw.N03455_a keyBind = C02565_Xw.N03455_a.KEY_LMENU;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private C05295_gm toggleKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_LMENU, false, false, false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.18.2")
    private MutableBoolean togglePerspective = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.18.2")
    private MutableBoolean smoothCamera = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.18.2")
    private N04734_a start = N04734_a.BACK;
    private transient int lastPov = -1;
    protected static float prevUnlockedYaw = 0.0f;
    protected static float prevUnlockedPitch = 0.0f;
    protected static float unlockedYaw = 0.0f;
    protected static float unlockedPitch = 0.0f;
    public static boolean unlocked = false;
    private transient boolean keybindWasHeld = false;
    private transient boolean state = false;
    private transient float smoothProgress = 0.5f;
    private transient float smoothProgressPrev = 0.5f;
    private transient long lastSmoothUpdate = -1L;

    public C03658_aas() {
        super(C01883_LC.cW("Perspective"), C01883_LC.cW("View your player from 360 degrees"), false, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991119-Perspective-Mod");
        this.names.addAll(Arrays.asList("360", "Freelook", "F5"));
        this.iconDimension = new C06935_aU(106, 86);
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.keyBind);
            this.migratedKeys = true;
        }
        this.toggleKeybind.c(C02565_Xw.N03455_a.KEY_LMENU);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Perspective", new Object[0]), C01883_LC.b("Perspective Keybind", new Object[0]), this.toggleKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.state = !this.state;
                return true;
            }
            return false;
        })));
    }

    @Override
    public void reset() {
        this.f5MenuOption.setValue(false);
        this.toggleKeybind.reset();
        this.togglePerspective.setValue(false);
        this.smoothCamera.setValue(false);
        this.start = N04734_a.BACK;
        this.state = false;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("F5 Menu", new Object[0]), C01883_LC.b("Add an extra F5 mode to look around unlocked.", new Object[0]), this.f5MenuOption), new C02665_Zq(C01883_LC.b("Perspective Keybind", new Object[0]), this.toggleKeybind), new C02657_Zi(C01883_LC.b("Toggle Perspective", new Object[0]), this.togglePerspective, mutableBoolean -> {
            this.state = false;
        }), new C02657_Zi(C01883_LC.b("Smooth Camera", new Object[0]), this.smoothCamera, mutableBoolean -> {
            this.lastSmoothUpdate = -1L;
        }), new C02654_Zf<N04734_a>(C01883_LC.b("Perspective Start", new Object[0]), this.start, N04734_a.values(), n04734_a -> {
            this.start = n04734_a;
        }, N04734_a::getDisplay));
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.state = false;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.state = false;
        super.init();
    }

    @Override
    public boolean isEnabled() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        return super.isEnabled() || c02374_UQ != null && c02374_UQ.cB();
    }

    public boolean isActuallyEnabled() {
        return super.isEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (C05125_db.minecraft.UQ() == null && event instanceof C05223_fT) {
            this.state = false;
            this.lastSmoothUpdate = -1L;
        }
        if (event instanceof C05246_fq) {
            boolean bl = unlocked;
            boolean bl2 = C05125_db.minecraft.UQ().cB();
            int n = C05125_db.minecraft.getGameSettings().ahg();
            if (this.isEnabled() && (n == 3 || C05125_db.minecraft.Vj())) {
                boolean bl3 = this.isPressed();
                if ((n == 3 || bl3) && bl3) {
                    this.keybindWasHeld = true;
                }
                if (!unlocked) {
                    if (bl3) {
                        if (this.gameInstance.getGameSettings().ahg() != 3) {
                            this.lastPov = this.gameInstance.getGameSettings().ahg();
                            this.gameInstance.getGameSettings().dv(1);
                        }
                        unlocked = true;
                        prevUnlockedYaw = this.gameInstance.Vk().WK();
                        prevUnlockedPitch = this.gameInstance.Vk().WL();
                        unlockedYaw = this.gameInstance.Vk().WK();
                        unlockedPitch = this.gameInstance.Vk().WL();
                        if (bl2 || this.start == N04734_a.FRONT) {
                            prevUnlockedYaw -= 180.0f;
                            unlockedYaw -= 180.0f;
                            prevUnlockedPitch = -prevUnlockedPitch;
                            unlockedPitch = -unlockedPitch;
                        }
                        C05125_db.minecraft.Vl();
                    }
                } else if (!bl3) {
                    if (this.keybindWasHeld) {
                        this.keybindWasHeld = false;
                        if (this.lastPov >= 0 && this.lastPov < 3) {
                            this.gameInstance.getGameSettings().dv(this.lastPov);
                            this.lastPov = -1;
                        } else {
                            this.gameInstance.getGameSettings().dv(0);
                        }
                    }
                    unlocked = false;
                    this.gameInstance.Vl();
                } else if (n == 0) {
                    this.lastPov = 0;
                    this.gameInstance.getGameSettings().dv(1);
                }
            } else if (unlocked) {
                if (this.lastPov != -1) {
                    this.gameInstance.getGameSettings().dv(this.lastPov);
                    this.lastPov = -1;
                } else {
                    this.gameInstance.getGameSettings().dv(0);
                }
                unlocked = false;
                this.gameInstance.Vl();
            }
            if (bl != unlocked) {
                this.smoothProgressPrev = this.lastPov != 0 ? 1.0f : 0.5f;
                this.smoothProgress = this.smoothProgressPrev;
            }
        }
        if (this.smoothCamera.isTrue() && event instanceof C05228_fY) {
            long l = System.currentTimeMillis();
            float f2 = 0.004f;
            if (this.lastSmoothUpdate != -1L) {
                long l2 = l - this.lastSmoothUpdate;
                this.smoothProgress += f2 * (float)l2;
            } else {
                this.smoothProgress += f2;
            }
            this.smoothProgress = Math.min(1.0f, Math.max(0.0f, this.smoothProgress));
            this.lastSmoothUpdate = l;
        }
        super.onEvent(event);
    }

    public boolean isF5MenuOption() {
        return this.f5MenuOption.getValue();
    }

    public C05295_gm getToggleKeybind() {
        return this.toggleKeybind;
    }

    public boolean isPressed() {
        if (!this.isEnabled()) {
            return false;
        }
        return this.toggleKeybind.mh() != C02565_Xw.N03455_a.KEY_UNKNOWN && this.toggleKeybind.matches() || this.gameInstance.getGameSettings().ahg() == 3 || this.togglePerspective.isTrue() && this.state;
    }

    public static float getSmoothProgress(float f2) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym == null) {
            return 1.0f;
        }
        C03658_aas c03658_aas = c02608_Ym.getPerspective();
        if (!c03658_aas.smoothCamera.isTrue() || !c03658_aas.isActuallyEnabled()) {
            return 1.0f;
        }
        float f3 = 1.0f * c03658_aas.smoothProgress * c03658_aas.smoothProgress * c03658_aas.smoothProgress;
        float f4 = c03658_aas.smoothProgressPrev + (f3 - c03658_aas.smoothProgressPrev) * f2;
        c03658_aas.smoothProgressPrev = f3;
        return f4;
    }

    public static enum N04734_a {
        BACK(C01883_LC.cW("Back")),
        FRONT(C01883_LC.cW("Front"));

        private final String display;

        private N04734_a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.display, new Object[0]);
        }
    }
}

