/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02802_aCT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02843_aDH;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02868_aDg;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;

public class C02853_aDR
extends C02843_aDH {
    private final C02848_aDM.N03782_b cwv = new C02848_aDM.N03782_b("flapping.md5anim", 80, false);

    public C02853_aDR(C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        super("assets/minecraft/blc/textures/cosmetics/wing/models/", c02848_aDM, c02807_aCY);
    }

    @Override
    public C02848_aDM.N03782_b b(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        return this.cwv;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV, C02848_aDM.N03783_c n03783_c) {
        C03093_aHt<C03090_aHq> c03093_aHt;
        C02868_aDg c02868_aDg = c02862_aDa.c(n03783_c);
        C02802_aCT c02802_aCT = c02868_aDg.bua();
        long l = System.currentTimeMillis();
        long l2 = c02802_aCT.csz;
        if (l2 == -1L) {
            super.a(c02862_aDa, c02804_aCV);
        }
        if ((c03093_aHt = c02868_aDg.btV()).byF() == null) {
            return false;
        }
        C06920_aF.glPushMatrix();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        C06920_aF.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
        C06920_aF.glTranslatef(0.0f, 0.165f, -0.15f);
        C06920_aF.glScaled(0.1, 0.1, 0.1);
        if (c02862_aDa.lL()) {
            C06920_aF.glRotatef(30.0f, 1.0f, 0.0f, 0.0f);
        }
        float f2 = c02862_aDa.lL() ? 1.4f : 0.0f;
        float f3 = c02862_aDa.bta() ? 0.5f : 0.0f;
        C06920_aF.glTranslatef(0.0f, f3, -f2);
        float f4 = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
        C05125_db.iW.r(f4, f4, f4);
        c02802_aCT.csz = c02802_aCT.csz == -1L ? l : c02802_aCT.csz;
        long l3 = l - c02802_aCT.csz;
        C02797_aCO c02797_aCO = C05125_db.getInstance().eY().X(c02804_aCV);
        switch (this.c(c02862_aDa, c02804_aCV)) {
            default: {
                if (C05125_db.getInstance().fr().is1_17AndUp()) {
                    C05125_db.iW.aek();
                }
                C06920_aF.glTranslatef(-1.25f, 0.0f, 0.0f);
                c03093_aHt.a((float)l3 / 1000.0f, c02797_aCO);
                C05125_db.iW.r(-1.0f, 1.0f, 1.0f);
                C06920_aF.glTranslatef(-2.5f, 0.0f, 0.0f);
                c03093_aHt.a(0.0f, c02797_aCO);
                if (!C05125_db.getInstance().fr().is1_17AndUp()) break;
                C05125_db.iW.aej();
                break;
            }
            case DOUBLE: {
                c03093_aHt.a((float)l3 / 1000.0f, c02797_aCO);
            }
        }
        c02802_aCT.csz = l;
        C06920_aF.glPopMatrix();
        return true;
    }

    protected N03789_a c(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        return N03789_a.SINGLE;
    }

    protected static enum N03789_a {
        SINGLE,
        DOUBLE;

    }
}

