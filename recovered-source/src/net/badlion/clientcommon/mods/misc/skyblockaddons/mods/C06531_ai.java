/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06532_aj;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C06531_ai {
    private static final int bJZ = 3;
    private static final int bKa = 19;
    private static final int bKb = 9;
    private final transient C02496_Wg ja;
    private transient boolean bKc = false;
    private transient boolean bKd = false;
    private transient RenderDirection bKe;
    private transient C02554_Xl bKf;
    private transient C02554_Xl bKg;
    private transient List<N08020_b> bKh = new ArrayList<N08020_b>();
    private final transient Color lineColor = Color.RED;
    private final transient Color bKi = Color.GREEN;
    private transient C02367_UJ bKj;
    private transient boolean bKk = false;
    private transient int adj = 0;

    public C06531_ai() {
        this.ja = C05125_db.ja;
    }

    public void run() {
        if (++this.adj % 20 != 0) {
            return;
        }
        this.adj = 0;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ != null && c02599_Yd != null) {
            C05125_db.jp.l(() -> {
                this.bKc = this.bKd;
                boolean bl = false;
                ArrayList<C02367_UJ> arrayList = new ArrayList<C02367_UJ>();
                ArrayList<C02367_UJ> arrayList2 = new ArrayList<C02367_UJ>();
                Object object = c02599_Yd.e(c02374_UQ.lO() - 25.0, 67.0, c02374_UQ.lQ() - 25.0, c02374_UQ.lO() + 25.0, 68.0, c02374_UQ.lQ() + 25.0).iterator();
                while (object.hasNext()) {
                    C02367_UJ c02367_UJ = object.next();
                    if (c02367_UJ.WZ()) {
                        arrayList.add(c02367_UJ);
                        continue;
                    }
                    if (!c02367_UJ.Xa()) continue;
                    arrayList2.add(c02367_UJ);
                }
                if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                    this.bKj = object = (C02367_UJ)arrayList.get(0);
                    this.bKg = new C02525_XI((int)Math.floor(object.lO()), 67, (int)Math.floor(object.lQ()));
                    for (C02367_UJ c02367_UJ : arrayList2) {
                        if (!this.R(c02367_UJ)) continue;
                        Iterable<C02525_XI> iterable = C02525_XI.b(new C02525_XI((int)c02374_UQ.lO() - 27, 67, (int)c02374_UQ.lQ() - 27), new C02525_XI((int)c02374_UQ.lO() + 27, 67, (int)c02374_UQ.lQ() + 27));
                        for (C02554_Xl c02554_Xl : iterable) {
                            int n;
                            C02554_Xl c02554_Xl2 = c02554_Xl.M(0, 2, 0);
                            if (!c02599_Yd.k(c02554_Xl).alX().afO() || !c02599_Yd.k(c02554_Xl2).alX().akE().aas()) continue;
                            bl = true;
                            this.bKd = true;
                            if (this.bKc) continue;
                            this.bKf = c02554_Xl;
                            N08020_b n08020_b = null;
                            this.bKe = c02599_Yd.k(c02554_Xl2).kD();
                            char[][] cArray = new char[19][19];
                            switch (this.bKe) {
                                case NORTH: {
                                    C02525_XI c02525_XI;
                                    int n2;
                                    int n3;
                                    int n4 = this.bKf.getZ() + 3;
                                    for (n = 0; n < 19; ++n) {
                                        n3 = this.bKf.getX() - 9;
                                        for (n2 = 0; n2 < 19; ++n2) {
                                            c02525_XI = new C02525_XI(n3, 67, n4);
                                            if (!c02599_Yd.k(c02525_XI).alX().akL()) {
                                                cArray[n][n2] = 88;
                                            } else if (this.bKg.getX() == c02525_XI.getX() && this.bKg.getZ() == c02525_XI.getZ()) {
                                                n08020_b = new N08020_b(n, n2, null);
                                            }
                                            ++n3;
                                        }
                                        ++n4;
                                    }
                                    break;
                                }
                                case EAST: {
                                    C02525_XI c02525_XI;
                                    int n2;
                                    int n3;
                                    int n5 = this.bKf.getX() - 3;
                                    for (n = 0; n < 19; ++n) {
                                        n3 = this.bKf.getZ() - 9;
                                        for (n2 = 0; n2 < 19; ++n2) {
                                            c02525_XI = new C02525_XI(n5, 67, n3);
                                            if (!c02599_Yd.k(c02525_XI).alX().akL()) {
                                                cArray[n][n2] = 88;
                                            } else if (this.bKg.getX() == c02525_XI.getX() && this.bKg.getZ() == c02525_XI.getZ()) {
                                                n08020_b = new N08020_b(n, n2, null);
                                            }
                                            ++n3;
                                        }
                                        --n5;
                                    }
                                    break;
                                }
                                case SOUTH: {
                                    C02525_XI c02525_XI;
                                    int n2;
                                    int n3;
                                    int n6 = this.bKf.getZ() - 3;
                                    for (n = 0; n < 19; ++n) {
                                        n3 = this.bKf.getX() + 9;
                                        for (n2 = 0; n2 < 19; ++n2) {
                                            c02525_XI = new C02525_XI(n3, 67, n6);
                                            if (!c02599_Yd.k(c02525_XI).alX().akL()) {
                                                cArray[n][n2] = 88;
                                            } else if (this.bKg.getX() == c02525_XI.getX() && this.bKg.getZ() == c02525_XI.getZ()) {
                                                n08020_b = new N08020_b(n, n2, null);
                                            }
                                            --n3;
                                        }
                                        --n6;
                                    }
                                    break;
                                }
                                case WEST: {
                                    C02525_XI c02525_XI;
                                    int n2;
                                    int n3;
                                    int n7 = this.bKf.getX() + 3;
                                    for (n = 0; n < 19; ++n) {
                                        n3 = this.bKf.getZ() + 9;
                                        for (n2 = 0; n2 < 19; ++n2) {
                                            c02525_XI = new C02525_XI(n7, 67, n3);
                                            if (!c02599_Yd.k(c02525_XI).alX().akL()) {
                                                cArray[n][n2] = 88;
                                            } else if (this.bKg.getX() == c02525_XI.getX() && this.bKg.getZ() == c02525_XI.getZ()) {
                                                n08020_b = new N08020_b(n, n2, null);
                                            }
                                            --n3;
                                        }
                                        ++n7;
                                    }
                                    break;
                                }
                            }
                            ArrayList<N08020_b> arrayList3 = new ArrayList<N08020_b>();
                            for (n = 0; n < 19; ++n) {
                                if (cArray[0][n] == 'X') continue;
                                arrayList3.add(new N08020_b(0, n, null));
                            }
                            if (n08020_b == null) continue;
                            this.bKh = this.a(cArray, n08020_b, arrayList3);
                        }
                    }
                }
                if (!bl) {
                    this.reset();
                }
            });
        }
    }

    private boolean R(C02367_UJ c02367_UJ) {
        return c02367_UJ.Xb().aaa() && Math.abs(c02367_UJ.lO() - (double)this.bKg.getX()) < 1.0 && Math.abs(c02367_UJ.lQ() - (double)this.bKg.getZ()) < 1.0;
    }

    public void reset() {
        this.bKd = false;
        this.bKf = null;
        this.bKe = null;
        this.bKc = false;
        if (this.bKh != null) {
            this.bKh.clear();
        }
    }

    public void render() {
        if (this.bKh == null || this.bKh.isEmpty()) {
            this.bKd = false;
            return;
        }
        this.bKk = false;
        for (int i = 0; i < this.bKh.size() - 1; ++i) {
            Vector3d vector3d = null;
            Vector3d vector3d2 = null;
            N08020_b n08020_b = this.bKh.get(i);
            N08020_b n08020_b2 = this.bKh.get(i + 1);
            switch (this.bKe) {
                case NORTH: {
                    vector3d = C07002_bi.Z((double)this.bKf.getX() - 8.5 + (double)n08020_b.column, 67.5, (double)this.bKf.getZ() + 3.5 + (double)n08020_b.row);
                    vector3d2 = C07002_bi.Z((double)this.bKf.getX() - 8.5 + (double)n08020_b2.column, 67.5, (double)this.bKf.getZ() + 3.5 + (double)n08020_b2.row);
                    break;
                }
                case EAST: {
                    vector3d = C07002_bi.Z((double)this.bKf.getX() - 2.5 - (double)n08020_b.row, 67.5, (double)this.bKf.getZ() - 8.5 + (double)n08020_b.column);
                    vector3d2 = C07002_bi.Z((double)this.bKf.getX() - 2.5 - (double)this.bKh.get((int)(i + 1)).row, 67.5, (double)this.bKf.getZ() - 8.5 + (double)n08020_b2.column);
                    break;
                }
                case SOUTH: {
                    vector3d = C07002_bi.Z((double)this.bKf.getX() + 9.5 - (double)n08020_b.column, 67.5, (double)this.bKf.getZ() - 2.5 - (double)n08020_b.row);
                    vector3d2 = C07002_bi.Z((double)this.bKf.getX() + 9.5 - (double)this.bKh.get((int)(i + 1)).column, 67.5, (double)this.bKf.getZ() - 2.5 - (double)n08020_b2.row);
                    break;
                }
                case WEST: {
                    vector3d = C07002_bi.Z((double)this.bKf.getX() + 3.5 + (double)n08020_b.row, 67.5, (double)this.bKf.getZ() + 9.5 - (double)n08020_b.column);
                    vector3d2 = C07002_bi.Z((double)this.bKf.getX() + 3.5 + (double)n08020_b2.row, 67.5, (double)this.bKf.getZ() + 9.5 - (double)n08020_b2.column);
                }
            }
            if (this.a((Vector3dc)vector3d, (Vector3dc)vector3d2, i)) continue;
            this.a((Vector3dc)vector3d, (Vector3dc)vector3d2, n08020_b.bKm ? this.bKi : this.lineColor, 5, true);
        }
        if (!this.bKk && this.bKj.lO() == this.bKj.Xy() && this.bKj.lQ() == this.bKj.XA()) {
            this.reset();
            return;
        }
    }

    private boolean a(Vector3dc vector3dc, Vector3dc vector3dc2, int n) {
        if (this.b(vector3dc, vector3dc2)) {
            this.bKk = true;
        }
        if (Math.floor(this.bKj.lO()) == Math.floor(vector3dc.x()) && Math.floor(this.bKj.lQ()) == Math.floor(vector3dc.z())) {
            this.bKh.get((int)n).bKm = true;
        } else if (Math.floor(this.bKj.lO()) == Math.floor(vector3dc2.x()) && Math.floor(this.bKj.lQ()) == Math.floor(vector3dc2.z())) {
            this.bKh.remove(n);
            return true;
        }
        return false;
    }

    private boolean b(Vector3dc vector3dc, Vector3dc vector3dc2) {
        if (vector3dc.x() > vector3dc2.x()) {
            return this.bKj.lO() >= vector3dc2.x() && this.bKj.lO() <= vector3dc.x() && this.bKj.lQ() == vector3dc.z();
        }
        if (vector3dc.x() < vector3dc2.x()) {
            return this.bKj.lO() <= vector3dc2.x() && this.bKj.lO() >= vector3dc.x() && this.bKj.lQ() == vector3dc.z();
        }
        if (vector3dc.z() > vector3dc2.z()) {
            return this.bKj.lQ() <= vector3dc.z() && this.bKj.lQ() >= vector3dc2.z() && this.bKj.lO() == vector3dc.x();
        }
        if (vector3dc.z() < vector3dc2.z()) {
            return this.bKj.lQ() >= vector3dc.z() && this.bKj.lQ() <= vector3dc2.z() && this.bKj.lO() == vector3dc.x();
        }
        return false;
    }

    private void a(Vector3dc vector3dc, Vector3dc vector3dc2, Color color, int n, boolean bl) {
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.aet();
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.aeo();
        C05125_db.iW.adT();
        C05125_db.iW.aeb();
        C05125_db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)n);
        if (!bl) {
            GL11.glDisable((int)2929);
            C05125_db.iW.dM(false);
        }
        C05125_db.iW.color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f);
        this.ja.a(3, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.RI();
        if (!bl) {
            GL11.glEnable((int)2929);
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    private List<N08020_b> a(char[][] cArray, N08020_b n08020_b, List<N08020_b> list) {
        HashMap<N08020_b, N08020_b> hashMap = new HashMap<N08020_b, N08020_b>();
        LinkedList<N08020_b> linkedList = new LinkedList<N08020_b>();
        hashMap.put(n08020_b, null);
        linkedList.add(n08020_b);
        while (!linkedList.isEmpty() && linkedList.size() <= 1000000) {
            N08020_b n08020_b2 = (N08020_b)linkedList.poll();
            for (N08019_a n08019_a : N08019_a.values()) {
                N08020_b n08020_b3 = this.a(cArray, n08020_b2, n08019_a);
                if (hashMap.containsKey(n08020_b3) || n08020_b3 == null) continue;
                linkedList.add(n08020_b3);
                hashMap.put(n08020_b3, n08020_b2);
                for (N08020_b n08020_b4 : list) {
                    if (n08020_b3.column != n08020_b4.column) continue;
                    ArrayList<N08020_b> arrayList = new ArrayList<N08020_b>();
                    N08020_b n08020_b5 = n08020_b3;
                    arrayList.add(new N08020_b(0, n08020_b3.column, null));
                    while (n08020_b5 != null) {
                        arrayList.add(0, n08020_b5);
                        n08020_b5 = (N08020_b)hashMap.get(n08020_b5);
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    private N08020_b a(char[][] cArray, N08020_b n08020_b, N08019_a n08019_a) {
        switch (n08019_a) {
            case UP: {
                for (int i = n08020_b.row; i >= 0; --i) {
                    if (cArray[i][n08020_b.column] != 'X') continue;
                    return new N08020_b(i + 1, n08020_b.column, null);
                }
                return new N08020_b(0, n08020_b.column, null);
            }
            case DOWN: {
                for (int i = n08020_b.row; i <= 18; ++i) {
                    if (cArray[i][n08020_b.column] != 'X') continue;
                    return new N08020_b(i - 1, n08020_b.column, null);
                }
                return new N08020_b(cArray.length, n08020_b.column, null);
            }
            case LEFT: {
                for (int i = n08020_b.column; i >= 0; --i) {
                    if (cArray[n08020_b.row][i] != 'X') continue;
                    return new N08020_b(n08020_b.row, i + 1, null);
                }
                return new N08020_b(n08020_b.row, 0, null);
            }
            case RIGHT: {
                for (int i = n08020_b.column; i <= 18; ++i) {
                    if (cArray[n08020_b.row][i] != 'X') continue;
                    return new N08020_b(n08020_b.row, i - 1, null);
                }
                return new N08020_b(n08020_b.row, 18, null);
            }
        }
        return null;
    }

    private static class N08020_b {
        public int row;
        public int column;
        public boolean bKm = false;

        private N08020_b(int n, int n2) {
            this.row = n;
            this.column = n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N08020_b n08020_b = (N08020_b)object;
            return this.row == n08020_b.row && this.column == n08020_b.column && this.bKm == n08020_b.bKm;
        }

        public int hashCode() {
            return Objects.hash(this.row, this.column, this.bKm);
        }

        /* synthetic */ N08020_b(int n, int n2, C06532_aj c06532_aj) {
            this(n, n2);
        }
    }

    private static enum N08019_a {
        UP,
        DOWN,
        LEFT,
        RIGHT;

    }
}

