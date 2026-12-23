/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.C03417_aNz;

public class C03366_aNA {
    private final Set<C03417_aNz> cTj = EnumSet.noneOf(C03417_aNz.class);

    public boolean a(C03417_aNz c03417_aNz) {
        return this.cTj.contains((Object)c03417_aNz);
    }

    public void b(C03417_aNz c03417_aNz) {
        this.cTj.add(c03417_aNz);
    }

    public void c(C03417_aNz c03417_aNz) {
        this.cTj.remove((Object)c03417_aNz);
    }

    public void clear() {
        this.cTj.clear();
    }
}

