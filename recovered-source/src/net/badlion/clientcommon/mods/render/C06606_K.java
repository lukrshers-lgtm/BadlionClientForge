/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05236_fg;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06607_L;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class C06606_K
extends C02615_Yt {
    @C02746_aBQ
    private final C02565_Xw.N03455_a toggleKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private final C05295_gm toggleKeybind = new C05295_gm();
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final MutableBoolean showBorders = new MutableBoolean(true);
    @C02746_aBQ
    private N08127_a chunkWalls = new N08127_a(-256, 1.0f);
    @C02746_aBQ
    private N08127_a chunkCorners = new N08127_a(-16776961, 2.0f);
    @C02746_aBQ
    private N08127_a chunkSections = new N08127_a(-16776961, 2.0f);
    @C02746_aBQ
    private N08127_a outsideChunkCorners = new N08127_a(-65536, 1.0f);
    @C02746_aBQ
    private MutableDouble wallSquareSize = new MutableDouble(2.0);
    private transient double maxY = 256.0;
    private transient double minY = 0.0;
    private transient C02797_aCO caC;
    private final transient Vector3f bzp = new Vector3f();
    private transient boolean caD = false;
    private transient C06908_U caE;
    private final transient C06908_U caF = new C06908_U();

    public C06606_K() {
        super(C01883_LC.cW("Chunk Borders"), C01883_LC.cW("Shows a border outline of your current chunk"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(128, 128);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.HIGHLIGHT_RENDER);
        this.registerEvent(C06391_a.RENDER_GAME);
        if (C05125_db.getInstance().fr().is1_18AndUp()) {
            this.maxY = 320.0;
            this.minY = -64.0;
        }
        super.init();
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Chunk Borders", new Object[0]), C01883_LC.b("Toggle Chunk Borders", new Object[0]), this.toggleKeybind, new C06607_L(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02665_Zq(C01883_LC.b("Toggle Keybind", new Object[0]), this.toggleKeybind), new C02661_Zm(C01883_LC.b("Chunk Walls Thickness", new Object[0]), this.chunkWalls.lineThickness, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Chunk Corners Thickness", new Object[0]), this.chunkCorners.lineThickness, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Chunk Sections Thickness", new Object[0]), this.chunkSections.lineThickness, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Outside Chunk Corners Thickness", new Object[0]), this.outsideChunkCorners.lineThickness, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Wall Squares Size", new Object[0]), this.wallSquareSize, 0.5f, 8.0f, 0.5f));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Chunk Walls", new Object[0]), this.chunkWalls.lineColor).aoL(), new C02659_Zk(C01883_LC.b("Chunk Corners", new Object[0]), this.chunkCorners.lineColor).aoL(), new C02659_Zk(C01883_LC.b("Chunk Sections", new Object[0]), this.chunkSections.lineColor).aoL(), new C02659_Zk(C01883_LC.b("Outside Chunk Corners", new Object[0]), this.outsideChunkCorners.lineColor).aoL());
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.chunkWalls = new N08127_a(-256, 1.0f);
        this.chunkCorners = new N08127_a(-16776961, 2.0f);
        this.chunkSections = new N08127_a(-16776961, 2.0f);
        this.outsideChunkCorners = new N08127_a(-65536, 1.0f);
        this.wallSquareSize = new MutableDouble(2.0);
        this.toggleKeybind.reset();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05236_fg && this.showBorders.booleanValue()) {
            this.bdL();
        } else if (event instanceof C05206_fC) {
            this.chunkWalls.lineColor.awr();
            this.chunkCorners.lineColor.awr();
            this.chunkSections.lineColor.awr();
            this.outsideChunkCorners.lineColor.awr();
        }
    }

    public void bdL() {
        int n;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        Vector3dc vector3dc = C05125_db.ja.aff();
        double d2 = vector3dc.x();
        double d3 = vector3dc.y();
        double d4 = vector3dc.z();
        double d5 = Math.min(this.minY - d3, 0.0);
        double d6 = 0.0;
        double d7 = 0.0;
        double d8 = Math.max(this.maxY - d3, 0.0);
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.dg(7425);
        GL11.glEnable((int)2848);
        C05125_db.iW.dM(false);
        double d9 = (double)(c02374_UQ.Zl() << 4) - d2;
        double d10 = (double)(c02374_UQ.Zm() << 4) - d4;
        double d11 = this.wallSquareSize.getValue();
        if (this.outsideChunkCorners.aZM().isEnabled()) {
            C05125_db.jb.m(1, true);
            this.a(this.outsideChunkCorners);
            if (this.outsideChunkCorners.aZM().isEnabled()) {
                for (n = -16; n <= 32; n += 16) {
                    for (int i = -16; i <= 32; i += 16) {
                        if (i >= 0 && i <= 16 && n >= 0 && n <= 16 && this.chunkCorners.lineColor.isEnabled()) continue;
                        this.Y(d9 + (double)n, d5, d10 + (double)i);
                        this.Y(d9 + (double)n, d6, d10 + (double)i);
                        this.Y(d9 + (double)n, d7, d10 + (double)i);
                        this.Y(d9 + (double)n, d8, d10 + (double)i);
                    }
                }
            }
            C05125_db.jb.RI();
        }
        if (this.chunkWalls.aZM().isEnabled()) {
            double d12;
            n = this.chunkSections.lineColor.isEnabled() && this.chunkSections.lineThickness.floatValue() + 1.0f >= this.chunkWalls.lineThickness.floatValue() ? 1 : 0;
            C05125_db.jb.m(1, true);
            this.a(this.chunkWalls);
            for (d12 = d11; d12 < 16.0; d12 += d11) {
                this.Y(d9 + d12, d5, d10);
                this.Y(d9 + d12, d6, d10);
                this.Y(d9 + d12, d7, d10);
                this.Y(d9 + d12, d8, d10);
                this.Y(d9 + d12, d5, d10 + 16.0);
                this.Y(d9 + d12, d6, d10 + 16.0);
                this.Y(d9 + d12, d7, d10 + 16.0);
                this.Y(d9 + d12, d8, d10 + 16.0);
            }
            for (d12 = d11; d12 < 16.0; d12 += d11) {
                this.Y(d9, d5, d10 + d12);
                this.Y(d9, d6, d10 + d12);
                this.Y(d9, d7, d10 + d12);
                this.Y(d9, d8, d10 + d12);
                this.Y(d9 + 16.0, d5, d10 + d12);
                this.Y(d9 + 16.0, d6, d10 + d12);
                this.Y(d9 + 16.0, d7, d10 + d12);
                this.Y(d9 + 16.0, d8, d10 + d12);
            }
            for (d12 = this.minY; d12 <= this.maxY; d12 += d11) {
                if (n != 0 && d12 % 16.0 == 0.0) continue;
                double d13 = d12 - d3;
                this.Y(d9, d13, d10);
                this.Y(d9, d13, d10 + 16.0);
                this.Y(d9, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10);
                this.Y(d9 + 16.0, d13, d10);
                this.Y(d9, d13, d10);
            }
            C05125_db.jb.RI();
        }
        if (this.chunkCorners.aZM().isEnabled()) {
            C05125_db.jb.m(1, true);
            this.a(this.chunkCorners);
            for (n = 0; n <= 16; n += 16) {
                double d14 = n == 0 ? -1.0 : 1.0;
                for (int i = 0; i <= 16; i += 16) {
                    double d15 = i == 0 ? -1.0 : 1.0;
                    double d16 = d14 * 0.001;
                    double d17 = d15 * 0.001;
                    this.Y(d9 + (double)n + d16, d5, d10 + (double)i + d17);
                    this.Y(d9 + (double)n + d16, d6, d10 + (double)i + d17);
                    this.Y(d9 + (double)n + d16, d7, d10 + (double)i + d17);
                    this.Y(d9 + (double)n + d16, d8, d10 + (double)i + d17);
                }
            }
            C05125_db.jb.RI();
        }
        if (this.chunkSections.aZM().isEnabled()) {
            C05125_db.jb.m(1, true);
            this.a(this.chunkSections);
            double d18 = 0.0;
            if (this.chunkWalls.lineColor.isEnabled()) {
                d18 = (this.chunkWalls.lineThickness.doubleValue() + this.chunkSections.lineThickness.doubleValue()) / 100.0;
                d18 /= 4.0;
            }
            int n2 = (int)this.minY;
            while ((double)n2 <= this.maxY) {
                double d19 = (double)n2 - d3;
                this.Y(d9 + d18, d19, d10);
                this.Y(d9 + d18, d19, d10 + 16.0);
                this.Y(d9, d19, d10 + 16.0 - d18);
                this.Y(d9 + 16.0, d19, d10 + 16.0 - d18);
                this.Y(d9 + 16.0 - d18, d19, d10 + 16.0);
                this.Y(d9 + 16.0 - d18, d19, d10);
                this.Y(d9 + 16.0, d19, d10 + d18);
                this.Y(d9, d19, d10 + d18);
                n2 += 16;
            }
            C05125_db.jb.RI();
        }
        C05125_db.jb.p(1.0);
        C05125_db.iW.aea();
        C05125_db.iW.aen();
        GL11.glDisable((int)2848);
        C05125_db.iW.dM(true);
    }

    public void a(N08127_a n08127_a) {
        C05125_db.jb.p(n08127_a.lineThickness.floatValue());
        this.caC = n08127_a.lineColor;
    }

    public void Y(double d2, double d3, double d4) {
        C06908_U c06908_U = this.caF;
        if (this.caC.bqV() == C02797_aCO.N03726_a.CHROMA) {
            int n = C06910_W.getChromaColor(this.caC.bre(), d2 + 16.0, d3 + this.maxY, d4 + 16.0);
            c06908_U.setRed(C06910_W.getRed(n));
            c06908_U.setGreen(C06910_W.getGreen(n));
            c06908_U.setBlue(C06910_W.getBlue(n));
            c06908_U.setAlpha((int)(this.caC.getAlpha() * 255.0f));
        } else {
            c06908_U.b(this.caC.Ay());
        }
        if (!this.caD) {
            this.bzp.set((float)d2, (float)d3, (float)d4);
            this.caD = true;
            this.caE = c06908_U;
        } else {
            C05125_db.jb.a(this.bzp.x, this.bzp.y, this.bzp.z, (float)d2, (float)d3, (float)d4, this.caE, c06908_U);
            this.caD = false;
            this.caE = null;
        }
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        C05125_db.minecraft.dx(bl);
    }

    static /* synthetic */ MutableBoolean a(C06606_K c06606_K) {
        return c06606_K.showBorders;
    }

    public static class N08127_a {
        @C02746_aBQ
        private final C02797_aCO lineColor;
        @C02746_aBQ
        private final MutableDouble lineThickness;

        public N08127_a(int n, float f2) {
            this.lineColor = new C02797_aCO(n);
            this.lineThickness = new MutableDouble((double)f2);
        }

        public C02797_aCO aZM() {
            return this.lineColor;
        }

        public MutableDouble bdM() {
            return this.lineThickness;
        }
    }
}

