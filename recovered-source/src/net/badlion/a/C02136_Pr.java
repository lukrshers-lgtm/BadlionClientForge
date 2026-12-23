/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C05125_db;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;

public class C02136_Pr
extends C02129_Pk<Matrix4f> {
    private final FloatBuffer aFG = BufferUtils.createFloatBuffer((int)16);
    private final boolean aFH;

    public C02136_Pr(String string) {
        this(string, false);
    }

    public C02136_Pr(String string, boolean bl) {
        super(string);
        this.aFH = bl;
    }

    protected void b(int n, Matrix4f matrix4f) {
        matrix4f.get(this.aFG);
        this.aFG.rewind();
        C05125_db.jh.glUniformMatrix4(n, this.aFH, this.aFG);
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.b(n, (Matrix4f)object);
    }
}

