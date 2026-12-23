/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C05634_nG;

class C05636_nI
implements Function<Boolean, Boolean> {
    final /* synthetic */ Set Hp;
    final /* synthetic */ Map Hq;
    final /* synthetic */ C04116_ajZ Hr;
    final /* synthetic */ C05634_nG Ho;

    C05636_nI(C05634_nG c05634_nG, Set set, Map map, C04116_ajZ c04116_ajZ) {
        this.Ho = c05634_nG;
        this.Hp = set;
        this.Hq = map;
        this.Hr = c04116_ajZ;
    }

    public Boolean d(Boolean bl) {
        if (this.Hp == null) {
            this.Hq.put(C05634_nG.a(this.Ho), new HashSet());
        }
        Set set = (Set)this.Hq.get(C05634_nG.a(this.Ho));
        boolean bl2 = set.contains((Object)this.Hr);
        if (this.Hr.getCategory() != null) {
            set.removeAll(this.Hr.getCategory().getCategoryChallenges());
        }
        if (bl2) {
            set.remove((Object)this.Hr);
        } else {
            set.add(this.Hr);
        }
        return null;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

