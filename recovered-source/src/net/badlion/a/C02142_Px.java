/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C05125_db;

public class C02142_Px
extends C02129_Pk<FloatBuffer> {
    public C02142_Px(String string) {
        super(string);
    }

    protected void e(int n, FloatBuffer floatBuffer) {
        C05125_db.jh.f(n, floatBuffer);
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.e(n, (FloatBuffer)object);
    }
}

