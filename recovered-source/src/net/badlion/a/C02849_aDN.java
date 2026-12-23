/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02497_Wh;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02800_aCR;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02843_aDH;
import net.badlion.a.C02846_aDK;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02868_aDg;
import net.badlion.a.C02923_aEi;
import net.badlion.a.C02983_aFp;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Vector3f;

public class C02849_aDN
extends C02843_aDH {
    private final C02848_aDM.N03782_b cwk = new C02848_aDM.N03782_b("animation.md5anim");
    private final C02848_aDM.N03782_b cwl = new C02848_aDM.N03782_b("animation_1.md5anim");
    private final C02983_aFp cwm = new C02983_aFp();

    public C02849_aDN(C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        super("assets/minecraft/blc/textures/cosmetics/hat/models/", c02848_aDM, c02807_aCY);
    }

    @Override
    public String ak(C02804_aCV c02804_aCV) {
        switch (c02804_aCV.brw()) {
            case EARS: {
                return "assets/minecraft/blc/textures/cosmetics/ears/models/";
            }
            case TAIL: {
                return "assets/minecraft/blc/textures/cosmetics/tail/models/";
            }
        }
        return super.ak(c02804_aCV);
    }

    @Override
    public C02848_aDM.N03782_b b(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C03445_aOa c03445_aOa = c02807_aCY.b(c02804_aCV.brL());
        switch (c03445_aOa.bIw().bIF()) {
            default: {
                return this.cwk;
            }
            case MOVE: 
        }
        if (C02524_XH.length((float)c02862_aDa.Xl(), (float)c02862_aDa.Xn()) > 0.05f) {
            return this.cwl;
        }
        return this.cwk;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV, C02848_aDM.N03783_c n03783_c) {
        Object object;
        Object object2;
        this.a(c02862_aDa, c02804_aCV);
        C02868_aDg c02868_aDg = c02862_aDa.c(n03783_c);
        C03093_aHt<C03090_aHq> c03093_aHt = c02868_aDg.btV();
        if (c03093_aHt.byF() == null) {
            return false;
        }
        C02497_Wh c02497_Wh = this.an(c02804_aCV);
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHeadCosmeticsWithHelmet().isFalse() && c02497_Wh == C02497_Wh.HEAD && (object2 = C05125_db.minecraft.kA()) != null && (object = object2.q(c02862_aDa.bsW())) != null && !object.cI(4).isEmpty()) {
            return false;
        }
        object2 = C05125_db.getInstance().eY();
        object = ((C02807_aCY)object2).a(c02804_aCV.brv(), c02804_aCV.brw());
        Map<String, C03445_aOa> map = ((C02807_aCY)object2).bsC().btT().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C03445_aOa c03445_aOa = map.get(((C03379_aNN)object).bHJ());
        double d2 = c03445_aOa.getScale();
        try (C06920_aF.N08490_b n08490_b = C06920_aF.push(true);){
            if (c02491_Wb != null) {
                switch (c02497_Wh) {
                    case HEAD: {
                        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD, 0.0625f);
                        break;
                    }
                    case BODY: {
                        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
                    }
                }
            }
            if (c02862_aDa.bsW() != null) {
                d2 += C02923_aEi.cxr.a(c02804_aCV, ((C03379_aNN)object).bHJ(), c02862_aDa);
            }
            C05125_db.iW.aer();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.aep();
            C05125_db.iW.adX();
            if (c02862_aDa.lL()) {
                this.am(c02804_aCV);
            }
            Vector3f vector3f = c03445_aOa.bIv();
            C05125_db.iW.s(vector3f.x, -vector3f.y, vector3f.z);
            C05125_db.iW.A(90.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.y(d2, d2, d2);
            C02800_aCR c02800_aCR = c02868_aDg.btZ();
            if (c02800_aCR.csz == -1L) {
                ((C02807_aCY)object2).bsv().a((C02846_aDK)this, c02862_aDa, c02804_aCV);
            }
            long l = System.currentTimeMillis();
            c02800_aCR.csz = c02800_aCR.csz == -1L ? l : c02800_aCR.csz;
            long l2 = l - c02800_aCR.csz;
            c03093_aHt.cM((float)l2 / 1000.0f);
            c02800_aCR.csz = l;
            this.cwm.o(new C02983_aFp.N03931_a(c02804_aCV, c02862_aDa, c03445_aOa.bIv().x, c03445_aOa.bIv().y, c03445_aOa.bIv().z));
        }
        return true;
    }

    private void am(C02804_aCV c02804_aCV) {
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7 && c02804_aCV.brv() != 24 && c02804_aCV.brv() != 26 && !C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.iW.s(0.0f, 0.2f, 0.0f);
        }
    }

    private C02497_Wh an(C02804_aCV c02804_aCV) {
        if (c02804_aCV.brw() == C03374_aNI.NECK || c02804_aCV.brw() == C03374_aNI.TAIL || c02804_aCV.brw() == C03374_aNI.BELT || c02804_aCV.brw() == C03374_aNI.BACK) {
            return C02497_Wh.BODY;
        }
        return C02497_Wh.HEAD;
    }
}

