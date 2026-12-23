/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterators
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02486_WW;
import net.badlion.a.C02487_WX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02556_Xn;
import net.badlion.a.C02557_Xo;
import net.badlion.a.C02558_Xp;
import net.badlion.a.C02559_Xq;
import net.badlion.a.C02560_Xr;
import net.badlion.a.C02561_Xs;
import net.badlion.a.C02562_Xt;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class C02555_Xm
implements Iterable<N03441_a> {
    static final boolean aNH = C05125_db.getInstance().fr().is1_16AndUp();
    private final C02486_WW aNI = new C02486_WW();
    private Boolean aNJ = null;

    public abstract boolean ajo();

    public abstract String getString();

    public abstract String ajp();

    public String ajq() {
        String string = this.ajp();
        if (string == null) {
            return null;
        }
        return string.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
    }

    public abstract String ajr();

    public abstract List<C02555_Xm> ajs();

    public abstract void ajt();

    public abstract Date getDate();

    public abstract Object aju();

    public C02555_Xm eG(String string) {
        this.s(C06942_ab.mp(string));
        return this;
    }

    public abstract C02555_Xm ajv();

    public abstract C02555_Xm ajw();

    public abstract C02564_Xv ajx();

    public abstract void c(C02564_Xv var1);

    public abstract boolean ajy();

    public abstract boolean ajz();

    public abstract String ajA();

    public abstract C02555_Xm s(C02555_Xm var1);

    public abstract void setDate(Date var1);

    public abstract String ajB();

    public abstract C02555_Xm a(String var1, C02564_Xv var2);

    public abstract <T> void a(C02550_Xh<T> var1, T var2);

    public abstract void a(C02487_WX var1);

    public void b(C02487_WX c02487_WX) {
        this.a(c02487_WX);
        for (C02555_Xm c02555_Xm : this.ajs()) {
            C02487_WX c02487_WX2 = c02487_WX.ajc();
            if (c02487_WX2 == null) continue;
            c02555_Xm.b(c02487_WX2);
        }
        c02487_WX.visitEnd();
    }

    public List<C02555_Xm> ajC() {
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        C02555_Xm c02555_Xm = this.ajv();
        c02555_Xm.ajt();
        arrayList.add(c02555_Xm);
        List<C02555_Xm> list = this.ajs();
        for (C02555_Xm c02555_Xm2 : list) {
            arrayList.addAll(c02555_Xm2.ajC());
        }
        return arrayList;
    }

    public Iterable<? extends C02555_Xm> er(boolean bl) {
        return new C02556_Xn(this, bl);
    }

    public C02555_Xm bd(int n, int n2) {
        MutableInt mutableInt = new MutableInt(n);
        MutableInt mutableInt2 = new MutableInt(n2);
        MutableBoolean mutableBoolean = new MutableBoolean(false);
        return this.b(new C02557_Xo(this, mutableBoolean, mutableInt, mutableInt2));
    }

    public C02555_Xm a(char c2, char c3) {
        return this.a(new C02558_Xp(this, c2, c3));
    }

    public C02555_Xm r(String string, String string2) {
        return this.b(new C02559_Xq(this, string, string2));
    }

    public List<C02555_Xm> q(String string, int n) {
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        AtomicReference<Object> atomicReference = new AtomicReference<Object>(null);
        if (n < 0) {
            n = Integer.MAX_VALUE;
        }
        for (N03441_a n03441_a : this) {
            C02564_Xv c02564_Xv = C06942_ab.bBc();
            if (n03441_a.aNZ != null) {
                c02564_Xv = n03441_a.aNZ;
            }
            String[] stringArray = n03441_a.text.split(string, n + 1);
            C02555_Xm c02555_Xm = C06942_ab.mp(stringArray[0]);
            c02555_Xm.c(c02564_Xv);
            if (atomicReference.get() == null) {
                atomicReference.set(c02555_Xm);
            } else {
                ((C02555_Xm)atomicReference.get()).s(c02555_Xm);
            }
            if (stringArray.length <= 1) continue;
            n -= stringArray.length - 1;
            for (int i = 1; i < stringArray.length; ++i) {
                arrayList.add(atomicReference.get());
                C02555_Xm c02555_Xm2 = C06942_ab.mp(stringArray[i]);
                c02555_Xm2.c(c02564_Xv);
                atomicReference.set(c02555_Xm2);
            }
        }
        if (atomicReference.get() != null) {
            arrayList.add(atomicReference.get());
        }
        return arrayList;
    }

    public C02555_Xm ajD() {
        Pattern pattern = Pattern.compile("\\s");
        String string = this.ajp();
        int n = -1;
        int n2 = -1;
        boolean bl = false;
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            if (pattern.matcher(Character.toString(c2)).find()) continue;
            if (bl && c2 == 'r') {
                bl = false;
                continue;
            }
            if (Character.toString(c2).equals("\u00a7") && !bl) {
                bl = true;
                continue;
            }
            bl = false;
            if (n == -1) {
                n = i;
            }
            n2 = i;
        }
        if (n == -1) {
            return C06942_ab.bBb();
        }
        if (n > 0 || n2 < string.length() - 1) {
            return this.bd(n, n2);
        }
        return this;
    }

    public C02555_Xm a(C02564_Xv c02564_Xv, int n, int n2) {
        MutableInt mutableInt = new MutableInt(0);
        return this.a(new C02560_Xr(this, mutableInt, n, n2, c02564_Xv));
    }

    public C02555_Xm a(N03442_b n03442_b) {
        return this.a(n03442_b, true);
    }

    public C02555_Xm b(N03442_b n03442_b) {
        return this.a(n03442_b, false);
    }

    public C02555_Xm a(N03442_b n03442_b, boolean bl) {
        AtomicReference<Object> atomicReference = new AtomicReference<Object>(null);
        AtomicReference<N03441_a> atomicReference2 = new AtomicReference<N03441_a>(new N03441_a("", this.ajx()));
        block0: for (N03441_a n03441_a : this) {
            List<N03441_a> list;
            if (bl) {
                list = n03441_a.text;
                int n = ((String)((Object)list)).length();
                for (int i = 0; i < n; ++i) {
                    char c2 = ((String)((Object)list)).charAt(i);
                    List<N03441_a> list2 = n03442_b.apply(new N03441_a(Character.toString(c2), n03441_a.aNZ));
                    if (this.a(list2, atomicReference, atomicReference2)) break block0;
                }
                continue;
            }
            list = n03442_b.apply(n03441_a);
            if (!this.a(list, atomicReference, atomicReference2)) continue;
            break;
        }
        if (atomicReference2.get().text != null) {
            C02555_Xm c02555_Xm = this.a(atomicReference2.get().text, atomicReference2.get().aNZ);
            if (atomicReference.get() == null) {
                atomicReference.set(c02555_Xm);
            } else {
                ((C02555_Xm)atomicReference.get()).s(c02555_Xm);
            }
        }
        return atomicReference.get();
    }

    private boolean a(List<N03441_a> list, AtomicReference<C02555_Xm> atomicReference, AtomicReference<N03441_a> atomicReference2) {
        if (list == null) {
            return true;
        }
        for (N03441_a n03441_a : list) {
            if (n03441_a.text == null) continue;
            if (!Objects.equals(atomicReference2.get().aNZ, n03441_a.aNZ)) {
                C02555_Xm c02555_Xm = this.a(atomicReference2.get().text, atomicReference2.get().aNZ);
                if (atomicReference.get() == null) {
                    atomicReference.set(c02555_Xm);
                } else {
                    atomicReference.get().s(c02555_Xm);
                }
                atomicReference2.set(new N03441_a("", n03441_a.aNZ));
            }
            atomicReference2.get().text = atomicReference2.get().text + n03441_a.text;
        }
        return false;
    }

    public boolean a(N03443_c n03443_c, boolean bl) {
        return this.a(n03443_c, bl, false);
    }

    public boolean a(N03443_c n03443_c, boolean bl, boolean bl2) {
        for (N03441_a n03441_a : this) {
            Object object;
            if (bl2) {
                object = n03441_a.text;
                int n = ((String)object).length();
                for (int i = 0; i < n; ++i) {
                    char c2 = ((String)object).charAt(i);
                    N03444_d n03444_d = n03443_c.a(new N03441_a(Character.toString(c2), n03441_a.aNZ));
                    if (n03444_d.aOe) {
                        return n03444_d.state;
                    }
                    bl &= n03444_d.state;
                }
                continue;
            }
            object = n03443_c.a(n03441_a);
            if (((N03444_d)object).aOe) {
                return ((N03444_d)object).state;
            }
            bl &= ((N03444_d)object).state;
        }
        return bl;
    }

    public abstract Iterator<C02555_Xm> ajE();

    @Override
    public Iterator<N03441_a> iterator() {
        Iterator<C02555_Xm> iterator;
        Iterator<C02555_Xm> iterator2 = iterator = this.ajz() || C05125_db.getInstance().fr().is1_19AndUp() ? this.ajE() : null;
        Iterator<C02555_Xm> iterator3 = iterator != null ? iterator : C02555_Xm.a(null, this, !this.ajo() && aNH);
        return new C02561_Xs(this, iterator3);
    }

    public C02555_Xm e(C02489_WZ c02489_WZ) {
        this.c(this.ajx().f(c02489_WZ));
        return this;
    }

    public C02555_Xm dI(int n) {
        this.c(this.ajx().dK(n));
        return this;
    }

    public C02555_Xm b(C02381_UX.N03248_a n03248_a, C02555_Xm c02555_Xm) {
        this.c(this.ajx().c(n03248_a, c02555_Xm));
        return this;
    }

    public C02555_Xm b(C02380_UW.N03246_a n03246_a, String string) {
        this.c(this.ajx().c(n03246_a, string));
        return this;
    }

    public C02555_Xm a(C02489_WZ c02489_WZ, int n) {
        return C06942_ab.a(this, c02489_WZ, n);
    }

    public C02555_Xm dJ(int n) {
        return C06942_ab.d(this, n);
    }

    public List<C02555_Xm> H(List<String> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        C02555_Xm c02555_Xm = this.r("\n", "");
        List<C02555_Xm> list2 = c02555_Xm.ajC();
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajr());
        C02555_Xm c02555_Xm2 = null;
        int n = 0;
        int n2 = 0;
        block0: for (String string2 : list) {
            String string3 = C02489_WZ.getTextWithoutFormattingCodes(string2);
            if (!string.contains(string3)) continue;
            while (n < list2.size()) {
                C02555_Xm c02555_Xm3 = list2.get(n);
                ++n;
                String string4 = c02555_Xm3.ajr();
                String string5 = C02489_WZ.getTextWithoutFormattingCodes(string4);
                if (n2 + string5.length() > string3.length()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    int n3 = string5.length();
                    for (int i = 0; i < n3; ++i) {
                        char c2 = string5.charAt(i);
                        if (n2 + i < string3.length()) {
                            stringBuilder.append(c2);
                            continue;
                        }
                        stringBuilder2.append(c2);
                    }
                    C02555_Xm c02555_Xm4 = C06942_ab.mp(stringBuilder.toString());
                    C02555_Xm c02555_Xm5 = C06942_ab.mp(stringBuilder2.toString());
                    c02555_Xm4.c(c02555_Xm3.ajx());
                    c02555_Xm5.c(c02555_Xm3.ajx());
                    if (c02555_Xm2 == null) {
                        c02555_Xm2 = c02555_Xm4;
                    } else {
                        c02555_Xm2.s(c02555_Xm4);
                    }
                    arrayList.add(c02555_Xm2);
                    c02555_Xm2 = null;
                    n2 = 0;
                    ArrayList<C02555_Xm> arrayList2 = new ArrayList<C02555_Xm>();
                    for (int i = n; i < list2.size(); ++i) {
                        if (i == n) {
                            arrayList2.add(c02555_Xm5);
                        }
                        arrayList2.add(list2.get(i));
                    }
                    n = 0;
                    list2 = arrayList2;
                    continue block0;
                }
                if (c02555_Xm2 == null) {
                    c02555_Xm2 = c02555_Xm3;
                } else {
                    c02555_Xm2.s(c02555_Xm3);
                }
                if ((n2 += string5.length()) != string3.length()) continue;
                arrayList.add(c02555_Xm2);
                c02555_Xm2 = null;
                n2 = 0;
                continue block0;
            }
        }
        return arrayList;
    }

    public boolean ajF() {
        if (this.aNI.aNw.isSet()) {
            return this.aNI.aNw.get();
        }
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            for (N03441_a n03441_a : this) {
                if (n03441_a.aNZ == null || !n03441_a.aNZ.ajF()) continue;
                return this.aNI.aNw.A(true);
            }
        }
        return this.aNI.aNw.A(false);
    }

    public C02486_WW ajG() {
        return this.aNI;
    }

    public boolean ajH() {
        if (!C05125_db.getInstance().fr().is1_16AndUp()) {
            return false;
        }
        if (this.aNJ != null) {
            return this.aNJ;
        }
        for (N03441_a n03441_a : this) {
            String string = n03441_a.text;
            for (int i = 0; i < string.length(); ++i) {
                int n = string.codePointAt(i);
                if (n <= 255 || Character.isLetterOrDigit(n) || !C07056_h.ic(n)) continue;
                this.aNJ = Boolean.TRUE;
                return true;
            }
        }
        this.aNJ = Boolean.FALSE;
        return false;
    }

    private static Iterator<C02555_Xm> a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, boolean bl) {
        C02555_Xm c02555_Xm3;
        C02564_Xv c02564_Xv;
        if (bl && c02555_Xm != null && (c02564_Xv = c02555_Xm.ajx()).isPresent()) {
            c02555_Xm3 = c02555_Xm2.ajw();
            c02555_Xm3.c(c02555_Xm3.ajx().d(c02564_Xv));
        } else {
            c02555_Xm3 = c02555_Xm2;
        }
        return Iterators.concat((Iterator)Iterators.singletonIterator((Object)c02555_Xm3), C02555_Xm.a(c02555_Xm3, c02555_Xm2.ajs(), bl));
    }

    private static Iterator<C02555_Xm> a(C02555_Xm c02555_Xm, Iterable<C02555_Xm> iterable, boolean bl) {
        return Iterators.concat((Iterator)Iterators.transform(iterable.iterator(), (Function)new C02562_Xt(c02555_Xm, bl)));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof C02555_Xm) {
            C02555_Xm c02555_Xm = (C02555_Xm)object;
            Iterator<N03441_a> iterator = this.iterator();
            Iterator<N03441_a> iterator2 = c02555_Xm.iterator();
            if (iterator.hasNext() && iterator2.hasNext()) {
                N03441_a n03441_a;
                N03441_a n03441_a2 = iterator.next();
                return n03441_a2.equals(n03441_a = iterator2.next());
            }
            return false;
        }
        return false;
    }

    static /* synthetic */ Iterator b(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, boolean bl) {
        return C02555_Xm.a(c02555_Xm, c02555_Xm2, bl);
    }

    public static final class N03444_d {
        public static final N03444_d aOa = new N03444_d(true, true);
        public static final N03444_d aOb = new N03444_d(false, true);
        public static final N03444_d aOc = new N03444_d(true, false);
        public static final N03444_d aOd = new N03444_d(false, false);
        public final boolean state;
        public final boolean aOe;

        private N03444_d(boolean bl, boolean bl2) {
            this.state = bl;
            this.aOe = bl2;
        }
    }

    public static interface N03443_c {
        public N03444_d a(N03441_a var1);
    }

    public static interface N03442_b {
        public List<N03441_a> apply(N03441_a var1);
    }

    public static class N03441_a {
        public C02564_Xv aNZ;
        public String text;

        public N03441_a(String string, C02564_Xv c02564_Xv) {
            this.aNZ = c02564_Xv;
            this.text = string;
        }

        public int hashCode() {
            int n = this.text == null ? 0 : this.text.hashCode();
            int n2 = this.aNZ == null ? 0 : this.aNZ.hashCode();
            return n ^ n2;
        }

        public boolean equals(Object object) {
            if (!(object instanceof N03441_a)) {
                return false;
            }
            N03441_a n03441_a = (N03441_a)object;
            return Objects.equals(n03441_a.text, this.text) && Objects.equals(n03441_a.aNZ, this.aNZ);
        }
    }
}

