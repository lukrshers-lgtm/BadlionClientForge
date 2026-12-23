/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04032_ahv;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04036_ahz;

public abstract class C04031_ahu
implements C04036_ahz {
    private List<C03992_ahH> abQ = new LinkedList<C03992_ahH>();
    private boolean auz;
    private final Set<C03997_ahM> bfB = new HashSet<C03997_ahM>();

    @Override
    public Collection<C03997_ahM> aBo() {
        return Collections.unmodifiableCollection(this.bfB);
    }

    @Override
    public void f(C03997_ahM c03997_ahM) {
        if (this.bfB.add(c03997_ahM)) {
            this.auz = true;
        }
    }

    @Override
    public void g(C03997_ahM c03997_ahM) {
        if (this.bfB.remove(c03997_ahM)) {
            this.auz = true;
        }
    }

    @Override
    public void c(C03992_ahH c03992_ahH) {
        this.abQ.add(c03992_ahH);
        this.auz = true;
    }

    @Override
    public void d(C03992_ahH c03992_ahH) {
        this.abQ.remove(c03992_ahH);
        this.auz = true;
    }

    @Override
    public List<C03992_ahH> Df() {
        return Collections.unmodifiableList(this.abQ);
    }

    @Override
    public Map<C03999_ahO, C04035_ahy> n(Map<C03999_ahO, C04035_ahy> map) {
        if (this.abQ.isEmpty()) {
            throw new IllegalStateException("No segments have been added yet.");
        }
        Collections.sort(this.abQ, new C04032_ahv(this));
        Iterator<C03992_ahH> iterator = this.abQ.iterator();
        C03992_ahH c03992_ahH = iterator.next();
        while (iterator.hasNext()) {
            if (c03992_ahH.aBd() == (c03992_ahH = iterator.next()).aBc()) continue;
            throw new IllegalStateException("Segments are not continuous.");
        }
        return this.o(map);
    }

    protected abstract Map<C03999_ahO, C04035_ahy> o(Map<C03999_ahO, C04035_ahy> var1);

    @Override
    public boolean isDirty() {
        return this.auz;
    }

    protected boolean c(C04036_ahz c04036_ahz) {
        if (c04036_ahz.aBo().size() != this.aBo().size()) {
            return false;
        }
        for (C03997_ahM c03997_ahM : this.aBo()) {
            if (c04036_ahz.aBo().contains(c03997_ahM)) continue;
            return false;
        }
        return true;
    }

    protected boolean b(C03989_ahE c03989_ahE, C03989_ahE c03989_ahE2) {
        int n;
        if (c03989_ahE == null || c03989_ahE2 == null) {
            return false;
        }
        int n2 = c03989_ahE.d(C03936_agE.bea).orElse(0);
        return n2 != (n = c03989_ahE2.d(C03936_agE.bea).orElse(0).intValue());
    }
}

