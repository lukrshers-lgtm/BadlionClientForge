/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02607_Yl;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06542_at;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C06541_as {
    private static final int bLj = 9;
    private static final int bLk = 3;
    private static final int bLl = 3;
    private static final int bLm = 6;
    private static final int bLn = 72;
    private static final int bLo = 114;
    private static final int bLp = 33;
    private transient Vector3d bLq;
    private transient Vector3d bLr;
    private transient int axv = 0;
    private transient int bLs = 1;
    private transient RenderDirection bLt;
    private transient boolean bBk = false;
    private transient C02554_Xl bLu;
    private transient char[][] bLv = new char[3][3];

    public void run() {
        if (++this.axv % 20 != 0) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return;
        }
        List<C02367_UJ> list = this.a(c02599_Yd, (Vector3dc)c02374_UQ.Zq());
        if (list.isEmpty()) {
            if (this.bLt != null) {
                this.reset();
            }
            return;
        }
        if (list.size() == 9) {
            return;
        }
        if (this.gu(list.size())) {
            boolean bl = false;
            for (C02367_UJ c02367_UJ : list) {
                C02444_Vh c02444_Vh = c02367_UJ.Xf();
                C02607_Yl c02607_Yl = c02444_Vh.abb();
                this.bLt = c02367_UJ.Xg();
                if (this.bLt != null && (c02367_UJ.Xg() == RenderDirection.SOUTH || c02367_UJ.Xg() == RenderDirection.WEST)) {
                    this.bLs = -1;
                }
                bl = this.ag(c02367_UJ.lO());
                int n = this.a(c02599_Yd, c02367_UJ, bl);
                int n2 = this.T(c02367_UJ);
                if (n == -1 || n2 == -1) {
                    return;
                }
                this.bLv[n2][n] = this.c(c02607_Yl);
            }
            int n = this.aRd() - 1;
            if (this.bLu != null) {
                double d2 = bl ? (double)(this.bLu.getX() - this.bLs * (n % 3)) : (double)this.bLu.getX();
                double d3 = 72.0 - Math.floor(n / 3);
                double d4 = !bl ? (double)(this.bLu.getZ() - this.bLs * (n % 3)) : (double)this.bLu.getZ();
                switch (this.bLt) {
                    case NORTH: {
                        d4 += 0.5;
                        break;
                    }
                    case EAST: {
                        d2 -= 0.5;
                        break;
                    }
                    case WEST: {
                        d2 += 0.5;
                        break;
                    }
                    case SOUTH: {
                        d4 -= 0.5;
                    }
                }
                this.bLq = new Vector3d(d2 + 0.15, d3 + 0.15, d4 + 0.15);
                this.bLr = new Vector3d(d2 + 0.85, d3 + 0.85, d4 + 0.85);
                this.bBk = true;
            }
        } else {
            this.bBk = false;
        }
    }

    private char c(C02607_Yl c02607_Yl) {
        int n = c02607_Yl.eb(8256);
        if (n == 114) {
            return 'X';
        }
        if (n == 33) {
            return 'O';
        }
        return '\u0000';
    }

    private boolean ag(double d2) {
        return d2 % 0.5 == 0.0;
    }

    private int a(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ, boolean bl) {
        C02525_XI c02525_XI = new C02525_XI((int)Math.floor(c02367_UJ.lO()), (int)c02367_UJ.lP(), (int)Math.floor(c02367_UJ.lQ()));
        for (int i = 2; i >= 0; --i) {
            C02554_Xl c02554_Xl = bl ? c02525_XI.M(this.bLs * i, 0, 0) : c02525_XI.M(0, 0, this.bLs * i);
            C02540_XX c02540_XX = c02599_Yd.k(c02554_Xl).alX();
            if (!c02540_XX.akL() && !C05125_db.minecraft.UX().b(C02382_UY.STONE_BUTTON).kC().a(c02540_XX.akE())) continue;
            this.bLu = c02554_Xl;
            return i;
        }
        return -1;
    }

    private int T(C02367_UJ c02367_UJ) {
        for (int i = 0; i < 3; ++i) {
            if (c02367_UJ.lP() != (double)(72 - i) + 0.5) continue;
            return i;
        }
        return -1;
    }

    private boolean gu(int n) {
        return n != 9 && n % 2 == 1;
    }

    public void reset() {
        this.bLv = new char[3][3];
        this.bLt = null;
        this.bBk = false;
    }

    private List<C02367_UJ> a(C02599_Yd c02599_Yd, Vector3dc vector3dc) {
        List<C02367_UJ> list = c02599_Yd.e(vector3dc.x() - 6.0, vector3dc.y() - 6.0, vector3dc.z() - 6.0, vector3dc.x() + 6.0, vector3dc.y() + 6.0, vector3dc.z() + 6.0);
        ArrayList<C02367_UJ> arrayList = new ArrayList<C02367_UJ>();
        for (C02367_UJ c02367_UJ : list) {
            C02607_Yl c02607_Yl;
            C02444_Vh c02444_Vh;
            if (!c02367_UJ.Xe() || (c02444_Vh = c02367_UJ.Xf()) == null || !c02444_Vh.kC().aav() || (c02607_Yl = c02444_Vh.abb()) == null) continue;
            arrayList.add(c02367_UJ);
        }
        return arrayList;
    }

    public void render() {
        if (!this.bBk || this.bLq == null || this.bLr == null) {
            return;
        }
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.aet();
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)2.0f);
        this.c(this.bLq, this.bLr);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aeu();
    }

    private void c(Vector3d vector3d, Vector3d vector3d2) {
        C06910_W.a(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().tictactoeIndicatorColor.Ay());
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        c02496_Wg.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        c02496_Wg.RI();
    }

    private int aRd() {
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < this.bLv.length; ++i) {
            for (int j = 0; j < this.bLv[i].length; ++j) {
                if (this.bLv[i][j] != '\u0000') continue;
                this.bLv[i][j] = 79;
                int n = this.a(this.bLv, false, 0);
                this.bLv[i][j] = '\u0000';
                hashMap.put(i * 3 + j + 1, n);
            }
        }
        if (hashMap.isEmpty()) {
            return 0;
        }
        return Collections.max(hashMap.entrySet(), new C06542_at(this)).getKey();
    }

    private boolean a(char[][] cArray) {
        char[][] cArray2 = cArray;
        int n = cArray2.length;
        for (int i = 0; i < n; ++i) {
            char[] cArray3;
            for (char c2 : cArray3 = cArray2[i]) {
                if (c2 != '\u0000') continue;
                return true;
            }
        }
        return false;
    }

    private int b(char[][] cArray) {
        int n;
        for (n = 0; n < 3; ++n) {
            if (cArray[n][0] != cArray[n][1] || cArray[n][0] != cArray[n][2]) continue;
            if (cArray[n][0] == 'X') {
                return -10;
            }
            if (cArray[n][0] != 'O') continue;
            return 10;
        }
        for (n = 0; n < 3; ++n) {
            if (cArray[0][n] != cArray[1][n] || cArray[0][n] != cArray[2][n]) continue;
            if (cArray[0][n] == 'X') {
                return -10;
            }
            if (cArray[0][n] != 'O') continue;
            return 10;
        }
        if (cArray[0][0] == cArray[1][1] && cArray[0][0] == cArray[2][2]) {
            if (cArray[0][0] == 'X') {
                return -10;
            }
            if (cArray[0][0] == 'O') {
                return 10;
            }
        } else if (cArray[0][2] == cArray[1][1] && cArray[0][2] == cArray[2][0]) {
            if (cArray[0][2] == 'X') {
                return -10;
            }
            if (cArray[0][2] == 'O') {
                return 10;
            }
        }
        return 0;
    }

    private int a(char[][] cArray, boolean bl, int n) {
        int n2 = this.b(cArray);
        if (n2 == 10 || n2 == -10) {
            return n2;
        }
        if (!this.a(cArray)) {
            return 0;
        }
        if (bl) {
            int n3 = -1000;
            for (int i = 0; i < 3; ++i) {
                for (int j = 0; j < 3; ++j) {
                    if (cArray[i][j] != '\u0000') continue;
                    cArray[i][j] = 79;
                    n3 = Math.max(n3, this.a(cArray, false, n + 1));
                    cArray[i][j] = '\u0000';
                }
            }
            return n3;
        }
        int n4 = 1000;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                if (cArray[i][j] != '\u0000') continue;
                cArray[i][j] = 88;
                n4 = Math.min(n4, this.a(cArray, true, n + 1));
                cArray[i][j] = '\u0000';
            }
        }
        return n4;
    }
}

