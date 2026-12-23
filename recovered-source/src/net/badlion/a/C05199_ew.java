/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05154_eD;
import net.badlion.a.C05202_ez;

public class C05199_ew {
    public C05202_ez ps;
    public float pt;
    public int duration;
    public int pu;
    public float pv = 1.0f;
    public boolean pw;
    public boolean supportsRunning = false;
    public int px = -1;
    public boolean py = false;
    public boolean playing = true;
    public int priority;

    public C05199_ew(C05202_ez c05202_ez) {
        this(c05202_ez, false);
    }

    public C05199_ew(C05202_ez c05202_ez, boolean bl) {
        this.ps = c05202_ez;
        this.duration = c05202_ez.ke();
        this.pw = bl;
    }

    public C05199_ew(C05202_ez c05202_ez, boolean bl, int n) {
        this(c05202_ez, bl);
        this.priority = n;
    }

    public boolean isFinished() {
        return this.pw ? this.px == 0 : this.pt > (float)this.duration;
    }

    public void update() {
        if (!this.playing) {
            return;
        }
        if (this.pw || this.pt <= (float)this.duration) {
            this.pt += this.pv;
        }
        if (this.pw) {
            if (this.pt >= (float)this.duration && this.pv > 0.0f) {
                this.pt -= (float)this.duration;
                if (this.px > 0) {
                    --this.px;
                }
            } else if (this.pt < 0.0f && this.pv < 0.0f) {
                this.pt = (float)this.duration + this.pt;
                if (this.px > 0) {
                    --this.px;
                }
            }
        }
    }

    public float u(float f2) {
        float f3 = this.pt + f2 * this.pv;
        if (this.pw) {
            if (f3 >= (float)this.duration && this.pv > 0.0f) {
                f3 -= (float)this.duration;
                if (this.px > 0) {
                    --this.px;
                }
            } else if (this.pt < 0.0f && this.pv < 0.0f) {
                f3 = (float)this.duration + f3;
                if (this.px > 0) {
                    --this.px;
                }
            }
        }
        return f3;
    }

    public void a(C05151_eA c05151_eA, float f2) {
        for (C05154_eD c05154_eD : this.ps.pD) {
            C05152_eB c05152_eB = c05151_eA.pF.get(c05154_eD.name);
            if (c05152_eB == null) continue;
            c05154_eD.a(c05152_eB, this.u(f2));
        }
    }

    public void a(C05151_eA c05151_eA, float f2, float f3) {
        for (C05154_eD c05154_eD : this.ps.pD) {
            C05152_eB c05152_eB = c05151_eA.pF.get(c05154_eD.name);
            if (c05152_eB == null) continue;
            c05154_eD.a(c05152_eB, this.pt, f3);
        }
    }
}

