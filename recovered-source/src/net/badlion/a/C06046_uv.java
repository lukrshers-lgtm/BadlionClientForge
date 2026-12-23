/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04065_aib;
import net.badlion.a.C05125_db;
import net.badlion.a.C05789_qC;
import net.badlion.a.C05969_tX;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public abstract class C06046_uv<T extends C04065_aib>
extends C05969_tX {
    private Collection<C03989_ahE> Pm = new ArrayList<C03989_ahE>();

    public C06046_uv(String string) {
        super(string, C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Finish", new Object[0]), true);
    }

    protected void update() {
        this.update(false);
    }

    protected void update(boolean bl) {
        this.cleanUp();
        T t = this.wP();
        if (t != null) {
            C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
            ((C04065_aib)t).init();
            this.Pm = ((C04065_aib)t).c(c03935_agD);
        } else if (bl) {
            C05125_db.getInstance().fI().f(new C05789_qC(C01883_LC.b("Failed to build preset! Please verify the values you entered.", new Object[0])));
        }
    }

    private void cleanUp() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        for (C03989_ahE c03989_ahE : this.Pm) {
            c03935_agD.b(c03935_agD.aAp(), c03989_ahE);
        }
    }

    @Override
    public void wK() {
        this.cleanUp();
        super.wK();
    }

    @Override
    public void wL() {
        this.update(true);
        super.wL();
    }

    @Override
    public void open() {
        super.open();
        this.update();
    }

    @Override
    public void close(boolean bl) {
        if (this.wM()) {
            super.close(bl);
        }
    }

    protected abstract T wP();

    protected C03981_agx wt() {
        float f2;
        float f3;
        Vector3dc vector3dc;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            vector3dc = c02374_UQ.bU(1.0f);
            f3 = c02374_UQ.WK();
            f2 = c02374_UQ.WL();
        } else {
            vector3dc = new Vector3d(0.0, 0.0, 0.0);
            f3 = 0.0f;
            f2 = 0.0f;
        }
        return new C03981_agx(vector3dc.x(), vector3dc.y(), vector3dc.z(), f3, f2, C04006_ahV.aBD());
    }
}

