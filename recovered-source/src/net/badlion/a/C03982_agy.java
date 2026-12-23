/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C03979_agv;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03983_agz;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class C03982_agy
implements C03983_agz {
    public C03981_agx bdL = new C03981_agx(0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f);

    @Override
    public void a(C03979_agv c03979_agv) {
        this.bdL.bdK.set((Vector3fc)c03979_agv);
    }

    @Override
    public void c(Vector3d vector3d) {
        this.bdL.bdJ.set((Vector3dc)vector3d);
    }
}

