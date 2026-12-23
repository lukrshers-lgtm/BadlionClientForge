/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C06298_zi;

public class C06299_zj {
    private final List<C06298_zi> VF = new ArrayList<C06298_zi>();
    private final List<C06298_zi> VG = new ArrayList<C06298_zi>();
    private boolean VH = false;

    public void a(C06298_zi c06298_zi, boolean bl) {
        if (bl) {
            this.VF.add(c06298_zi);
        } else {
            this.VG.add(c06298_zi);
        }
    }

    public List<C06298_zi> AH() {
        return this.VF;
    }

    public List<C06298_zi> AI() {
        return this.VG;
    }

    public void reset() {
        this.VF.clear();
        this.VG.clear();
    }

    public void bi(boolean bl) {
        this.VH = bl;
    }

    public boolean AJ() {
        return this.VH;
    }
}

