/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05163_eM;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06595_A;
import net.badlion.clientcommon.mods.render.C06596_B;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@C02754_aBY(bpX="3.5")
public class C06838_z
extends C06681_bF {
    public static int bZY = 0;
    public static Map<Integer, Pair<Long, RenderDirection>> bZZ = new HashMap<Integer, Pair<Long, RenderDirection>>();
    public static Map<Integer, Pair<Integer, String>> caa = new HashMap<Integer, Pair<Integer, String>>();
    private final transient C04708_aui aUG;
    private final transient MutableInt bIX = new MutableInt(-1);
    private transient C05298_gp bYY = new C05298_gp("Blocks");
    @C02746_aBQ
    private final MutableBoolean reversedText = new MutableBoolean(false);
    @C02746_aBQ
    private final C05295_gm resetCounterKeybind = new C05295_gm();

    public C06838_z() {
        super(C01883_LC.cW("Block Counter"), C01883_LC.cW("Counts how many blocks you have placed during your session"), false, new C02618_Yw[0]);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 0.5703125f, 0.7777778f, 175.0f, 30.0f, 1920, 1080));
        this.bC(180, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void init() {
        this.customModText.b(this);
        super.init();
        C04706_aug.registerCallback(this, C04706_aug.BLOCK_COUNT, new C06595_A(this));
        this.customModText.bhN().a(C04706_aug.BLOCK_COUNT, this.graphicModeSettings.ji().bBf()).d(" " + C01883_LC.b("Blocks", new Object[0]), this.graphicModeSettings.ji().bBf());
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.registerEvent(C06391_a.BLOCK_PLACE);
        this.registerEvent(C06391_a.ENTITY_ADDED);
    }

    @Override
    public void reset() {
        this.bYY = new C05298_gp("Blocks");
        this.customModText.bhV();
        this.defaultBox.setSize(175.0f, this.defaultBox.getHeight());
        this.reversedText.setValue(false);
        this.resetCounterKeybind.reset();
        super.reset();
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Block Counter", new Object[0]), C01883_LC.b("Reset Counter", new Object[0]), this.resetCounterKeybind, new C06596_B(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        super.a(c02585_YP, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(this.selectedRenderMode == C05284_gb.GRAPHICS ? new C02657_Zi(C01883_LC.b("Reversed Text", new Object[0]), this.reversedText) : null, new C02665_Zq(C01883_LC.b("Reset Counter Keybind", new Object[0]), this.resetCounterKeybind));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            super.onEvent(event);
            return;
        }
        if (event instanceof C05163_eM) {
            C05163_eM c05163_eM = (C05163_eM)event;
            if (c05163_eM.kC().isBlock()) {
                int n = c05163_eM.kB().ajn();
                bZZ.put(n, Pair.of(System.currentTimeMillis(), c05163_eM.kD()));
                caa.put(this.c(c05163_eM.kB(), c05163_eM.kD()).ajn(), Pair.of(n, c05163_eM.kC().getName()));
            }
        } else if (event instanceof C05162_eL) {
            C05162_eL c05162_eL = (C05162_eL)event;
            int n = c05162_eL.kx().ajn();
            Pair<Long, RenderDirection> pair = bZZ.get(n);
            if (pair == null) {
                return;
            }
            Long l = pair.getA();
            RenderDirection renderDirection = pair.getB();
            C02554_Xl c02554_Xl = this.c(c05162_eL.kx(), renderDirection);
            C05125_db.jp.b(() -> {
                C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
                if (c02541_XY.alX().akL() || !c02541_XY.alX().akE().isBlock()) {
                    return;
                }
                if (l + 1000L > System.currentTimeMillis()) {
                    C06838_z.bdq();
                }
                bZZ.remove(n);
                caa.remove(c02554_Xl.ajn());
            }, 150L);
        } else if (event instanceof C05172_eV && C05125_db.minecraft.kA() != null) {
            Runnable runnable = () -> {
                C05172_eV c05172_eV = (C05172_eV)event;
                C02367_UJ c02367_UJ = c05172_eV.kw();
                C02541_XY c02541_XY = c02367_UJ.XT();
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                if (c02541_XY != null && c02599_Yd != null) {
                    double d2 = c02367_UJ.lO();
                    double d3 = c02367_UJ.lP();
                    double d4 = c02367_UJ.lQ();
                    C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(d2), (int)Math.floor(d3), (int)Math.floor(d4));
                    C02541_XY c02541_XY2 = c02599_Yd.k(c02554_Xl);
                    int n = c02554_Xl.ajn();
                    Pair<Integer, String> pair = caa.get(n);
                    if (pair != null && c02541_XY2.alX() != null && c02541_XY2.alX().akE().isBlock() && pair.getB().equals(c02541_XY2.alX().akE().getName())) {
                        C06838_z.bdq();
                        caa.remove(n);
                        bZZ.remove(pair.getA());
                    }
                }
            };
            if (C05125_db.minecraft.isMainThread()) {
                runnable.run();
            } else {
                C05125_db.jp.m(runnable);
            }
        }
        super.onEvent(event);
    }

    private C02554_Xl c(C02554_Xl c02554_Xl, RenderDirection renderDirection) {
        int n = c02554_Xl.getX();
        int n2 = c02554_Xl.getY();
        int n3 = c02554_Xl.getZ();
        switch (renderDirection) {
            case EAST: {
                ++n;
                break;
            }
            case WEST: {
                --n;
                break;
            }
            case SOUTH: {
                ++n3;
                break;
            }
            case NORTH: {
                --n3;
                break;
            }
            case UP: {
                ++n2;
                break;
            }
            case DOWN: {
                --n2;
            }
        }
        return C05125_db.minecraft.Vs().T(n, n2, n3);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl2 = bZY == 1;
        boolean bl3 = C05125_db.getInstance().fD().isOpen();
        String string = this.reversedText.isFalse() ? (bl3 ? "9999" : Integer.valueOf(bZY)) + " " + (bl2 ? C01883_LC.b("Block", new Object[0]) : C01883_LC.b("Blocks", new Object[0])) : C01883_LC.b("Blocks", new Object[0]) + ": " + (bl3 ? "9999" : Integer.valueOf(bZY));
        boolean bl4 = !this.graphicModeSettings.iG().isFalse() || !C05125_db.jn.Mm() || bl;
        boolean bl5 = this.graphicModeSettings.iG().getValue();
        if (this.ccU == C05284_gb.TEXT) {
            this.bYY.setValue(String.valueOf(bZY));
            this.a(this.ccO, this.bYY);
        } else if (this.ccU == C05284_gb.GRAPHICS) {
            if (this.customModText.bib()) {
                this.customModText.bhS();
                this.c(this.customModText.bhU(), this.customModText.bhT(), bl4);
                this.customModText.a(this.aUG, bl);
            } else {
                int n = this.ayh();
                int n2 = this.ayg();
                float f2 = this.graphicModeSettings.js().getValue().floatValue();
                if (f2 > 1.0f) {
                    float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                    n = (int)((float)n + 5.0f * f3);
                }
                this.c((int)((double)n * (this.getScaleY() / this.getScaleX())), n2, bl4);
                this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n * this.getScaleX()), (int)((double)n2 * this.getScaleY()), bl5, this.graphicModeSettings.jp().booleanValue(), new C07042_cq(this.bIX, string, (C02797_aCO)this.graphicModeSettings.ji()));
            }
            this.fe(bl4);
        }
    }

    public static void bdq() {
        ++bZY;
    }
}

