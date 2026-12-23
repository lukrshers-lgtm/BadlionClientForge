/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06226_yP;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06920_aF;
import org.jetbrains.annotations.NotNull;

public class C06225_yO {
    private final Map<C01856_Kc, N07619_a> Uq = new EnumMap<C01856_Kc, N07619_a>(C01856_Kc.class);
    private final Object Ur = new Object();
    private C01857_Kd Us;
    private int Ut;
    private int Uu;
    private int Uv;
    private boolean eP;
    private C01857_Kd Uw;
    private long Ux;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(C06223_yM c06223_yM) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.RENDER);
            if (n07619_a != null) {
                boolean bl = false;
                for (C01857_Kd c01857_Kd : n07619_a) {
                    if (!c01857_Kd.a(C01856_Kc.RENDER)) continue;
                    if (c01857_Kd.nP() instanceof C01731_IJ) {
                        if (!bl) {
                            bl = true;
                        } else {
                            c01857_Kd.nP().bj(true);
                            continue;
                        }
                    }
                    c01857_Kd.c(c06223_yM.TW);
                    int n = C06920_aF.cFX.cBt;
                    c01857_Kd.a(c06223_yM.TW);
                    if (n != C06920_aF.cFX.cBt) {
                        throw new RuntimeException("A Developer messed up gg. Stack broke on " + c06223_yM.getClass().getSimpleName());
                    }
                    c01857_Kd.nO();
                }
            }
        }
    }

    private N07619_a b(C01856_Kc c01856_Kc) {
        N07619_a n07619_a = this.Uq.get((Object)c01856_Kc);
        if (n07619_a != null) {
            n07619_a.update();
        }
        return n07619_a;
    }

    public boolean aZ(boolean bl) {
        if (this.Us != null) {
            int n = C06227_yQ.aD(C05125_db.minecraft.kY());
            int n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
            if (!C05125_db.minecraft.cG(this.Ut)) {
                if (!bl) {
                    bl = this.a(n, n2, this.Ut, C01857_Kd.N02652_a.RELEASE);
                    bl |= this.m(n, n2, this.Ut);
                }
                this.Us = null;
                this.eP = false;
            } else if (!(this.eP || Math.abs(this.Uu - n) <= 5 && Math.abs(this.Uv - n2) <= 5)) {
                this.a(n, n2, this.Ut, C01857_Kd.N02652_a.DRAG);
                this.eP = true;
                bl = true;
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void J(boolean bl) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.VISIBILITY);
            if (n07619_a != null) {
                for (C01857_Kd c01857_Kd : n07619_a) {
                    if (!c01857_Kd.a(C01856_Kc.VISIBILITY)) continue;
                    c01857_Kd.J(bl);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void tick() {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.TICK);
            if (n07619_a != null) {
                for (C01857_Kd c01857_Kd : n07619_a) {
                    if (!c01857_Kd.a(C01856_Kc.TICK)) continue;
                    c01857_Kd.tick();
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        N07619_a n07619_a;
        Object object = null;
        Object object2 = this.Ur;
        synchronized (object2) {
            Object object3;
            Iterator<C01857_Kd> iterator;
            n07619_a = this.b(C01856_Kc.MOUSE_ACTION);
            if (n07619_a != null) {
                iterator = n07619_a.listIterator(n07619_a.size());
                while (iterator.hasPrevious()) {
                    object3 = (C01857_Kd)iterator.previous();
                    if (!object3.a(C01856_Kc.MOUSE_ACTION) || !object3.a(n, n2, n3, n02652_a)) continue;
                    object = object3;
                    break;
                }
            }
            iterator = this.b(C01856_Kc.MOUSE_CLICK);
            if (object == null && iterator != null) {
                object3 = ((N07619_a)((Object)iterator)).iterator();
                while (object3.hasNext()) {
                    C01857_Kd c01857_Kd = (C01857_Kd)object3.next();
                    if (!c01857_Kd.a(C01856_Kc.MOUSE_CLICK) || !c01857_Kd.H(n, n2)) continue;
                    object = c01857_Kd;
                    break;
                }
            }
        }
        if (n02652_a == C01857_Kd.N02652_a.PRESS) {
            object2 = this.Ur;
            synchronized (object2) {
                n07619_a = this.b(C01856_Kc.LOSE_FOCUS);
                if (n07619_a != null) {
                    for (Object object3 : n07619_a) {
                        if (!object3.a(C01856_Kc.LOSE_FOCUS) || this.Us != null && this.Us.equals(object3)) continue;
                        object3.o(n, n2, n3);
                    }
                }
            }
            this.Ut = n3;
            this.Us = object;
            this.Uu = n;
            this.Uv = n2;
        }
        return object != null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean m(int n, int n2, int n3) {
        N07619_a n07619_a;
        Object object;
        long l = System.currentTimeMillis();
        if (this.Uw != null) {
            object = this.Ur;
            synchronized (object) {
                n07619_a = this.b(C01856_Kc.MOUSE_DOUBLE_CLICK);
                if (n07619_a != null && n07619_a.c(this.Uw) && this.Ut == n3 && this.Ux > l - 250L && this.Uw.n(n, n2, n3)) {
                    this.Uw = null;
                    return true;
                }
            }
        }
        this.Ux = l;
        this.Uw = null;
        if (!this.eP) {
            object = this.Ur;
            synchronized (object) {
                n07619_a = this.b(C01856_Kc.MOUSE_CLICK);
                if (n07619_a != null) {
                    ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                    while (listIterator.hasPrevious()) {
                        C01857_Kd c01857_Kd = listIterator.previous();
                        if (!c01857_Kd.a(C01856_Kc.MOUSE_CLICK) || !c01857_Kd.m(n, n2, n3)) continue;
                        this.Uw = c01857_Kd;
                        break;
                    }
                }
            }
        }
        return this.Uw != null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean e(int n, int n2, boolean bl) {
        Object object = this.Ur;
        synchronized (object) {
            C01857_Kd c01857_Kd;
            ListIterator<C01857_Kd> listIterator;
            N07619_a n07619_a = this.b(C01856_Kc.MOUSE_MOVE);
            if (n07619_a != null) {
                listIterator = n07619_a.listIterator(n07619_a.size());
                while (listIterator.hasPrevious()) {
                    c01857_Kd = listIterator.previous();
                    if (!c01857_Kd.a(C01856_Kc.MOUSE_MOVE)) continue;
                    c01857_Kd.G(n, n2);
                }
            }
            n07619_a = this.b(C01856_Kc.MOUSE_HOVER);
            if (C05125_db.getInstance().fI().zU()) {
                bl = true;
            }
            if (n07619_a != null) {
                listIterator = n07619_a.listIterator(n07619_a.size());
                while (listIterator.hasPrevious()) {
                    c01857_Kd = listIterator.previous();
                    if (!c01857_Kd.a(C01856_Kc.MOUSE_HOVER) || !c01857_Kd.d(n, n2, bl)) continue;
                    bl = true;
                }
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean aj(int n) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.MOUSE_SCROLL);
            if (n07619_a != null) {
                ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                while (listIterator.hasPrevious()) {
                    C01857_Kd c01857_Kd = listIterator.previous();
                    if (!c01857_Kd.a(C01856_Kc.MOUSE_SCROLL) || !c01857_Kd.aj(n)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        Object object = this.Ur;
        synchronized (object) {
            if (bl) {
                N07619_a n07619_a = this.b(C01856_Kc.KEY_PRESS);
                if (n07619_a != null) {
                    ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                    while (listIterator.hasPrevious()) {
                        C01857_Kd c01857_Kd = listIterator.previous();
                        if (!c01857_Kd.a(C01856_Kc.KEY_PRESS) || !c01857_Kd.a(c2, n, bl2)) continue;
                        return true;
                    }
                }
            } else {
                N07619_a n07619_a = this.b(C01856_Kc.KEY_RELEASE);
                if (n07619_a != null) {
                    ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                    while (listIterator.hasPrevious()) {
                        C01857_Kd c01857_Kd = listIterator.previous();
                        if (!c01857_Kd.a(C01856_Kc.KEY_RELEASE) || !c01857_Kd.e(c2, n)) continue;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C05263_gG.N06624_a B(int n, int n2) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.CURSOR_TYPE);
            if (n07619_a != null) {
                ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                while (listIterator.hasPrevious()) {
                    C05263_gG.N06624_a n06624_a;
                    C01857_Kd c01857_Kd = listIterator.previous();
                    if (!c01857_Kd.a(C01856_Kc.CURSOR_TYPE) || (n06624_a = c01857_Kd.B(n, n2)) == null) continue;
                    return n06624_a;
                }
            }
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void no() {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.LOSE_FOCUS);
            if (n07619_a != null) {
                for (C01857_Kd c01857_Kd : n07619_a) {
                    c01857_Kd.o(-1, -1, -1);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(C01856_Kc c01856_Kc, C01857_Kd c01857_Kd) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.Uq.get((Object)c01856_Kc);
            if (n07619_a == null) {
                n07619_a = new N07619_a(null);
                this.Uq.put(c01856_Kc, n07619_a);
            }
            if (!n07619_a.a(c01857_Kd)) {
                return;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(C01856_Kc c01856_Kc, C01857_Kd c01857_Kd) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.Uq.get((Object)c01856_Kc);
            if (n07619_a == null || !n07619_a.b(c01857_Kd)) {
                return;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06310_zu<?> O(int n, int n2) {
        Object object = this.Ur;
        synchronized (object) {
            N07619_a n07619_a = this.b(C01856_Kc.RENDER);
            if (n07619_a != null) {
                ListIterator<C01857_Kd> listIterator = n07619_a.listIterator(n07619_a.size());
                while (listIterator.hasPrevious()) {
                    C06310_zu c06310_zu;
                    C01857_Kd c01857_Kd = listIterator.previous();
                    if (c01857_Kd == null || !c01857_Kd.a(C01856_Kc.RENDER) || !(c01857_Kd instanceof C06310_zu) || !(c06310_zu = (C06310_zu)c01857_Kd).H(n, n2)) continue;
                    return c06310_zu;
                }
            }
        }
        return null;
    }

    private static final class N07619_a
    implements Iterable<C01857_Kd> {
        private final Set<C01857_Kd> Uy = new HashSet<C01857_Kd>();
        private final List<C01857_Kd> listeners = new ArrayList<C01857_Kd>();
        private final Set<C01857_Kd> Uz = new LinkedHashSet<C01857_Kd>();
        private final Set<C01857_Kd> UA = new LinkedHashSet<C01857_Kd>();

        private N07619_a() {
        }

        boolean a(C01857_Kd c01857_Kd) {
            if (this.Uy.add(c01857_Kd)) {
                if (!this.Uz.remove(c01857_Kd)) {
                    this.UA.add(c01857_Kd);
                }
                return true;
            }
            return false;
        }

        boolean b(C01857_Kd c01857_Kd) {
            if (this.Uy.remove(c01857_Kd)) {
                if (!this.UA.remove(c01857_Kd)) {
                    this.Uz.add(c01857_Kd);
                }
                return true;
            }
            return false;
        }

        void update() {
            this.listeners.addAll(this.UA);
            this.listeners.removeAll(this.Uz);
            this.UA.clear();
            this.Uz.clear();
        }

        boolean c(C01857_Kd c01857_Kd) {
            return this.Uy.contains(c01857_Kd);
        }

        ListIterator<C01857_Kd> listIterator(int n) {
            return this.listeners.listIterator(n);
        }

        int size() {
            return this.listeners.size();
        }

        @Override
        @NotNull
        public Iterator<C01857_Kd> iterator() {
            return this.listeners.iterator();
        }

        /* synthetic */ N07619_a(C06226_yP c06226_yP) {
            this();
        }
    }
}

