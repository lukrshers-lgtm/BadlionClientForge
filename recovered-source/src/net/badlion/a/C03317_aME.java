/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import java.util.Random;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03359_aMu;
import net.badlion.clientcommon.hooks.C06398_f;
import org.jetbrains.annotations.Nullable;

class C03317_aME {
    private static final Random aqc = new Random();
    private int cQN = aqc.nextInt(Integer.MAX_VALUE);
    public final C02367_UJ qw;
    public final int x;
    public final int y;
    public final int z;
    public final String cQO;
    private C02474_WK texture = null;
    private boolean cQP = false;
    private int cQQ = -1;
    public int cQR = -1;
    private int cQS = -1;

    public C03317_aME(C02367_UJ c02367_UJ) {
        C02599_Yd c02599_Yd = c02367_UJ.kA();
        this.qw = c02367_UJ;
        this.x = (int)c02367_UJ.lO();
        this.y = (int)c02367_UJ.lP();
        this.z = (int)c02367_UJ.lQ();
        this.cQO = c02599_Yd.S(this.x, this.y, this.z);
    }

    public C02474_WK a(List<C02474_WK> list, @Nullable C03359_aMu c03359_aMu) {
        int n;
        if (this.cQS != -1 && this.cQS != this.cQR) {
            this.cQN = aqc.nextInt(Integer.MAX_VALUE);
        }
        this.cQS = this.cQR;
        this.cQP = true;
        this.cQQ = C06398_f.KQ();
        if (list == null || list.isEmpty()) {
            return null;
        }
        int n2 = n = c03359_aMu != null ? c03359_aMu.jd(this.cQN) : this.cQN % list.size();
        if (n >= list.size()) {
            return null;
        }
        this.texture = list.get(n);
        return this.texture;
    }

    public C02474_WK bGu() {
        return this.texture;
    }

    public boolean bGv() {
        if (this.cQQ != -1 && C06398_f.KQ() - this.cQQ >= 20) {
            this.cQP = false;
            this.texture = null;
            this.cQQ = -1;
            return false;
        }
        return this.cQP;
    }

    public void bGw() {
        if (!this.cQP) {
            this.cQP = true;
            this.texture = null;
            this.cQQ = C06398_f.KQ();
        }
    }
}

