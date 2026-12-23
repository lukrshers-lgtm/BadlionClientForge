/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;

public class C04019_ahi
implements C04018_ahh {
    private final List<C04018_ahh> bfk;
    private boolean bfi;

    public static C04019_ahi a(C04018_ahh ... c04018_ahhArray) {
        return new C04019_ahi(Arrays.asList(c04018_ahhArray), false);
    }

    public static C04019_ahi b(C04018_ahh ... c04018_ahhArray) {
        return new C04019_ahi(Arrays.asList(c04018_ahhArray), true);
    }

    C04019_ahi(List<C04018_ahh> list, boolean bl) {
        this.bfk = list;
        this.bfi = bl;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        for (C04018_ahh c04018_ahh : this.bfk) {
            c04018_ahh.a(c03993_ahI);
        }
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        ListIterator<C04018_ahh> listIterator = this.bfk.listIterator(this.bfk.size());
        while (listIterator.hasPrevious()) {
            listIterator.previous().b(c03993_ahI);
        }
        this.bfi = false;
    }
}

