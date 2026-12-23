/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.clientcommon.util.Pair;

public interface C02435_VY {
    @Deprecated
    public void glGetFloat(int var1, FloatBuffer var2);

    public void glUniformMatrix4(int var1, boolean var2, FloatBuffer var3);

    public void f(int var1, FloatBuffer var2);

    public void a(int var1, int var2, FloatBuffer var3);

    public void a(int var1, int[] var2, int var3, ByteBuffer var4);

    public void glDrawElementsBaseVertex(int var1, int var2, int var3, long var4, int var6);

    public void a(int var1, IntBuffer var2, int var3, ByteBuffer var4, IntBuffer var5);

    public Pair<Integer, Integer> dc(int var1);

    public void a(Object var1, float var2, float var3, float var4);

    public void g(int var1, String var2);

    public void glBindVertexArrayAPPLE(int var1);

    public int glGenVertexArraysAPPLE();

    public boolean glIsVertexArrayAPPLE(int var1);

    public void glDeleteVertexArraysAPPLE(int var1);

    public void glDrawElements(int var1, int var2, int var3, long var4);

    public long adR();

    public void p(long var1);

    public void adS();
}

