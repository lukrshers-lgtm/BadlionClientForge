/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.lwjgl.opengl.GL20;

public class C02131_Pm
extends C02129_Pk<Float> {
    public C02131_Pm(String string) {
        super(string);
    }

    protected void a(int n, Float f2) {
        GL20.glUniform1f((int)n, (float)f2.floatValue());
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Float)object);
    }
}

