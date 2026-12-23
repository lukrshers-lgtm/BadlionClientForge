/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Objects;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07048_cw;

public class C03147_aIu {
    private static final int cBs = 20;
    public int cBt = 0;
    private final C06920_aF.N08489_a[] cBu;
    private final FloatBuffer cBv = C06920_aF.createDirectFloatBuffer(16);

    public C03147_aIu() {
        C06920_aF.N08489_a[] n08489_aArray = new C06920_aF.N08489_a[20];
        for (int i = 0; i < 20; ++i) {
            n08489_aArray[i] = new C06920_aF.N08489_a();
        }
        this.cBu = n08489_aArray;
    }

    public void bzx() {
        this.bzz().bBz().get(this.cBv);
    }

    public FloatBuffer bzy() {
        return this.cBv;
    }

    public C06920_aF.N08489_a bzz() {
        int n = this.cBt;
        if (n < 0) {
            throw new RuntimeException("Matrix cache has underflowed!");
        }
        return this.cBu[n];
    }

    public C06920_aF.N08489_a bzA() {
        int n;
        if ((n = ++this.cBt) == 20) {
            this.bzC();
        }
        return this.cBu[n];
    }

    public C06920_aF.N08489_a[] bzB() {
        return this.cBu;
    }

    private void bzC() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (C06920_aF.N08489_a n08489_a : this.cBu) {
            arrayList.add(Objects.toString(n08489_a.getId()));
        }
        C05125_db.jZ = "matrices: " + Joiner.on((char)',').join(arrayList);
        throw new C07048_cw("Matrix cache has overflowed!");
    }
}

