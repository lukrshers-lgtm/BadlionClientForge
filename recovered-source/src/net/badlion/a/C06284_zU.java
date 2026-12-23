/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02489_WZ;

public class C06284_zU<T extends C06284_zU<?>>
extends C01331_Ah<T> {
    private final int Xh;
    private final int Xi;
    private final int Xj;
    private int Xk = 0;
    private int index = 0;
    private boolean enabled = false;
    private String Xl;
    private String Xm;

    public C06284_zU(int n, int n2, int n3, String string) {
        super(string);
        this.Xh = n;
        this.Xi = n2;
        this.Xj = n3;
        StringBuilder stringBuilder = new StringBuilder(string);
        for (int i = 0; i < this.Xj; ++i) {
            stringBuilder.append(" ");
        }
        this.Xl = stringBuilder.toString();
        this.Xm = C02489_WZ.stripColorCodesIncludingInvalid(this.Xl);
        this.c(C01856_Kc.TICK);
    }

    @Override
    public void tick() {
        if (this.enabled) {
            ++this.Xk;
            if (this.Xk % this.Xh == 0) {
                this.BK();
            }
            if (this.Xk == 20) {
                this.Xk = 0;
            }
        }
    }

    public String BJ() {
        int n = this.Xm.length();
        if (n < this.Xi) {
            return this.Xm;
        }
        if (this.index + this.Xi > n) {
            return this.Xm.substring(this.index) + this.Xm.substring(0, Math.min(this.Xi - (n - this.index), n));
        }
        return this.Xm.substring(this.index, this.index + this.Xi);
    }

    public void bX(String string) {
        if (!this.enabled) {
            this.ca(string);
            return;
        }
        if (string.length() < this.Xi) {
            this.enabled = false;
            this.ca(string);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder(string);
        for (int i = 0; i < this.Xj; ++i) {
            stringBuilder.append(" ");
        }
        this.Xl = stringBuilder.toString();
        this.Xm = C02489_WZ.stripColorCodesIncludingInvalid(this.Xl);
    }

    public void BK() {
        if (!this.enabled) {
            return;
        }
        ++this.index;
        if (this.index >= this.Xm.length()) {
            this.index = 0;
        }
        C02489_WZ c02489_WZ = C02489_WZ.RESET;
        char[] cArray = this.Xl.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            if (cArray[i] != '\u00a7') continue;
            if (i + 1 > cArray.length) break;
            char c2 = cArray[i + 1];
            C02489_WZ c02489_WZ2 = C02489_WZ.fromFormattingCode(c2);
            if (c02489_WZ2 == null) continue;
            c02489_WZ = c02489_WZ2;
            break;
        }
        this.ca((Object)((Object)c02489_WZ) + this.BJ());
    }

    public void bw(boolean bl) {
        this.enabled = bl;
        if (!this.enabled) {
            this.ca(this.Xl);
        }
    }

    public String BL() {
        if (!this.enabled) {
            return this.text;
        }
        return this.Xl;
    }

    public int BM() {
        return this.Xi;
    }
}

