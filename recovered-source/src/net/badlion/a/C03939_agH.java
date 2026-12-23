/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import net.badlion.a.C03938_agG;
import net.badlion.a.C03996_ahL;
import net.badlion.a.C03997_ahM;
import org.joml.Vector3d;

class C03939_agH
extends C03996_ahL<Vector3d> {
    final /* synthetic */ C03938_agG bef;

    C03939_agH(C03938_agG c03938_agG, C03997_ahM c03997_ahM, boolean bl) {
        this.bef = c03938_agG;
        super(c03997_ahM, bl);
    }

    public double d(Vector3d vector3d) {
        return vector3d.x;
    }

    @Override
    public Vector3d a(Vector3d vector3d, double d) {
        return new Vector3d(d, vector3d.y, vector3d.z);
    }

    @Override
    public /* synthetic */ double E(Object object) {
        return this.d((Vector3d)object);
    }
}

