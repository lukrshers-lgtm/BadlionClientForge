/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06988_bU {
    private MutableInt[] cIN;

    public C06988_bU(int n) {
        this.cIN = new MutableInt[n];
    }

    public MutableInt iC(int n) {
        MutableInt mutableInt;
        if (n >= this.cIN.length) {
            this.cIN = Arrays.copyOf(this.cIN, n + 1);
        }
        if ((mutableInt = this.cIN[n]) == null) {
            this.cIN[n] = mutableInt = new MutableInt(-1);
        }
        return mutableInt;
    }
}

