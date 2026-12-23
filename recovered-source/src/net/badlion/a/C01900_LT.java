/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01903_LW;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01964_Me;
import net.badlion.a.C02062_OW;
import net.badlion.a.C02063_OX;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06924_aJ;
import net.badlion.clientcommon.util.C06927_aM;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01900_LT {
    private final List<N02704_a> atB = new ArrayList<N02704_a>();
    private N02704_a atC;
    private final C01906_LZ atD;
    private int atE = 0;
    C06927_aM atF = new C06927_aM(C01964_Me.aur);
    C06924_aJ atG = new C06924_aJ(C01964_Me.aur);
    C06927_aM atH = new C06927_aM(C01964_Me.aur);
    private final boolean atI;

    public C01900_LT(C01906_LZ c01906_LZ, boolean bl) {
        this.atD = c01906_LZ;
        this.atI = bl;
    }

    public void a(int n, double d2, double d3, double d4, boolean bl) {
        Pair<Integer, Integer> pair = null;
        if (this.atD != C01906_LZ.TRANSLUCENT) {
            pair = C05125_db.jh.dc(this.atE);
        }
        IntBuffer intBuffer = this.atF.bBB();
        ByteBuffer byteBuffer = this.atG.getByteBuffer();
        IntBuffer intBuffer2 = this.atH.bBB();
        int n2 = 0;
        for (N02704_a n02704_a : this.atB) {
            int n3;
            Vector3i vector3i = n02704_a.atK;
            if (bl) {
                C02062_OW c02062_OW = C05125_db.jx.q((Object)this.atD);
                C02063_OX c02063_OX = (C02063_OX)C05125_db.jw.c(c02062_OW);
                c02063_OX.s(-(d2 - (double)(vector3i.x * 16 * C01903_LW.atU)), -(d3 - (double)(vector3i.y * 16 * C01903_LW.atU)), -(d4 - (double)(vector3i.z * 16 * C01903_LW.atU)));
            } else {
                GL20.glUniform3f((int)n, (float)((float)(-(d2 - (double)(vector3i.x * 16 * C01903_LW.atU)))), (float)((float)(-(d3 - (double)(vector3i.y * 16 * C01903_LW.atU)))), (float)((float)(-(d4 - (double)(vector3i.z * 16 * C01903_LW.atU)))));
            }
            GL30.glBindVertexArray((int)n02704_a.lG);
            if (this.atD == C01906_LZ.TRANSLUCENT) {
                GL15.glBindBuffer((int)34963, (int)n02704_a.atJ);
            } else {
                GL15.glBindBuffer((int)34963, (int)pair.getA());
            }
            int n4 = n3 = this.atD == C01906_LZ.TRANSLUCENT ? 5125 : pair.getB();
            if (this.atI) {
                int n5 = n02704_a.atL;
                for (int i = 0; i < n5; ++i) {
                    int n6 = intBuffer.get(i + n2);
                    long l = byteBuffer.getLong((i + n2) * 8);
                    int n7 = intBuffer2.get(i + n2);
                    C05125_db.jh.glDrawElementsBaseVertex(4, n6, n3, l, n7);
                }
            } else {
                intBuffer2.limit(n2 + n02704_a.atL);
                intBuffer2.position(n2);
                intBuffer.limit(n2 + n02704_a.atL);
                intBuffer.position(n2);
                byteBuffer.limit((n2 + n02704_a.atL) * 8);
                byteBuffer.position(n2 * 8);
                C05125_db.jh.a(4, intBuffer, n3, byteBuffer, intBuffer2);
            }
            n2 += n02704_a.atL;
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
    }

    public void clear() {
        this.atB.clear();
        this.atE = 0;
        this.atF.clear();
        this.atG.clear();
        this.atH.clear();
    }

    public void a(int n, int n2, Vector3i vector3i) {
        N02704_a n02704_a;
        this.atC = n02704_a = new N02704_a(n, n2, vector3i);
        this.atB.add(n02704_a);
    }

    public void a(int n, long l, int n2) {
        this.atF.addInt(n);
        this.atG.aG(l);
        this.atH.addInt(n2);
        ++this.atC.atL;
        this.atE = Math.max(this.atE, n);
    }

    public C01906_LZ MS() {
        return this.atD;
    }

    public static class N02704_a {
        final int lG;
        final int atJ;
        final Vector3i atK;
        int atL;

        public N02704_a(int n, int n2, Vector3i vector3i) {
            this.lG = n;
            this.atJ = n2;
            this.atK = vector3i;
        }
    }
}

