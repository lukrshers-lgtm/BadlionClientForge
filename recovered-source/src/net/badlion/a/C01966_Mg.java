/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01901_LU;
import net.badlion.a.C01903_LW;
import net.badlion.a.C01965_Mf;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06410_a;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL20;

public class C01966_Mg
implements C01901_LU {
    private Vector3i auT;
    private Vector3i auU;
    private final List<Vector3i> auV = new ArrayList<Vector3i>();
    public Map<Vector3i, C01965_Mf> auW = new HashMap<Vector3i, C01965_Mf>();

    @Override
    public void a(Vector3i vector3i, Vector3i vector3i2) {
        if (this.auT != null && this.auU != null && this.auT.equals((Object)vector3i) && this.auU.equals((Object)vector3i2)) {
            return;
        }
        this.auT = vector3i;
        this.auU = vector3i2;
        ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
        for (Vector3i vector3i3 : this.auV) {
            if (this.auT.x <= vector3i3.x && this.auU.x >= vector3i3.x && this.auT.z <= vector3i3.z && this.auU.z >= vector3i3.z) continue;
            arrayList.add(vector3i3);
        }
        for (Vector3i vector3i3 : arrayList) {
            this.a(new Vector3i(vector3i3.x << 4, vector3i3.y << 4, vector3i3.z << 4), -1);
        }
    }

    @Override
    public void MT() {
        for (C01965_Mf c01965_Mf : this.auW.values()) {
            c01965_Mf.delete();
        }
        this.auV.clear();
        this.auW.clear();
    }

    @Override
    public void a(ByteBuffer byteBuffer, Vector3i vector3i, int n, int[] nArray) {
        if (byteBuffer.limit() == 0) {
            return;
        }
        int n2 = vector3i.x;
        int n3 = vector3i.y;
        int n4 = vector3i.z;
        int n5 = 28;
        int n6 = byteBuffer.limit() / n5;
        Vector3i vector3i2 = C07002_bi.bBS();
        Vector3i vector3i3 = C01965_Mf.a(vector3i.x, vector3i.y, vector3i.z, C01903_LW.atU, vector3i2);
        int n7 = vector3i.x - vector3i3.x * 16 * C01903_LW.atU;
        int n8 = vector3i.y - vector3i3.y * 16 * C01903_LW.atU;
        int n9 = vector3i.z - vector3i3.z * 16 * C01903_LW.atU;
        ByteOrder byteOrder = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < n6; ++i) {
            int n10 = i * n5;
            float f2 = byteBuffer.getFloat(n10);
            float f3 = byteBuffer.getFloat(n10 + 4);
            float f4 = byteBuffer.getFloat(n10 + 8);
            byteBuffer.putFloat(n10, f2 + (float)n7);
            byteBuffer.putFloat(n10 + 4, f3 + (float)n8);
            byteBuffer.putFloat(n10 + 8, f4 + (float)n9);
        }
        byteBuffer.order(byteOrder);
        Vector3i vector3i4 = C01965_Mf.a(n2, n3, n4, C01903_LW.atU, vector3i2);
        C01965_Mf c01965_Mf = this.auW.get(vector3i4);
        if (c01965_Mf == null) {
            vector3i4 = new Vector3i((Vector3ic)vector3i4);
            c01965_Mf = new C01965_Mf(vector3i4);
            this.auW.put(vector3i4, c01965_Mf);
            c01965_Mf.init();
        }
        C06410_a c06410_a = c01965_Mf.Ny();
        int n11 = c01965_Mf.z(n2, n3, n4);
        c01965_Mf.a(nArray, n2, n3, n4);
        if (n11 == -1) {
            C06414_e c06414_e = c06410_a.b(byteBuffer);
            c01965_Mf.a(n2, n3, n4, c06414_e);
            this.auV.add(new Vector3i(n2 >> 4, n3 >> 4, n4 >> 4));
        } else {
            c06410_a.b(n11, byteBuffer);
        }
        c01965_Mf.v(n2, n3, n4);
    }

    @Override
    public void a(Vector3i vector3i, int n) {
        Vector3i vector3i2 = C07002_bi.bBS();
        this.auV.remove(vector3i2.set(vector3i.x >> 4, vector3i.y >> 4, vector3i.z >> 4));
        Vector3i vector3i3 = C01965_Mf.a(vector3i.x, vector3i.y, vector3i.z, C01903_LW.atU, vector3i2);
        C01965_Mf c01965_Mf = this.auW.get(vector3i3);
        if (c01965_Mf != null) {
            c01965_Mf.w(vector3i.x, vector3i.y, vector3i.z);
            if (c01965_Mf.Nv()) {
                this.auW.remove(vector3i3);
            }
        }
    }

    @Override
    public void a(List<Vector3i> list, int n, double d2, double d3, double d4) {
        if (list == null) {
            throw new RuntimeException("Chunks list can not be null");
        }
        HashSet<Object> hashSet = new HashSet<Object>();
        HashMap<Vector3i, ArrayList<Vector3i>> hashMap = new HashMap<Vector3i, ArrayList<Vector3i>>();
        Vector3i vector3i = C07002_bi.bBS();
        for (Vector3i object2 : list) {
            if (object2 == null) {
                throw new RuntimeException("Null chunks are sanitized upstream chunks should not be null");
            }
            C01965_Mf.a(object2.x, object2.y, object2.z, C01903_LW.atU, vector3i);
            ArrayList<Vector3i> n2 = (ArrayList<Vector3i>)hashMap.get(vector3i);
            if (n2 == null) {
                n2 = new ArrayList<Vector3i>();
                hashMap.put(C07002_bi.b((Vector3ic)vector3i), n2);
            }
            n2.add(object2);
            C01965_Mf c01965_Mf = this.auW.get(vector3i);
            if (c01965_Mf == null) continue;
            if (hashSet.add(c01965_Mf)) {
                c01965_Mf.Nw();
            }
            c01965_Mf.a(object2);
        }
        Object[] objectArray = hashSet.toArray();
        C01903_LW c01903_LW = (C01903_LW)C05125_db.jq.Ni();
        int n2 = c01903_LW.getShaderProgram().dq("renderView");
        for (Object object : objectArray) {
            C01965_Mf c01965_Mf = (C01965_Mf)object;
            Vector3i vector3i2 = c01965_Mf.Nz();
            GL20.glUniform3f((int)n2, (float)((float)(d2 - (double)(vector3i2.x * 16 * C01903_LW.atU))), (float)((float)(d3 - (double)(vector3i2.y * 16 * C01903_LW.atU))), (float)((float)(d4 - (double)(vector3i2.z * 16 * C01903_LW.atU))));
            c01965_Mf.x((List)hashMap.get(vector3i2));
        }
    }

    public int NA() {
        return this.auV.size();
    }
}

