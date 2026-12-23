/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04187_akr
extends C04184_ako {
    private static final C02797_aCO brp = new C02797_aCO(-65536);
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private C02367_UJ brr = null;
    private Vector3dc brs = null;
    private Vector3dc brt = null;
    private boolean bru = false;

    public C04187_akr() {
        super(C04186_akq.CONTROL);
    }

    @Override
    public void aIp() {
    }

    @Override
    public void aIq() {
        this.brr = null;
        this.brs = null;
        this.brt = null;
        this.bru = false;
    }

    @Override
    public void KO() {
        this.brt = this.brs;
        if (this.brr != null) {
            if (this.brs != null && this.brr.lO() == this.brr.Xy() && this.brr.lQ() == this.brr.XA()) {
                return;
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            int n = C06738_cJ.bgp() + 100;
            if (c04083_ait.dojoControlHelperPingAccounting.isFalse()) {
                n = 0;
            }
            Vector3d vector3d = new Vector3d(this.brr.lO() + (this.brr.lO() - this.brr.Xy()) * 20.0 * (double)n / 1000.0, this.brr.lP() + (this.brr.lP() - this.brr.Xz()) * 20.0 * (double)n / 1000.0, this.brr.lQ() + (this.brr.lQ() - this.brr.XA()) * 20.0 * (double)n / 1000.0);
            while (!C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T((int)vector3d.x(), (int)vector3d.y(), (int)vector3d.z())).alX().akL()) {
                vector3d.add(0.0, 0.1, 0.0);
            }
            this.brs = vector3d;
            this.bru = c04083_ait.dojoControlHelperHighlightHover.isTrue() && this.d(this.brs.x() - 1.0, this.brs.y(), this.brs.z() - 1.0, 2.0, 2.0);
        }
    }

    @Override
    public void cM(float f2) {
        if (this.brt == null) {
            return;
        }
        Vector3d vector3d = this.brs.sub(this.brt, new Vector3d());
        Vector3d vector3d2 = this.brt.add((Vector3dc)vector3d.mul((double)f2), new Vector3d());
        C07034_ci.a(vector3d2.x() - 0.5, vector3d2.y(), vector3d2.z() - 0.5, 1.0, 2.0, 1.0, this.bru ? brq : brp, false, 3.0f, true, f2);
    }

    @Override
    public void b(C05172_eV c05172_eV) {
        if (this.brr != null) {
            return;
        }
        if (c05172_eV.kw().WW()) {
            this.brr = c05172_eV.kw();
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.dojoControlHelper.isTrue();
    }

    private boolean d(double d2, double d3, double d4, double d5, double d6) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        Vector3d vector3d = c02374_UQ.WN().normalize(0.1, new Vector3d());
        Vector3d vector3d2 = c02374_UQ.Zq();
        if (!C05125_db.getInstance().fr().is1_16AndUp()) {
            vector3d2.add(0.0, (double)c02374_UQ.Zu(), 0.0);
        }
        double d7 = vector3d2.distance(d2 + d5 / 2.0, d3 + d6 / 2.0, d4 + d5 / 2.0);
        vector3d2.add((Vector3dc)vector3d.normalize(d7 - d5 - d6, new Vector3d()));
        for (double d8 = d7 - d5 - d6; d8 < d7 + d5 + d6; d8 += 0.1) {
            if (d2 < vector3d2.x() && d2 + d5 > vector3d2.x() && d3 < vector3d2.y() && d3 + d6 > vector3d2.y() && d4 < vector3d2.z() && d4 + d5 > vector3d2.z()) {
                return true;
            }
            vector3d2.add((Vector3dc)vector3d);
        }
        return false;
    }
}

