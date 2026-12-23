/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01987_NA;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06978_bK;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.Vector3fc;
import org.joml.Vector3ic;

public interface C02367_UJ {
    public int WC();

    public boolean lb();

    public boolean WD();

    public boolean WE();

    public boolean WF();

    public boolean WG();

    public double lO();

    public double lP();

    public double lQ();

    public double WH();

    public double WI();

    public double WJ();

    public double getMinY();

    public void x(double var1, double var3, double var5);

    public float getHeight();

    public Vector3dc bU(float var1);

    public float WK();

    public float WL();

    public UUID WM();

    public void b(C02425_VO var1);

    public Vector3dc WN();

    public Vector3dc WO();

    public void b(String var1, float var2, float var3);

    public boolean WP();

    public boolean WQ();

    public String WR();

    public String getName();

    public void refreshDisplayNameCache();

    public boolean WS();

    public int WT();

    public boolean WU();

    public boolean WV();

    public boolean WW();

    public boolean WX();

    public boolean WY();

    public boolean WZ();

    public boolean Xa();

    public C02442_Vf Xb();

    public C02444_Vh Xc();

    public int Xd();

    public boolean Xe();

    public C02444_Vh Xf();

    public RenderDirection Xg();

    public int Xh();

    public C02367_UJ Xi();

    public boolean Xj();

    public boolean zM();

    public double f(C02367_UJ var1);

    public double a(C02554_Xl var1);

    public boolean Xk();

    public double Xl();

    public double Xm();

    public double Xn();

    public boolean Xo();

    public boolean Xp();

    public boolean Xq();

    public boolean Xr();

    public boolean Xs();

    public boolean Xt();

    public boolean Xu();

    public boolean Xv();

    public float Xw();

    public boolean Xx();

    public double Xy();

    public double Xz();

    public double XA();

    public C02599_Yd kA();

    public int XB();

    public void dO(String var1);

    public void B(C02797_aCO var1);

    public boolean XC();

    public boolean XD();

    public boolean XE();

    public boolean isDead();

    public C02444_Vh XF();

    public C02552_Xj XG();

    public boolean XH();

    public boolean XI();

    public C01987_NA XJ();

    public C01936_MC XK();

    public void b(C01936_MC var1);

    public void dz(boolean var1);

    public boolean XL();

    public C06978_bK XM();

    public void a(C06978_bK var1);

    public boolean XN();

    public boolean XO();

    public C02367_UJ XP();

    public boolean XQ();

    public String XR();

    public boolean XS();

    @Nullable
    public C02541_XY XT();

    public boolean XU();

    public int XV();

    public int QQ();

    public boolean e(C02444_Vh var1);

    default public double bV(float f2) {
        return this.Xy() + (this.lO() - this.Xy()) * (double)f2;
    }

    default public double bW(float f2) {
        return this.Xz() + (this.lP() - this.Xz()) * (double)f2;
    }

    default public double bX(float f2) {
        return this.XA() + (this.lQ() - this.XA()) * (double)f2;
    }

    default public double a(Vector3ic vector3ic) {
        return Math.pow((double)vector3ic.x() - this.lO(), 2.0) + Math.pow((double)vector3ic.y() - this.lP(), 2.0) + Math.pow((double)vector3ic.z() - this.lQ(), 2.0);
    }

    default public double h(Vector3fc vector3fc) {
        return Math.pow((double)vector3fc.x() - this.lO(), 2.0) + Math.pow((double)vector3fc.y() - this.lP(), 2.0) + Math.pow((double)vector3fc.z() - this.lQ(), 2.0);
    }

    default public double a(Vector3dc vector3dc) {
        return Math.pow(vector3dc.x() - this.lO(), 2.0) + Math.pow(vector3dc.y() - this.lP(), 2.0) + Math.pow(vector3dc.z() - this.lQ(), 2.0);
    }
}

