/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04099_ajI;
import net.badlion.a.C04100_ajJ;
import net.badlion.a.C05717_ok;

class C04107_ajQ
implements Comparator<String> {
    final /* synthetic */ C05717_ok bqi;
    final /* synthetic */ C04100_ajJ bpZ;

    C04107_ajQ(C04100_ajJ c04100_ajJ, C05717_ok c05717_ok) {
        this.bpZ = c04100_ajJ;
        this.bqi = c05717_ok;
    }

    @Override
    public int compare(String string, String string2) {
        C04099_ajI c04099_ajI = (C04099_ajI)C04100_ajJ.a(this.bpZ).get(string);
        C04099_ajI c04099_ajI2 = (C04099_ajI)C04100_ajJ.a(this.bpZ).get(string2);
        if (c04099_ajI == null) {
            return 1;
        }
        if (c04099_ajI2 == null) {
            return -1;
        }
        if (this.bqi == C05717_ok.HIGHEST_BID) {
            double d = Math.max(c04099_ajI.highest_bid_amount, c04099_ajI.starting_bid);
            double d2 = Math.max(c04099_ajI2.highest_bid_amount, c04099_ajI2.starting_bid);
            double d3 = d2 - d;
            if (d3 != 0.0) {
                return (int)d3;
            }
        } else if (this.bqi == C05717_ok.LOWEST_BID) {
            double d;
            double d4 = Math.max(c04099_ajI.highest_bid_amount, c04099_ajI.starting_bid);
            double d5 = d4 - (d = Math.max(c04099_ajI2.highest_bid_amount, c04099_ajI2.starting_bid));
            if (d5 != 0.0) {
                return (int)d5;
            }
        } else {
            long l = c04099_ajI.end;
            long l2 = c04099_ajI2.end;
            if (l < System.currentTimeMillis()) {
                return 999999;
            }
            if (l2 < System.currentTimeMillis()) {
                return -999999;
            }
            int n = Long.compare(l2, l);
            if (n != 0) {
                return n;
            }
        }
        return string.compareTo(string2);
    }
}

