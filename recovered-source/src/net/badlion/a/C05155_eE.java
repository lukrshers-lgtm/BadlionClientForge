/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.clientcommon.util.C07037_cl;

public class C05155_eE {
    public short pT;
    public float value;
    public byte pU = 0;
    public float pV;
    public float pW;

    public static C05155_eE d(List<C07037_cl> list) {
        if (list.size() == 8) {
            float f2 = list.get(4).bDh();
            float f3 = list.get(5).bDh();
            float f4 = list.get(6).bDh();
            float f5 = list.get(7).bDh();
            return new C05155_eE(list.get(1).parseInt(), list.get(2).bDh(), list.get(3).toString(), f2, f3, f4, f5);
        }
        if (list.size() == 4) {
            return new C05155_eE(list.get(1).parseInt(), list.get(2).bDh(), list.get(3).toString());
        }
        if (list.size() == 3) {
            return new C05155_eE(list.get(1).parseInt(), list.get(2).bDh());
        }
        return null;
    }

    public static byte ak(String string) {
        if (string.equals("CONSTANT")) {
            return 1;
        }
        if (string.equals("BEZIER")) {
            return 2;
        }
        return 0;
    }

    public static float e(float f2, float f3, float f4) {
        return f2 + (f3 - f2) * f4;
    }

    public C05155_eE(int n, float f2) {
        this.pT = (short)n;
        this.value = f2;
    }

    public C05155_eE(int n, float f2, String string) {
        this(n, f2);
        this.pU = C05155_eE.ak(string);
    }

    public C05155_eE(int n, float f2, String string, float f3, float f4, float f5, float f6) {
        this(n, f2, string);
        this.pV = f4;
        this.pW = f6;
    }

    public float a(float f2, C05155_eE c05155_eE) {
        if (this.pU == 1) {
            return this.value;
        }
        if (this.pU == 2) {
            float f3 = C05155_eE.e(this.value, this.pW, f2);
            float f4 = C05155_eE.e(this.pW, c05155_eE.pV, f2);
            float f5 = C05155_eE.e(c05155_eE.pV, c05155_eE.value, f2);
            float f6 = C05155_eE.e(f3, f4, f2);
            float f7 = C05155_eE.e(f4, f5, f2);
            return C05155_eE.e(f6, f7, f2);
        }
        return C05155_eE.e(this.value, c05155_eE.value, f2);
    }
}

