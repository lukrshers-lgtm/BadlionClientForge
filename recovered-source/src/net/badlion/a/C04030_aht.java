/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03952_agU;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04018_ahh;
import net.badlion.a.C04028_ahr;
import net.badlion.a.C04077_ain;
import net.badlion.clientcommon.util.Pair;

public class C04030_aht
implements C03993_ahI {
    private final List<C03990_ahF> paths = new ArrayList<C03990_ahF>();
    private Map<String, C03997_ahM> properties = new HashMap<String, C03997_ahM>();
    private Deque<C04018_ahh> bfx = new ArrayDeque<C04018_ahh>();
    private Deque<C04018_ahh> bfy = new ArrayDeque<C04018_ahh>();
    private List<C03988_ahD> bfz = new ArrayList<C03988_ahD>();
    private Set<Long> pauses = new HashSet<Long>();
    List<Pair<C03952_agU, C03952_agU>> bfA = new ArrayList<Pair<C03952_agU, C03952_agU>>();

    @Override
    public List<C03990_ahF> getPaths() {
        return this.paths;
    }

    @Override
    public C03990_ahF aBf() {
        C04028_ahr c04028_ahr = new C04028_ahr(this);
        this.paths.add(c04028_ahr);
        return c04028_ahr;
    }

    @Override
    public <T> C04077_ain<T> a(C03997_ahM<T> c03997_ahM, long l) {
        for (C03990_ahF c03990_ahF : this.paths) {
            C04077_ain<T> c04077_ain;
            if (!c03990_ahF.isActive() || !(c04077_ain = c03990_ahF.a(c03997_ahM, l)).isPresent()) continue;
            return c04077_ain;
        }
        return C04077_ain.aCn();
    }

    @Override
    public void a(long l, Object object) {
        for (C03997_ahM c03997_ahM : this.properties.values()) {
            this.a(l, object, c03997_ahM);
        }
    }

    private <T> void a(long l, Object object, C03997_ahM<T> c03997_ahM) {
        C04077_ain<T> c04077_ain = this.a(c03997_ahM, l);
        if (c04077_ain.isPresent()) {
            c03997_ahM.b(c04077_ain.get(), object);
        }
    }

    @Override
    public void f(C03997_ahM c03997_ahM) {
        String string = (c03997_ahM.aBv() == null ? "" : c03997_ahM.aBv().getId() + ":") + c03997_ahM.getId();
        this.properties.put(string, c03997_ahM);
    }

    @Override
    public C03997_ahM gl(String string) {
        return this.properties.get(string);
    }

    @Override
    public void a(C04018_ahh c04018_ahh) {
        c04018_ahh.a(this);
        this.b(c04018_ahh);
    }

    @Override
    public void b(C04018_ahh c04018_ahh) {
        this.bfx.push(c04018_ahh);
        this.bfy.clear();
    }

    @Override
    public void aBg() {
        C04018_ahh c04018_ahh = this.bfx.pop();
        c04018_ahh.b(this);
        this.bfy.push(c04018_ahh);
    }

    @Override
    public void aBh() {
        C04018_ahh c04018_ahh = this.bfy.pop();
        c04018_ahh.a(this);
        this.bfx.push(c04018_ahh);
    }

    @Override
    public C04018_ahh aBi() {
        return this.bfx.peek();
    }

    @Override
    public C04018_ahh aBj() {
        return this.bfx.peek();
    }

    @Override
    public C03988_ahD b(long l, long l2) {
        C03988_ahD c03988_ahD = null;
        for (C03988_ahD c03988_ahD2 : this.bfz) {
            if (l > c03988_ahD2.getTime() || l2 < c03988_ahD2.getTime()) continue;
            c03988_ahD = c03988_ahD2;
            break;
        }
        return c03988_ahD;
    }

    @Override
    public void a(C03988_ahD c03988_ahD) {
        this.bfz.add(c03988_ahD);
    }

    public List<C03988_ahD> aBk() {
        return this.bfz;
    }

    @Override
    public void c(Pair<C03952_agU, C03952_agU> pair) {
        this.bfA.add(pair);
    }

    public List<Pair<C03952_agU, C03952_agU>> aBl() {
        return this.bfA;
    }

    public /* synthetic */ Collection aBm() {
        return this.aBl();
    }

    public /* synthetic */ Collection aBn() {
        return this.aBk();
    }
}

