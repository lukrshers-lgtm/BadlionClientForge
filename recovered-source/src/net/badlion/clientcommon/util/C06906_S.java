/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector4i
 *  org.lwjgl.opengl.GL43
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.util.C07043_cr;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL43;

public final class C06906_S {
    private final C07043_cr cDR;
    private final int[] cDS;
    private final int[] cDT;
    private final Map<MutableInt, Integer> cDU = new HashMap<MutableInt, Integer>();
    private final MutableInt cDV = new MutableInt();
    private Vector4i cDW = null;
    private int cDX = 0;

    public C06906_S(C07043_cr c07043_cr) {
        this(c07043_cr, null);
    }

    public C06906_S(C07043_cr c07043_cr, Vector4i vector4i) {
        this.cDR = c07043_cr;
        this.cDS = new int[c07043_cr.size];
        this.cDT = new int[c07043_cr.size];
        Arrays.fill(this.cDS, -1);
        Arrays.fill(this.cDT, -1);
        this.cDW = vector4i;
    }

    public int ih(int n) {
        int n2;
        if (n == -1) {
            return -1;
        }
        MutableInt mutableInt = this.cDV;
        mutableInt.setValue(n);
        Integer n3 = this.cDU.get(mutableInt);
        if (n3 == null) {
            if (this.isFull()) {
                return -1;
            }
            n2 = this.bAT();
            this.bV(n, n2);
            this.cDS[n2] = n;
            ++this.cDX;
            this.cDU.put(new MutableInt(n), n2);
        } else {
            n2 = n3;
            if (this.cDS[n2] == -1) {
                if (this.isFull()) {
                    return -1;
                }
                this.cDS[n2] = n;
                ++this.cDX;
            }
        }
        return n2;
    }

    private void bV(int n, int n2) {
        if (this.cDW == null) {
            this.cDR.ce(n, n2);
        } else {
            GL43.glCopyImageSubData((int)n, (int)3553, (int)0, (int)this.cDW.x, (int)this.cDW.y, (int)0, (int)this.cDR.aAT, (int)35866, (int)0, (int)0, (int)0, (int)n2, (int)this.cDW.z, (int)this.cDW.w, (int)1);
        }
    }

    public void clear() {
        int[] nArray = this.cDS;
        int[] nArray2 = this.cDT;
        Map<MutableInt, Integer> map = this.cDU;
        MutableInt mutableInt = this.cDV;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray2[i] != -1 && nArray[i] == -1) {
                mutableInt.setValue(nArray2[i]);
                map.remove(mutableInt);
            }
            nArray2[i] = nArray[i];
            nArray[i] = -1;
        }
        this.cDX = 0;
    }

    public int bAT() {
        int n;
        if (this.cDX == this.cDR.size) {
            throw new RuntimeException("This array is full, please check if the array is full before usage");
        }
        int[] nArray = this.cDS;
        int[] nArray2 = this.cDT;
        for (n = 0; n < nArray.length; ++n) {
            if (nArray[n] != -1 || nArray2[n] != -1) continue;
            return n;
        }
        for (n = 0; n < nArray.length; ++n) {
            if (nArray[n] != -1) continue;
            int n2 = nArray2[n];
            this.cDV.setValue(n2);
            this.cDU.remove(this.cDV);
            nArray2[n] = -1;
            return n;
        }
        throw new RuntimeException("Current frame indicates there is an empty frame but no empty frame was found");
    }

    public void ii(int n) {
        this.cDV.setValue(n);
        Integer n2 = this.cDU.get(this.cDV);
        if (n2 != null) {
            this.bV(n, n2);
        }
    }

    public boolean isFull() {
        return this.cDX == this.cDR.size;
    }

    public C07043_cr Ot() {
        return this.cDR;
    }
}

