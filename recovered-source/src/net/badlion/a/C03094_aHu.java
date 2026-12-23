/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03092_aHs;
import net.badlion.a.C03095_aHv;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

public final class C03094_aHu {
    private static final Logger LOGGER = LogManager.getLogger(C03094_aHu.class);
    private final C03092_aHs.N04060_b cAZ;
    private final List<Vector3f> cBa;
    private final List<Vector2f> cBb;
    private final List<Vector3f> cBc;
    private final List<C03095_aHv> pX;
    public ByteBuffer buffer;
    public IntBuffer cBd;
    public int aZA;
    public int axg;
    public int cBe;
    public boolean cBf;
    private Boolean cBg;

    public C03094_aHu(C03092_aHs.N04060_b n04060_b) {
        this.cAZ = n04060_b;
        int n = n04060_b.bys();
        this.cBa = new ArrayList<Vector3f>(n);
        this.cBb = new ArrayList<Vector2f>(n);
        this.cBc = new ArrayList<Vector3f>(n);
        List<C03092_aHs.N04062_d> list = n04060_b.byt();
        ArrayList<C03095_aHv> arrayList = new ArrayList<C03095_aHv>(list.size());
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            arrayList.add(new C03095_aHv(list.get(i)));
        }
        this.pX = arrayList;
    }

    public void free() {
        int n;
        int n2;
        int n3 = this.aZA;
        if (n3 != 0) {
            GL15.glDeleteBuffers((int)n3);
            this.aZA = 0;
        }
        if ((n2 = this.axg) != 0) {
            GL15.glDeleteBuffers((int)n2);
            this.axg = 0;
        }
        if ((n = this.cBe) != 0) {
            GL30.glDeleteVertexArrays((int)n);
            this.cBe = 0;
        }
    }

    public void a(boolean bl, List<C03092_aHs.N04059_a> list) {
        if (this.cBg == null) {
            this.cBg = bl;
        } else if (this.cBg != bl) {
            if (bl) {
                C03092_aHs.a(this, list);
                this.buffer.clear();
                this.byG();
                this.buffer.flip();
                GL15.glBindBuffer((int)34962, (int)this.aZA);
                GL15.glBufferSubData((int)34962, (long)0L, (ByteBuffer)this.buffer);
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            this.cBg = bl;
        }
    }

    public void byG() {
        C03092_aHs.N04060_b n04060_b = this.cAZ;
        List<C03092_aHs.N04062_d> list = n04060_b.byt();
        List<C03092_aHs.N04063_e> list2 = n04060_b.byu();
        ByteBuffer byteBuffer = this.buffer;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            C03092_aHs.N04063_e n04063_e;
            int n2;
            Vector3f vector3f = this.cBa.get(i);
            Vector3f vector3f2 = this.cBc.get(i);
            Vector2f vector2f = this.cBb.get(i);
            C03092_aHs.N04062_d n04062_d = list.get(i);
            byteBuffer.putFloat(vector3f.x);
            byteBuffer.putFloat(vector3f.y);
            byteBuffer.putFloat(vector3f.z);
            byteBuffer.putFloat(vector3f2.x);
            byteBuffer.putFloat(vector3f2.y);
            byteBuffer.putFloat(vector3f2.z);
            byteBuffer.putFloat(vector2f.x);
            byteBuffer.putFloat(vector2f.y);
            int n3 = n04062_d.byy();
            if (n3 > 8) {
                LOGGER.error("skeleton exceeds uniform array size");
            }
            for (n2 = 0; n2 < 8; ++n2) {
                if (n2 >= n3) {
                    byteBuffer.putFloat(-1.0f);
                    continue;
                }
                n04063_e = list2.get(n04062_d.byz() + n2);
                byteBuffer.putFloat(n04063_e.byB());
            }
            for (n2 = 0; n2 < 8; ++n2) {
                if (n2 >= n3) {
                    byteBuffer.putInt(-1);
                    continue;
                }
                n04063_e = list2.get(n04062_d.byz() + n2);
                byteBuffer.putInt(n04063_e.byA());
            }
        }
    }

    public C03092_aHs.N04060_b byH() {
        return this.cAZ;
    }

    public List<Vector3f> byI() {
        return this.cBa;
    }

    public List<Vector2f> byJ() {
        return this.cBb;
    }

    public List<Vector3f> byK() {
        return this.cBc;
    }

    public int byL() {
        return this.aZA;
    }

    public int byM() {
        return this.axg;
    }

    public IntBuffer byN() {
        return this.cBd;
    }

    public int byO() {
        return this.cBe;
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public List<C03095_aHv> byt() {
        return this.pX;
    }

    public Boolean byP() {
        return this.cBg;
    }
}

