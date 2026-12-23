/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C01973_Mn;
import org.joml.Vector3f;

public class C01976_Mq {
    public float[] amn;
    private Vector3f awk;
    public C01973_Mn.N02802_f awl;
    public int awm = 6;

    public C01976_Mq(float[] fArray) {
        this.amn = fArray;
    }

    public Vector3f NR() {
        if (this.awk != null) {
            return this.awk;
        }
        float f2 = this.amn[3] - this.amn[0];
        float f3 = this.amn[4] - this.amn[1];
        float f4 = this.amn[5] - this.amn[2];
        float f5 = this.amn[6] - this.amn[0];
        float f6 = this.amn[7] - this.amn[1];
        float f7 = this.amn[8] - this.amn[2];
        float f8 = f3 * f7 - f4 * f6;
        float f9 = f4 * f5 - f2 * f7;
        float f10 = f2 * f6 - f3 * f5;
        this.awk = new Vector3f(f8, f9, f10);
        this.awk.normalize();
        return this.awk;
    }

    public int hashCode() {
        return Arrays.hashCode(this.amn);
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01976_Mq)) {
            return false;
        }
        return Arrays.equals(this.amn, ((C01976_Mq)object).amn);
    }

    public C01976_Mq NS() {
        C01976_Mq c01976_Mq = new C01976_Mq((float[])this.amn.clone());
        c01976_Mq.awl = this.awl;
        return c01976_Mq;
    }

    public /* synthetic */ Object clone() {
        return this.NS();
    }

    public static class N02808_a
    extends C01976_Mq {
        public List<C01976_Mq> awn = new ArrayList<C01976_Mq>();
        private final float width;
        private final float height;
        private final float dR;

        public N02808_a(C01976_Mq c01976_Mq) {
            super(new float[12]);
            this.e(c01976_Mq);
            float[] fArray = c01976_Mq.amn;
            float f2 = Math.min(Math.min(fArray[0], fArray[3]), Math.min(fArray[6], fArray[9]));
            float f3 = Math.min(Math.min(fArray[1], fArray[4]), Math.min(fArray[7], fArray[10]));
            float f4 = Math.min(Math.min(fArray[2], fArray[5]), Math.min(fArray[8], fArray[11]));
            float f5 = Math.max(Math.max(fArray[0], fArray[3]), Math.max(fArray[6], fArray[9]));
            float f6 = Math.max(Math.max(fArray[1], fArray[4]), Math.max(fArray[7], fArray[10]));
            float f7 = Math.max(Math.max(fArray[2], fArray[5]), Math.max(fArray[8], fArray[11]));
            this.width = f5 - f2;
            this.height = f6 - f3;
            this.dR = f7 - f4;
        }

        public void e(C01976_Mq c01976_Mq) {
            if (c01976_Mq instanceof N02808_a) {
                this.awn.addAll(((N02808_a)c01976_Mq).awn);
            } else {
                this.awn.add(c01976_Mq);
            }
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N02808_a)) {
                return false;
            }
            if (!super.equals(object)) {
                return false;
            }
            N02808_a n02808_a = (N02808_a)object;
            return Float.compare(this.width, n02808_a.width) == 0 && Float.compare(this.height, n02808_a.height) == 0 && Float.compare(this.dR, n02808_a.dR) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.dR));
        }

        @Override
        public /* synthetic */ Object clone() {
            return super.NS();
        }
    }
}

