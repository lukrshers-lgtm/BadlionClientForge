/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL20;

public class C02140_Pv
extends C02129_Pk<Vector4f> {
    public C02140_Pv(String string) {
        super(string);
    }

    public void x(float f2, float f3, float f4, float f5) {
        for (Integer n : this.aFB) {
            this.a(n, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5));
        }
    }

    protected void a(int n, Vector4f vector4f) {
        this.a(n, Float.valueOf(vector4f.x), Float.valueOf(vector4f.y), Float.valueOf(vector4f.z), Float.valueOf(vector4f.w));
    }

    protected void a(int n, Float f2, Float f3, Float f4, Float f5) {
        GL20.glUniform4f((int)n, (float)f2.floatValue(), (float)f3.floatValue(), (float)f4.floatValue(), (float)f5.floatValue());
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Vector4f)object);
    }
}

