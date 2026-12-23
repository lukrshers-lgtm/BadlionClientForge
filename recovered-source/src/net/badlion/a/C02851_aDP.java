/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02801_aCS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02843_aDH;
import net.badlion.a.C02846_aDK;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02868_aDg;
import net.badlion.a.C02875_aDn;
import net.badlion.a.C02984_aFq;
import net.badlion.a.C03088_aHo;
import net.badlion.a.C03089_aHp;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03382_aNQ;
import net.badlion.a.C03388_aNW;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Vector3f;

public class C02851_aDP
extends C02843_aDH {
    private final C02848_aDM.N03782_b cwp = new C02848_aDM.N03782_b("shoulder.md5anim");
    private final C02848_aDM.N03782_b cwq = new C02848_aDM.N03782_b("air.md5anim");
    private final C02848_aDM.N03782_b cwr = new C02848_aDM.N03782_b("head.md5anim");
    private final C02984_aFq cws;
    private String cwt;
    private final Vector3f cve = new Vector3f();

    public C02851_aDP(C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        super("assets/minecraft/blc/textures/cosmetics/pet/models/", c02848_aDM, c02807_aCY);
        this.cws = new C02984_aFq();
    }

    @Override
    public C02848_aDM.N03782_b b(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        C02806_aCX c02806_aCX;
        Object object;
        C02875_aDn c02875_aDn = c02804_aCV.brH();
        C02875_aDn.N03814_a n03814_a = c02875_aDn.buy();
        if (c02862_aDa.cB()) {
            n03814_a = C02875_aDn.N03814_a.AIR;
        }
        if (!c02862_aDa.cB() && c02862_aDa.btH() != null && (object = c02875_aDn.lB(c02862_aDa.btH())) != null) {
            return object;
        }
        object = C05125_db.getInstance().eY();
        C03379_aNN c03379_aNN = ((C02807_aCY)object).a(c02806_aCX = c02804_aCV.brL());
        C03388_aNW c03388_aNW = c03379_aNN.bHC().bIb().bIo();
        if (c03388_aNW == C03388_aNW.POSE_SWITCH) {
            int n;
            C02848_aDM.N03782_b n03782_b;
            C03088_aHo c03088_aHo = ((C02807_aCY)object).bsv().a((C02846_aDK)this, this.cwr, c02804_aCV);
            if (c03088_aHo == C02848_aDM.cvZ && n03814_a == C02875_aDn.N03814_a.HEAD) {
                n03814_a = C02875_aDn.N03814_a.SHOULDER;
            }
            switch (n03814_a) {
                case HEAD: {
                    n03782_b = this.cwr;
                    n = 2;
                    break;
                }
                case SHOULDER: {
                    n03782_b = this.cwp;
                    n = 1;
                    break;
                }
                case AIR: {
                    n03782_b = this.cwq;
                    n = 0;
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected value: " + (Object)((Object)n03814_a));
                }
            }
            c02862_aDa.c(((C02807_aCY)object).bsv().e(c02806_aCX)).hS(n);
            return n03782_b;
        }
        if (c03388_aNW == C03388_aNW.FRAME_CYCLE) {
            int n = ((C02807_aCY)object).a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
            int n2 = (int)Math.floor((double)n / (double)c03379_aNN.bHC().bIb().bIp());
            return new C02848_aDM.N03782_b("frame-" + n2 + ".md5anim");
        }
        return null;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV, C02848_aDM.N03783_c n03783_c) {
        float f2;
        this.a(c02862_aDa, c02804_aCV);
        C02868_aDg c02868_aDg = c02862_aDa.c(n03783_c);
        C03093_aHt<C03090_aHq> c03093_aHt = c02868_aDg.btV();
        if (c03093_aHt.byF() == null) {
            return false;
        }
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brv(), C03374_aNI.PET);
        C03382_aNQ c03382_aNQ = c03379_aNN.bHC();
        C02875_aDn.N03815_b n03815_b = C02875_aDn.N03815_b.RIGHT;
        C02875_aDn.N03814_a n03814_a = C02875_aDn.N03814_a.SHOULDER;
        String string = "";
        float f3 = 1.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        boolean bl = true;
        long l = 0L;
        C02875_aDn c02875_aDn = c02804_aCV.brH();
        if (c02875_aDn != null) {
            n03815_b = c02875_aDn.bux();
            n03814_a = c02875_aDn.buy();
            string = c02875_aDn.buz();
            f3 = c02875_aDn.buB();
            f4 = c02875_aDn.bpp();
            f5 = c02875_aDn.bpq();
            f6 = c02875_aDn.bpr();
            bl = c02875_aDn.buv();
            l = c02875_aDn.buw();
            c02875_aDn.a(c03382_aNQ);
        }
        boolean bl2 = c02862_aDa.btG();
        Vector3f vector3f = this.cve;
        C02851_aDP.a(vector3f, c02862_aDa, n03814_a, n03815_b, f4, f5, f6, bl2);
        float f7 = vector3f.x;
        float f8 = vector3f.y;
        float f9 = vector3f.z;
        C06920_aF.glPushMatrix();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD, 0.0625f);
            if (n03814_a != C02875_aDn.N03814_a.HEAD) {
                f8 -= 0.25f;
                f7 += n03815_b == C02875_aDn.N03815_b.RIGHT ? -0.2f : 0.2f;
            }
        }
        C06920_aF.glPushMatrix();
        C03446_aOb c03446_aOb = c03379_aNN.bHz();
        float f10 = n03815_b == C02875_aDn.N03815_b.RIGHT || n03814_a == C02875_aDn.N03814_a.HEAD ? c03446_aOb.bpp() : -c03446_aOb.bpp();
        float f11 = -c03446_aOb.bpq();
        float f12 = f2 = n03815_b == C02875_aDn.N03815_b.RIGHT || n03814_a == C02875_aDn.N03814_a.HEAD ? c03446_aOb.bpr() : -c03446_aOb.bpr();
        if (!bl2 && n03814_a == C02875_aDn.N03814_a.HEAD) {
            C06920_aF.glRotatef(c02862_aDa.bto() - c02862_aDa.bti(), 0.0f, 1.0f, 0.0f);
            C06920_aF.glRotatef(c02862_aDa.btp(), 1.0f, 0.0f, 0.0f);
        }
        C06920_aF.glTranslatef(f10, f11, f2);
        C06920_aF.glTranslatef(f7, f8, f9);
        C06920_aF.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        C06920_aF.glScaled(c03446_aOb.getScale(), c03446_aOb.getScale(), c03446_aOb.getScale());
        C06920_aF.glScaled(0.1, 0.1, 0.1);
        C02801_aCS c02801_aCS = c02868_aDg.btY();
        long l2 = System.currentTimeMillis();
        c02801_aCS.csz = c02801_aCS.csz == -1L ? l2 : c02801_aCS.csz;
        long l3 = l2 - c02801_aCS.csz;
        if (c02801_aCS.csB != -1L) {
            if (l2 < c02801_aCS.csB) {
                bl = false;
            } else {
                c02801_aCS.csB = -1L;
            }
        }
        if (!Objects.equals(this.cwt, c02862_aDa.btH())) {
            this.cwt = c02862_aDa.btH();
            bl = false;
        }
        this.a(c03093_aHt, c02804_aCV, c02862_aDa, c03382_aNQ);
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        if (c02797_aCO == null) {
            c02797_aCO = C02797_aCO.afV;
        }
        c03093_aHt.b((float)l3 / 1000.0f, bl, c02797_aCO);
        C05125_db.iW.aej();
        C05125_db.iW.dg(7424);
        C05125_db.iW.adX();
        float f13 = c03093_aHt.byF().bye();
        if (bl && f13 < c02801_aCS.csA && c02801_aCS.csB == -1L) {
            c02801_aCS.csB = l2 + l;
            if (c02862_aDa.btH() != null) {
                c02862_aDa.lx(null);
            }
        }
        c02801_aCS.csz = l2;
        c02801_aCS.csA = f13;
        this.cws.o(new C02984_aFq.N03933_a(c02804_aCV, c02862_aDa, c03093_aHt, f7, f8, f9));
        C06920_aF.glPopMatrix();
        if (string != null && !string.isEmpty() && c02862_aDa.dH() && (!c02862_aDa.cB() || C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().isFalse())) {
            this.a(c02875_aDn.buD(), c02862_aDa, c02868_aDg, f3, f7, f8, f9);
        }
        C06920_aF.glPopMatrix();
        return true;
    }

    private void a(C03093_aHt c03093_aHt, C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, C03382_aNQ c03382_aNQ) {
        if (c02804_aCV.brv() == 14 || c02804_aCV.brv() == 15) {
            C03090_aHq c03090_aHq = (C03090_aHq)c03093_aHt.byF();
            int n = (int)(c03090_aHq.bye() * (float)c03090_aHq.byn().byg());
            int n2 = 8;
            if (n < 73 || n > 156) {
                c03093_aHt.hZ(n2);
            } else {
                c03093_aHt.ia(n2);
            }
        }
        if (c03382_aNQ.bIc() && c02862_aDa.dH()) {
            C05125_db.iW.adW();
        } else {
            C05125_db.iW.adX();
        }
        if (c03382_aNQ.bId()) {
            C05125_db.iW.aej();
        } else {
            C05125_db.iW.aek();
        }
        int n = c03382_aNQ.bHV() ? 7425 : 7424;
        C05125_db.iW.dg(n);
    }

    private void a(C02555_Xm c02555_Xm, C02862_aDa c02862_aDa, C02868_aDg c02868_aDg, float f2, float f3, float f4, float f5) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (c03906_afb.o(null) || c02862_aDa.lL() || C06405_m.apd) {
            return;
        }
        C06920_aF.glPushMatrix();
        C03090_aHq c03090_aHq = c02868_aDg.btV().byF();
        List<C03089_aHp> list = c03090_aHq.byd();
        C03089_aHp c03089_aHp = c03090_aHq.byd().size() > 1 ? list.get(1) : list.get(0);
        C06920_aF.glTranslatef(f3 + c03089_aHp.cAn.x * 0.1f, f4 - 0.5f - c03089_aHp.cAn.z * 0.1f, f5 + c03089_aHp.cAn.y * 0.1f);
        C06920_aF.glRotatef(-c02862_aDa.bti(), 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(C05125_db.minecraft.getRenderManager().getPlayerViewY() - 180.0f, 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(-C05125_db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
        float f6 = 0.015f * f2;
        C06920_aF.glScaled(f6, f6, f6);
        C05125_db.iW.adX();
        C05125_db.iW.dM(false);
        C05125_db.iW.aea();
        C05125_db.iW.aen();
        C05125_db.iW.adY();
        C06405_m.a(c02862_aDa.bsW(), false, c02555_Xm, null, true, true, c03906_afb.isBadlionFont(), c02862_aDa.bpH());
        C05125_db.iW.adW();
        C05125_db.iW.dM(true);
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C06920_aF.glPopMatrix();
    }

    public static void a(Vector3f vector3f, C02862_aDa c02862_aDa, C02875_aDn.N03814_a n03814_a, C02875_aDn.N03815_b n03815_b, float f2, float f3, float f4, boolean bl) {
        vector3f.z = 0.0f;
        vector3f.y = 0.0f;
        vector3f.x = 0.0f;
        if (!bl) {
            if (n03814_a == C02875_aDn.N03814_a.HEAD) {
                vector3f.y -= 0.5f;
                if (c02862_aDa.btb()) {
                    vector3f.y -= 0.066f;
                } else if (c02862_aDa.Rc().a(C02379_UV.HAT)) {
                    vector3f.y -= 0.03f;
                }
                if (c02862_aDa.lL()) {
                    vector3f.y += 0.08f;
                }
                vector3f.x += f2;
                vector3f.y -= f3;
                vector3f.z += f4;
            } else {
                vector3f.x = vector3f.x + (n03815_b == C02875_aDn.N03815_b.RIGHT ? f2 : -f2);
                vector3f.y -= f3;
                vector3f.z = vector3f.z + (n03815_b == C02875_aDn.N03815_b.RIGHT ? f4 : -f4);
                if (n03814_a == C02875_aDn.N03814_a.AIR) {
                    vector3f.x = vector3f.x + (n03815_b == C02875_aDn.N03815_b.RIGHT ? -0.15f : 0.15f);
                    vector3f.y -= 0.1f;
                }
            }
        } else {
            n03815_b = C02875_aDn.N03815_b.RIGHT;
        }
        if (bl || n03814_a != C02875_aDn.N03814_a.HEAD) {
            vector3f.x = n03815_b == C02875_aDn.N03815_b.RIGHT ? (vector3f.x -= 0.45f) : (vector3f.x += 0.45f);
        }
        if (c02862_aDa.lL()) {
            vector3f.y += 0.18f;
        }
    }
}

