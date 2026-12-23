/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C05125_db;

public class C02137_Ps
extends C02129_Pk<FloatBuffer> {
    private final boolean aFH;

    public C02137_Ps(String string) {
        this(string, false);
    }

    public C02137_Ps(String string, boolean bl) {
        super(string);
        this.aFH = bl;
    }

    protected void e(int n, FloatBuffer floatBuffer) {
        C05125_db.jh.glUniformMatrix4(n, this.aFH, floatBuffer);
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.e(n, (FloatBuffer)object);
    }
}

