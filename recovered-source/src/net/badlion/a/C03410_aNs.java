/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03411_aNt;
import org.jetbrains.annotations.Nullable;

public class C03410_aNs {
    @Nullable
    public final String name;
    List<C03411_aNt> Ea = new ArrayList<C03411_aNt>();
    int cTb = -1;
    private Boolean cTc = null;

    public C03410_aNs(String string) {
        this.name = string;
    }

    public List<C03411_aNt> Ga() {
        return this.Ea;
    }

    public boolean bGY() {
        if (this.cTc != null) {
            return this.cTc;
        }
        boolean bl = false;
        for (C03411_aNt c03411_aNt : this.Ea) {
            if (c03411_aNt.cTd != C03411_aNt.N04461_a.ALL) continue;
            bl = true;
            break;
        }
        this.cTc = bl;
        return this.cTc;
    }

    public int getColumns() {
        int n = this.cTb;
        if (n == -1) {
            n = 2;
        }
        return n;
    }
}

