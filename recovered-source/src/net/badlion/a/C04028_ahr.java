/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04027_ahq;
import net.badlion.a.C04029_ahs;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04036_ahz;
import net.badlion.a.C04077_ain;
import net.badlion.a.C05893_sA;

public class C04028_ahr
implements C03990_ahF {
    private final C03993_ahI ML;
    private Map<Long, C03989_ahE> bfu = new TreeMap<Long, C03989_ahE>();
    private List<C03992_ahH> abQ = new LinkedList<C03992_ahH>();
    private boolean active = true;

    public C04028_ahr(C03993_ahI c03993_ahI) {
        this.ML = c03993_ahI;
    }

    @Override
    public C03993_ahI aAX() {
        return this.ML;
    }

    @Override
    public Collection<C03989_ahE> aAY() {
        return Collections.unmodifiableCollection(this.bfu.values());
    }

    @Override
    public Collection<C03992_ahH> aAZ() {
        return Collections.unmodifiableCollection(this.abQ);
    }

    @Override
    public void update() {
        this.update(false);
    }

    @Override
    public void aBa() {
        this.update(true);
    }

    private void update(boolean bl) {
        this.aBb();
        C04036_ahz c04036_ahz = null;
        Map<C03999_ahO, C04035_ahy> map = new HashMap<C03999_ahO, C04035_ahy>();
        for (C03992_ahH c03992_ahH : this.abQ) {
            if (c03992_ahH.aBe() == c04036_ahz) continue;
            c04036_ahz = c03992_ahH.aBe();
            if (!bl && !c04036_ahz.isDirty()) continue;
            map = c04036_ahz.n(map);
        }
    }

    @Override
    public <T> C04077_ain<T> a(C03997_ahM<T> c03997_ahM, long l) {
        C04036_ahz c04036_ahz;
        C03992_ahH c03992_ahH = this.C(l);
        if (c03992_ahH != null && (c04036_ahz = c03992_ahH.aBe()) != null && c04036_ahz.aBo().contains(c03997_ahM)) {
            return c04036_ahz.a(c03997_ahM, l);
        }
        return C04077_ain.aCn();
    }

    @Override
    public C03989_ahE A(long l) {
        C04027_ahq c04027_ahq = new C04027_ahq(l);
        this.b(c04027_ahq);
        return c04027_ahq;
    }

    @Override
    public C03989_ahE B(long l) {
        return this.bfu.get(l);
    }

    @Override
    public void b(C03989_ahE c03989_ahE) {
        if (this.bfu.containsKey(c03989_ahE.getTime())) {
            throw new IllegalStateException("A keyframe at " + c03989_ahE.getTime() + " already exists.");
        }
        this.bfu.put(c03989_ahE.getTime(), c03989_ahE);
        if (this.abQ.isEmpty()) {
            if (this.bfu.size() >= 2) {
                Iterator<C03989_ahE> iterator = this.bfu.values().iterator();
                this.abQ.add(new C04029_ahs(iterator.next(), iterator.next()));
            }
            return;
        }
        ListIterator<C03992_ahH> listIterator = this.abQ.listIterator();
        C03992_ahH c03992_ahH = listIterator.next();
        if (c03989_ahE.getTime() < c03992_ahH.aBc().getTime()) {
            listIterator.previous();
            listIterator.add(new C04029_ahs(c03989_ahE, c03992_ahH.aBc(), c03992_ahH.aBe()));
            return;
        }
        while (true) {
            if (c03992_ahH.aBc().getTime() <= c03989_ahE.getTime() && c03992_ahH.aBd().getTime() >= c03989_ahE.getTime()) {
                listIterator.remove();
                listIterator.add(new C04029_ahs(c03992_ahH.aBc(), c03989_ahE, c03992_ahH.aBe()));
                listIterator.add(new C04029_ahs(c03989_ahE, c03992_ahH.aBd(), c03992_ahH.aBe()));
                c03992_ahH.b(null);
                return;
            }
            if (!listIterator.hasNext()) break;
            c03992_ahH = listIterator.next();
        }
        listIterator.add(new C04029_ahs(c03992_ahH.aBd(), c03989_ahE, c03992_ahH.aBe()));
    }

    @Override
    public void a(C03989_ahE c03989_ahE, boolean bl) {
        if (this.bfu.get(c03989_ahE.getTime()) != c03989_ahE) {
            throw new IllegalArgumentException("The keyframe " + c03989_ahE + " is not part of this timeline.");
        }
        this.bfu.remove(c03989_ahE.getTime());
        if (this.abQ.size() < 2) {
            for (C03992_ahH c03992_ahH : this.abQ) {
                c03992_ahH.b(null);
            }
            this.abQ.clear();
            return;
        }
        ListIterator<C03992_ahH> listIterator = this.abQ.listIterator();
        while (listIterator.hasNext()) {
            C03992_ahH c03992_ahH = listIterator.next();
            if (c03992_ahH.aBd() == c03989_ahE) {
                listIterator.remove();
                if (listIterator.hasNext()) {
                    C03992_ahH c03992_ahH2 = listIterator.next();
                    listIterator.remove();
                    listIterator.add(new C04029_ahs(c03992_ahH.aBc(), c03992_ahH2.aBd(), (bl ? c03992_ahH : c03992_ahH2).aBe()));
                    c03992_ahH2.b(null);
                }
                c03992_ahH.b(null);
                return;
            }
            if (c03992_ahH.aBc() != c03989_ahE) continue;
            c03992_ahH.b(null);
            listIterator.remove();
            return;
        }
        throw new AssertionError((Object)"No segment for keyframe found!");
    }

    @Override
    public void setActive(boolean bl) {
        this.active = bl;
    }

    @Override
    public boolean isActive() {
        return this.active;
    }

    private C03992_ahH C(long l) {
        for (C03992_ahH c03992_ahH : this.abQ) {
            if (c03992_ahH.aBc().getTime() > l || c03992_ahH.aBd().getTime() < l) continue;
            return c03992_ahH;
        }
        return null;
    }

    @Override
    public void aBb() {
        Map.Entry<Long, C03989_ahE> entry;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, C03989_ahE>> iterator = this.bfu.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            long l = entry.getValue().getTime();
            if (!C05893_sA.e(l)) continue;
            arrayList.add(entry.getValue());
            iterator.remove();
        }
        if (arrayList.size() > 0) {
            entry = this.abQ.iterator();
            while (entry.hasNext()) {
                C03992_ahH c03992_ahH = (C03992_ahH)entry.next();
                if (!arrayList.contains(c03992_ahH.aBc()) && !arrayList.contains(c03992_ahH.aBd())) continue;
                entry.remove();
            }
        }
    }
}

