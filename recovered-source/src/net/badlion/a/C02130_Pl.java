/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02129_Pk;
import org.lwjgl.opengl.GL20;

public class C02130_Pl
extends C02129_Pk<Boolean> {
    public C02130_Pl(String string) {
        super(string);
    }

    protected void b(int n, Boolean bl) {
        GL20.glUniform1f((int)n, (float)(bl != false ? 1.0f : 0.0f));
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.b(n, (Boolean)object);
    }
}

