/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.lwjgl.opengl.GL20;

public class C02133_Po
extends C02129_Pk<Integer> {
    public C02133_Po(String string) {
        super(string);
    }

    protected void a(int n, Integer n2) {
        GL20.glUniform1i((int)n, (int)n2);
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Integer)object);
    }
}

