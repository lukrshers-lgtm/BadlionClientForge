/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04877_axs;
import net.badlion.a.C04880_axv;
import net.badlion.a.C04882_axx;
import net.badlion.a.C05125_db;

public class C04881_axw {
    private C04877_axs music;
    private long cmt;
    private long cmu;
    private long cmv;
    private boolean cmw;
    private boolean cmx;

    public C04881_axw(C04877_axs c04877_axs) {
        this.music = c04877_axs;
    }

    public void update() {
        this.blx();
        this.bly();
        this.blz();
    }

    private void blx() {
        if (!this.cmx) {
            this.cmx = true;
            C05125_db.jp.l(new C04882_axx(this));
        }
    }

    private void bly() {
        if (this.cmv + 500L < System.currentTimeMillis()) {
            C04880_axv c04880_axv = this.music.blr();
            if (c04880_axv.name == null) {
                return;
            }
            if (!c04880_axv.cms) {
                this.cmv = System.currentTimeMillis();
                return;
            }
            long l = System.currentTimeMillis() - this.cmv;
            c04880_axv.cmr = c04880_axv.cmr + (double)l > c04880_axv.cmq ? c04880_axv.cmq : (c04880_axv.cmr += (double)l);
            this.cmv = System.currentTimeMillis();
        }
    }

    private void blz() {
        if (this.cmw || this.cmt + 60000L < System.currentTimeMillis()) {
            this.cmw = false;
            this.cmt = System.currentTimeMillis();
            this.music.bls().blB();
        }
    }

    static /* synthetic */ boolean a(C04881_axw c04881_axw, boolean bl) {
        c04881_axw.cmx = bl;
        return c04881_axw.cmx;
    }

    static /* synthetic */ long a(C04881_axw c04881_axw) {
        return c04881_axw.cmu;
    }

    static /* synthetic */ C04877_axs b(C04881_axw c04881_axw) {
        return c04881_axw.music;
    }

    static /* synthetic */ long a(C04881_axw c04881_axw, long l) {
        c04881_axw.cmu = l;
        return c04881_axw.cmu;
    }

    static /* synthetic */ long b(C04881_axw c04881_axw, long l) {
        c04881_axw.cmv = l;
        return c04881_axw.cmv;
    }
}

