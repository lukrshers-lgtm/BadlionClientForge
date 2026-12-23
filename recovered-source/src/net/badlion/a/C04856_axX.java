/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import net.badlion.a.C04854_axV;

public class C04856_axX {
    private final BitSet cnu;
    private int index = 0;

    public C04856_axX(C04854_axV c04854_axV) {
        int n = c04854_axV.readInt();
        byte[] byArray = c04854_axV.hv(n);
        this.cnu = BitSet.valueOf(byArray);
    }

    public boolean read() {
        return this.cnu.get(this.index++);
    }
}

