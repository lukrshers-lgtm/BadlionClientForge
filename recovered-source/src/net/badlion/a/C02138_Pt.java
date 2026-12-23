/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL20;

public class C02138_Pt
extends C02129_Pk<Vector2f> {
    public C02138_Pt(String string) {
        super(string);
    }

    public void K(float f2, float f3) {
        for (Integer n : this.aFB) {
            this.a(n, Float.valueOf(f2), Float.valueOf(f3));
        }
    }

    protected void a(int n, Vector2f vector2f) {
        this.a(n, Float.valueOf(vector2f.x), Float.valueOf(vector2f.y));
    }

    protected void a(int n, Float f2, Float f3) {
        GL20.glUniform2f((int)n, (float)f2.floatValue(), (float)f3.floatValue());
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Vector2f)object);
    }
}

