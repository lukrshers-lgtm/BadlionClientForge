/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.APPLEVertexArrayObject
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C02435_VY;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.APPLEVertexArrayObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C03475_aPD
implements C02435_VY {
    @Override
    public void glGetFloat(int n, FloatBuffer floatBuffer) {
        GL11.glGetFloat((int)n, (FloatBuffer)floatBuffer);
    }

    @Override
    public void glUniformMatrix4(int n, boolean bl, FloatBuffer floatBuffer) {
        GL20.glUniformMatrix4((int)n, (boolean)bl, (FloatBuffer)floatBuffer);
    }

    @Override
    public void f(int n, FloatBuffer floatBuffer) {
        GL20.glUniform4((int)n, (FloatBuffer)floatBuffer);
    }

    @Override
    public void a(int n, int n2, FloatBuffer floatBuffer) {
        GL11.glTexParameter((int)n, (int)n2, (FloatBuffer)floatBuffer);
    }

    @Override
    public void a(int n, int[] nArray, int n2, ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void glDrawElementsBaseVertex(int n, int n2, int n3, long l, int n4) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void a(int n, IntBuffer intBuffer, int n2, ByteBuffer byteBuffer, IntBuffer intBuffer2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Pair<Integer, Integer> dc(int n) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void a(Object object, float f2, float f3, float f4) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void g(int n, String string) {
        GL20.glShaderSource((int)n, (CharSequence)string);
    }

    @Override
    public void glBindVertexArrayAPPLE(int n) {
        APPLEVertexArrayObject.glBindVertexArrayAPPLE((int)n);
    }

    @Override
    public int glGenVertexArraysAPPLE() {
        return APPLEVertexArrayObject.glGenVertexArraysAPPLE();
    }

    @Override
    public boolean glIsVertexArrayAPPLE(int n) {
        return APPLEVertexArrayObject.glIsVertexArrayAPPLE((int)n);
    }

    @Override
    public void glDeleteVertexArraysAPPLE(int n) {
        APPLEVertexArrayObject.glDeleteVertexArraysAPPLE((int)n);
    }

    @Override
    public void glDrawElements(int n, int n2, int n3, long l) {
        GL11.glDrawElements((int)n, (int)n2, (int)n3, (long)l);
    }

    @Override
    public long adR() {
        return 0L;
    }

    @Override
    public void p(long l) {
    }

    @Override
    public void adS() {
    }
}

