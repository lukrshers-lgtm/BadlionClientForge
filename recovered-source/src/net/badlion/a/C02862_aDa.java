/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02761_aBf;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02866_aDe;
import net.badlion.a.C02868_aDg;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class C02862_aDa {
    private C02366_UI aCO;
    private UUID playerId;
    private String ctz;
    private boolean rB;
    private boolean ctA;
    private boolean ctB;
    private boolean ctC;
    private boolean ctD;
    private boolean cqI;
    private boolean ctE;
    private boolean ctF;
    private boolean ctG;
    private double ctH;
    private double ctI;
    private double ctJ;
    private double ctK;
    private double ctL;
    private double ctM;
    private double ct;
    private double cu;
    private double cv;
    private float ctN;
    private float ctO;
    private double ctP;
    private double ctQ;
    private double ctR;
    private double ctS;
    private boolean ctT;
    private float ctU;
    private float ctV;
    private float ctW;
    private float ctX;
    private final Map<C02806_aCX, C02868_aDg> ctY = new HashMap<C02806_aCX, C02868_aDg>();
    private final Map<C02806_aCX, C02866_aDe> ctZ = new HashMap<C02806_aCX, C02866_aDe>();
    private int cua;
    private boolean cub;
    private int aCp;
    private final Vector3f cuc = new Vector3f();
    private final Vector3f cud = new Vector3f();
    private final Vector3f cue = new Vector3f();
    private final Vector3f cuf = new Vector3f();
    private final Vector3f cug = new Vector3f();
    private final Vector3f cuh = new Vector3f();
    private final Vector3f cui = new Vector3f();
    private final Vector3f cuj = new Vector3f();
    private final Quaternionf cuk = new Quaternionf();
    private final Quaternionf cul = new Quaternionf();
    private final Quaternionf cum = new Quaternionf();
    private final Quaternionf cun = new Quaternionf();
    private final Quaternionf cuo = new Quaternionf();
    private final Quaternionf cup = new Quaternionf();
    private final Quaternionf cuq = new Quaternionf();
    private final Quaternionf cur = new Quaternionf();
    private final Quaternionf cus = new Quaternionf();
    private final Quaternionf cut = new Quaternionf();
    private String cuu = null;
    private final Quaternionf cuv = new Quaternionf();

    public C02862_aDa(C02366_UI c02366_UI) {
        this.aCO = c02366_UI;
        this.playerId = c02366_UI != null ? c02366_UI.WM() : null;
        this.ctT = true;
    }

    public C02862_aDa(C02374_UQ c02374_UQ, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9) {
        this(c02374_UQ, string, bl, bl2, bl3, bl4, bl5, bl6, bl7, bl8, bl9, true);
    }

    public C02862_aDa(C02374_UQ c02374_UQ, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10) {
        this.aCO = c02374_UQ;
        this.playerId = c02374_UQ != null ? c02374_UQ.WM() : null;
        this.a(string, bl, bl2, bl3, bl4, bl5, bl6, bl7, bl8, bl9);
        this.ctT = bl10;
    }

    public void a(C02374_UQ c02374_UQ, UUID uUID) {
        this.aCO = c02374_UQ;
        this.playerId = uUID;
    }

    public C02862_aDa bsV() {
        this.ctT = false;
        return this;
    }

    public void a(String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9) {
        this.ctz = string;
        this.rB = bl;
        this.ctA = bl2;
        this.ctB = bl3;
        this.ctC = bl4;
        this.ctD = bl5;
        this.cqI = bl6;
        this.ctE = bl7;
        this.ctF = bl8;
        this.ctG = bl9;
    }

    public C02862_aDa g(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.ctH = d2;
        this.ctI = d3;
        this.ctJ = d4;
        this.ctK = d5;
        this.ctL = d6;
        this.ctM = d7;
        return this;
    }

    public C02862_aDa a(double d2, double d3, double d4, float f2, float f3, double d5, double d6, double d7, double d8, float f4, float f5, float f6, float f7) {
        this.ct = d2;
        this.cu = d3;
        this.cv = d4;
        this.ctN = f2;
        this.ctO = f3;
        this.ctP = d5;
        this.ctQ = d6;
        this.ctR = d7;
        this.ctS = d8;
        this.ctU = f4;
        this.ctV = f5;
        this.ctW = f6;
        this.ctX = f7;
        return this;
    }

    public C02862_aDa a(C02491_Wb c02491_Wb, double d2, double d3, double d4, float f2) {
        C02492_Wc c02492_Wc = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM);
        C02492_Wc c02492_Wc2 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM);
        C02492_Wc c02492_Wc3 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG);
        C02492_Wc c02492_Wc4 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG);
        C02492_Wc c02492_Wc5 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY);
        C02492_Wc c02492_Wc6 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD);
        Vector3f vector3f = C07002_bi.bBR();
        Vector3f vector3f2 = C07002_bi.bBR();
        this.cuj.set((Vector3fc)this.a(c02492_Wc6, C07002_bi.N(0.0f, -0.4f, 0.0f)));
        this.cuc.set((Vector3fc)this.a(c02492_Wc, vector3f.set(0.6f, 1.6f, 0.0f), vector3f2.set(0.0f, -0.7f, 0.0f)));
        this.cud.set((Vector3fc)this.a(c02492_Wc2, vector3f.set(-0.6f, 1.6f, 0.0f), vector3f2.set(0.0f, -0.7f, 0.0f)));
        this.cue.set((Vector3fc)this.a(c02492_Wc3, C07002_bi.N(0.0f, 0.7f, 0.0f)));
        this.cuf.set((Vector3fc)this.a(c02492_Wc4, C07002_bi.N(0.0f, 0.7f, 0.0f)));
        this.cug.set((Vector3fc)this.a(c02492_Wc5, vector3f.set(0.0f, 0.95f, -0.2f), vector3f2.set(0.0f, 0.0f, 0.0f)));
        this.cuh.set((Vector3fc)this.a(c02492_Wc5, vector3f.set(0.0f, 1.1f, -0.2f), vector3f2.set(0.0f, 0.0f, 0.0f)));
        this.cui.set((Vector3fc)this.a(c02492_Wc5, vector3f.set(0.0f, 1.2f, 0.0f), vector3f2.set(0.0f, 0.0f, 0.0f)));
        float f3 = this.ctU + (this.ctV - this.ctU) * f2;
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(-Math.toRadians((float)f3), 0.0f, 1.0f, 0.0f));
        this.cuc.rotate((Quaternionfc)quaternionf);
        this.cud.rotate((Quaternionfc)quaternionf);
        this.cug.rotate((Quaternionfc)quaternionf);
        this.cuh.rotate((Quaternionfc)quaternionf);
        this.cui.rotate((Quaternionfc)quaternionf);
        this.cuv.set((Quaternionfc)quaternionf);
        Vector3f vector3f3 = vector3f.set((float)this.ctH, (float)this.ctI, (float)this.ctJ);
        Vector3f vector3f4 = vector3f2.set((float)d2, (float)d3, (float)d4);
        Vector3f vector3f5 = vector3f4.lerp((Vector3fc)vector3f3, f2);
        this.cuc.add((Vector3fc)vector3f5);
        this.cud.add((Vector3fc)vector3f5);
        this.cue.add((Vector3fc)vector3f5);
        this.cuf.add((Vector3fc)vector3f5);
        this.cug.add((Vector3fc)vector3f5);
        this.cuh.add((Vector3fc)vector3f5);
        this.cui.add((Vector3fc)vector3f5);
        this.cuj.add((Vector3fc)vector3f5);
        this.cuk.set((Quaternionfc)quaternionf);
        this.cul.set((Quaternionfc)quaternionf);
        this.cuo.set((Quaternionfc)quaternionf);
        this.cup.set((Quaternionfc)quaternionf);
        this.cuq.set((Quaternionfc)quaternionf);
        this.cuk.mul((Quaternionfc)this.c(c02492_Wc));
        this.cul.mul((Quaternionfc)this.c(c02492_Wc2));
        this.cuo.mul((Quaternionfc)this.c(c02492_Wc5));
        this.cup.mul((Quaternionfc)this.c(c02492_Wc5));
        this.cuq.mul((Quaternionfc)this.c(c02492_Wc5));
        if (this.aCO instanceof C02761_aBf) {
            this.cum.set((Quaternionfc)quaternionf);
            this.cun.set((Quaternionfc)quaternionf);
            this.cur.set((Quaternionfc)quaternionf);
        } else {
            this.cum.set((Quaternionfc)this.b(c02492_Wc3));
            this.cun.set((Quaternionfc)this.b(c02492_Wc4));
            this.cur.set((Quaternionfc)this.b(c02492_Wc6));
        }
        return this;
    }

    private double k(Vector3dc vector3dc) {
        return vector3dc.x() * vector3dc.x() + vector3dc.z() * vector3dc.z();
    }

    public Vector3f a(C02492_Wc c02492_Wc, Vector3f vector3f) {
        float f2;
        float f3;
        Object object;
        float f4;
        boolean bl;
        if (c02492_Wc == null || this.aCO == null) {
            return vector3f;
        }
        float f5 = C05125_db.minecraft.US().akf();
        if (C05125_db.minecraft.Vt()) {
            f5 = 0.0f;
        }
        Matrix4f matrix4f = C07002_bi.bBX();
        boolean bl2 = bl = C05125_db.minecraft.UQ() != this.aCO;
        if ((C05125_db.getInstance().fr().is1_12AndUp() || bl) && this.aCO.lL()) {
            f4 = -0.125f;
            matrix4f.translate(0.0f, f4, 0.0f);
        }
        f4 = C02524_XH.y(f5, this.aCO.Yr(), this.aCO.Yq());
        float f6 = C02524_XH.y(f5, this.aCO.YC(), this.aCO.YD());
        if (this.aCO.XQ() && (object = this.aCO.Xi()) != null && object.WE()) {
            f4 = C02524_XH.y(f5, ((C02373_UP)object).Yr(), ((C02373_UP)object).Yq());
            f3 = f6 - f4;
            f2 = C02524_XH.cz(f3);
            if (f2 < -85.0f) {
                f2 = -85.0f;
            }
            if (f2 >= 85.0f) {
                f2 = 85.0f;
            }
            f4 = f6 - f2;
            if (f2 * f2 > 2500.0f) {
                f4 += f2 * 0.2f;
            }
        }
        if (this.aCO.YE() && this.aCO.Yy()) {
            matrix4f.translate(this.aCO.YI(), this.aCO.YJ(), this.aCO.YK());
        }
        if (this.aCO.YB()) {
            f4 += (float)(C02524_XH.cos((double)this.aCO.Xd() * 3.25) * java.lang.Math.PI * (double)0.4f);
        }
        if (!this.aCO.Yy()) {
            matrix4f.rotate(Math.toRadians((float)(180.0f - f4)), 0.0f, 1.0f, 0.0f);
        }
        if (this.aCO.Ys() > 0) {
            float f7 = ((float)this.aCO.Ys() + f5 - 1.0f) / 20.0f * 1.6f;
            if ((f7 = Math.sqrt((float)f7)) > 1.0f) {
                f7 = 1.0f;
            }
            matrix4f.rotate(Math.toRadians((float)(f7 * 90.0f)), 0.0f, 0.0f, 1.0f);
        } else if (this.aCO.Yx()) {
            matrix4f.rotateX(Math.toRadians((float)(-90.0f - this.aCO.WL())));
            matrix4f.rotateY(Math.toRadians((float)(((float)this.aCO.Xd() + f5) * -75.0f)));
        } else if (this.aCO.Yy()) {
            object = this.aCO.Yz();
            f3 = object != null ? C02358_UA.sleepDirectionToRotation((C02358_UA)((Object)object)) : f4;
            matrix4f.rotateY(Math.toRadians((float)f3));
            matrix4f.rotateZ(Math.toRadians((float)this.aCO.ca(f5)));
            matrix4f.rotateY(Math.toRadians((float)270.0f));
        }
        float f8 = this.aCO.bZ(f5);
        if (this.aCO.Yu()) {
            f3 = this.aCO.Yv() + f5;
            f2 = Math.clamp((float)0.0f, (float)1.0f, (float)(f3 * f3 / 100.0f));
            if (!this.aCO.Yx()) {
                matrix4f.rotateX(Math.toRadians((float)(f2 * (-90.0f - this.aCO.WL()))));
            }
            Vector3dc vector3dc = this.aCO.bY(f5);
            Vector3dc vector3dc2 = this.aCO.Yt();
            double d2 = this.k(vector3dc2);
            double d3 = this.k(vector3dc);
            if (d2 > 0.0 && d3 > 0.0) {
                double d4 = (vector3dc2.x() * vector3dc.x() + vector3dc2.z() * vector3dc.z()) / Math.sqrt((double)(d2 * d3));
                double d5 = vector3dc2.x() * vector3dc.z() - vector3dc2.z() * vector3dc.x();
                matrix4f.rotateY(Math.toRadians((float)((float)(C02524_XH.signum(d5) * Math.acos((double)Math.max((double)-1.0, (double)Math.min((double)1.0, (double)d4)))))));
            }
        } else if (f8 > 0.0f) {
            f3 = this.aCO.Xk() ? -90.0f - this.aCO.WL() : -90.0f;
            f2 = C02524_XH.e(f8, 0.0f, f3);
            matrix4f.rotateX(Math.toRadians((float)f2));
            if (this.aCO.Yw()) {
                matrix4f.translate(0.0f, -1.0f, 0.3f);
            }
        }
        matrix4f.scale(-1.0f, -1.0f, 1.0f);
        matrix4f.scale(0.9375f, 0.9375f, 0.9375f);
        f3 = -1.5078125f;
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            f3 = -1.501f;
        }
        matrix4f.translate(0.0f, f3, 0.0f);
        if (!C05125_db.getInstance().fr().is1_15AndUp() && this.aCO.lL()) {
            matrix4f.translate(0.0f, 0.2f, 0.0f);
        }
        f2 = 0.0625f;
        float f9 = c02492_Wc.afa();
        float f10 = c02492_Wc.afb();
        float f11 = c02492_Wc.afc();
        float f12 = c02492_Wc.aeX();
        float f13 = c02492_Wc.aeY();
        float f14 = c02492_Wc.aeZ();
        matrix4f.translate(f9 * f2, f10 * f2, f11 * f2);
        if (f14 != 0.0f) {
            matrix4f.rotate(f14, 0.0f, 0.0f, 1.0f);
        }
        if (f13 != 0.0f) {
            matrix4f.rotate(f13, 0.0f, 1.0f, 0.0f);
        }
        if (f12 != 0.0f) {
            matrix4f.rotate(f12, 1.0f, 0.0f, 0.0f);
        }
        Vector4f vector4f = C07002_bi.G(vector3f.x, vector3f.y, vector3f.z, 1.0f);
        matrix4f.transform(vector4f);
        return C07002_bi.N(vector4f.x, vector4f.y, vector4f.z);
    }

    public Quaternionf b(C02492_Wc c02492_Wc) {
        float f2;
        float f3;
        Object object;
        if (c02492_Wc == null || this.aCO == null) {
            return C07002_bi.bBW();
        }
        float f4 = C05125_db.minecraft.US().akf();
        if (C05125_db.minecraft.Vt()) {
            f4 = 0.0f;
        }
        Matrix4f matrix4f = C07002_bi.bBX();
        float f5 = C02524_XH.y(f4, this.aCO.Yr(), this.aCO.Yq());
        float f6 = C02524_XH.y(f4, this.aCO.YC(), this.aCO.YD());
        if (this.aCO.XQ() && (object = this.aCO.Xi()) != null && object.WE()) {
            f5 = C02524_XH.y(f4, ((C02373_UP)object).Yr(), ((C02373_UP)object).Yq());
            f3 = f6 - f5;
            f2 = C02524_XH.cz(f3);
            if (f2 < -85.0f) {
                f2 = -85.0f;
            }
            if (f2 >= 85.0f) {
                f2 = 85.0f;
            }
            f5 = f6 - f2;
            if (f2 * f2 > 2500.0f) {
                f5 += f2 * 0.2f;
            }
        }
        if (this.aCO.YB()) {
            f5 += (float)(C02524_XH.cos((double)this.aCO.Xd() * 3.25) * java.lang.Math.PI * (double)0.4f);
        }
        if (!this.aCO.Yy()) {
            matrix4f.rotate(Math.toRadians((float)(180.0f - f5)), 0.0f, 1.0f, 0.0f);
        }
        if (this.aCO.Ys() > 0) {
            float f7 = ((float)this.aCO.Ys() + f4 - 1.0f) / 20.0f * 1.6f;
            if ((f7 = Math.sqrt((float)f7)) > 1.0f) {
                f7 = 1.0f;
            }
            matrix4f.rotate(Math.toRadians((float)(f7 * 90.0f)), 0.0f, 0.0f, 1.0f);
        } else if (this.aCO.Yx()) {
            matrix4f.rotateX(Math.toRadians((float)(-90.0f - this.aCO.WL())));
            matrix4f.rotateY(Math.toRadians((float)(((float)this.aCO.Xd() + f4) * -75.0f)));
        } else if (this.aCO.Yy()) {
            object = this.aCO.Yz();
            f3 = object != null ? C02358_UA.sleepDirectionToRotation((C02358_UA)((Object)object)) : f5;
            matrix4f.rotateY(Math.toRadians((float)f3));
            matrix4f.rotateZ(Math.toRadians((float)this.aCO.ca(f4)));
            matrix4f.rotateY(Math.toRadians((float)270.0f));
        }
        float f8 = this.aCO.bZ(f4);
        matrix4f.scale(-1.0f, 1.0f, -1.0f);
        matrix4f.scale(0.9375f, 0.9375f, 0.9375f);
        if (this.aCO.Yu()) {
            f3 = this.aCO.Yv() + f4;
            f2 = Math.clamp((float)0.0f, (float)1.0f, (float)(f3 * f3 / 100.0f));
            if (!this.aCO.Yx()) {
                matrix4f.rotateX(-Math.toRadians((float)(f2 * (-90.0f - this.aCO.WL()))));
            }
            Vector3dc vector3dc = this.aCO.bY(f4);
            Vector3dc vector3dc2 = this.aCO.Yt();
            double d2 = this.k(vector3dc2);
            double d3 = this.k(vector3dc);
            if (d2 > 0.0 && d3 > 0.0) {
                double d4 = (vector3dc2.x() * vector3dc.x() + vector3dc2.z() * vector3dc.z()) / Math.sqrt((double)(d2 * d3));
                double d5 = vector3dc2.x() * vector3dc.z() - vector3dc2.z() * vector3dc.x();
                matrix4f.rotateY(Math.toRadians((float)((float)(C02524_XH.signum(d5) * Math.acos((double)Math.max((double)-1.0, (double)Math.min((double)1.0, (double)d4)))))));
            }
        } else if (f8 > 0.0f) {
            f3 = this.aCO.Xk() ? -90.0f - this.aCO.WL() : -90.0f;
            f2 = C02524_XH.e(f8, 0.0f, f3);
            matrix4f.rotateX(-Math.toRadians((float)f2));
        }
        f3 = c02492_Wc.aeX();
        f2 = c02492_Wc.aeY();
        float f9 = c02492_Wc.aeZ();
        if (f9 != 0.0f) {
            matrix4f.rotate(f9, 0.0f, 0.0f, 1.0f);
        }
        if (f2 != 0.0f) {
            matrix4f.rotate(-f2, 0.0f, 1.0f, 0.0f);
        }
        if (f3 != 0.0f) {
            matrix4f.rotate(f3, 1.0f, 0.0f, 0.0f);
        }
        return C07002_bi.bBW().setFromNormalized((Matrix4fc)matrix4f);
    }

    private Vector3f a(C02492_Wc c02492_Wc, Vector3f vector3f, Vector3f vector3f2) {
        float f2 = Math.toRadians((float)(c02492_Wc != null ? c02492_Wc.aeX() : 0.0f));
        float f3 = Math.toRadians((float)(c02492_Wc != null ? c02492_Wc.aeY() : 0.0f));
        float f4 = Math.toRadians((float)(c02492_Wc != null ? c02492_Wc.aeZ() : 0.0f));
        return this.a(f2, f3, f4, 16.0f, vector3f, vector3f2);
    }

    private Vector3f a(float f2, float f3, float f4, float f5, Vector3f vector3f, Vector3f vector3f2) {
        Quaternionf quaternionf = this.cus;
        quaternionf.setAngleAxis(f2, f5, 0.0f, 0.0f);
        vector3f2.rotate((Quaternionfc)quaternionf);
        quaternionf.setAngleAxis(f3, 0.0f, f5, 0.0f);
        vector3f2.rotate((Quaternionfc)quaternionf);
        quaternionf.setAngleAxis(f4, 0.0f, 0.0f, f5);
        vector3f2.rotate((Quaternionfc)quaternionf);
        vector3f.add((Vector3fc)vector3f2);
        return vector3f;
    }

    private Quaternionf c(C02492_Wc c02492_Wc) {
        float f2 = c02492_Wc != null ? c02492_Wc.aeX() : 0.0f;
        float f3 = c02492_Wc != null ? c02492_Wc.aeY() : 0.0f;
        float f4 = c02492_Wc != null ? c02492_Wc.aeZ() : 0.0f;
        Quaternionf quaternionf = this.cus;
        quaternionf.setAngleAxis(f3, 0.0f, 1.0f, 0.0f);
        Quaternionf quaternionf2 = this.cut;
        quaternionf2.setAngleAxis(f4, 0.0f, 0.0f, 1.0f);
        quaternionf2.mul((Quaternionfc)quaternionf);
        quaternionf.setAngleAxis(f2, 1.0f, 0.0f, 0.0f);
        return quaternionf2.mul((Quaternionfc)quaternionf);
    }

    private Quaternionf aa(float f2, float f3) {
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(f3, 1.0f, 0.0f, 0.0f));
        Quaternionf quaternionf2 = C07002_bi.a(C07002_bi.H(-f2, 0.0f, 1.0f, 0.0f));
        return quaternionf2.mul((Quaternionfc)quaternionf);
    }

    public boolean hQ(int n) {
        if (this.cua != n) {
            this.cua = n;
            return true;
        }
        return false;
    }

    public C02366_UI Rc() {
        return this.aCO;
    }

    public UUID bsW() {
        return this.playerId;
    }

    public String bsX() {
        return this.ctz;
    }

    public boolean lL() {
        return this.rB;
    }

    public boolean bsY() {
        return this.ctA;
    }

    public boolean bsZ() {
        return this.ctB;
    }

    public boolean bta() {
        return this.ctC;
    }

    public boolean btb() {
        return this.ctD;
    }

    public boolean bpy() {
        return this.cqI;
    }

    public double btc() {
        return this.ctH;
    }

    public double btd() {
        return this.ctI;
    }

    public double bte() {
        return this.ctJ;
    }

    public double btf() {
        return this.ct;
    }

    public double btg() {
        return this.cu;
    }

    public double bth() {
        return this.cv;
    }

    public float bti() {
        return this.ctN;
    }

    public float btj() {
        return this.ctO;
    }

    public double btk() {
        return this.ctP;
    }

    public double Xl() {
        return this.ctQ;
    }

    public double Xm() {
        return this.ctR;
    }

    public double Xn() {
        return this.ctS;
    }

    public boolean btl() {
        return this.ctF;
    }

    public boolean cB() {
        return this.ctG;
    }

    public boolean dH() {
        return this.ctT;
    }

    public float btm() {
        return this.ctU;
    }

    public float btn() {
        return this.ctV;
    }

    public float bto() {
        return this.ctW;
    }

    public float btp() {
        return this.ctX;
    }

    public Vector3f btq() {
        return this.cuc;
    }

    public Vector3f btr() {
        return this.cud;
    }

    public Vector3f bts() {
        return this.cue;
    }

    public Vector3f btt() {
        return this.cuf;
    }

    public Vector3f btu() {
        return this.cug;
    }

    public Vector3f btv() {
        return this.cuh;
    }

    public Vector3f btw() {
        return this.cui;
    }

    public Vector3f btx() {
        return this.cuj;
    }

    public Quaternionf bty() {
        return this.cuk;
    }

    public Quaternionf btz() {
        return this.cul;
    }

    public Quaternionf btA() {
        return this.cum;
    }

    public Quaternionf btB() {
        return this.cun;
    }

    public Quaternionf btC() {
        return this.cuo;
    }

    public Quaternionf btD() {
        return this.cup;
    }

    public Quaternionf btE() {
        return this.cuq;
    }

    public Quaternionf btF() {
        return this.cur;
    }

    public void free() {
        for (C02868_aDg c02868_aDg : this.ctY.values()) {
            c02868_aDg.free();
        }
        this.ctY.clear();
    }

    public C03090_aHq a(C02848_aDM.N03783_c n03783_c) {
        C02868_aDg c02868_aDg = this.ctY.get(n03783_c.brL());
        return c02868_aDg == null ? null : c02868_aDg.btV().byF();
    }

    public void a(C02848_aDM.N03783_c n03783_c, C03090_aHq c03090_aHq) {
        C02868_aDg c02868_aDg = this.c(n03783_c);
        c02868_aDg.btV().a(c03090_aHq);
    }

    public boolean a(C02848_aDM.N03783_c n03783_c, C02848_aDM.N03782_b n03782_b) {
        C02868_aDg c02868_aDg = this.c(n03783_c);
        C03093_aHt<C03090_aHq> c03093_aHt = c02868_aDg.btV();
        C03090_aHq c03090_aHq = c03093_aHt.byF();
        if (n03782_b == null) {
            return c03090_aHq != null;
        }
        return c03090_aHq == null || !n03782_b.equals(c03090_aHq.bym());
    }

    public void a(C02848_aDM.N03783_c n03783_c, int n) {
        this.c(n03783_c).hS(n);
    }

    public C03093_aHt<C03090_aHq> b(C02848_aDM.N03783_c n03783_c) {
        return this.c(n03783_c).btV();
    }

    public C02868_aDg c(C02848_aDM.N03783_c n03783_c) {
        Map<C02806_aCX, C02868_aDg> map = this.ctY;
        C02806_aCX c02806_aCX = n03783_c.brL();
        C02868_aDg c02868_aDg = map.get(c02806_aCX);
        if (c02868_aDg == null) {
            c02868_aDg = new C02868_aDg(n03783_c);
            map.put(c02806_aCX, c02868_aDg);
        }
        return c02868_aDg;
    }

    public C02866_aDe c(C02806_aCX c02806_aCX) {
        Map<C02806_aCX, C02866_aDe> map = this.ctZ;
        C02866_aDe c02866_aDe = map.get(c02806_aCX);
        if (c02866_aDe == null) {
            c02866_aDe = new C02866_aDe();
            map.put(c02806_aCX, c02866_aDe);
        }
        return c02866_aDe;
    }

    public void hi(boolean bl) {
        this.cub = bl;
    }

    public boolean btG() {
        return this.cub;
    }

    public void hR(int n) {
        this.aCp = n;
    }

    public int bpH() {
        return this.aCp;
    }

    public String btH() {
        return this.cuu;
    }

    public void lx(String string) {
        this.cuu = string;
    }

    public double btI() {
        return this.ctK;
    }

    public double btJ() {
        return this.ctL;
    }

    public double btK() {
        return this.ctM;
    }

    public Vector3f btL() {
        float f2 = C05125_db.minecraft.US().akf();
        float f3 = (float)this.btc();
        float f4 = (float)this.btd();
        float f5 = (float)this.bte();
        float f6 = (float)this.btI();
        float f7 = (float)this.btJ();
        float f8 = (float)this.btK();
        float f9 = C02524_XH.e(f2, f6, f3);
        float f10 = C02524_XH.e(f2, f7, f4);
        float f11 = C02524_XH.e(f2, f8, f5);
        return C07002_bi.N(f9, f10, f11);
    }
}

