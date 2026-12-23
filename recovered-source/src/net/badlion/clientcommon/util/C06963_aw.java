/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06963_aw {
    private final MutableInt cFd = new MutableInt(-1);
    private final MutableInt cFe = new MutableInt(-1);
    private final MutableInt cFf = new MutableInt(-1);
    private long cFg = -1L;
    private List<Integer> cFh = new ArrayList<Integer>();

    public void tick() {
        if (System.currentTimeMillis() >= this.cFg + 1000L) {
            if (!C05125_db.minecraft.Vj()) {
                return;
            }
            this.cFg = System.currentTimeMillis();
            if (C05125_db.minecraft.UZ() != null && C05125_db.minecraft.UQ() != null && C05125_db.minecraft.kA() != null) {
                this.cFh.add(C05125_db.minecraft.UM());
                this.bBr();
            } else {
                this.cFh.clear();
                this.cFd.setValue(-1);
                this.cFe.setValue(-1);
                this.cFf.setValue(-1);
            }
        }
    }

    private void bBr() {
        int n;
        if (this.cFh.size() < 60) {
            this.cFd.setValue(-1);
            this.cFe.setValue(-1);
            this.cFf.setValue(-1);
            return;
        }
        int n2 = 0;
        for (n = this.cFh.size() - 60; n < this.cFh.size(); ++n) {
            n2 += this.cFh.get(n).intValue();
        }
        this.cFd.setValue((int)((float)n2 / 60.0f));
        if (this.cFh.size() < 300) {
            this.cFe.setValue(-1);
            this.cFf.setValue(-1);
            return;
        }
        n2 = 0;
        for (n = this.cFh.size() - 300; n < this.cFh.size(); ++n) {
            n2 += this.cFh.get(n).intValue();
        }
        this.cFe.setValue((int)((float)n2 / 300.0f));
        if (this.cFh.size() < 900) {
            this.cFf.setValue(-1);
            return;
        }
        n2 = 0;
        for (n = this.cFh.size() - 900; n < this.cFh.size(); ++n) {
            n2 += this.cFh.get(n).intValue();
        }
        this.cFf.setValue((int)((float)n2 / 900.0f));
        this.cFh.subList(0, this.cFh.size() - 900).clear();
    }

    public Integer bBs() {
        return C06963_aw.e(this.cFd);
    }

    public Integer bBt() {
        return C06963_aw.e(this.cFe);
    }

    public Integer bBu() {
        return C06963_aw.e(this.cFf);
    }

    private static Integer e(MutableInt mutableInt) {
        int n = mutableInt.intValue();
        return n == -1 ? null : Integer.valueOf(n);
    }
}

