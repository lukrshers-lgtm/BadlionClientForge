/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01783_JI;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07028_cc;

public class C01781_JG {
    private final float[] amn = new float[C01783_JI.amK];
    public float x;
    public float y;
    public float z;
    public float width;
    public float height;
    public float amo;
    public float amp;
    public float amq;
    public float amr;
    public C02797_aCO ams;
    public C02797_aCO amu;
    public C02797_aCO amv;
    public C02797_aCO amw;
    public float thickness;
    public boolean amx = true;
    public C07028_cc.N08618_a amy;

    public C01781_JG(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f11) {
        this.x = f2;
        this.y = f3;
        this.z = f4;
        this.width = f5;
        this.height = f6;
        this.amo = f7;
        this.amp = f8;
        this.amq = f9;
        this.amr = f10;
        this.ams = c02797_aCO;
        this.amu = c02797_aCO2;
        this.amv = c02797_aCO3;
        this.amw = c02797_aCO4;
        this.thickness = f11;
        this.amy = C07028_cc.bDa();
        if (this.ams.bqV() == C02797_aCO.N03726_a.STATIC && this.amu.bqV() == C02797_aCO.N03726_a.STATIC && this.amv.bqV() == C02797_aCO.N03726_a.STATIC && this.amw.bqV() == C02797_aCO.N03726_a.STATIC) {
            this.amx = false;
        }
        float f12 = Math.round(f2 + f5);
        float f13 = Math.round(f3 + f6);
        float f14 = Math.round(f2);
        float f15 = Math.round(f3);
        int[] nArray = this.a(this.ams, this.amu, this.amv, this.amw, f2, f3, f5, f6);
        int n = nArray[0];
        int n2 = 0;
        this.amn[n2++] = f14;
        this.amn[n2++] = f15;
        this.amn[n2++] = f4;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[1];
        this.amn[n2++] = f14;
        this.amn[n2++] = f13;
        this.amn[n2++] = f4;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[2];
        this.amn[n2++] = f12;
        this.amn[n2++] = f13;
        this.amn[n2++] = f4;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[2];
        this.amn[n2++] = f12;
        this.amn[n2++] = f13;
        this.amn[n2++] = f4;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[3];
        this.amn[n2++] = f12;
        this.amn[n2++] = f15;
        this.amn[n2++] = f4;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[0];
        this.amn[n2++] = f14;
        this.amn[n2++] = f15;
        this.amn[n2++] = f4;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2] = (float)(n >> 24 & 0xFF) / 255.0f;
    }

    private int[] a(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f2, float f3, float f4, float f5) {
        int n = c02797_aCO.brd();
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n = C06910_W.getChromaColor(c02797_aCO.bre(), 0, 0);
        } else if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n = c02797_aCO.a(C02797_aCO.N03727_b.TOP_LEFT, 0.0f, 0.0f, f4, f5);
        }
        int n2 = c02797_aCO2.brd();
        if (c02797_aCO2.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n2 = C06910_W.a(c02797_aCO2.bre(), 0.0, (double)f5);
        } else if (c02797_aCO2.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n2 = c02797_aCO2.a(C02797_aCO.N03727_b.BOTTOM_LEFT, 0.0f, 0.0f, f4, f5);
        }
        int n3 = c02797_aCO3.brd();
        if (c02797_aCO3.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n3 = C06910_W.a(c02797_aCO3.bre(), (double)f4, (double)f5);
        } else if (c02797_aCO3.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n3 = c02797_aCO3.a(C02797_aCO.N03727_b.BOTTOM_RIGHT, 0.0f, 0.0f, f4, f5);
        }
        int n4 = c02797_aCO4.brd();
        if (c02797_aCO4.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n4 = C06910_W.a(c02797_aCO4.bre(), (double)f4, 0.0);
        } else if (c02797_aCO4.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n4 = c02797_aCO4.a(C02797_aCO.N03727_b.TOP_RIGHT, 0.0f, 0.0f, f4, f5);
        }
        return new int[]{n, n2, n3, n4};
    }

    public float[] getData() {
        return this.amn;
    }
}

