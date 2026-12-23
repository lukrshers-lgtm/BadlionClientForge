/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.badlion.a.C03331_aMS;

public class C03332_aMT {
    private final Set<C03331_aMS> cRN = new LinkedHashSet<C03331_aMS>();

    public void a(C03331_aMS c03331_aMS) {
        boolean bl;
        if (c03331_aMS == null) {
            return;
        }
        boolean bl2 = bl = !this.cRN.add(c03331_aMS);
        if (bl) {
            C03331_aMS c03331_aMS2 = this.b(c03331_aMS);
            if (c03331_aMS2 == null) {
                return;
            }
            if (!c03331_aMS2.bGQ() && c03331_aMS.bGQ()) {
                this.cRN.remove(c03331_aMS2);
            } else {
                return;
            }
        }
        this.cRN.add(c03331_aMS);
    }

    public void y(Collection<C03331_aMS> collection) {
        for (C03331_aMS c03331_aMS : collection) {
            this.a(c03331_aMS);
        }
    }

    private C03331_aMS b(C03331_aMS c03331_aMS) {
        for (C03331_aMS c03331_aMS2 : this.cRN) {
            if (!c03331_aMS2.equals(c03331_aMS)) continue;
            return c03331_aMS2;
        }
        return null;
    }

    public Set<C03331_aMS> getOptions() {
        return this.cRN;
    }

    public boolean c(C03331_aMS c03331_aMS) {
        HashSet<String> hashSet = new HashSet<String>();
        for (C03331_aMS c03331_aMS2 : this.cRN) {
            if (!c03331_aMS.fieldName.equals(c03331_aMS2.fieldName)) continue;
            hashSet.add(c03331_aMS2.defaultValue);
        }
        return hashSet.size() > 1;
    }
}

