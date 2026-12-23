/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02363_UF;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02405_Uv;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04590_asW;
import net.badlion.a.C04593_asZ;
import net.badlion.a.C04648_atb;
import net.badlion.a.C04649_atc;
import net.badlion.a.C04650_atd;
import net.badlion.a.C04651_ate;
import net.badlion.a.C04653_atg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05170_eT;
import net.badlion.a.C05226_fW;
import net.badlion.a.C05608_mh;
import net.badlion.a.C06273_zJ;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;

public class C04647_ata {
    private static final int bYr = 255141457;
    private C04585_asR survival;

    public void c(C04585_asR c04585_asR) {
        this.survival = c04585_asR;
    }

    public C05608_mh bbY() {
        return new N05913_a();
    }

    public void c(C05169_eS c05169_eS) {
        if (c05169_eS.kI() == 2) {
            return;
        }
        this.c((Event)c05169_eS);
    }

    public void a(C05170_eT c05170_eT) {
        this.c(c05170_eT);
    }

    public void b(C05226_fW c05226_fW) {
        this.c(c05226_fW);
    }

    private void c(Event event) {
        if (!this.survival.a(C04590_asW.ANTI_BREAKING_TOOL)) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ.Zv() == C02539_XW.CREATIVE) {
            return;
        }
        C02444_Vh c02444_Vh = c02374_UQ.a(C02363_UF.MAINHAND);
        if ((c02444_Vh.isEmpty() || !c02444_Vh.kC().aam()) && (c02444_Vh = c02374_UQ.a(C02363_UF.OFFHAND)).isEmpty()) {
            return;
        }
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (!c02442_Vf.aam()) {
            return;
        }
        C04593_asZ c04593_asZ = this.e(c02442_Vf);
        if (!c04593_asZ.isEnabled()) {
            return;
        }
        int n = c04593_asZ.aSl();
        int n2 = c02444_Vh.aaI() - c02444_Vh.aaJ();
        if (!C05125_db.getInstance().fr().is1_14AndUp()) {
            --n;
        }
        if (n2 <= n) {
            event.setCancelled(true);
            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Your tool has reached minimum durability!", new Object[0]), C02489_WZ.RED);
            C02405_Uv c02405_Uv = C05125_db.jd.a(255141457, c02555_Xm);
            c02405_Uv.Wm();
        }
    }

    private int d(C02442_Vf c02442_Vf) {
        String string = C04647_ata.bcb();
        Map<String, C04593_asZ> map = this.survival.bbD().get(string);
        if (map == null) {
            return 0;
        }
        C04593_asZ c04593_asZ = map.get(c02442_Vf.getName());
        return c04593_asZ != null && c04593_asZ.isEnabled() ? c04593_asZ.aSl() : 0;
    }

    private int f(C03840_aeO c03840_aeO) {
        return this.d(c03840_aeO.BB().kC());
    }

    private C04593_asZ e(C02442_Vf c02442_Vf) {
        String string;
        Map<String, C04593_asZ> map = this.bbZ();
        C04593_asZ c04593_asZ = map.get(string = c02442_Vf.getName());
        if (c04593_asZ == null) {
            c04593_asZ = C04593_asZ.bbX();
            map.put(string, c04593_asZ);
        }
        return c04593_asZ;
    }

    private C04593_asZ g(C03840_aeO c03840_aeO) {
        return this.e(c03840_aeO.BB().kC());
    }

    private Map<String, C04593_asZ> bbZ() {
        String string = C04647_ata.bcb();
        Map<String, Map<String, C04593_asZ>> map = this.survival.bbD();
        Map<String, C04593_asZ> map2 = map.get(string);
        if (map2 == null) {
            map2 = new HashMap<String, C04593_asZ>();
            map.put(string, map2);
        }
        return map2;
    }

    private Collection<C03840_aeO> bca() {
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.transform((Iterable)Iterables.filter(C05125_db.minecraft.UX().aaF(), (Predicate)new C04649_atc(this)), (Function)new C04648_atb(this)));
        Collections.sort(arrayList, new C04650_atd(this));
        return arrayList;
    }

    private static String bcb() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        String string = c02402_Us.VL();
        if (string != null) {
            return string;
        }
        String string2 = c02402_Us.Vz();
        return string2 == null ? "singleplayer" : string2;
    }

    static /* synthetic */ int a(C04647_ata c04647_ata, C03840_aeO c03840_aeO) {
        return c04647_ata.f(c03840_aeO);
    }

    private class N05913_a
    extends C05608_mh {
        N05913_a() {
            super(C04647_ata.this.bca());
        }

        @Override
        protected C01523_EN<?> rv() {
            C01523_EN<?> c01523_EN = super.rv();
            c01523_EN.bT("survival-search-field");
            return c01523_EN;
        }

        @Override
        protected C06273_zJ a(C03840_aeO c03840_aeO) {
            C06273_zJ c06273_zJ = super.a(c03840_aeO);
            c06273_zJ.bT("survival-stack-rounded");
            c06273_zJ.BC().bT("survival-item-stack");
            C04593_asZ c04593_asZ = C04647_ata.this.g(c03840_aeO);
            if (c04593_asZ.isEnabled()) {
                c06273_zJ.bT("survival-stack-active");
            }
            c06273_zJ.a(new C04651_ate(this, c04593_asZ, c06273_zJ, c03840_aeO));
            C06273_zJ.N07670_b n07670_b = c06273_zJ.BF();
            c06273_zJ.a(new C04653_atg(this, n07670_b, c04593_asZ));
            return c06273_zJ;
        }
    }
}

