/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02367_UJ;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class C03281_aLV {
    private final Vector3d cPJ = new Vector3d();
    private final List<Vector3i> cPK = new ArrayList<Vector3i>(8);
    private final List<Vector3i> cPL = new ArrayList<Vector3i>(8);
    private boolean cPM = true;
    private boolean cPN = false;
    private final C02367_UJ qw;
    private int cPO;

    public C03281_aLV(C02367_UJ c02367_UJ, int n) {
        this.qw = c02367_UJ;
        this.jc(n);
    }

    public void update(boolean bl) {
        double d2;
        if (this.isDead()) {
            return;
        }
        double d3 = this.qw.lO() - 0.5;
        double d4 = this.qw.lP() - 0.5;
        double d5 = this.qw.lQ() - 0.5;
        double d6 = d2 = bl ? 0.125 : 0.25;
        if (Math.abs(d3 - this.cPJ.x()) >= d2 || Math.abs(d4 - this.cPJ.y()) >= d2 || Math.abs(d5 - this.cPJ.z()) >= d2) {
            this.cPJ.set(d3, d4, d5);
            this.cPM = true;
            this.cPL.clear();
            this.cPL.addAll(this.cPK);
            this.cPK.clear();
            int n = ((int)d3 & 0xF) > 7 ? 1 : -1;
            int n2 = ((int)d4 & 0xF) > 7 ? 1 : -1;
            int n3 = ((int)d5 & 0xF) > 7 ? 1 : -1;
            int n4 = (int)d3 >> 4;
            int n5 = (int)d4 >> 4;
            int n6 = (int)d5 >> 4;
            for (int i = 0; i < 2; ++i) {
                for (int j = 0; j < 2; ++j) {
                    for (int k = 0; k < 2; ++k) {
                        this.cPK.add(new Vector3i(n4 + n * i, n5 + n2 * j, n6 + n3 * k));
                    }
                }
            }
        }
        if (this.qw.isDead()) {
            this.kill();
        }
    }

    public boolean bGd() {
        boolean bl = this.cPM;
        this.cPM = false;
        return bl;
    }

    public void kill() {
        this.cPN = true;
        this.forceUpdate();
    }

    public boolean isDead() {
        return this.cPN;
    }

    public List<Vector3i> bGe() {
        return this.cPK;
    }

    public List<Vector3i> bGf() {
        return this.cPL;
    }

    public int bGg() {
        if (this.isDead()) {
            return 0;
        }
        return this.cPO;
    }

    public void forceUpdate() {
        this.cPM = true;
    }

    public boolean jc(int n) {
        int n2 = this.cPO;
        this.cPO = Math.min(15, n);
        return n2 != this.cPO;
    }

    public Vector3d bGh() {
        return this.cPJ;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        C03281_aLV c03281_aLV = (C03281_aLV)object;
        return Objects.equals(this.qw, c03281_aLV.qw);
    }

    public int hashCode() {
        return this.qw.hashCode();
    }
}

