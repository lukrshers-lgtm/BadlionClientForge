/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.List;
import net.badlion.a.C02891_aEC;
import net.badlion.a.C02894_aEF;
import net.badlion.a.C02895_aEG;
import net.badlion.a.C02896_aEH;
import net.badlion.a.C03254_aKv;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;

public class C02893_aEE {
    private final int cxk;
    private final FloatBuffer cxT;

    public C02893_aEE(List<Vector3f> list, List<Vector2f> list2, List<Vector3f> list3, List<C02891_aEC> list4) {
        this.cxk = list4.size() * 3;
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)(list4.size() * 3 * 8));
        int n = list4.size();
        for (int i = 0; i < n; ++i) {
            C02891_aEC c02891_aEC = list4.get(i);
            int[] nArray = c02891_aEC.bvW();
            int[] nArray2 = c02891_aEC.bvX();
            int[] nArray3 = c02891_aEC.bvY();
            for (int j = 0; j < 3; ++j) {
                Vector3f vector3f = list.get(nArray[j] - 1);
                floatBuffer.put(vector3f.x);
                floatBuffer.put(vector3f.y);
                floatBuffer.put(vector3f.z);
                Vector2f vector2f = list2.get(nArray2[j] - 1);
                floatBuffer.put(vector2f.x);
                floatBuffer.put(vector2f.y);
                Vector3f vector3f2 = list3.get(nArray3[j] - 1);
                floatBuffer.put(vector3f2.x);
                floatBuffer.put(vector3f2.y);
                floatBuffer.put(vector3f2.z);
            }
        }
        floatBuffer.flip();
        this.cxT = floatBuffer;
    }

    public FloatBuffer bvZ() {
        return this.cxT;
    }

    public int bwa() {
        return this.cxk;
    }

    public C03254_aKv<Vector3f> bvq() {
        return new C02894_aEF(this, this.cxk, 8, 0, this.cxT);
    }

    public C03254_aKv<Vector2f> bwb() {
        return new C02895_aEG(this, this.cxk, 8, 3, this.cxT);
    }

    public C03254_aKv<Vector3f> bvs() {
        return new C02896_aEH(this, this.cxk, 8, 5, this.cxT);
    }
}

