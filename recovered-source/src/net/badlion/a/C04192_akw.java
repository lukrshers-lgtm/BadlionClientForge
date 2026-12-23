/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04192_akw
extends C04184_ako {
    private static final C02797_aCO brD = new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f);
    private static final C02797_aCO brE = new C02797_aCO(1.0f, 0.0f, 0.0f, 0.39215687f);
    private final List<N05341_a> brF = new ArrayList<N05341_a>();
    private final Set<C02367_UJ> brG = new HashSet<C02367_UJ>();

    public C04192_akw() {
        super(C04186_akq.TENACITY);
    }

    @Override
    public void aIp() {
    }

    @Override
    public void aIq() {
        this.brF.clear();
        this.brG.clear();
    }

    @Override
    public void KO() {
        for (C02367_UJ object : C05125_db.minecraft.kA().getEntities()) {
            C02373_UP c02373_UP;
            C02444_Vh c02444_Vh;
            if (!object.WP() || this.brG.contains(object) || (c02444_Vh = (c02373_UP = (C02373_UP)object).cI(0)).isEmpty() || !c02444_Vh.aaG().equals("coal_block")) continue;
            this.brG.add(object);
            this.brF.add(new N05341_a(c02373_UP));
        }
        Iterator<Object> iterator = this.brF.iterator();
        while (iterator.hasNext()) {
            N05341_a n05341_a = (N05341_a)iterator.next();
            n05341_a.tick();
            if (!n05341_a.aEl()) continue;
            iterator.remove();
        }
    }

    @Override
    public void cM(float f2) {
        for (N05341_a n05341_a : this.brF) {
            n05341_a.cM(f2);
        }
    }

    @Override
    public void a(C05249_ft c05249_ft) {
        if (!c05249_ft.lq().Ye()) {
            return;
        }
        N05341_a n05341_a = null;
        double d2 = 25.0;
        for (N05341_a n05341_a2 : this.brF) {
            double d3 = n05341_a2.z(c05249_ft.lq());
            if (!(d3 < d2)) continue;
            d2 = d3;
            n05341_a = n05341_a2;
        }
        if (n05341_a != null) {
            n05341_a.b(c05249_ft);
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.dojoTenacityHelper.isTrue();
    }

    private static class N05341_a {
        private final C02367_UJ brH;
        private final Vector3dc brI;
        private final Vector3d brJ = new Vector3d(0.0, 0.0, 0.0);
        private int brK = 0;
        private C02554_Xl brL = null;

        public N05341_a(C02367_UJ c02367_UJ) {
            this.brH = c02367_UJ;
            this.brI = this.aIz();
        }

        public void cM(float f2) {
            Vector3dc vector3dc = this.aIz();
            Vector3d vector3d = vector3dc.add(this.H(50.0), new Vector3d());
            C07034_ci.a(vector3dc, (Vector3dc)vector3d, brD, 3.0f, true, f2);
            if (this.brL != null) {
                C07034_ci.a(this.brL, brD, 3.0f, false, true, f2);
                C07034_ci.a(this.brL, brE, 3.0f, true, true, f2);
            }
        }

        public void b(C05249_ft c05249_ft) {
            Vector3dc vector3dc = this.aIA();
            Vector3d vector3d = new Vector3d(c05249_ft.lk(), c05249_ft.ll(), c05249_ft.lm());
            ++this.brK;
            this.brJ.add((Vector3dc)vector3d.sub(vector3dc, new Vector3d()));
        }

        private Vector3dc aIy() {
            if (this.brK == 0) {
                return this.brJ;
            }
            return this.brJ.div((double)this.brK, new Vector3d());
        }

        private Vector3dc aIz() {
            Vector3dc vector3dc = this.aIy();
            return new Vector3d(this.brH.lO() + vector3dc.get(0), this.brH.lP() + vector3dc.get(1), this.brH.lQ() + vector3dc.get(2));
        }

        private Vector3dc aIA() {
            return new Vector3d(this.brH.lO(), this.brH.lP(), this.brH.lQ());
        }

        private Vector3dc H(double d2) {
            Vector3dc vector3dc = this.aIA();
            return vector3dc.sub(this.brI, new Vector3d()).normalize(d2);
        }

        public void tick() {
            Vector3dc vector3dc = this.aIz();
            Vector3dc vector3dc2 = this.H(0.1);
            for (int i = 0; i < 500; ++i) {
                C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(vector3dc.x() + vector3dc2.x() * (double)i), (int)Math.floor(vector3dc.y() + vector3dc2.y() * (double)i), (int)Math.floor(vector3dc.z() + vector3dc2.z() * (double)i));
                C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
                if (c02541_XY.alX().akL() || c02541_XY.alX().akt() || c02541_XY.alX().aar()) continue;
                this.brL = c02554_Xl;
                return;
            }
            this.brL = null;
        }

        public boolean aEl() {
            return this.brH.isDead();
        }

        public double z(C02367_UJ c02367_UJ) {
            Vector3dc vector3dc = this.aIz();
            return vector3dc.distance(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
        }
    }
}

