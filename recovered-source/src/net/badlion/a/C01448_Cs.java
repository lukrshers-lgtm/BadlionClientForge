/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import net.badlion.a.C01449_Ct;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07040_co;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C01448_Cs<T extends C01448_Cs<?>>
extends C06310_zu<T> {
    private IntBuffer aaH;
    private int aaI;
    private int aaJ;
    private int aaK;
    private C02797_aCO pencilColor;
    private int sv = -1;
    private int sw = -1;
    private int aaL;
    boolean eP;
    boolean aaM;
    private final C01449_Ct aaN;
    private final C07040_co<N02205_a> aaO;
    private final C06665_aq crosshair;

    public C01448_Cs(int n, int n2, int[] nArray, C02797_aCO c02797_aCO, C01449_Ct c01449_Ct, C07040_co<N02205_a> c07040_co, C06665_aq c06665_aq) {
        this.c(C01856_Kc.RENDER);
        this.c(C01856_Kc.TICK);
        this.c(C01856_Kc.MOUSE_ACTION);
        this.c(C01856_Kc.MOUSE_CLICK);
        this.c(C01856_Kc.MOUSE_MOVE);
        this.c(C01856_Kc.KEY_PRESS);
        this.c(C01856_Kc.KEY_PRESS);
        this.a(new C01869_Kp(256.0f));
        this.b(new C01869_Kp(256.0f));
        this.aaI = n;
        this.aaJ = n2;
        this.aaH = BufferUtils.createIntBuffer((int)(this.aaI * this.aaJ));
        this.pencilColor = c02797_aCO;
        if (nArray != null) {
            this.aaH.put(nArray, 0, n * n2);
            this.aaH.position(0);
        }
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3314, (int)0);
        this.aaK = GL11.glGenTextures();
        C05125_db.iW.cw(this.aaK);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33069);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33069);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (IntBuffer)this.aaH);
        C05125_db.iW.cw(0);
        this.aaN = c01449_Ct;
        this.aaO = c07040_co;
        this.crosshair = c06665_aq;
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS) {
            this.sv = this.aS(n);
            this.sw = this.aT(n2);
            this.aaL = n3;
            this.aaM = C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LSHIFT));
        } else if (n02652_a == C01857_Kd.N02652_a.DRAG) {
            this.eP = true;
            if (!this.aaM && this.sv != -1 && this.sw != -1) {
                this.d(this.aaL == 0 ? C06910_W.ik(this.pencilColor.brd()) : 0, this.sv, this.sw, 1, 1);
            }
        } else if (n02652_a == C01857_Kd.N02652_a.RELEASE) {
            if (!this.eP) {
                return false;
            }
            this.eP = false;
            if (!this.aaM) {
                return false;
            }
            int n4 = this.aS(n);
            int n5 = this.aT(n2);
            if (this.sv == -1 || this.sw == -1 || n4 == -1 || n5 == -1) {
                return false;
            }
            int n6 = Math.min(this.sv, n4);
            int n7 = Math.min(this.sw, n5);
            int n8 = Math.max(this.sv, n4) - n6 + 1;
            int n9 = Math.max(this.sw, n5) - n7 + 1;
            this.d(this.aaL == 0 ? C06910_W.ik(this.pencilColor.brd()) : 0, n6, n7, n8, n9);
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public void G(int n, int n2) {
        if (this.aaM) {
            return;
        }
        if (this.eP) {
            int n3 = this.aS(n);
            int n4 = this.aT(n2);
            if (n3 == -1 || n4 == -1) {
                return;
            }
            this.d(this.aaL == 0 ? C06910_W.ik(this.pencilColor.brd()) : 0, n3, n4, 1, 1);
        }
        super.G(n, n2);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        int n4 = this.aS(n);
        int n5 = this.aT(n2);
        if (n4 == -1 || n5 == -1) {
            return false;
        }
        this.d(n3 == 0 ? C06910_W.ik(this.pencilColor.brd()) : 0, n4, n5, 1, 1);
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.aaN.CX()) {
            this.crosshair.cbl = true;
            C05125_db.getInstance().fI().e(this.Hv);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        int n;
        super.a(c01739_IR);
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(this.x, this.y, 0.0).B(1.0f, 1.0f, 1.0f, 0.25f).endVertex();
        c02496_Wg.A(this.x, this.y + this.height, 0.0).B(1.0f, 1.0f, 1.0f, 0.25f).endVertex();
        c02496_Wg.A(this.x + this.width, this.y + this.height, 0.0).B(1.0f, 1.0f, 1.0f, 0.25f).endVertex();
        c02496_Wg.A(this.x + this.width, this.y, 0.0).B(1.0f, 1.0f, 1.0f, 0.25f).endVertex();
        c02496_Wg.A(this.x + this.width / 2.0f - 4.0f, this.y + this.height / 2.0f - 4.0f, 0.0).B(0.0f, 0.0f, 0.0f, 0.5f).endVertex();
        c02496_Wg.A(this.x + this.width / 2.0f - 4.0f, this.y + this.height / 2.0f + 4.0f, 0.0).B(0.0f, 0.0f, 0.0f, 0.5f).endVertex();
        c02496_Wg.A(this.x + this.width / 2.0f + 4.0f, this.y + this.height / 2.0f + 4.0f, 0.0).B(0.0f, 0.0f, 0.0f, 0.5f).endVertex();
        c02496_Wg.A(this.x + this.width / 2.0f + 4.0f, this.y + this.height / 2.0f - 4.0f, 0.0).B(0.0f, 0.0f, 0.0f, 0.5f).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aen();
        C05125_db.iW.cw(this.aaK);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        c02496_Wg.A(this.x, this.y, 0.0).b(0.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(this.x, this.y + this.height, 0.0).b(0.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(this.x + this.width, this.y + this.height, 0.0).b(1.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(this.x + this.width, this.y, 0.0).b(1.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.cw(0);
        c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
        float f2 = this.width / (float)this.aaI;
        for (int i = 1; i < this.aaI; ++i) {
            c02496_Wg.A(this.x + (float)i * f2, this.y, 0.0).B(0.0f, 0.0f, 0.0f, 0.6f).endVertex();
            c02496_Wg.A(this.x + (float)i * f2, this.y + this.height, 0.0).B(0.0f, 0.0f, 0.0f, 0.6f).endVertex();
        }
        float f3 = this.height / (float)this.aaJ;
        for (n = 1; n < this.aaJ; ++n) {
            c02496_Wg.A(this.x, this.y + (float)n * f3, 0.0).B(0.0f, 0.0f, 0.0f, 0.6f).endVertex();
            c02496_Wg.A(this.x + this.width, this.y + (float)n * f3, 0.0).B(0.0f, 0.0f, 0.0f, 0.6f).endVertex();
        }
        c02496_Wg.RI();
        n = this.aS(this.Bm());
        int n2 = this.aT(this.Bn());
        boolean bl = n != -1 && n2 != -1;
        boolean bl2 = this.eP && this.aaM && this.sv != -1 && this.sw != -1 && bl;
        boolean bl3 = bl2 || bl;
        int n3 = 0;
        int n4 = 0;
        if (bl2) {
            n3 = this.sv;
            n4 = this.sw;
        } else if (bl) {
            n3 = n;
            n4 = n2;
        }
        if (bl3) {
            float f4 = this.height / (float)this.aaJ;
            float f5 = this.width / (float)this.aaI;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            int n5 = Math.min(n3, n);
            int n6 = Math.min(n4, n2);
            int n7 = Math.max(n3, n) - n5 + 1;
            int n8 = Math.max(n4, n2) - n6 + 1;
            float f6 = this.x + (float)n5 * f5;
            float f7 = this.y + this.height - (float)(n6 + n8) * f4;
            n7 = (int)((float)n7 * f5);
            n8 = (int)((float)n8 * f4);
            c02496_Wg.A(f6, f7, 0.0).B(1.0f, 1.0f, 1.0f, 0.4f).endVertex();
            c02496_Wg.A(f6, f7 + (float)n8, 0.0).B(1.0f, 1.0f, 1.0f, 0.4f).endVertex();
            c02496_Wg.A(f6 + (float)n7, f7 + (float)n8, 0.0).B(1.0f, 1.0f, 1.0f, 0.4f).endVertex();
            c02496_Wg.A(f6 + (float)n7, f7, 0.0).B(1.0f, 1.0f, 1.0f, 0.4f).endVertex();
            c02496_Wg.RI();
        }
    }

    public void d(int n, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        for (int i = 0; i < n4; ++i) {
            for (n7 = 0; n7 < n5; ++n7) {
                n6 = (this.aaJ - 1 - (n3 + n7)) * this.aaI + n2 + i;
                this.aaH.put(n6, n);
            }
        }
        if (this.aaO != null) {
            int n8;
            N02205_a n02205_a = this.aaO.get();
            if (n02205_a == N02205_a.HORIZONTAL || n02205_a == N02205_a.QUADRANT) {
                for (n7 = 0; n7 < n4; ++n7) {
                    for (n6 = 0; n6 < n5; ++n6) {
                        n8 = (this.aaJ - 1 - (n3 + n6)) * this.aaI + this.aaI - 1 - (n2 + n7);
                        this.aaH.put(n8, n);
                    }
                }
            }
            if (n02205_a == N02205_a.VERTICAL || n02205_a == N02205_a.QUADRANT) {
                for (n7 = 0; n7 < n4; ++n7) {
                    for (n6 = 0; n6 < n5; ++n6) {
                        n8 = (n3 + n6) * this.aaI + n2 + n7;
                        this.aaH.put(n8, n);
                    }
                }
            }
            if (n02205_a == N02205_a.QUADRANT) {
                for (n7 = 0; n7 < n4; ++n7) {
                    for (n6 = 0; n6 < n5; ++n6) {
                        n8 = (n3 + n6) * this.aaI + this.aaI - 1 - (n2 + n7);
                        this.aaH.put(n8, n);
                    }
                }
            }
        }
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3314, (int)0);
        C05125_db.iW.cw(this.aaK);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)this.aaI, (int)this.aaJ, (int)0, (int)6408, (int)5121, (IntBuffer)this.aaH);
        C05125_db.iW.cw(0);
    }

    public int aS(int n) {
        float f2 = (float)n - this.x;
        if (f2 < 0.0f || f2 >= this.width) {
            return -1;
        }
        float f3 = this.width / (float)this.aaI;
        return (int)(f2 / f3);
    }

    public int aT(int n) {
        float f2 = -((float)n - (this.y + this.height));
        if (f2 < 0.0f || f2 >= this.width) {
            return -1;
        }
        float f3 = this.width / (float)this.aaJ;
        return (int)(f2 / f3);
    }

    public void V(int n, int n2) {
        if (this.aaI == n && this.aaJ == n2) {
            return;
        }
        BufferedImage bufferedImage = new BufferedImage(this.aaI, this.aaJ, 2);
        bufferedImage.setRGB(0, 0, this.aaI, this.aaJ, this.CR(), 0, this.aaI);
        this.aaI = n;
        this.aaJ = n2;
        BufferedImage bufferedImage2 = new BufferedImage(this.aaI, this.aaJ, 2);
        Graphics2D graphics2D = bufferedImage2.createGraphics();
        graphics2D.drawImage(bufferedImage, 0, 0, this.aaI, this.aaJ, null);
        graphics2D.dispose();
        int n3 = this.aaI * this.aaJ;
        this.aaH = BufferUtils.createIntBuffer((int)n3);
        int[] nArray = bufferedImage2.getRGB(0, 0, this.aaI, this.aaJ, new int[n3], 0, this.aaI);
        this.aaH.put(nArray, 0, n3);
        this.aaH.position(0);
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3314, (int)0);
        C05125_db.iW.cw(this.aaK);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (IntBuffer)this.aaH);
        C05125_db.iW.cw(0);
    }

    public int[] CR() {
        int[] nArray = new int[this.aaI * this.aaJ];
        this.aaH.get(nArray);
        this.aaH.position(0);
        return nArray;
    }

    public int CS() {
        return this.aaI;
    }

    public int CT() {
        return this.aaJ;
    }

    @Override
    public void nQ() {
        super.nQ();
        GL11.glDeleteTextures((int)this.aaK);
    }

    public C06223_yM CU() {
        return this.Hv;
    }

    public static enum N02205_a {
        NONE(C01883_LC.cW("None")),
        HORIZONTAL(C01883_LC.cW("Horizontal")),
        VERTICAL(C01883_LC.cW("Vertical")),
        QUADRANT(C01883_LC.cW("Quadrant"));

        public static final N02205_a[] VALUES;
        private final String niceName;

        private N02205_a(String string2) {
            this.niceName = string2;
        }

        public String getNameName() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        static {
            VALUES = N02205_a.values();
        }
    }
}

