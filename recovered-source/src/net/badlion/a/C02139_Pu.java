/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.joml.Vector3fc;
import org.lwjgl.opengl.GL20;

public class C02139_Pu
extends C02129_Pk<Vector3fc> {
    public C02139_Pu(String string) {
        super(string);
    }

    public void m(float f2, float f3, float f4) {
        for (Integer n : this.aFB) {
            this.a(n, f2, f3, f4);
        }
    }

    protected void a(int n, Vector3fc vector3fc) {
        this.a(n, vector3fc.x(), vector3fc.y(), vector3fc.z());
    }

    protected void a(int n, float f2, float f3, float f4) {
        GL20.glUniform3f((int)n, (float)f2, (float)f3, (float)f4);
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Vector3fc)object);
    }
}

