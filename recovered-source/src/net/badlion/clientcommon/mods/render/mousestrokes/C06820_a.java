/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05125_db;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class C06820_a
extends C06681_bF {
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient MutableInt ckG = new MutableInt(-1);
    private transient float dX;
    private transient float dY;
    private transient float ckH;
    private transient float ckI;
    private transient long ckJ = 0L;
    private transient long ckK = System.currentTimeMillis();
    private final transient LinkedList<Pair<Float, Float>> ckL = new LinkedList();
    @C02746_aBQ
    protected MouseStrokes.Type type;

    public C06820_a() {
        this(null);
    }

    public C06820_a(MouseStrokes.Type type) {
        super("mousekey-" + (Object)((Object)type), "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.a(C05284_gb.GRAPHICS);
        if (type != null) {
            this.type = type;
        }
    }

    @Override
    public void init() {
        this.name = "mousekey-" + (Object)((Object)this.type);
        if (this.type == MouseStrokes.Type.LMB || this.type == MouseStrokes.Type.RMB) {
            this.registerEvent(C06391_a.CLICK_MOUSE);
        }
        super.init();
        this.graphicModeSettings = this.bku().getGraphicModeSettings();
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings = this.bku().getGraphicModeSettings();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05169_eS) {
            C05169_eS c05169_eS = (C05169_eS)event;
            if (this.type == MouseStrokes.Type.LMB && c05169_eS.kI() == 0 || this.type == MouseStrokes.Type.RMB && c05169_eS.kI() == 1) {
                this.ckK = System.currentTimeMillis();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (this.type == MouseStrokes.Type.TRACKER) {
            this.aDZ();
            this.aUG.c(0.0f, 0.0f, this.getWidth(), this.getHeight(), this.graphicModeSettings.jg());
            this.bkt();
            this.aEa();
        } else if (this.bku().bky()) {
            this.aDZ();
            C02797_aCO c02797_aCO = this.graphicModeSettings.jg();
            if (C05125_db.minecraft.UT() == null) {
                C06908_U c06908_U = this.bku().bkz().Ay();
                c02797_aCO = new C02797_aCO(C06910_W.c(C06910_W.a(c06908_U, c02797_aCO.Ay(), (double)(1.0f - ((float)System.currentTimeMillis() - 20.0f) / (float)this.ckK))));
                if (this.type == MouseStrokes.Type.LMB && C05125_db.minecraft.isKeyDown(C05125_db.minecraft.getGameSettings().agS().getKeyCode()) || this.type == MouseStrokes.Type.RMB && C05125_db.minecraft.isKeyDown(C05125_db.minecraft.getGameSettings().agQ().getKeyCode())) {
                    c02797_aCO.b(c06908_U);
                }
            }
            this.aUG.c(0.0f, 0.0f, this.getWidth(), this.getHeight(), c02797_aCO);
            this.graphicModeSettings.js().setValue(Float.valueOf((float)this.getWidth() / 65.0f));
            this.a(this.ckG, C06942_ab.mp(this.type.name()));
            this.aEa();
        }
    }

    private void bkt() {
        if (!C05125_db.minecraft.Vj()) {
            this.dX = 0.0f;
            this.dY = 0.0f;
        }
        boolean bl = C05125_db.getInstance().fD().isOpen();
        int n = this.getWidth();
        int n2 = this.getHeight();
        MouseStrokes mouseStrokes = this.bku();
        C02797_aCO c02797_aCO = mouseStrokes.bkx();
        float f2 = mouseStrokes.getScale() * (float)n / 130.0f;
        float f3 = mouseStrokes.bkw().floatValue();
        float f4 = (float)n / 2.0f;
        float f5 = (float)n2 / 2.0f;
        float f6 = (float)this.graphicModeSettings.jt() + f2 / 2.0f;
        this.dX += (float)C05125_db.minecraft.VJ() / f3;
        this.dY += (float)C05125_db.minecraft.VK() / f3;
        this.dX = Math.max(Math.min(this.dX, f4), -f4);
        this.dY = Math.max(Math.min(this.dY, f5), -f5);
        float f7 = C02524_XH.v(f4 + this.dX, 0.0f + f6, (float)n - f6);
        float f8 = C02524_XH.v(f5 - this.dY, 0.0f + f6, (float)n2 - f6);
        C05125_db.iW.aeo();
        if (mouseStrokes.bkA()) {
            this.a(mouseStrokes.bkB(), f2 / 2.0f, f4, f5);
        }
        switch (mouseStrokes.bkv()) {
            case DOT: {
                this.a(c02797_aCO, f2, f7, f8);
                break;
            }
            case SNAKE: {
                if (bl) break;
                this.ckL.addLast(new Pair<Float, Float>(Float.valueOf(f7), Float.valueOf(f8)));
                if (this.ckL.size() > 150) {
                    this.ckL.removeFirst();
                }
                this.b(c02797_aCO, f2);
            }
        }
        C05125_db.iW.aen();
        if (System.currentTimeMillis() - this.ckJ > 150L) {
            if (this.ckH == f7 && this.ckI == f8) {
                this.dX = 0.0f;
                this.dY = 0.0f;
                this.ckL.clear();
            } else {
                this.ckH = f7;
                this.ckI = f8;
            }
            this.ckJ = System.currentTimeMillis();
        }
    }

    private void a(C02797_aCO c02797_aCO, float f2, float f3, float f4) {
        GL11.glPointSize((float)f2);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(0, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(f3, f4, 0.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.RI();
        GL11.glPointSize((float)1.0f);
    }

    private void b(C02797_aCO c02797_aCO, float f2) {
        GL11.glEnable((int)2848);
        C02490_Wa c02490_Wa = C05125_db.jb;
        c02490_Wa.p(f2 / 2.0f);
        c02490_Wa.m(3, false);
        Iterator<Pair<Float, Float>> iterator = this.ckL.descendingIterator();
        boolean bl = true;
        Float f3 = null;
        Float f4 = null;
        Float f5 = null;
        Float f6 = null;
        Float f7 = null;
        Float f8 = null;
        while (iterator.hasNext()) {
            Pair<Float, Float> pair = iterator.next();
            if (bl) {
                if (f3 == null) {
                    f3 = pair.getA();
                    f4 = pair.getB();
                }
                if (f3.floatValue() != pair.getA().floatValue() || f4.floatValue() != pair.getB().floatValue()) {
                    bl = false;
                }
                f3 = pair.getA();
                f4 = pair.getB();
            }
            if (f5 == null) {
                f5 = pair.getA();
                f6 = pair.getB();
            } else {
                f7 = pair.getA();
                f8 = pair.getB();
            }
            if (f5 == null || f6 == null || f7 == null || f8 == null) continue;
            c02490_Wa.a(f5.floatValue(), f6.floatValue(), 0.0f, f7.floatValue(), f8.floatValue(), 0.0f, c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
            f5 = f7;
            f7 = null;
            f6 = f8;
            f8 = null;
        }
        c02490_Wa.RI();
        c02490_Wa.p(1.0);
        GL11.glDisable((int)2848);
        if (bl) {
            int n = this.getWidth();
            int n2 = this.getHeight();
            float f9 = (float)n / 2.0f;
            float f10 = (float)n2 / 2.0f;
            this.a(c02797_aCO, f2, f9, f10);
        }
    }

    @Override
    public boolean apI() {
        return !(this.box instanceof C05362_i);
    }

    private MouseStrokes bku() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
    }

    @Override
    public String getName() {
        return "mousekey-" + (Object)((Object)this.type);
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
    }
}

