/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C05125_db;
import org.joml.Vector3d;

public class C04064_aia
extends C04006_ahV {
    private float rO;
    private Vector3d pos = null;
    private Vector3d bgo = null;

    public C04064_aia(C04009_ahY c04009_ahY) {
        super(c04009_ahY);
    }

    @Override
    protected void aBC() {
        if (C05125_db.getInstance().fC().ayw() && C05125_db.getInstance().fC().ayu().isPaused() && this.pos != null && this.bgo != null) {
            double d2 = this.bgo.x + (this.pos.x - this.bgo.x) * (double)this.rO;
            double d3 = this.bgo.y + (this.pos.y - this.bgo.y) * (double)this.rO;
            double d4 = this.bgo.z + (this.pos.z - this.bgo.z) * (double)this.rO;
            this.bfY.n(d2, d3, d4);
        }
    }

    @Override
    protected void endUpdate() {
    }

    @Override
    protected void P(float f2, float f3) {
    }

    @Override
    protected void Q(float f2, float f3) {
    }

    @Override
    protected void R(float f2, float f3) {
    }

    @Override
    protected void S(float f2, float f3) {
    }

    @Override
    protected void T(float f2, float f3) {
    }

    @Override
    protected void U(float f2, float f3) {
    }

    @Override
    public void tick() {
        if (C05125_db.getInstance().fC().ayw() && C05125_db.getInstance().fC().ayu().isPaused()) {
            this.bgo = this.pos == null ? this.bfY.dN() : new Vector3d(this.pos.x, this.pos.y, this.pos.z);
            this.bfY.forceUpdate();
            this.pos = this.bfY.dM();
        } else {
            this.pos = null;
            this.bgo = null;
        }
        super.tick();
    }

    protected void cV(float f2) {
        this.rO = f2;
    }
}

