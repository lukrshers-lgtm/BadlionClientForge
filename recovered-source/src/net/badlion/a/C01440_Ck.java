/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01438_Ci;
import net.badlion.a.C01441_Cl;
import net.badlion.a.C01442_Cm;
import net.badlion.a.C01443_Cn;
import net.badlion.a.C01444_Co;
import net.badlion.a.C01445_Cp;
import net.badlion.a.C01446_Cq;
import net.badlion.a.C01620_GE;
import net.badlion.a.C05113_dP;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07049_cx;

public class C01440_Ck
extends C01446_Cq {
    private final boolean aar;
    private final C01620_GE aas;
    private final C05113_dP Cy;
    private final Function<String, String> aat;
    private final List<C01438_Ci> aau = new ArrayList<C01438_Ci>();
    private int aav = 1;
    private C07049_cx<Integer> aaw = null;

    public C01440_Ck(boolean bl, C05113_dP c05113_dP, int n, Function<String, String> function) {
        this.aar = bl;
        this.Cy = c05113_dP;
        this.aat = function;
        this.aas = new C01620_GE(false, 3).br(n > 0 ? n : (int)Math.ceil((double)this.Cy.iT() / 6.0)).H(new C01441_Cl(this));
        int n2 = 0;
        while (n2 < 6) {
            C01438_Ci c01438_Ci = this.aO(n2);
            this.aau.add(n2, c01438_Ci);
            this.aR(n2).a(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE).y(c01438_Ci);
            int n3 = n2++;
            this.a(n3, new C01442_Cm(this, n3));
        }
        this.n(new C01443_Cn(this));
        this.o(new C01444_Co(this));
    }

    private void CN() {
        for (C01438_Ci c01438_Ci : this.aau) {
            c01438_Ci.rE();
        }
        this.aau.clear();
        int n = 0;
        while (n < 6) {
            C01438_Ci c01438_Ci;
            c01438_Ci = this.aO(n);
            this.aau.add(n, c01438_Ci);
            this.aR(n).getChildren().clear();
            this.aR(n).y(c01438_Ci);
            c01438_Ci.k(this.Hv);
            int n2 = n++;
            this.a(n2, new C01445_Cp(this, n2));
        }
        this.Bl();
    }

    public int aN(int n) {
        return n + (this.aav - 1) * 6;
    }

    private C01438_Ci aO(int n) {
        String string = this.Cy.U(this.aN(n));
        return new C01438_Ci(this.aar, this.Cy.T(string), (String)this.aat.apply((Object)string));
    }

    public C01440_Ck m(C07049_cx<Integer> c07049_cx) {
        this.aaw = c07049_cx;
        return this;
    }

    public C01620_GE CO() {
        return this.aas;
    }

    public List<C01438_Ci> CP() {
        return this.aau;
    }

    static /* synthetic */ int a(C01440_Ck c01440_Ck, int n) {
        c01440_Ck.aav = n;
        return c01440_Ck.aav;
    }

    static /* synthetic */ void a(C01440_Ck c01440_Ck) {
        c01440_Ck.CN();
    }

    static /* synthetic */ C05113_dP b(C01440_Ck c01440_Ck) {
        return c01440_Ck.Cy;
    }

    static /* synthetic */ List c(C01440_Ck c01440_Ck) {
        return c01440_Ck.aau;
    }

    static /* synthetic */ C07049_cx d(C01440_Ck c01440_Ck) {
        return c01440_Ck.aaw;
    }
}

