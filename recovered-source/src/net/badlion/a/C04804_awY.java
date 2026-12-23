/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02597_Yb;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04803_awX;
import net.badlion.a.C04805_awZ;
import net.badlion.a.C04860_axb;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04804_awY
extends C04803_awX {
    private static final Logger LOGGER = LogManager.getLogger(C04804_awY.class);

    @Override
    public C04786_awG v(C02425_VO c02425_VO) {
        C02444_Vh c02444_Vh = C04805_awZ.w(c02425_VO);
        C02597_Yb c02597_Yb = C05125_db.minecraft.Vr().anc();
        c02597_Yb.h(c02425_VO);
        C04860_axb c04860_axb = new C04860_axb(c02444_Vh, c02597_Yb.amY().getX(), c02597_Yb.amY().getY(), c02597_Yb.amY().getZ(), c02597_Yb.amZ());
        for (C02597_Yb.N03494_a n03494_a : c02597_Yb.amX()) {
            C02554_Xl c02554_Xl = n03494_a.ZC();
            C02425_VO c02425_VO2 = n03494_a.anb();
            c04860_axb.a(c02554_Xl, n03494_a.ana());
            if (c02425_VO2 == null) continue;
            try {
                c02425_VO2.o("x", c02554_Xl.getX());
                c02425_VO2.o("y", c02554_Xl.getY());
                c02425_VO2.o("z", c02554_Xl.getZ());
                C02378_UU c02378_UU = C05125_db.minecraft.Vq().f(c02425_VO2);
                if (c02378_UU == null) continue;
                c04860_axb.a(c02554_Xl, c02378_UU);
            }
            catch (Exception exception) {
                LOGGER.error("TileEntity failed to load properly!", (Throwable)exception);
            }
        }
        return c04860_axb;
    }

    @Override
    public boolean a(C02425_VO c02425_VO, C04786_awG c04786_awG) {
        Object object;
        Object object2;
        C02597_Yb c02597_Yb = C05125_db.minecraft.Vr().anc();
        c02597_Yb.j(C05125_db.minecraft.Vs().T(c04786_awG.getWidth(), c04786_awG.getHeight(), c04786_awG.getLength()));
        c02597_Yb.eT(c04786_awG.amZ());
        for (C02554_Xl object3 : C05125_db.minecraft.Vs().c(C05125_db.minecraft.Vs().anp(), c02597_Yb.amY().M(-1, -1, -1))) {
            object2 = c04786_awG.l(object3);
            if (object2 != null) {
                object = C05125_db.minecraft.Vq().b((C02378_UU)object2);
                object.eo("x");
                object.eo("y");
                object.eo("z");
            } else {
                object = null;
            }
            c02597_Yb.a(C05125_db.minecraft.Vr().a(object3, c04786_awG.k(object3), (C02425_VO)object));
        }
        for (C02367_UJ c02367_UJ : c04786_awG.getEntities()) {
            try {
                object2 = C05125_db.minecraft.Vq().adx();
                c02367_UJ.b((C02425_VO)object2);
                object = C05125_db.minecraft.Vs().T(C02524_XH.w(c02367_UJ.lO()), C02524_XH.w(c02367_UJ.lP()), C02524_XH.w(c02367_UJ.lQ()));
                c02597_Yb.a(C05125_db.minecraft.Vr().a((Vector3dc)new Vector3d(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ()), (C02554_Xl)object, (C02425_VO)object2));
            }
            catch (Throwable throwable) {
                LOGGER.error("Entity {} failed to save, skipping!", (Object)c02367_UJ, (Object)throwable);
            }
        }
        c02597_Yb.d(c02425_VO);
        return true;
    }

    @Override
    public String getName() {
        return "Structure";
    }

    @Override
    public String getExtension() {
        return ".nbt";
    }
}

