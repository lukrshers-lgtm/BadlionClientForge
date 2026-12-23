/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3d
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class C06580_l {
    @C02746_aBQ
    public C02797_aCO creeperLineColor = new C02797_aCO(-1);
    @C02746_aBQ
    public MutableDouble creeperLineWidth = new MutableDouble(3.0);
    @C02746_aBQ
    public MutableBoolean doCreeperRoom = new MutableBoolean(false);
    @C02746_aBQ
    public N08088_b mode = N08088_b.BOTH;
    transient C02367_UJ bGx;
    final transient List<Pair<Vector3d, Vector3d>> bGy = new ArrayList<Pair<Vector3d, Vector3d>>();
    transient int bGz = 0;
    transient double bGA = 2.147483647E9;
    transient double bGB = -2.147483648E9;

    public void a(C02587_YR c02587_YR) {
        c02587_YR.a(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Creeper Room Solver", new Object[0]), this.doCreeperRoom, mutableBoolean -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()), "sba_solvers_creeperroom", () -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()).b(this.doCreeperRoom.isTrue(), new C02659_Zk(C01883_LC.b("Creeper Line Color", new Object[0]), this.creeperLineColor).aoL(), new C02661_Zm(C01883_LC.b("Creeper Line Thickness", new Object[0]), this.creeperLineWidth, 1.0f, 10.0f, 0.1f), new C02654_Zf<N08088_b>(C01883_LC.b("Creeper Draw Mode", new Object[0]), this.mode, N08088_b.values(), n08088_b -> {
            this.mode = n08088_b;
        }))});
    }

    public void onEvent(Event event) {
        if (!C04617_asx.isInDungeon()) {
            return;
        }
        if (event instanceof C05223_fT) {
            C02417_VG c02417_VG = C05125_db.minecraft.UZ();
            if (c02417_VG != null) {
                List<C02419_VI> list = c02417_VG.acU();
                boolean bl = false;
                for (C02419_VI c02419_VI : list) {
                    C02555_Xm c02555_Xm = c02419_VI.Zb();
                    boolean bl2 = C05125_db.getInstance().fr().is1_16AndUp();
                    if (c02555_Xm == null || !bl2 && !c02555_Xm.ajy() || !c02555_Xm.ajr().toLowerCase(Locale.ROOT).contains("creeper beams")) continue;
                    bl = true;
                    String string = c02555_Xm.ajr();
                    if (!string.contains("\u2714")) continue;
                    if (this.bGx != null) {
                        this.bGx = null;
                        this.bGy.clear();
                    }
                    return;
                }
                if (!bl) {
                    if (this.bGx != null) {
                        this.bGx = null;
                        this.bGy.clear();
                    }
                    return;
                }
            }
            if (this.bGx == null) {
                this.tick();
            } else {
                ++this.bGz;
                if (this.bGz > 50) {
                    this.bGx = null;
                    this.bGy.clear();
                    this.bGz = 0;
                    C05125_db.jp.l(() -> this.tick());
                }
            }
            this.creeperLineColor.awr();
        }
        if (event instanceof C05228_fY) {
            this.render();
        }
    }

    private void tick() {
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        List<C02367_UJ> list = C05125_db.minecraft.kA().getEntities();
        for (C02367_UJ c02367_UJ : list) {
            if (c02367_UJ.XC()) {
                if (c02367_UJ.lP() < 74.0 || c02367_UJ.lP() > 80.0) continue;
                for (int i = -1; i < 2; ++i) {
                    block2: for (int j = -1; j < 3; ++j) {
                        for (int k = -1; k < 2; ++k) {
                            C02525_XI c02525_XI = new C02525_XI();
                            c02525_XI.dW((int)c02367_UJ.lO() + i);
                            c02525_XI.dX((int)c02367_UJ.lP() - j);
                            c02525_XI.dY((int)c02367_UJ.lQ() + k);
                            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02525_XI);
                            if (!c02541_XY.alX().akT() && !c02541_XY.alX().akU()) continue;
                            this.bGx = c02367_UJ;
                            this.aTh();
                            continue block2;
                        }
                    }
                }
            }
            if (this.bGx == null) continue;
            break;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aTh() {
        int n;
        if (this.bGx == null) {
            return;
        }
        int n2 = (int)this.bGx.lP() - 15;
        int n3 = (int)this.bGx.lQ() - 15;
        int n4 = n + 30;
        int n5 = n2 + 30;
        int n6 = n3 + 30;
        C02525_XI c02525_XI = new C02525_XI();
        ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>();
        for (n = (int)this.bGx.lO() - 15; n < n4; ++n) {
            for (int i = n2; i < n5; ++i) {
                for (int j = n3; j < n6; ++j) {
                    if (i < 69 || i > 85) continue;
                    c02525_XI.dW(n);
                    c02525_XI.dX(i);
                    c02525_XI.dY(j);
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02525_XI);
                    if (!c02541_XY.alX().akT() && !c02541_XY.alX().akU()) continue;
                    arrayList.add(c02525_XI.akh().add(0.5, 0.5, 0.5));
                }
            }
        }
        if (this.bGx.lP() < this.bGA) {
            this.bGA = this.bGx.lP();
        }
        if (this.bGx.lP() + 1.7 > this.bGB) {
            this.bGB = this.bGx.lP() + 1.7;
        }
        N08087_a n08087_a = new N08087_a();
        this.a(new Vector3d(this.bGx.lO(), this.bGx.lP() + 0.5, this.bGx.lQ()), n08087_a);
        n08087_a.minY = this.bGA - 1.0;
        n08087_a.maxY = this.bGB - 0.4;
        List<Pair<Vector3d, Vector3d>> list = this.bGy;
        synchronized (list) {
            this.a(arrayList, n08087_a);
        }
    }

    private void a(List<Vector3d> list, N08087_a n08087_a) {
        for (int i = 0; i < list.size(); ++i) {
            Object object;
            Vector3d vector3d = list.get(i);
            double d2 = this.e(vector3d);
            double d3 = 2.147483647E9;
            Object object2 = null;
            for (int j = 0; j < list.size(); ++j) {
                double d4;
                double d5;
                double d6;
                if (j == i) continue;
                object = list.get(j);
                double d7 = this.e((Vector3d)object);
                double d8 = ((Vector3d)object).x - vector3d.x;
                double d9 = ((Vector3d)object).z - vector3d.z;
                if ((d2 < 5.0 || d7 < 5.0) && (d6 = Math.toDegrees(Math.atan2(d5 = Math.abs(vector3d.y - ((Vector3d)object).y), d4 = Math.sqrt(d8 * d8 + d9 * d9)))) < 55.0 || !this.a(vector3d, (Vector3d)object, n08087_a) || !((d4 = d8 * d8 + d9 * d9 + (d5 = ((Vector3d)object).y - vector3d.y) * d5) < d3)) continue;
                d3 = d4;
                object2 = object;
            }
            if (object2 == null) continue;
            list.remove(vector3d);
            list.remove(object2);
            C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.round(vector3d.get(0) - 0.5), (int)Math.round(vector3d.get(1) - 0.5), (int)Math.round(vector3d.get(2) - 0.5));
            object = C05125_db.minecraft.kA().k(c02554_Xl);
            C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T((int)Math.round(object2.get(0) - 0.5), (int)Math.round(object2.get(1) - 0.5), (int)Math.round(object2.get(2) - 0.5));
            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl2);
            if (object.alX().akU()) {
                vector3d = null;
                object2 = null;
            }
            this.bGy.add(new Pair<Vector3d, Object>(vector3d, object2));
            this.a(list, n08087_a);
        }
    }

    private double e(Vector3d vector3d) {
        double d2 = this.bGx.lO() - vector3d.x;
        double d3 = this.bGx.lQ() - vector3d.z;
        return d2 * d2 + d3 * d3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void render() {
        List<Pair<Vector3d, Vector3d>> list = this.bGy;
        synchronized (list) {
            if (this.bGx != null) {
                Color color;
                Vector3d vector3d;
                float f2;
                if (!C05125_db.minecraft.kA().getEntities().contains(this.bGx)) {
                    this.bGx = null;
                    return;
                }
                if (this.bGy.size() == 0) {
                    this.aTh();
                    if (this.bGy.size() == 0) {
                        this.bGx = null;
                        return;
                    }
                }
                if (this.mode == N08088_b.LINE) {
                    C05125_db.iW.color(this.creeperLineColor.bra(), this.creeperLineColor.brb(), this.creeperLineColor.brc(), this.creeperLineColor.getAlpha());
                }
                C05125_db.iW.adX();
                C05125_db.iW.aea();
                C05125_db.iW.aW(770, 771);
                C05125_db.iW.aeo();
                C02496_Wg c02496_Wg = C05125_db.ja;
                C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
                double d2 = c02460_Vx.act();
                double d3 = c02460_Vx.acu();
                double d4 = c02460_Vx.acv();
                C05125_db.iW.z(-d2, -d3, -d4);
                GL11.glLineWidth((float)this.creeperLineWidth.getValue().floatValue());
                if (this.mode == N08088_b.LINE || this.mode == N08088_b.BOTH) {
                    float f3;
                    if (this.mode == N08088_b.LINE) {
                        c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION);
                    } else {
                        c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
                    }
                    f2 = f3 = 1.0f / (float)this.bGy.size();
                    for (Pair<Vector3d, Vector3d> pair : this.bGy) {
                        Vector3d object = (Vector3d)pair.getA();
                        if (object != null) {
                            vector3d = (Vector3d)pair.getB();
                            c02496_Wg.A(object.x, object.y, object.z);
                            if (this.mode == N08088_b.BOTH) {
                                color = Color.getHSBColor(f2, 1.0f, 1.0f);
                                c02496_Wg.p(color.getRed(), color.getGreen(), color.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0f));
                            }
                            c02496_Wg.endVertex();
                            c02496_Wg.A(vector3d.x, vector3d.y, vector3d.z);
                            if (this.mode == N08088_b.BOTH) {
                                color = Color.getHSBColor(f2, 1.0f, 1.0f);
                                c02496_Wg.p(color.getRed(), color.getGreen(), color.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0f));
                            }
                            c02496_Wg.endVertex();
                        }
                        f2 += f3;
                    }
                    c02496_Wg.RI();
                }
                if (this.mode == N08088_b.BOTH || this.mode == N08088_b.OUTLINE) {
                    c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
                    N08087_a n08087_a = new N08087_a();
                    float f4 = f2 = 1.0f / (float)this.bGy.size();
                    for (Pair pair : this.bGy) {
                        vector3d = (Vector3d)pair.getA();
                        if (vector3d != null) {
                            color = Color.getHSBColor(f4, 1.0f, 1.0f);
                            this.a(vector3d, n08087_a);
                            n08087_a.ae(0.025);
                            this.a(n08087_a, color);
                            Vector3d vector3d2 = (Vector3d)pair.getB();
                            this.a(vector3d2, n08087_a);
                            n08087_a.ae(0.025);
                            this.a(n08087_a, color);
                        }
                        f4 += f2;
                    }
                    c02496_Wg.RI();
                }
                GL11.glLineWidth((float)1.0f);
                C05125_db.iW.z(d2, d3, d4);
                C05125_db.iW.aen();
                C05125_db.iW.aeb();
                C05125_db.iW.adW();
            }
        }
    }

    private void a(Vector3d vector3d, N08087_a n08087_a) {
        n08087_a.minX = vector3d.x - 0.5;
        n08087_a.maxX = n08087_a.minX + 1.0;
        n08087_a.minY = vector3d.y - 0.5;
        n08087_a.maxY = n08087_a.minY + 1.0;
        n08087_a.minZ = vector3d.z - 0.5;
        n08087_a.maxZ = n08087_a.minZ + 1.0;
    }

    private void a(N08087_a n08087_a, Color color) {
        C02496_Wg c02496_Wg = C05125_db.ja;
        int n = color.getRed();
        int n2 = color.getGreen();
        int n3 = color.getBlue();
        int n4 = (int)(this.creeperLineColor.getAlpha() * 255.0f);
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).p(n, n2, n3, n4).endVertex();
    }

    private Vector3d T(double d2, double d3, double d4) {
        if (d2 == -0.0) {
            d2 = 0.0;
        }
        if (d3 == -0.0) {
            d3 = 0.0;
        }
        if (d4 == -0.0) {
            d4 = 0.0;
        }
        return new Vector3d(d2, d3, d4);
    }

    private Vector3d a(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d4 * d4 < (double)1.0E-7f) && (d3 = (d2 - vector3d.x) / d4) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private Vector3d b(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d5 * d5 < (double)1.0E-7f) && (d3 = (d2 - vector3d.y) / d5) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private Vector3d c(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d6 * d6 < (double)1.0E-7f) && (d3 = (d2 - vector3d.z) / d6) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private double b(Vector3d vector3d, Vector3d vector3d2) {
        double d2 = vector3d2.x - vector3d.x;
        double d3 = vector3d2.y - vector3d.y;
        double d4 = vector3d2.z - vector3d.z;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    private boolean a(Vector3d vector3d, Vector3d vector3d2, N08087_a n08087_a) {
        Vector3d vector3d3 = this.a(vector3d, vector3d2, n08087_a.minX);
        Vector3d vector3d4 = this.a(vector3d, vector3d2, n08087_a.maxX);
        Vector3d vector3d5 = this.b(vector3d, vector3d2, n08087_a.minY);
        Vector3d vector3d6 = this.b(vector3d, vector3d2, n08087_a.maxY);
        Vector3d vector3d7 = this.c(vector3d, vector3d2, n08087_a.minZ);
        Vector3d vector3d8 = this.c(vector3d, vector3d2, n08087_a.maxZ);
        if (n08087_a.f(vector3d3)) {
            vector3d3 = null;
        }
        if (n08087_a.f(vector3d4)) {
            vector3d4 = null;
        }
        if (n08087_a.g(vector3d5)) {
            vector3d5 = null;
        }
        if (n08087_a.g(vector3d6)) {
            vector3d6 = null;
        }
        if (n08087_a.h(vector3d7)) {
            vector3d7 = null;
        }
        if (n08087_a.h(vector3d8)) {
            vector3d8 = null;
        }
        Vector3d vector3d9 = null;
        if (vector3d3 != null) {
            vector3d9 = vector3d3;
        }
        if (vector3d4 != null && (vector3d9 == null || this.b(vector3d, vector3d4) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d4;
        }
        if (vector3d5 != null && (vector3d9 == null || this.b(vector3d, vector3d5) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d5;
        }
        if (vector3d6 != null && (vector3d9 == null || this.b(vector3d, vector3d6) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d6;
        }
        if (vector3d7 != null && (vector3d9 == null || this.b(vector3d, vector3d7) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d7;
        }
        if (vector3d8 != null && (vector3d9 == null || this.b(vector3d, vector3d8) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d8;
        }
        return vector3d9 != null;
    }

    public static class N08087_a {
        public double minX;
        public double minY;
        public double minZ;
        public double maxX;
        public double maxY;
        public double maxZ;

        public N08087_a() {
        }

        public N08087_a(double d2, double d3, double d4, double d5, double d6) {
            this.minX = d2 - d5 / 2.0;
            this.maxX = d2 + d5;
            this.minY = d3;
            this.maxY = d3 + d6;
            this.minZ = d4 - d5 / 2.0;
            this.maxZ = d4 + d5;
        }

        public void ae(double d2) {
            this.minX -= d2;
            this.minY -= d2;
            this.minZ -= d2;
            this.maxX += d2;
            this.maxY += d2;
            this.maxZ += d2;
        }

        public boolean f(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.y >= this.minY && vector3d.y <= this.maxY && vector3d.z >= this.minZ && vector3d.z <= this.maxZ);
        }

        public boolean g(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.x >= this.minX && vector3d.x <= this.maxX && vector3d.z >= this.minZ && vector3d.z <= this.maxZ);
        }

        public boolean h(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.x >= this.minX && vector3d.x <= this.maxX && vector3d.y >= this.minY && vector3d.y <= this.maxY);
        }
    }

    public static enum N08088_b {
        OUTLINE,
        LINE,
        BOTH;

    }
}

