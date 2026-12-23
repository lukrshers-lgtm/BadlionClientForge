/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package net.badlion.a;

import net.badlion.a.C01988_NB;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06634_aL;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C02035_Nw {
    private static final Logger LOGGER = LogManager.getLogger(C02035_Nw.class);
    private final C02804_aCV Cf;
    private final C03379_aNN aAQ;
    private final C01988_NB aAR;
    private final float aAS;
    private final float yOffset;

    public C02035_Nw(C02804_aCV c02804_aCV, C01988_NB c01988_NB, float f2, float f3) {
        this.Cf = c02804_aCV;
        this.aAR = c01988_NB;
        this.aAS = f2;
        this.yOffset = f3;
        this.aAQ = C05125_db.getInstance().eY().a(this.Cf.brv(), this.Cf.brw());
    }

    public void render() {
        Object object;
        if (!C05125_db.getInstance().eY().Q(this.Cf)) {
            LOGGER.info("Failed to bind icon texture for cosmetic id: {}", (Object)this.Cf.brv());
            return;
        }
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = this.aAR.aBE.getX() - c02460_Vx.act();
        double d3 = this.aAR.aBE.getY() - c02460_Vx.acu();
        double d4 = this.aAR.aBE.lg() - c02460_Vx.acv();
        float f2 = -this.aAR.getScale();
        C05125_db.iW.aet();
        C05125_db.iW.z(d2, d3, d4);
        if (!C05125_db.getInstance().fr().is1_15AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
            if (!((C06634_aL)object).useFullbright()) {
                GL13.glMultiTexCoord2f((int)33985, (float)(this.aAR.aBM & 0xFFFF), (float)(this.aAR.aBM >> 16));
            }
        }
        C05125_db.iW.A(-C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(-f2, -f2, f2);
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        object = this.Cf.getModColor();
        boolean bl = this.Cf.brv() == 1;
        boolean bl2 = bl && ((C02797_aCO)object).brk();
        int n = bl && !((C02797_aCO)object).brk() ? ((C02797_aCO)object).brd() : -1;
        int n2 = 0x1E000000 | n & 0xFFFFFF;
        float f3 = this.aAS / 2.0f;
        if (C05125_db.getInstance().fr().is1_19_4AndUp()) {
            f3 += (float)this.getWidth();
        }
        float f4 = -f3 - 0.25f;
        float f5 = this.yOffset - 0.75f;
        float f6 = -f3 + 8.25f;
        float f7 = this.yOffset + 8.0f;
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        float f10 = -0.8f + this.yOffset;
        if (bl2) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.dg(7425);
            int n3 = ((C02797_aCO)object).brd();
            ((C02797_aCO)object).setColor(0x1EFFFFFF & n3);
            C05125_db.iY.a((double)f4, (double)f10, 0.0f, 0.0f, f8, f9, f8, f9, (C02797_aCO)object, this.aAR.aBM);
            ((C02797_aCO)object).setColor(n3);
        } else {
            C05125_db.iY.a((double)f4, (double)f10, 0.0f, 0.0f, f8, f9, f8, f9, this.aAR.aBM, n2);
        }
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        if (bl2) {
            C05125_db.iY.a((double)f4, (double)f10, 0.0f, 0.0f, f8, f9, f8, f9, (C02797_aCO)object, this.aAR.aBM);
            C05125_db.iW.dg(7424);
        } else {
            C05125_db.iY.a((double)f4, (double)f10, 0.0f, 0.0f, f8, f9, f8, f9, this.aAR.aBM, n);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    public int getWidth() {
        return this.aAQ.bHD().getIconWidth();
    }

    public C02804_aCV CH() {
        return this.Cf;
    }
}

