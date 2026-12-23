/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04338_anj;
import net.badlion.a.C04339_ank;
import net.badlion.a.C04341_anm;

public class C04336_anh {
    private final C04341_anm[][] bAD;

    private C04336_anh(C04341_anm[][] c04341_anmArray) {
        this.bAD = c04341_anmArray;
    }

    public static C04336_anh al(List<C02444_Vh> list) {
        C04341_anm[][] c04341_anmArray = new C04341_anm[9][];
        for (int i = 0; i < 9; ++i) {
            c04341_anmArray[i] = new C04341_anm[6];
            for (int j = 0; j < 6; ++j) {
                C04341_anm c04341_anm;
                int n = i + j * 9;
                C02444_Vh c02444_Vh = n < list.size() ? list.get(n) : null;
                c04341_anmArray[i][j] = c04341_anm = C04341_anm.from(c02444_Vh);
            }
        }
        return new C04336_anh(c04341_anmArray);
    }

    public List<C04338_anj> aPx() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new C04339_ank(), 0), false).filter(c04338_anj -> c04338_anj.a(this)).collect(Collectors.toList());
    }

    public C04341_anm bt(int n, int n2) {
        return this.bAD[n][n2];
    }

    public boolean aPy() {
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 6; ++j) {
                if (this.bAD[i][j] != C04341_anm.FOSSIL) continue;
                return true;
            }
        }
        return false;
    }
}

