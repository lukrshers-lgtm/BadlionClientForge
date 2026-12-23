/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Iterables
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C04018_ahh;
import net.badlion.a.C04025_aho;
import net.badlion.a.C04077_ain;

public final class C04024_ahn
implements C04018_ahh {
    private final int bfj;
    private final int index;
    private final Map<String, C04077_ain<Object>> bfq;
    private final Map<String, C04077_ain<Object>> bfr = new HashMap<String, C04077_ain<Object>>();
    private boolean bfi;

    private static String a(C03997_ahM c03997_ahM) {
        assert (c03997_ahM != null);
        C03998_ahN c03998_ahN = c03997_ahM.aBv();
        return (c03998_ahN != null ? c03998_ahN.getId() + ":" : "") + c03997_ahM.getId();
    }

    public static N05144_a d(C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        return new N05144_a(c03990_ahF.aAX().getPaths().indexOf(c03990_ahF), Iterables.indexOf(c03990_ahF.aAY(), (Predicate)Predicates.equalTo((Object)c03989_ahE)), null);
    }

    C04024_ahn(int n, int n2, Map<String, C04077_ain<Object>> map) {
        this.bfj = n;
        this.index = n2;
        this.bfq = map;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        C03989_ahE c03989_ahE = (C03989_ahE)Iterables.get(c03990_ahF.aAY(), (int)this.index);
        for (Map.Entry<String, C04077_ain<Object>> entry : this.bfq.entrySet()) {
            C03997_ahM c03997_ahM = c03993_ahI.gl(entry.getKey());
            if (c03997_ahM == null) {
                throw new IllegalStateException("Property " + entry.getKey() + " unknown.");
            }
            C04077_ain<Object> c04077_ain = entry.getValue();
            this.bfr.put(entry.getKey(), c03989_ahE.d(c03997_ahM));
            if (c04077_ain.isPresent()) {
                c03989_ahE.b(c03997_ahM, c04077_ain.get());
                continue;
            }
            c03989_ahE.e(c03997_ahM);
        }
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        C03989_ahE c03989_ahE = (C03989_ahE)Iterables.get(c03990_ahF.aAY(), (int)this.index);
        for (Map.Entry<String, C04077_ain<Object>> entry : this.bfr.entrySet()) {
            C03997_ahM c03997_ahM = c03993_ahI.gl(entry.getKey());
            if (c03997_ahM == null) {
                throw new IllegalStateException("Property " + entry.getKey() + " unknown.");
            }
            C04077_ain<Object> c04077_ain = entry.getValue();
            this.bfq.put(entry.getKey(), c03989_ahE.d(c03997_ahM));
            if (c04077_ain.isPresent()) {
                c03989_ahE.b(c03997_ahM, c04077_ain.get());
                continue;
            }
            c03989_ahE.e(c03997_ahM);
        }
        this.bfi = false;
    }

    public static class N05144_a {
        private final int bfj;
        private final int bfs;
        private final Map<String, C04077_ain<Object>> bft = new HashMap<String, C04077_ain<Object>>();

        private N05144_a(int n, int n2) {
            this.bfj = n;
            this.bfs = n2;
        }

        public <T> N05144_a a(C03997_ahM<T> c03997_ahM, T t) {
            this.bft.put(C04024_ahn.a(c03997_ahM), C04077_ain.F(t));
            return this;
        }

        public N05144_a c(C03997_ahM c03997_ahM) {
            this.bft.put(C04024_ahn.a(c03997_ahM), C04077_ain.aCn());
            return this;
        }

        public C04024_ahn aAV() {
            return new C04024_ahn(this.bfj, this.bfs, this.bft);
        }

        /* synthetic */ N05144_a(int n, int n2, C04025_aho c04025_aho) {
            this(n, n2);
        }
    }
}

