/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C02360_UC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02368_UK;
import net.badlion.a.C02370_UM;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02412_VB;
import net.badlion.a.C02413_VC;
import net.badlion.a.C02414_VD;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02420_VJ;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02424_VN;
import net.badlion.a.C02431_VU;
import net.badlion.a.C02432_VV;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02440_Vd;
import net.badlion.a.C02443_Vg;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02453_Vq;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02458_Vv;
import net.badlion.a.C02459_Vw;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02461_Vy;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02466_WC;
import net.badlion.a.C02467_WD;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02477_WN;
import net.badlion.a.C02494_We;
import net.badlion.a.C02503_Wn;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02519_XC;
import net.badlion.a.C02528_XL;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02551_Xi;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02598_Yc;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C02602_Yg;
import net.badlion.a.C02710_aAh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03198_aJs;
import net.badlion.a.C03199_aJt;
import net.badlion.a.C03200_aJu;
import net.badlion.a.C04583_asP;
import net.badlion.clientcommon.util.C07036_ck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface C02402_Us {
    public boolean UD();

    public void UE();

    public File UF();

    public int UG();

    public int UH();

    public int UI();

    public int UJ();

    public int UK();

    public int UL();

    @C02746_aBQ
    public C02467_WD getGameSettings();

    public C02423_VM lT();

    public void e(C02423_VM var1);

    public int UM();

    public C02413_VC UN();

    public C02477_WN dG(String var1);

    public C02461_Vy UO();

    public C02457_Vu UP();

    public C02374_UQ UQ();

    public C02374_UQ UR();

    public C02519_XC US();

    @Nullable
    public C02508_Ws UT();

    public void k(C02508_Ws var1);

    public C02503_Wn UU();

    public C02566_Xx UV();

    public boolean isUnicode();

    public C02494_We UW();

    public C02443_Vg UX();

    public C02440_Vd UY();

    public C02417_VG UZ();

    public C02462_Vz Va();

    public C02432_VV Vb();

    public String d(String var1, Object ... var2);

    public boolean dH(String var1);

    public C02599_Yd kA();

    public void Vc();

    @C02746_aBQ
    public C02460_Vx getRenderManager();

    public C02431_VU Vd();

    public long Ve();

    public C02458_Vv Vf();

    public boolean Vg();

    public void Vh();

    public void Vi();

    public void a(C02710_aAh var1);

    public void shutdown();

    public boolean Vj();

    public C02367_UJ Vk();

    public void d(C02367_UJ var1);

    public void Vl();

    public C02454_Vr Vm();

    public String Vn();

    public File Vo();

    public int kY();

    public int kZ();

    public boolean cG(int var1);

    public boolean isKeyDown(int var1);

    public String getKeyName(int var1);

    public void dw(boolean var1);

    public void setCursorPosition(int var1, int var2);

    public int Vp();

    public void dI(String var1);

    public void b(URI var1);

    public void k(File var1);

    public C02424_VN Vq();

    public C02598_Yc Vr();

    public C02601_Yf Vs();

    public boolean Vt();

    public boolean Vu();

    public boolean Vv();

    public void a(String var1, String var2, String var3, String var4, C02551_Xi var5);

    public C02433_VW Vw();

    public C02528_XL Vx();

    public void frameResize(int var1, int var2);

    public void frameReset();

    public void tick();

    public void cT(boolean var1);

    public C02412_VB Vy();

    public void n(float var1, float var2, float var3);

    public void o(float var1, float var2, float var3);

    public void a(C02474_WK var1, float var2);

    public void a(C02474_WK var1, float var2, float var3, float var4, float var5, float var6);

    public boolean b(C02474_WK var1, float var2);

    public void c(C02474_WK var1, float var2);

    public void a(C07036_ck var1, float var2);

    public void q(Runnable var1);

    public String Vz();

    public int VA();

    public void dx(boolean var1);

    @C02746_aBQ
    public boolean isMainThread();

    public C02414_VD a(C02541_XY var1, C02599_Yd var2, C02554_Xl var3);

    public C02459_Vw VB();

    public void a(String var1, String var2, Object var3, C03199_aJt var4, C03200_aJu var5, C03198_aJs var6, boolean var7, boolean var8, boolean var9);

    public String dJ(String var1);

    public void VC();

    public boolean VD();

    public void cH(int var1);

    public void b(String var1, byte[] var2);

    public void k(String var1, String var2);

    public C02370_UM VE();

    public C02453_Vq VF();

    public void VG();

    public Collection<C02368_UK> VH();

    public boolean VI();

    public int VJ();

    public int VK();

    public int getProtocolVersion();

    public String getVersionName();

    public InetSocketAddress j(String var1, int var2);

    public String VL();

    public C02420_VJ VM();

    public C02360_UC VN();

    public void dK(String var1);

    public String[] VO();

    public String VP();

    public boolean dL(String var1);

    public void VQ();

    public void VR();

    public boolean VS();

    @NotNull
    public int[] VT();

    public void aQ(int var1, int var2);

    public void a(@Nullable C02555_Xm var1, @Nullable C02555_Xm var2, int var3, int var4, int var5);

    public int k(C02474_WK var1);

    public C02538_XV e(C02367_UJ var1);

    public void a(C02602_Yg var1, int var2);

    public void a(C02538_XV var1, @Nullable float[] var2);

    public float VU();

    public int VV();

    public List<String> VW();

    public Optional<C02554_Xl> VX();

    public List<C04583_asP.N05818_a> a(int var1, C02444_Vh var2, boolean var3);

    public C02466_WC VY();

    default public int VZ() {
        return 0;
    }
}

