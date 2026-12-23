/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL14
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01903_LW;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06410_a;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import net.badlion.clientcommon.util.C06907_T;
import org.joml.Vector3i;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

public class C01965_Mf {
    private final Vector3i auJ;
    public C06414_e[] auK;
    private Vector3i[] auL;
    public boolean[] auM;
    public boolean[] auN;
    private int[][] auO;
    private final int auP;
    private IntBuffer auQ;
    private IntBuffer auR;
    private C06410_a auS;

    public C01965_Mf(Vector3i vector3i) {
        this(vector3i, C01903_LW.atU);
    }

    public C01965_Mf(Vector3i vector3i, int n) {
        this.auJ = vector3i;
        this.auP = n;
    }

    public void init() {
        int n = this.auP * this.auP * this.auP;
        this.auK = new C06414_e[n];
        this.auL = new Vector3i[n];
        this.auM = new boolean[n];
        this.auN = new boolean[n];
        this.auO = new int[n][6];
        Arrays.fill(this.auM, false);
        Arrays.fill(this.auN, true);
        if (this.auQ == null) {
            this.auQ = BufferUtils.createIntBuffer((int)(n * 3));
            this.auR = BufferUtils.createIntBuffer((int)(n * 3));
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.auS = new C06412_c("chunk-group");
    }

    public void v(int n, int n2, int n3) {
        this.auN[this.x((int)n, (int)n2, (int)n3)] = false;
    }

    public void w(int n, int n2, int n3) {
        this.auN[this.x((int)n, (int)n2, (int)n3)] = true;
    }

    public boolean Nv() {
        for (boolean bl : this.auN) {
            if (bl) continue;
            return false;
        }
        this.delete();
        return true;
    }

    public void delete() {
        ((C06412_c)this.auS).delete();
    }

    public void a(Vector3i vector3i) {
        int n = this.x(vector3i.x, vector3i.y, vector3i.z);
        this.auM[n] = true;
    }

    public void x(List<Vector3i> list) {
        this.auQ.clear();
        this.auR.clear();
        boolean bl = false;
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        for (Vector3i vector3i : list) {
            int n = this.x(vector3i.x, vector3i.y, vector3i.z);
            bl = true;
            C06414_e c06414_e = this.auK[n];
            if (c06414_e == null) continue;
            C06417_h c06417_h = c06414_e.asU;
            int n2 = c06417_h.start;
            int n3 = c06417_h.length;
            if (this.auO[n] != null) {
                Vector3i vector3i2 = this.auL[n];
                C06907_T.a(vector3i2.x, vector3i2.y, vector3i2.z, this.auO[n], c02367_UJ, n2 / 28, this.auQ, this.auR);
                continue;
            }
            this.auQ.put(n2 / 28);
            this.auR.put(n3 / 28);
        }
        if (bl) {
            this.auQ.flip();
            this.auR.flip();
            ((C06412_c)this.auS).bind();
            GL14.glMultiDrawArrays((int)7, (IntBuffer)this.auQ, (IntBuffer)this.auR);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
    }

    public void Nw() {
        Arrays.fill(this.auM, false);
    }

    public static Vector3i a(int n, int n2, int n3, int n4, Vector3i vector3i) {
        int n5 = n >> 4;
        int n6 = n2 >> 4;
        int n7 = n3 >> 4;
        int n8 = (int)Math.floor((float)n5 / (float)n4);
        int n9 = (int)Math.floor((float)n6 / (float)n4);
        int n10 = (int)Math.floor((float)n7 / (float)n4);
        vector3i.x = n8;
        vector3i.y = n9;
        vector3i.z = n10;
        return vector3i;
    }

    public static Vector3i i(int n, int n2, int n3, int n4) {
        return C01965_Mf.a(n, n2, n3, n4, new Vector3i());
    }

    public int x(int n, int n2, int n3) {
        int n4 = n >> 4;
        int n5 = n2 >> 4;
        int n6 = n3 >> 4;
        return this.y(n4, n5, n6);
    }

    public int y(int n, int n2, int n3) {
        Vector3i vector3i = this.auJ;
        int n4 = this.auP;
        int n5 = vector3i.x * n4;
        int n6 = vector3i.y * n4;
        int n7 = vector3i.z * n4;
        return Math.abs(n - n5) * (n4 * n4) + Math.abs(n2 - n6) * n4 + Math.abs(n3 - n7);
    }

    public void a(int[] nArray, int n, int n2, int n3) {
        this.auO[this.x((int)n, (int)n2, (int)n3)] = nArray;
    }

    public void a(int n, int n2, int n3, C06414_e c06414_e) {
        int n4 = this.x(n, n2, n3);
        this.auK[n4] = c06414_e;
        this.auL[n4] = new Vector3i(n >> 4, n2 >> 4, n3 >> 4);
    }

    public int z(int n, int n2, int n3) {
        C06414_e c06414_e = this.auK[this.x(n, n2, n3)];
        if (c06414_e != null) {
            return c06414_e.id;
        }
        return -1;
    }

    public int Nx() {
        return -1;
    }

    public C06410_a Ny() {
        return this.auS;
    }

    public Vector3i Nz() {
        return this.auJ;
    }
}

