/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02664_Zp;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02669_Zu;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03691_abY;
import net.badlion.a.C03692_abZ;
import net.badlion.a.C03746_aca;
import net.badlion.a.C03747_acb;
import net.badlion.a.C03748_acc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03690_abX
extends C02615_Yt {
    private static boolean aVM = false;
    private transient boolean aVN = false;
    private transient boolean aVO = false;
    private transient float aVP = 0.0f;
    @C02746_aBQ
    private final MutableDouble defaultZoomFactor = new MutableDouble(4.0);
    @C02746_aBQ
    private final MutableBoolean adaptiveSensitivity = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableDouble adaptiveSensitivityRatio = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean smoothMoving = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean scrollToZoomIn = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableDouble scrollZoomInSpeed = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean smoothZoom = new MutableBoolean(true);
    @C02746_aBQ
    private final C02565_Xw.N03455_a zoomKeybindKeyToSave = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C06966_az useOptifineZoom = new C06966_az(false);
    @C02746_aBQ
    private final C05295_gm zoomKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_O, false, false, false);
    @C02746_aBQ
    private final MutableBoolean zoomKeybindToggle = new MutableBoolean(false);
    private transient int aVQ;
    private transient boolean aVR = false;
    private transient float aVS = 0.0f;
    private transient long lastSmoothUpdate = -1L;
    private transient float aVT = Float.MIN_VALUE;
    private transient boolean aVU = false;

    public C03690_abX() {
        super(C01883_LC.cW("Zoom"), C01883_LC.cW("Use a key to lower your FOV and zoom in"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(79, 79);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917120-Zoom-Mod");
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        C02468_WE c02468_WE;
        if (!this.migratedKeys) {
            this.zoomKeybind.b(this.zoomKeybindKeyToSave);
            this.migratedKeys = true;
        }
        if ((c02468_WE = C05125_db.minecraft.getGameSettings().et("of.key.zoom")) != null) {
            C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(c02468_WE.getKeyCode());
            if (n03455_a != C02565_Xw.N03455_a.KEY_UNKNOWN) {
                this.aVQ = c02468_WE.getKeyCode();
                aVM = true;
                if (this.zoomKeybind.mh() == C02565_Xw.N03455_a.KEY_UNKNOWN) {
                    this.zoomKeybind.b(C05125_db.jG.dL(this.aVQ));
                }
            }
        } else {
            this.useOptifineZoom.a(false, C01883_LC.b("This setting is only available when using Optifine.", new Object[0]));
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Zoom", new Object[0]), C01883_LC.b("Zoom Keybind", new Object[0]), this.zoomKeybind, new C03691_abY(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02665_Zq(C01883_LC.b("Badlion Zoom", new Object[0]), this.zoomKeybind), new C02657_Zi(C01883_LC.b("Use Optifine Zoom", new Object[0]), C01883_LC.b("Uses the Optifine keybind and zoom instead of BLC. Doesn't support mulit-keybinds or BLC Zoom Mod features.", new Object[0]), this.useOptifineZoom, new C03692_abZ(this)));
        if (this.useOptifineZoom.isTrue() && aVM) {
            c02587_YR.a(new C02584_YO[]{new C02669_Zu(C01883_LC.b("Optifine Zoom", new Object[0]), C05125_db.minecraft.getGameSettings().et("of.key.zoom"), new C03746_aca(this))});
            return c02585_YP.r(this);
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Keybind (Toggle)", new Object[0]), C01883_LC.b("If enabled, the keybind will toggle the zoom state, meaning the key won't have to be held down to zoom", new Object[0]), this.zoomKeybindToggle, new C03747_acb(this)), new C02657_Zi(C01883_LC.b("Scroll to Zoom In Farther", new Object[0]), this.scrollToZoomIn), new C02657_Zi(C01883_LC.b("Smooth Camera Movement", new Object[0]), this.smoothMoving), new C02657_Zi(C01883_LC.b("Smooth Zoom", new Object[0]), this.smoothZoom), new C02661_Zm(C01883_LC.b("Scroll Zoom In Speed", new Object[0]), this.scrollZoomInSpeed, 0.1f, 10.0f, 0.1f));
        c02587_YR.a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Default Zoom", new Object[0]), new C03748_acc(this), this.defaultZoomFactor.floatValue(), 1.0f, 20.0f, 0.1f)});
        c02585_YP.fg(C01883_LC.b("Sensitivity", new Object[0])).a(new C02584_YO[]{new C02664_Zp(C01883_LC.b("Zoom Mouse Sensitivity", new Object[0]), C01883_LC.b("A ratio of 1.0 means that at 2.0x zoom, your mouse sensitivity is halved, and so on. Higher ratio = higher sensitivity at lower zoom.", new Object[0]), this.adaptiveSensitivityRatio, 0.05f, 2.0f, 0.01f).P(this.adaptiveSensitivity)});
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.defaultZoomFactor.setValue(4.0);
        this.adaptiveSensitivity.setValue(true);
        this.adaptiveSensitivityRatio.setValue(1.0);
        this.scrollToZoomIn.setValue(true);
        this.scrollZoomInSpeed.setValue(1.0);
        this.smoothMoving.setValue(true);
        this.smoothZoom.setValue(true);
        this.zoomKeybindToggle.setValue(false);
        this.aVP = 0.0f;
        this.aVN = false;
        this.aVO = false;
        this.useOptifineZoom.setValue(false);
        if (!aVM) {
            this.useOptifineZoom.a(false, C01883_LC.b("This setting is only available when using Optifine.", new Object[0]));
        }
        this.zoomKeybind.reset();
        super.reset();
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_RENDER);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || this.useOptifineZoom.isTrue() || this.smoothZoom.isFalse()) {
            return;
        }
        if (event instanceof C05228_fY) {
            float f2;
            boolean bl = this.aVU || this.zoomKeybind.mh() != C02565_Xw.N03455_a.KEY_UNKNOWN && this.zoomKeybind.matches();
            if (!(bl &= C05125_db.minecraft.UT() == null) && !this.aVR && this.aVS > 0.001f) {
                C05125_db.minecraft.getGameSettings().ec(false);
            }
            if (this.smoothMoving.isFalse()) {
                if (!bl && this.aVT != Float.MIN_VALUE) {
                    C05125_db.minecraft.getGameSettings().ct(this.aVT);
                    this.aVT = Float.MIN_VALUE;
                } else if (bl) {
                    if (this.aVT == Float.MIN_VALUE) {
                        this.aVT = C05125_db.minecraft.getGameSettings().ahy();
                    }
                    if (this.adaptiveSensitivity.isTrue()) {
                        float f3 = this.defaultZoomFactor.floatValue() + this.aVP;
                        float f4 = C05125_db.minecraft.getGameSettings().ahn();
                        f2 = f4 / f3;
                        float f5 = this.aVT * (f2 / f4) * this.adaptiveSensitivityRatio.floatValue();
                        if (f5 <= 0.0f || f3 <= 1.0f) {
                            f5 = this.aVT;
                        }
                        C05125_db.minecraft.getGameSettings().ct(f5);
                    }
                }
            }
            long l = System.currentTimeMillis();
            f2 = 0.006f;
            if (this.lastSmoothUpdate != -1L) {
                long l2 = l - this.lastSmoothUpdate;
                if (!bl) {
                    l2 *= -1L;
                }
                this.aVS += f2 * (float)l2;
            } else {
                this.aVS += f2;
            }
            this.aVS = Math.min(1.0f, Math.max(0.0f, this.aVS));
            this.lastSmoothUpdate = l;
        }
    }

    public float asx() {
        if (this.aVN || this.smoothZoom.isFalse()) {
            return this.defaultZoomFactor.floatValue();
        }
        return 1.0f + Math.max(1.0f, this.defaultZoomFactor.floatValue() - 1.0f) * this.aVS * this.aVS * this.aVS;
    }

    public boolean asy() {
        if (this.smoothMoving.isTrue()) {
            if (this.smoothZoom.isFalse()) {
                return true;
            }
            return this.aVU || this.zoomKeybind.mh() != C02565_Xw.N03455_a.KEY_UNKNOWN && this.zoomKeybind.matches();
        }
        return false;
    }

    public boolean asz() {
        return this.aVN;
    }

    public boolean isPressed() {
        if (!this.isEnabled() || this.useOptifineZoom.isTrue()) {
            return false;
        }
        if (this.smoothZoom.isFalse()) {
            return this.aVU || this.zoomKeybind.mh() != C02565_Xw.N03455_a.KEY_UNKNOWN && this.zoomKeybind.matches();
        }
        return this.aVS != 0.0f;
    }

    public void eJ(boolean bl) {
        this.aVO = bl;
    }

    public boolean asA() {
        return this.aVO;
    }

    public void cN(float f2) {
        this.aVP = f2;
    }

    public float asB() {
        if (this.smoothZoom.isFalse()) {
            return this.aVP;
        }
        return this.aVP * this.aVS * this.aVS * this.aVS;
    }

    public boolean A(double d2) {
        if (this.isEnabled() && this.scrollToZoomIn.isTrue() && this.isPressed()) {
            this.aVP = d2 > 0.0 ? (float)((double)this.aVP + this.scrollZoomInSpeed.getValue()) : (float)((double)this.aVP - this.scrollZoomInSpeed.getValue());
            this.a(this.defaultZoomFactor);
            return false;
        }
        return true;
    }

    public void a(MutableDouble mutableDouble) {
        if (mutableDouble.floatValue() + this.aVP < 1.0f) {
            this.aVP = -mutableDouble.floatValue() + 1.0f;
        }
        if (this.aVP > 50.0f) {
            this.aVP = 50.0f;
        }
    }

    public void eK(boolean bl) {
        this.aVR = bl;
    }

    public boolean asC() {
        return this.aVR;
    }

    public boolean asD() {
        if (!this.isEnabled()) {
            return true;
        }
        return this.useOptifineZoom.booleanValue();
    }

    static /* synthetic */ MutableBoolean a(C03690_abX c03690_abX) {
        return c03690_abX.zoomKeybindToggle;
    }

    static /* synthetic */ boolean a(C03690_abX c03690_abX, boolean bl) {
        c03690_abX.aVU = bl;
        return c03690_abX.aVU;
    }

    static /* synthetic */ boolean b(C03690_abX c03690_abX) {
        return c03690_abX.aVU;
    }

    static /* synthetic */ int a(C03690_abX c03690_abX, int n) {
        c03690_abX.aVQ = n;
        return c03690_abX.aVQ;
    }

    static /* synthetic */ boolean b(C03690_abX c03690_abX, boolean bl) {
        c03690_abX.aVN = bl;
        return c03690_abX.aVN;
    }

    static /* synthetic */ MutableDouble c(C03690_abX c03690_abX) {
        return c03690_abX.defaultZoomFactor;
    }
}

