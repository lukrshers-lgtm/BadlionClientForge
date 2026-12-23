/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public final class C06984_bQ {
    public static List<MutableInt> iB(int n) {
        ArrayList<MutableInt> arrayList = new ArrayList<MutableInt>(n);
        for (int i = 0; i < n; ++i) {
            arrayList.add(new MutableInt(-1));
        }
        return arrayList;
    }
}

