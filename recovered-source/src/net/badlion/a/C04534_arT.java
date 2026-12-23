/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Future;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04595_asb;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C04534_arT {
    private static final int w = 9;
    private static final int h = 20;
    private static final int middle = 4;
    private final transient C04595_asb.N05833_a[][] bUX = new C04595_asb.N05833_a[20][9];
    private final transient List<C02525_XI> bUY = new ArrayList<C02525_XI>();
    private transient RenderDirection bUZ;
    private transient List<C04595_asb.N05834_b> bBr = new ArrayList<C04595_asb.N05834_b>();
    private transient C02525_XI bVa;
    private transient C02525_XI bVb;
    private transient int bVc;
    private transient int bVd;
    private transient int bVe;
    private transient int adj = 0;
    private transient boolean bVf = false;
    private transient boolean bVg = false;
    private transient Future<?> bVh;

    public boolean k(C04205_alI c04205_alI) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return false;
        }
        if (c04205_alI != null && c04205_alI.aLQ() != null && c04205_alI.aLM() != null && c04205_alI.aLM().equals("Ice-Path")) {
            RenderDirection renderDirection;
            C04207_alK c04207_alK = c04205_alI.aLQ();
            C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(29, 75, 15);
            c02554_Xl = C04163_akT.a(c02554_Xl, c04207_alK, C04163_akT.a(c04207_alK, c04205_alI.getComponents()));
            switch (c04207_alK) {
                case NORTH_WEST: {
                    renderDirection = RenderDirection.WEST;
                    break;
                }
                case NORTH_EAST: {
                    renderDirection = RenderDirection.NORTH;
                    break;
                }
                case SOUTH_WEST: {
                    renderDirection = RenderDirection.SOUTH;
                    break;
                }
                case SOUTH_EAST: {
                    renderDirection = RenderDirection.EAST;
                    break;
                }
                default: {
                    renderDirection = RenderDirection.NORTH;
                }
            }
            this.reset();
            this.bVg = true;
            this.bUZ = renderDirection;
            this.bVc = c02554_Xl.getX();
            this.bVd = 75;
            this.bVe = c02554_Xl.getZ();
        }
        return false;
    }

    public void aZu() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        if (this.adj % 20 == 0) {
            int n;
            if (!this.bVf && this.bVh == null) {
                n = (int)c02374_UQ.lO();
                int n2 = (int)c02374_UQ.lP();
                int n3 = (int)c02374_UQ.lQ();
                if (this.bVg) {
                    this.bVh = C05125_db.jp.l(() -> {
                        this.bUY.clear();
                        this.bBr.clear();
                        System.out.println((Object)this.bUZ);
                        int n4 = 3;
                        C02525_XI c02525_XI = new C02525_XI(n, n2, n3);
                        C02525_XI c02525_XI2 = new C02525_XI(this.bVc, this.bVd, this.bVe);
                        int n5 = this.bVd - 3 - 1;
                        c02525_XI2.dX(n5);
                        switch (this.bUZ) {
                            case NORTH: {
                                this.a(c02525_XI2, 4, -3);
                                int n6 = -1;
                                int n7 = -1;
                                this.a(c02599_Yd, c02525_XI, c02525_XI2, n6, n7, true);
                                break;
                            }
                            case SOUTH: {
                                this.a(c02525_XI2, -4, -3);
                                int n6 = 1;
                                int n7 = 1;
                                this.a(c02599_Yd, c02525_XI, c02525_XI2, n6, n7, true);
                                break;
                            }
                            case WEST: {
                                this.a(c02525_XI2, -3, -4);
                                int n7 = -1;
                                int n6 = 1;
                                this.a(c02599_Yd, c02525_XI, c02525_XI2, n6, n7, false);
                                break;
                            }
                            case EAST: {
                                this.a(c02525_XI2, 3, 4);
                                int n7 = 1;
                                int n6 = -1;
                                this.a(c02599_Yd, c02525_XI, c02525_XI2, n6, n7, false);
                                break;
                            }
                            default: {
                                return;
                            }
                        }
                        C04595_asb.N05833_a[][] n05833_aArray = this.bUX;
                        C04595_asb.N05833_a[][] n05833_aArray2 = (C04595_asb.N05833_a[][])Arrays.copyOfRange(n05833_aArray, 0, 9);
                        C04595_asb.N05833_a[][] n05833_aArray3 = (C04595_asb.N05833_a[][])Arrays.copyOfRange(n05833_aArray, 9, 16);
                        C04595_asb.N05833_a[][] n05833_aArray4 = (C04595_asb.N05833_a[][])Arrays.copyOfRange(n05833_aArray, 16, n05833_aArray.length);
                        ArrayList<C04595_asb.N05834_b> arrayList = new ArrayList<C04595_asb.N05834_b>();
                        arrayList.addAll(new C04595_asb(n05833_aArray4).bab());
                        arrayList.addAll(new C04595_asb(n05833_aArray3).bab());
                        arrayList.addAll(new C04595_asb(n05833_aArray2).bab());
                        this.bBr = arrayList;
                        this.bVf = !arrayList.isEmpty();
                    });
                }
            }
            if (this.bVf && !this.bBr.isEmpty()) {
                n = 0;
                for (C02525_XI c02525_XI : this.bUY) {
                    C02540_XX c02540_XX = c02599_Yd.k(c02525_XI).alX();
                    if (!c02540_XX.akR() && !c02540_XX.akS()) continue;
                    ++n;
                }
                if (n == this.bBr.size()) {
                    this.bBr.clear();
                }
            }
            this.adj = 0;
        }
        ++this.adj;
    }

    public void render() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (this.bVa != null && this.bVb != null && c02374_UQ != null && !this.bBr.isEmpty()) {
            if (this.j((Vector3dc)c02374_UQ.Zq()) > 1225.0) {
                return;
            }
            C02496_Wg c02496_Wg = C05125_db.ja;
            Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
            C05125_db.iW.aet();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.aeo();
            GL11.glLineWidth((float)this.getLineWidth());
            C05125_db.iW.b((Vector3dc)vector3d.negate());
            C06908_U c06908_U = this.aZM().Ay();
            c02496_Wg.a(3, C02496_Wg.N03373_a.POSITION_COLOR);
            for (C04595_asb.N05834_b n05834_b : this.bBr) {
                C02525_XI c02525_XI = n05834_b.baf();
                c02496_Wg.A((double)c02525_XI.getX() + 0.5, (double)c02525_XI.getY() + 1.01, (double)c02525_XI.getZ() + 0.5).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            }
            c02496_Wg.RI();
            C05125_db.iW.aen();
            C05125_db.iW.aeb();
            C05125_db.iW.aeu();
        }
    }

    private void a(C02599_Yd c02599_Yd, C02525_XI c02525_XI, C02525_XI c02525_XI2, int n, int n2, boolean bl) {
        int n3 = 0;
        int n4 = c02525_XI2.getX();
        int n5 = c02525_XI2.getZ();
        for (int i = 0; i < 20; ++i) {
            int n6 = c02525_XI2.getY();
            int n7 = n5 + i * n2;
            if (bl) {
                c02525_XI2.dY(n7);
            } else {
                n7 = n4 + i * n2;
                c02525_XI2.dW(n7);
            }
            for (int j = 0; j < 9; ++j) {
                int n8 = n4 + j * n;
                if (bl) {
                    c02525_XI2.dW(n8);
                    c02525_XI.Q(n8, n6 + 1, n7);
                } else {
                    n8 = n5 + j * n;
                    c02525_XI2.dY(n8);
                    c02525_XI.Q(n7, n6 + 1, n8);
                }
                this.a(c02599_Yd, c02525_XI, c02525_XI2, n3, i, n6, j);
                ++n3;
            }
        }
    }

    private void a(C02599_Yd c02599_Yd, C02525_XI c02525_XI, C02525_XI c02525_XI2, int n, int n2, int n3, int n4) {
        C02525_XI c02525_XI3 = new C02525_XI(c02525_XI2);
        C02540_XX c02540_XX = c02599_Yd.k(c02525_XI3).alX();
        C02540_XX c02540_XX2 = c02599_Yd.k(c02525_XI).alX();
        if (n4 > 0 && n4 < 8 && this.a(c02540_XX, c02540_XX2)) {
            this.bUX[n2][n4] = new C04595_asb.N05833_a(0, c02525_XI3);
            if (c02540_XX.akS()) {
                c02525_XI2.dX(n3 - 1);
            }
            if (n == 4) {
                this.bVa = c02525_XI3;
            } else {
                this.bVb = c02525_XI3;
            }
        } else {
            this.bUX[n2][n4] = new C04595_asb.N05833_a(-1, c02525_XI3);
        }
    }

    private void a(C02525_XI c02525_XI, int n, int n2) {
        c02525_XI.dW(this.bVc + n);
        c02525_XI.dY(this.bVe + n2);
    }

    private boolean a(C02540_XX c02540_XX, C02540_XX c02540_XX2) {
        return c02540_XX.akQ() && c02540_XX2.akL() || c02540_XX.akR() && c02540_XX2.akL() || c02540_XX.akS();
    }

    private C02797_aCO aZM() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.iceFillSolverColor;
    }

    private float getLineWidth() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.iceFillSolverLineWidth.floatValue();
    }

    public void reset() {
        this.bBr.clear();
        this.bUY.clear();
        this.bVf = false;
        this.bVg = false;
        this.bVh = null;
    }

    public double j(Vector3dc vector3dc) {
        double d2 = vector3dc.x() - (double)this.bVc;
        double d3 = vector3dc.y() - (double)this.bVd;
        double d4 = vector3dc.z() - (double)this.bVe;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }
}

