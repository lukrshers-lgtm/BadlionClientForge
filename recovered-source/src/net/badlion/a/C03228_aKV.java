/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.badlion.a.C02472_WI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02517_XA;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02542_XZ;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03230_aKX;
import net.badlion.a.C03231_aKY;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03263_aLD;
import net.badlion.a.C03304_aLs;
import net.badlion.a.C03305_aLt;
import net.badlion.a.C03306_aLu;
import net.badlion.a.C03308_aLw;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03359_aMu;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

public class C03228_aKV {
    public final C02554_Xl qx;
    public C02541_XY bVK;
    public C02553_Xk cLV;
    public boolean cLW;
    public Object cLX = null;
    public Object cLY = null;
    public final C02472_WI cLZ;
    public RenderDirection cMa = null;
    public int[] cMb = null;
    private C03230_aKX cMc;
    private boolean[][] cMd = null;
    public boolean cMe = false;
    private boolean[][] cMf = null;
    private boolean cMg = false;
    private String cMh = null;
    private C03263_aLD cMi = null;
    public C02517_XA cMj = null;
    public boolean cMk = false;
    public final C03231_aKY cMl = new C03231_aKY();
    public boolean cMm = false;
    private final C02542_XZ cMn;
    private final C02542_XZ cMo;
    private final C02525_XI bYL = new C02525_XI();
    private C02525_XI cMp = null;
    private final C02472_WI cMq;
    private List<C02474_WK> cMr;
    private boolean cMs;
    private Map<Integer, Integer> cMt;
    private C03260_aLA cMu;
    private C03304_aLs cMv;
    private C03306_aLu cMw;
    private C03359_aMu cMx;
    private int cMy;
    private boolean aEt;
    private int width;
    private int height;
    private int cMz;
    private C03345_aMg cMA;
    private C03305_aLt cMB;

    public C03228_aKV(C02554_Xl c02554_Xl, Supplier<C02542_XZ> supplier, Supplier<C02472_WI> supplier2) {
        this.qx = c02554_Xl;
        this.cMn = supplier.get();
        this.cMo = supplier.get();
        this.cLZ = supplier2.get();
        this.cMq = supplier2.get();
    }

    public void reset() {
        this.cLW = C05125_db.jY.bEF();
        this.cLY = null;
        this.cLX = null;
        this.cLZ.z(null);
        this.cMa = null;
        this.cMb = null;
        this.cMc = null;
        this.cMh = null;
        this.cMj = null;
        this.cMg = false;
        this.cMe = false;
        this.cMk = false;
        this.cMl.reset();
        if (this.cMl.cNe != null) {
            this.cMl.cNe.clear();
        }
        this.cMm = false;
    }

    public boolean iS(int n) {
        return C05125_db.jY.a(this.cLX, this.cMc, this, n) != null;
    }

    public void bEQ() {
        if (this.cMu == C03260_aLA.OVERLAY || this.cMv == C03304_aLs.TILE || this.cMd != null) {
            return;
        }
        C02554_Xl c02554_Xl = this.qx;
        boolean bl = this.cLW && (this.cMu == C03260_aLA.CTM || this.cMu == C03260_aLA.CTM_COMPACT || this.cMu == C03260_aLA.OVERLAY_CTM);
        int n = c02554_Xl.getX();
        int n2 = c02554_Xl.getY();
        int n3 = c02554_Xl.getZ();
        if (this.cMp == null) {
            this.cMp = new C02525_XI();
        }
        C02525_XI c02525_XI = this.cMp;
        if (this.cMd == null) {
            this.cMd = new boolean[RenderDirection.VALUES.length][4];
        }
        if (bl && this.cMf == null) {
            this.cMf = new boolean[RenderDirection.VALUES.length][4];
        }
        block8: for (RenderDirection renderDirection : RenderDirection.VALUES) {
            boolean[] blArray = this.cMd[renderDirection.ordinal()];
            boolean[] blArray2 = bl ? this.cMf[renderDirection.ordinal()] : null;
            switch (renderDirection) {
                case DOWN: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.WEST);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.EAST);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.SOUTH);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.NORTH);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.WEST);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.SOUTH);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.NORTH);
                    c02525_XI.a(n, n2, n3, RenderDirection.EAST);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.SOUTH);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.NORTH);
                    continue block8;
                }
                case UP: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.WEST);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.EAST);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.NORTH);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.SOUTH);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.WEST);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.NORTH);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.SOUTH);
                    c02525_XI.a(n, n2, n3, RenderDirection.EAST);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.NORTH);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.SOUTH);
                    continue block8;
                }
                case NORTH: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.EAST);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.WEST);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.UP);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.DOWN);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.EAST);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.DOWN);
                    c02525_XI.a(n, n2, n3, RenderDirection.WEST);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.DOWN);
                    continue block8;
                }
                case SOUTH: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.WEST);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.EAST);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.UP);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.DOWN);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.WEST);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.DOWN);
                    c02525_XI.a(n, n2, n3, RenderDirection.EAST);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.DOWN);
                    continue block8;
                }
                case WEST: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.NORTH);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.SOUTH);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.UP);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.DOWN);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.NORTH);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.DOWN);
                    c02525_XI.a(n, n2, n3, RenderDirection.SOUTH);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.DOWN);
                    continue block8;
                }
                case EAST: {
                    blArray[0] = this.d(c02554_Xl, RenderDirection.SOUTH);
                    blArray[1] = this.d(c02554_Xl, RenderDirection.NORTH);
                    blArray[2] = this.d(c02554_Xl, RenderDirection.UP);
                    blArray[3] = this.d(c02554_Xl, RenderDirection.DOWN);
                    if (!bl) continue block8;
                    c02525_XI.a(n, n2, n3, RenderDirection.SOUTH);
                    blArray2[0] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[2] = this.d(c02525_XI, RenderDirection.DOWN);
                    c02525_XI.a(n, n2, n3, RenderDirection.NORTH);
                    blArray2[1] = this.d(c02525_XI, RenderDirection.UP);
                    blArray2[3] = this.d(c02525_XI, RenderDirection.DOWN);
                }
            }
        }
    }

    public boolean d(C02554_Xl c02554_Xl, RenderDirection renderDirection) {
        int n;
        int n2;
        int n3 = c02554_Xl.getX();
        int n4 = c02554_Xl.getY();
        int n5 = c02554_Xl.getZ();
        C02525_XI c02525_XI = this.bYL;
        c02525_XI.a(n3, n4, n5, renderDirection);
        C02542_XZ c02542_XZ = this.cMn;
        this.cLV.a(c02542_XZ, c02525_XI);
        if (c02542_XZ.isNull() || c02542_XZ.akL()) {
            return false;
        }
        Object object = null;
        int n6 = n2 = !this.cMk && this.cMu == C03260_aLA.OVERLAY ? 1 : 0;
        if (n2 != 0) {
            n = c02525_XI.getX();
            int n7 = c02525_XI.getY();
            int n8 = c02525_XI.getZ();
            c02525_XI.a(n3, n4, n5, this.cMa);
            C02542_XZ c02542_XZ2 = this.cMo;
            this.cLV.a(c02542_XZ2, c02525_XI);
            c02525_XI.Q(n, n7, n8);
            if (!c02542_XZ2.isNull() && !c02542_XZ2.akL() && c02542_XZ2.amo()) {
                return false;
            }
            List<C03345_aMg> list = this.cMc.cML.get();
            if (list != null) {
                boolean bl = false;
                for (C03345_aMg c03345_aMg : list) {
                    if (!c03345_aMg.a(c02542_XZ)) continue;
                    bl = true;
                    break;
                }
                if (!bl) {
                    return false;
                }
            }
            C03308_aLw c03308_aLw = this.cMc.cMK.get();
            object = this.cLV.a(c02542_XZ, c02525_XI, this.cMa, null);
            if (c03308_aLw != null && object != null) {
                this.cMq.z(this.cLV.B(object));
                if (!c03308_aLw.B(this.cMq)) {
                    return false;
                }
            }
        }
        if (this.cMv == C03304_aLs.BLOCK) {
            n = c02542_XZ.e(this.bVK) ? 1 : 0;
        } else if (this.cMv == C03304_aLs.TILE) {
            if (object == null) {
                object = this.cLV.a(c02542_XZ, c02525_XI, this.cMa, null);
            }
            n = this.cLY == object ? 1 : 0;
        } else {
            n = this.cMv == C03304_aLs.MATERIAL ? c02542_XZ.c(this.bVK) : c02542_XZ.d(this.bVK);
        }
        return (n ^= n2) != 0;
    }

    public boolean N(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: 
            case UP: 
            case SOUTH: {
                return this.d(c02554_Xl, RenderDirection.WEST);
            }
            case NORTH: {
                return this.d(c02554_Xl, RenderDirection.EAST);
            }
            case WEST: {
                return this.d(c02554_Xl, RenderDirection.NORTH);
            }
            case EAST: {
                return this.d(c02554_Xl, RenderDirection.SOUTH);
            }
        }
        return false;
    }

    public boolean bER() {
        if (!this.cMe) {
            return this.N(this.qx);
        }
        return this.cMd[this.cMa.ordinal()][0];
    }

    public boolean O(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: 
            case UP: 
            case SOUTH: {
                return this.d(c02554_Xl, RenderDirection.EAST);
            }
            case NORTH: {
                return this.d(c02554_Xl, RenderDirection.WEST);
            }
            case WEST: {
                return this.d(c02554_Xl, RenderDirection.SOUTH);
            }
            case EAST: {
                return this.d(c02554_Xl, RenderDirection.NORTH);
            }
        }
        return false;
    }

    public boolean bES() {
        if (!this.cMe) {
            return this.O(this.qx);
        }
        return this.cMd[this.cMa.ordinal()][1];
    }

    public boolean P(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                return this.d(c02554_Xl, RenderDirection.SOUTH);
            }
            case UP: {
                return this.d(c02554_Xl, RenderDirection.NORTH);
            }
            case NORTH: 
            case SOUTH: 
            case WEST: 
            case EAST: {
                return this.d(c02554_Xl, RenderDirection.UP);
            }
        }
        return false;
    }

    public boolean bET() {
        if (!this.cMe) {
            return this.P(this.qx);
        }
        return this.cMd[this.cMa.ordinal()][2];
    }

    public boolean Q(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                return this.d(c02554_Xl, RenderDirection.NORTH);
            }
            case UP: {
                return this.d(c02554_Xl, RenderDirection.SOUTH);
            }
            case NORTH: 
            case SOUTH: 
            case WEST: 
            case EAST: {
                return this.d(c02554_Xl, RenderDirection.DOWN);
            }
        }
        return false;
    }

    public boolean bEU() {
        if (!this.cMe) {
            return this.Q(this.qx);
        }
        return this.cMd[this.cMa.ordinal()][3];
    }

    public boolean R(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.SOUTH);
            }
            case UP: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.NORTH);
            }
            case NORTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case SOUTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case WEST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.NORTH);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case EAST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.SOUTH);
                return this.d(this.bYL, RenderDirection.UP);
            }
        }
        return false;
    }

    public boolean bEV() {
        if (!this.cMg) {
            return this.R(this.qx);
        }
        return this.cMf[this.cMa.ordinal()][0];
    }

    public boolean S(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.SOUTH);
            }
            case UP: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.NORTH);
            }
            case NORTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case SOUTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case WEST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.SOUTH);
                return this.d(this.bYL, RenderDirection.UP);
            }
            case EAST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.NORTH);
                return this.d(this.bYL, RenderDirection.UP);
            }
        }
        return false;
    }

    public boolean bEW() {
        if (!this.cMg) {
            return this.S(this.qx);
        }
        return this.cMf[this.cMa.ordinal()][1];
    }

    public boolean T(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.NORTH);
            }
            case UP: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.SOUTH);
            }
            case NORTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case SOUTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case WEST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.NORTH);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case EAST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.SOUTH);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
        }
        return false;
    }

    public boolean bEX() {
        if (!this.cMg) {
            return this.T(this.qx);
        }
        return this.cMf[this.cMa.ordinal()][2];
    }

    public boolean U(C02554_Xl c02554_Xl) {
        switch (this.cMa) {
            case DOWN: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.NORTH);
            }
            case UP: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.SOUTH);
            }
            case NORTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.WEST);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case SOUTH: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.EAST);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case WEST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.SOUTH);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
            case EAST: {
                this.bYL.a(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), RenderDirection.NORTH);
                return this.d(this.bYL, RenderDirection.DOWN);
            }
        }
        return false;
    }

    public boolean bEY() {
        if (!this.cMg) {
            return this.U(this.qx);
        }
        return this.cMf[this.cMa.ordinal()][3];
    }

    public String bEZ() {
        if (this.cMh == null) {
            if (this.cMi == null) {
                this.cMi = new C03263_aLD();
            }
            this.cLV.a(this.cMi, this.qx.getX(), this.qx.getY(), this.qx.getZ());
            this.cMh = this.cMi.cNQ;
        }
        return this.cMh;
    }

    public C03230_aKX bFa() {
        return this.cMc;
    }

    public void a(C03230_aKX c03230_aKX) {
        this.cMc = c03230_aKX;
        this.cMr = c03230_aKX.cMG.get().bFb();
        this.cMs = c03230_aKX.cMV.get();
        this.cMt = c03230_aKX.cMR.get();
        this.cMu = c03230_aKX.cMF.get();
        this.cMv = c03230_aKX.cMJ.get();
        this.cMw = c03230_aKX.cMY.get();
        this.cMx = c03230_aKX.cMX.get();
        this.cMy = c03230_aKX.cMW.get();
        this.aEt = c03230_aKX.cMZ.get();
        this.width = c03230_aKX.cNa.get();
        this.height = c03230_aKX.cNb.get();
        this.cMz = c03230_aKX.cMS.get();
        this.cMA = c03230_aKX.cMT.get();
        this.cMB = c03230_aKX.cMU.get();
    }

    public List<C02474_WK> bFb() {
        return this.cMr;
    }

    public boolean bFc() {
        return this.cMs;
    }

    public Map<Integer, Integer> bFd() {
        return this.cMt;
    }

    public C03260_aLA bFe() {
        return this.cMu;
    }

    public C03306_aLu bFf() {
        return this.cMw;
    }

    public C03359_aMu bFg() {
        return this.cMx;
    }

    public int bFh() {
        return this.cMy;
    }

    public boolean bFi() {
        return this.aEt;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int bFj() {
        return this.cMz;
    }

    public C03345_aMg bFk() {
        return this.cMA;
    }

    public C03305_aLt bFl() {
        return this.cMB;
    }

    public String toString() {
        String string = this.cMa == null ? "null" : this.cMa.getDisplayName();
        String string2 = this.cMc == null ? "null" : this.cMc.bGs().toString();
        String string3 = this.cMr == null ? "null" : String.valueOf(this.cMr.size());
        return "CTMContext{currentQuadSpriteLoc=" + this.cLZ + ", currentQuadDirection=" + string + ", properties=" + string2 + ", tiles=" + string3 + ", method=" + (Object)((Object)this.cMu) + '}';
    }
}

