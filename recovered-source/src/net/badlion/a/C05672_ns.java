/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05663_nj;
import net.badlion.a.C05673_nt;
import org.jetbrains.annotations.NotNull;

public abstract class C05672_ns
implements C05673_nt {
    public int a(@NotNull C05673_nt c05673_nt) {
        int n;
        int n2 = 0;
        int n3 = 0;
        n2 += this.isFavorite() ? 1 : 0;
        n3 += c05673_nt.isFavorite() ? 1 : 0;
        if (C04617_asx.isOnSkyblock()) {
            if (this instanceof C05663_nj) {
                n2 += ((C05663_nj)this).sy() instanceof C04083_ait ? 2 : 0;
            }
            if (c05673_nt instanceof C05663_nj) {
                n3 += ((C05663_nj)c05673_nt).sy() instanceof C04083_ait ? 2 : 0;
            }
        }
        if ((n = Integer.compare(n3, n2)) == 0 && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getEnhancedModSorting().booleanValue()) {
            n = Integer.compare(n3 += c05673_nt.isEnabled() ? 1 : 0, n2 += this.isEnabled() ? 1 : 0);
        }
        if (n == 0) {
            n = this.getDisplayName().compareTo(c05673_nt.getDisplayName());
        }
        return n;
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.a((C05673_nt)object);
    }
}

