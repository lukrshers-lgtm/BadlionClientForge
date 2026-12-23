/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02873_aDl;
import net.badlion.a.C03254_aKv;
import net.badlion.clientcommon.util.C07040_co;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class C06403_k {
    public static C07040_co<Integer> aoR;
    public static N07823_a aoS;
    public static Runnable aoT;
    public static Matrix4f aoU;

    public static int KV() {
        return aoR == null ? -1 : aoR.get();
    }

    public static boolean KW() {
        if (aoT != null) {
            aoT.run();
            aoT = null;
            return true;
        }
        return false;
    }

    public static class N07824_b<T> {
        public final C03254_aKv<T> aoV;
        public final C03254_aKv<Vector2f> aoW;
        public final C03254_aKv<Vector3f> aoX;
        public final Runnable aoY;
        public final boolean aoZ;
        public Object apa;
        public String apb;
        public C02367_UJ qw;
        public C02797_aCO modColor;
        public C02873_aDl glintData;

        public N07824_b(C03254_aKv<T> c03254_aKv, C03254_aKv<Vector2f> c03254_aKv2, C03254_aKv<Vector3f> c03254_aKv3, Runnable runnable, boolean bl, C02797_aCO c02797_aCO) {
            this.aoV = c03254_aKv;
            this.aoW = c03254_aKv2;
            this.aoX = c03254_aKv3;
            this.aoY = runnable;
            this.aoZ = bl;
            this.modColor = c02797_aCO;
        }

        public N07824_b<T> a(C02873_aDl c02873_aDl) {
            this.glintData = c02873_aDl;
            return this;
        }
    }

    @C02745_aBP
    public static interface N07823_a {
        public void renderAsEntity(N07824_b<?> var1);
    }
}

