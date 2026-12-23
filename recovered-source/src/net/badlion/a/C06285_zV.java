/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01588_FZ;
import net.badlion.a.C01603_Fo;
import net.badlion.a.C06310_zu;

public class C06285_zV
extends C06310_zu<C06285_zV> {
    public static String Xn = "\u2028";
    private final List<C06310_zu<?>> elements = new ArrayList();
    private final List<N07683_a> Xo = new ArrayList<N07683_a>();

    public void aK(String string) {
        if (string == null || string.isEmpty()) {
            this.reset();
            return;
        }
        string = string.toLowerCase(Locale.ROOT);
        ArrayList<N07683_a> arrayList = new ArrayList<N07683_a>();
        HashSet<String> hashSet = new HashSet<String>();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (N07683_a object : this.Xo) {
            Iterator<String> iterator;
            if (object.VI instanceof C01588_FZ) {
                iterator = (C01588_FZ)object.VI;
                List<C06310_zu<?>> list = ((C01588_FZ)((Object)iterator)).EN().EJ().elements;
                for (C06310_zu<?> c06310_zu : list) {
                    Object object2;
                    if (c06310_zu instanceof C01570_FH) {
                        C01312_AO c01312_AO;
                        object2 = (C01570_FH)c06310_zu;
                        if (((C01570_FH)object2).ED().toLowerCase(Locale.ROOT).contains(string)) {
                            linkedHashSet.add((C06310_zu<?>)object2);
                            continue;
                        }
                        if (!(((C01570_FH)object2).EF() instanceof C01312_AO) || !(c01312_AO = (C01312_AO)((C01570_FH)object2).EF()).Ce().getText().toLowerCase(Locale.ROOT).contains(string)) continue;
                        linkedHashSet.add((C06310_zu<?>)object2);
                        continue;
                    }
                    if (!(c06310_zu instanceof N07684_b) || !(object2 = (N07684_b)((Object)c06310_zu)).BS().toLowerCase(Locale.ROOT).contains(string)) continue;
                    linkedHashSet.add(c06310_zu);
                }
                continue;
            }
            if (object.VI instanceof C01603_Fo && ((C01603_Fo)((Object)(iterator = (C01603_Fo)object.VI))).co(string)) {
                linkedHashSet.add((C06310_zu<?>)((Object)iterator));
            }
            iterator = object.BO();
            Iterator iterator2 = iterator.iterator();
            while (iterator2.hasNext()) {
                String string2 = (String)iterator2.next();
                if (!string2.toLowerCase(Locale.ROOT).contains(string)) continue;
                arrayList.add(object);
                hashSet.addAll(object.BQ());
            }
        }
        block3: for (N07683_a n07683_a : this.Xo) {
            if (arrayList.contains(n07683_a)) {
                linkedHashSet.add(n07683_a.BP());
                continue;
            }
            if (!n07683_a.BR()) continue;
            for (String string3 : n07683_a.BQ()) {
                if (!hashSet.contains(string3)) continue;
                linkedHashSet.add(n07683_a.BP());
                continue block3;
            }
        }
        for (C06310_zu c06310_zu : linkedHashSet) {
            if (!(c06310_zu instanceof N07684_b)) continue;
            ((N07684_b)((Object)c06310_zu)).aK(string);
        }
        this.m(linkedHashSet);
    }

    public void reset() {
        for (C06310_zu<?> c06310_zu : this.elements) {
            if (!(c06310_zu instanceof N07684_b)) continue;
            ((N07684_b)((Object)c06310_zu)).reset();
        }
        this.m(new ArrayList(this.elements));
    }

    public void m(Collection<C06310_zu<?>> collection) {
        this.Br();
        this.rE();
        if (this.VZ != null) {
            this.VZ.children.clear();
            this.VZ.children.addAll(collection);
        } else {
            this.children.clear();
            this.children.addAll(collection);
        }
        for (C06310_zu<C06285_zV> c06310_zu : collection) {
            c06310_zu.w(this);
        }
        if (this.Hv != null) {
            this.k(this.Hv);
        }
        this.Bl();
    }

    public C06285_zV a(N07683_a n07683_a) {
        if (!(n07683_a.BO().isEmpty() && n07683_a.BO().get(0).isEmpty() && n07683_a.BQ().isEmpty())) {
            this.Xo.add(n07683_a);
        }
        return this.B(n07683_a.BP());
    }

    public void BN() {
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.rE();
        }
        this.getChildren().clear();
        this.Xo.clear();
        this.elements.clear();
    }

    public C06285_zV n(Collection<N07683_a> collection) {
        for (N07683_a n07683_a : collection) {
            if (n07683_a == null) continue;
            this.a(n07683_a);
        }
        return this;
    }

    public C06285_zV a(N07683_a ... n07683_aArray) {
        return this.n((Collection<N07683_a>)Arrays.asList(n07683_aArray));
    }

    public void n(List<N07683_a> list) {
        this.BN();
        this.n((Collection<N07683_a>)list);
    }

    public C06285_zV B(C06310_zu<?> c06310_zu) {
        this.elements.add(c06310_zu);
        return (C06285_zV)super.y(c06310_zu);
    }

    public C06285_zV b(int n, C06310_zu<?> c06310_zu) {
        this.elements.add(n, c06310_zu);
        return (C06285_zV)super.a(n, c06310_zu);
    }

    public void vp() {
        this.Xo.clear();
        this.elements.clear();
    }

    public List<C06310_zu<?>> getElements() {
        return this.elements;
    }

    public List<N07683_a> qh() {
        return this.Xo;
    }

    @Override
    public /* synthetic */ C06310_zu a(int n, C06310_zu c06310_zu) {
        return this.b(n, c06310_zu);
    }

    @Override
    public /* synthetic */ C06310_zu y(C06310_zu c06310_zu) {
        return this.B(c06310_zu);
    }

    public static interface N07684_b {
        public void aK(String var1);

        public String BS();

        public void reset();
    }

    public static class N07683_a {
        private final List<String> keys;
        private final C06310_zu<?> VI;
        private final List<String> categories = new ArrayList<String>();
        private final boolean Xp;

        public N07683_a(C06310_zu<?> c06310_zu) {
            this("", c06310_zu);
        }

        public N07683_a(String string, C06310_zu<?> c06310_zu) {
            this(string, c06310_zu, "");
        }

        public N07683_a(String string, C06310_zu<?> c06310_zu, String string2) {
            this(string, c06310_zu, string2, false);
        }

        public N07683_a(String string, C06310_zu<?> c06310_zu, String string2, boolean bl) {
            this.keys = new ArrayList<String>(Collections.singleton(string.toLowerCase(Locale.ROOT)));
            this.VI = c06310_zu;
            this.Xp = bl;
            this.bY(string2);
        }

        public N07683_a bY(String string) {
            if (!string.isEmpty()) {
                this.categories.add(string);
            }
            return this;
        }

        public N07683_a d(String ... stringArray) {
            this.keys.addAll(Arrays.asList(stringArray));
            return this;
        }

        public List<String> BO() {
            return this.keys;
        }

        public C06310_zu<?> BP() {
            return this.VI;
        }

        public List<String> BQ() {
            return this.categories;
        }

        public boolean BR() {
            return this.Xp;
        }
    }
}

