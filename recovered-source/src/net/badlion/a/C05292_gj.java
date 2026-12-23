/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.ImmutableList
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05293_gk;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C06930_aP;

public abstract class C05292_gj {
    public static final String rQ = C01883_LC.cW("Badlion Keybinds");
    public final Map<String, List<C05296_gn>> rR = new HashMap<String, List<C05296_gn>>();
    private boolean rS = false;

    public void clear() {
        this.rR.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(C05296_gn c05296_gn) {
        Object object;
        String string = this.a(c05296_gn.mr());
        C02749_aBT c02749_aBT = c05296_gn.mr().mm();
        if (c02749_aBT != null) {
            object = null;
            if (c02749_aBT.is1_14AndUp() && !C05125_db.getInstance().fr().is1_14AndUp()) {
                object = (C02565_Xw.N03455_a)((Object)C02565_Xw.aOh.inverse().get((Object)c05296_gn.mr().mh()));
            } else if (!c02749_aBT.is1_14AndUp() && C05125_db.getInstance().fr().is1_14AndUp()) {
                object = (C02565_Xw.N03455_a)((Object)C02565_Xw.aOh.get((Object)c05296_gn.mr().mh()));
            }
            if (object != null) {
                string = this.a(c05296_gn.mr(), (C02565_Xw.N03455_a)((Object)object));
            }
        }
        object = this;
        synchronized (object) {
            List<C05296_gn> list = this.rR.get(string);
            if (list == null) {
                list = new ArrayList<C05296_gn>();
                this.rR.put(string, list);
            }
            list.add(c05296_gn);
        }
    }

    public void a(C05296_gn[] c05296_gnArray) {
        for (C05296_gn c05296_gn : c05296_gnArray) {
            this.a(c05296_gn);
        }
    }

    public void f(Collection<C05296_gn> collection) {
        for (C05296_gn c05296_gn : collection) {
            this.a(c05296_gn);
        }
    }

    public void b(C05296_gn c05296_gn) {
        Iterator<Map.Entry<String, List<C05296_gn>>> iterator = this.rR.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, List<C05296_gn>> entry = iterator.next();
            entry.getValue().remove(c05296_gn);
            if (entry.getValue().size() != 0) continue;
            iterator.remove();
        }
        this.mb();
    }

    public void e(List<C05296_gn> list) {
        for (C05296_gn c05296_gn : list) {
            this.b(c05296_gn);
        }
    }

    @Deprecated
    public C05293_gk[] lZ() {
        return new C05293_gk[0];
    }

    public Collection<String> ma() {
        HashSet<String> hashSet = new HashSet<String>();
        for (List<C05296_gn> list : this.rR.values()) {
            for (C05296_gn c05296_gn : list) {
                hashSet.add(c05296_gn.mq());
            }
        }
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        return arrayList;
    }

    @Deprecated
    public boolean c(int n, Object object) {
        return this.b(new C05295_gm(C05125_db.jG.dL(n), false, false, false), "") != null;
    }

    public String a(C05295_gm c05295_gm, String string) {
        String string2;
        C05296_gn c05296_gn = this.b(c05295_gm, string);
        if (c05296_gn != null) {
            string2 = c05296_gn.getName();
        } else {
            if (c05295_gm.mi().booleanValue() || c05295_gm.mj().booleanValue() || c05295_gm.mk().booleanValue()) {
                return null;
            }
            if (c05295_gm.mh() == C02565_Xw.N03455_a.KEY_UNKNOWN || c05295_gm.mo()) {
                return null;
            }
            string2 = C05125_db.jI.a(C05125_db.jG.j(c05295_gm.mh()), null);
        }
        return string2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C05296_gn b(C05295_gm c05295_gm, String string) {
        if (c05295_gm.mh() == C02565_Xw.N03455_a.KEY_UNKNOWN) {
            return null;
        }
        C05292_gj c05292_gj = this;
        synchronized (c05292_gj) {
            for (List<C05296_gn> list : this.rR.values()) {
                for (C05296_gn c05296_gn : list) {
                    C05295_gm c05295_gm2 = c05296_gn.mr();
                    if (c05295_gm2 == null || (c05295_gm.mo() || c05295_gm2.mo()) && !string.equals(c05296_gn.mq()) || c05295_gm2 == c05295_gm || c05295_gm2.equals(c05295_gm) || !c05295_gm2.mh().equals((Object)c05295_gm.mh()) || !c05295_gm2.mi().getValue().equals(c05295_gm.mi().getValue()) || !c05295_gm2.mj().getValue().equals(c05295_gm.mj().getValue()) || !c05295_gm2.mk().getValue().equals(c05295_gm.mk().getValue())) continue;
                    return c05296_gn;
                }
            }
        }
        return null;
    }

    public boolean b(int n, C02468_WE c02468_WE) {
        if (n == 0) {
            return false;
        }
        if (this.b(new C05295_gm(C05125_db.jG.dL(n), false, false, false), "") != null) {
            return true;
        }
        return this.c(n, c02468_WE);
    }

    public boolean c(C05295_gm c05295_gm, String string) {
        boolean bl;
        if (c05295_gm.mh() == C02565_Xw.N03455_a.KEY_UNKNOWN) {
            return false;
        }
        if (c05295_gm.mi().booleanValue() || c05295_gm.mj().booleanValue() || c05295_gm.mk().booleanValue()) {
            return false;
        }
        boolean bl2 = bl = this.b(c05295_gm, string) != null;
        if (!bl && !c05295_gm.mo()) {
            bl = this.c(C05125_db.jG.j(c05295_gm.mh()), null);
        }
        return bl;
    }

    public boolean e(int n, boolean bl) {
        boolean bl2 = this.f(n, bl);
        boolean bl3 = this.c(n, null);
        if (bl2 && !bl3) {
            this.rS = true;
        }
        return bl2 && !bl3;
    }

    private boolean f(int n, boolean bl) {
        boolean bl2 = C06930_aP.bBF();
        boolean bl3 = C06930_aP.bBI();
        boolean bl4 = C06930_aP.bBG();
        C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(n);
        if (n03455_a == C02565_Xw.N03455_a.KEY_UNKNOWN) {
            return false;
        }
        if (C06930_aP.bBJ() && n03455_a != C02565_Xw.N03455_a.KEY_F3) {
            return false;
        }
        if (C05125_db.jG.l(n03455_a)) {
            bl2 = false;
        } else if (C05125_db.jG.m(n03455_a)) {
            bl3 = false;
        } else if (C05125_db.jG.n(n03455_a)) {
            bl4 = false;
        }
        String string = this.a(bl2, bl3, bl4, n03455_a);
        List<C05296_gn> list = this.rR.get(string);
        if ((bl2 || bl4) && list == null) {
            string = this.a(false, bl3, false, n03455_a);
            list = this.rR.get(string);
        }
        if (list == null) {
            return false;
        }
        for (C05296_gn c05296_gn : list) {
            Boolean bl5;
            Function<Boolean, Boolean> function;
            if (c05296_gn == null || c05296_gn.mr() == null || C06227_yQ.Ai() && !c05296_gn.mu() || (function = c05296_gn.ms()) == null || (bl5 = (Boolean)function.apply((Object)bl)) == null || !bl5.booleanValue()) continue;
            return true;
        }
        return false;
    }

    public String a(boolean bl, boolean bl2, boolean bl3, C02565_Xw.N03455_a n03455_a) {
        String string = "";
        if (bl) {
            string = "BLC_CTRL_";
        } else if (bl2) {
            string = "BLC_ALT_";
        } else if (bl3) {
            string = "BLC_SHIFT_";
        }
        string = string + n03455_a.name();
        return string;
    }

    public String a(C05295_gm c05295_gm, C02565_Xw.N03455_a n03455_a) {
        if (c05295_gm.mi().getValue().booleanValue()) {
            return this.a(true, false, false, n03455_a);
        }
        if (c05295_gm.mj().getValue().booleanValue()) {
            return this.a(false, true, false, n03455_a);
        }
        if (c05295_gm.mk().getValue().booleanValue()) {
            return this.a(false, false, true, n03455_a);
        }
        return this.a(false, false, false, n03455_a);
    }

    public String a(C05295_gm c05295_gm) {
        return this.a(c05295_gm, c05295_gm.mh());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void mb() {
        ArrayList<C05296_gn> arrayList = new ArrayList<C05296_gn>();
        C05292_gj c05292_gj = this;
        synchronized (c05292_gj) {
            for (List<C05296_gn> list : this.rR.values()) {
                arrayList.addAll(list);
            }
            this.rR.clear();
        }
        for (C05296_gn c05296_gn : arrayList) {
            this.a(c05296_gn);
        }
    }

    public void mc() {
    }

    public void md() {
        ImmutableList immutableList = ImmutableList.copyOf(this.rR.values());
        for (List list : immutableList) {
            for (C05296_gn c05296_gn : list) {
                c05296_gn.mr().reset();
            }
        }
        this.mb();
        C05125_db.getInstance().getModProfileManager().aof();
    }

    public boolean c(int n, C02468_WE c02468_WE) {
        return this.a(n, c02468_WE) != null;
    }

    public abstract String a(int var1, C02468_WE var2);

    public abstract C05293_gk a(String var1, C02565_Xw.N03455_a var2);

    public abstract C05293_gk a(String var1, C02565_Xw.N03455_a var2, String var3);

    public abstract void cK();

    public boolean z(int n) {
        return n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE);
    }

    public Collection<C05296_gn> me() {
        ArrayList<C05296_gn> arrayList = new ArrayList<C05296_gn>();
        for (List<C05296_gn> list : this.rR.values()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public boolean mf() {
        return this.rS;
    }

    public void mg() {
        this.rS = false;
    }
}

