/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class C04237_alo<T extends C04237_alo<?>>
extends C01325_Ab<T>
implements C06285_zV.N07684_b {
    private static final C02797_aCO brp = new C02797_aCO(-65536);
    private final C01345_Av acq;
    private final C01570_FH buN;
    private final MutableBoolean buO;
    private final List<Pair<String, C06310_zu<?>>> buP;
    private final StringBuilder agL = new StringBuilder();
    private final Runnable buQ;
    private boolean buR = true;
    private boolean buS = false;

    public C04237_alo(float f2, C01570_FH c01570_FH, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, C06310_zu<?>>> list) {
        this.buO = mutableBoolean;
        this.buN = c01570_FH;
        this.buQ = runnable;
        this.y(c01570_FH);
        this.agL.append(C06285_zV.Xn).append(c01570_FH.ED());
        ArrayList arrayList = new ArrayList();
        if (this.buO != null) {
            this.acq = (C01345_Av)new C01345_Av(-180.0f, this.isOpen(), () -> {
                this.bX(!this.isOpen());
                this.buQ.run();
            }).bT("dropdown-icon");
            this.y(this.acq);
        } else {
            this.acq = null;
        }
        if (!list.isEmpty()) {
            arrayList.add(Pair.of((Object)"", new C01427_CX().bT("bettermap-settings-nested-dropdown-divider")));
            arrayList.addAll(list);
            for (Pair<String, C06310_zu<?>> pair : list) {
                if (pair.getRight() instanceof C01570_FH) {
                    this.agL.append(C06285_zV.Xn).append(((C01570_FH)pair.getRight()).ED());
                }
                if (!(pair.getRight() instanceof C06285_zV.N07684_b)) continue;
                this.agL.append(C06285_zV.Xn).append(((C06285_zV.N07684_b)pair.getRight()).BS());
            }
        } else if (this.acq != null) {
            this.acq.bT("red-color");
        }
        this.bT("bettermap-settings-nested-dropdown");
        this.h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.buP = arrayList;
        if (this.buO == null || this.isOpen()) {
            for (Pair<String, C06310_zu<?>> pair : this.buP) {
                this.y((C06310_zu)pair.getRight());
            }
        }
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
    }

    protected boolean isOpen() {
        return this.buO.getValue();
    }

    private void bX(boolean bl) {
        if (this.buO == null) {
            if (this.acq != null) {
                this.acq.ar(-180.0f);
            }
            return;
        }
        this.buO.setValue(bl);
        this.acq.ar(this.isOpen() ? -180.0f : 0.0f);
    }

    @Override
    public void aK(String string) {
        Object object;
        if (string == null || string.isEmpty()) {
            this.reset();
            return;
        }
        string = string.toLowerCase(Locale.ROOT);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        boolean bl = this.buN.ED().toLowerCase(Locale.ROOT).contains(string);
        for (Pair<String, C06310_zu<?>> object2 : this.buP) {
            object = (String)object2.getLeft();
            if (object2.getRight() instanceof C06285_zV.N07684_b) {
                object = ((C06285_zV.N07684_b)object2.getRight()).BS();
            }
            if (!bl && !((String)object).toLowerCase(Locale.ROOT).contains(string) && !((String)object2.getLeft()).equals("")) continue;
            arrayList.add(object2.getRight());
        }
        for (C06310_zu c06310_zu : arrayList) {
            if (!(c06310_zu instanceof C06285_zV.N07684_b)) continue;
            object = (C06285_zV.N07684_b)((Object)c06310_zu);
            if (bl) {
                object.reset();
                continue;
            }
            object.aK(string);
        }
        for (Pair pair : this.buP) {
            this.x((C06310_zu)pair.getRight());
            ((C06310_zu)pair.getRight()).rE();
        }
        for (C06310_zu c06310_zu : arrayList) {
            this.y(c06310_zu);
        }
        this.aKI();
    }

    @Override
    public String BS() {
        return this.agL.toString();
    }

    @Override
    public void reset() {
        for (Pair<String, C06310_zu<?>> pair : this.buP) {
            if (!(pair.getRight() instanceof C06285_zV.N07684_b)) continue;
            ((C06285_zV.N07684_b)pair.getRight()).reset();
        }
        for (Pair<String, C06310_zu<?>> pair : this.buP) {
            if (((C06310_zu)pair.getRight()).Bd() == null) continue;
            ((C06310_zu)pair.getRight()).Bd().x((C06310_zu)pair.getRight());
            ((C06310_zu)pair.getRight()).rE();
        }
        if (this.buO == null || this.isOpen()) {
            for (Pair<String, C06310_zu<?>> pair : this.buP) {
                if (((C06310_zu)pair.getRight()).Bd() != null) {
                    ((C06310_zu)pair.getRight()).Bd().x((C06310_zu)pair.getRight());
                    ((C06310_zu)pair.getRight()).rE();
                }
                this.y((C06310_zu)pair.getRight());
            }
        }
        this.buR = true;
        if (this.acq != null) {
            this.acq.a(C05269_gM.DEFAULT_COLOR);
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.buO != null && n3 == 0 && this.H(n, n2)) {
            if (this.isOpen() && this.buP.size() > 0) {
                C06310_zu c06310_zu = (C06310_zu)this.buP.get(0).getRight();
                if (c06310_zu.y < (float)n2) {
                    return false;
                }
            }
            if (!this.buR) {
                return true;
            }
            this.bX(!this.isOpen());
            this.buQ.run();
            return true;
        }
        return false;
    }

    public void aKI() {
        this.buR = false;
        if (this.acq != null) {
            this.acq.a(brp);
        }
    }

    public void aKJ() {
        this.buS = true;
        if (this.acq != null) {
            this.acq.a(brp);
        }
        if (this.isOpen()) {
            for (Pair<String, C06310_zu<?>> pair : this.buP) {
                this.x((C06310_zu)pair.getRight());
                ((C06310_zu)pair.getRight()).rE();
            }
        }
    }

    public void aKK() {
        this.buS = false;
        if (this.acq != null && this.buR) {
            this.acq.a(C02797_aCO.afV);
        }
        if (this.isOpen()) {
            for (Pair<String, C06310_zu<?>> pair : this.buP) {
                this.y((C06310_zu)pair.getRight());
            }
        }
    }
}

