/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03287_aLb;

public class C03295_aLj
implements C03287_aLb {
    @Override
    public void d(C03228_aKV c03228_aKV) {
        int n = this.g(c03228_aKV);
        c03228_aKV.cMl.iT(n);
        c03228_aKV.cMl.a(c03228_aKV);
    }

    @Override
    public boolean isOverlay() {
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private int g(C03228_aKV c03228_aKV) {
        List<C02474_WK> list = c03228_aKV.bFb();
        boolean bl = c03228_aKV.bER();
        boolean bl2 = c03228_aKV.bES();
        boolean bl3 = c03228_aKV.bET();
        boolean bl4 = c03228_aKV.bEU();
        boolean bl5 = c03228_aKV.bEV();
        boolean bl6 = c03228_aKV.bEW();
        if (!bl && bl2 && !bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(3));
            if (bl5) {
                c03228_aKV.cMl.a(null, list.get(16));
                return 0;
            }
            return 1;
        }
        if (bl && !bl2 && !bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(4));
            if (bl6) {
                c03228_aKV.cMl.a(null, list.get(14));
                return 2;
            }
            return 3;
        }
        if (bl && bl2 && !bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(5));
            return 4;
        }
        if (bl && !bl2 && bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(6));
            return 5;
        }
        if (bl && bl2 && bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(8));
            return 6;
        }
        boolean bl7 = c03228_aKV.bEX();
        boolean bl8 = c03228_aKV.bEY();
        if (!bl && bl2 && bl3 && !bl4) {
            c03228_aKV.cMl.a(null, list.get(10));
            if (bl7) {
                c03228_aKV.cMl.a(null, list.get(2));
                return 7;
            }
            return 8;
        }
        if (bl && !bl2 && bl3 && !bl4) {
            c03228_aKV.cMl.a(null, list.get(11));
            if (bl8) {
                c03228_aKV.cMl.a(null, list.get(0));
                return 9;
            }
            return 10;
        }
        if (!bl && bl2 && bl3 && bl4) {
            c03228_aKV.cMl.a(null, list.get(12));
            return 11;
        }
        if (bl && bl2 && bl3 && !bl4) {
            c03228_aKV.cMl.a(null, list.get(13));
            return 12;
        }
        int n = 0;
        if (bl || bl2) {
            if (bl) {
                c03228_aKV.cMl.a(null, list.get(9));
                n |= 2;
            }
            if (bl2) {
                c03228_aKV.cMl.a(null, list.get(7));
                n |= 4;
            }
        } else if (bl3 || bl4) {
            n |= 1;
            if (bl3) {
                c03228_aKV.cMl.a(null, list.get(15));
                n |= 2;
            }
            if (bl4) {
                c03228_aKV.cMl.a(null, list.get(1));
                n |= 4;
            }
        }
        boolean bl9 = c03228_aKV.cMe;
        try {
            c03228_aKV.cMk = true;
            c03228_aKV.cMe = false;
            boolean bl10 = c03228_aKV.bER();
            boolean bl11 = c03228_aKV.bES();
            boolean bl12 = c03228_aKV.bET();
            boolean bl13 = c03228_aKV.bEU();
            byte by = 0;
            int n2 = 0;
            if ((bl10 || bl12) && !bl && !bl3 && bl5) {
                c03228_aKV.cMl.a(null, list.get(16));
                by = (byte)(by | 1);
                ++n2;
            }
            if ((bl11 || bl12) && !bl2 && !bl3 && bl6) {
                c03228_aKV.cMl.a(null, list.get(14));
                by = (byte)(by | 2);
                ++n2;
            }
            if ((bl11 || bl13) && !bl2 && !bl4 && bl8) {
                c03228_aKV.cMl.a(null, list.get(0));
                by = (byte)(by | 4);
                ++n2;
            }
            if ((bl10 || bl13) && !bl && !bl4 && bl7) {
                c03228_aKV.cMl.a(null, list.get(2));
                by = (byte)(by | 8);
                ++n2;
            }
            if (n2 != 0) {
                if (n2 > 1) {
                    n |= 8;
                    if ((by & 2) != 0 && (by & 4) != 0 || (by & 1) != 0 && (by & 8) != 0) {
                        n |= 0x10;
                    }
                    if ((by & 2) != 0 && (by & 4) != 0 || (by & 4) != 0 && (by & 8) != 0) {
                        n |= 0x20;
                    }
                } else {
                    if ((by & 1) != 0 || (by & 2) != 0) {
                        n |= 0x10;
                    }
                    if ((by & 2) != 0 || (by & 4) != 0) {
                        n |= 0x20;
                    }
                }
            }
        }
        finally {
            c03228_aKV.cMk = false;
            c03228_aKV.cMe = bl9;
        }
        if (c03228_aKV.cMl.bFs().isEmpty()) {
            return -1;
        }
        return 13 + n;
    }
}

