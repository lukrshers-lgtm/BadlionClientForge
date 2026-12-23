/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C04187_akr;
import net.badlion.a.C04188_aks;
import net.badlion.a.C04190_aku;
import net.badlion.a.C04191_akv;
import net.badlion.a.C04192_akw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05249_ft;

public class C04185_akp
extends C04054_aiQ {
    private static final Pattern brj = Pattern.compile(" {5,50}Test of (?<test>\\w+) OBJECTIVES");
    private final List<C04184_ako> brk = new ArrayList<C04184_ako>();
    private C04186_akq brl = null;
    @C04045_aiH
    private C04170_aka.N05315_a brm = new C04170_aka.N05315_a().b(brj).a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (this.brl != null) {
            for (C04184_ako c04184_ako : this.brk) {
                if (!c04184_ako.a(this.brl)) continue;
                c04184_ako.aIq();
            }
        }
        this.brl = C04186_akq.valueOf(matcher.group("test").toUpperCase(Locale.ROOT));
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            if (!c04184_ako.isEnabled()) {
                this.brl = null;
                return;
            }
            c04184_ako.aIp();
        }
    });
    @C04045_aiH
    private C04170_aka.N05315_a brn = new C04170_aka.N05315_a().aIa().a(C04175_akf.EQUALS, "CHALLENGE COMPLETED").a((C04171_akb c04171_akb, Matcher matcher) -> this.aIr());
    @C04045_aiH
    private C04170_aka.N05315_a bro = new C04170_aka.N05315_a().aIa().a(C04175_akf.EQUALS, "CHALLENGE FAILED").a((C04171_akb c04171_akb, Matcher matcher) -> this.aIr());

    public C04185_akp() {
        this.brk.add(new C04188_aks());
        this.brk.add(new C04190_aku());
        this.brk.add(new C04192_akw());
        this.brk.add(new C04187_akr());
        this.brk.add(new C04191_akv());
    }

    @C04045_aiH
    private void a(C05244_fo c05244_fo) {
        if (!c05244_fo.kw().lb()) {
            return;
        }
        this.aIr();
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (this.brl == null) {
            return;
        }
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            c04184_ako.KO();
        }
    }

    @C04045_aiH
    private void b(C05249_ft c05249_ft) {
        if (this.brl == null) {
            return;
        }
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            c04184_ako.a(c05249_ft);
        }
    }

    @C04045_aiH
    private void b(C05172_eV c05172_eV) {
        if (this.brl == null) {
            return;
        }
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            c04184_ako.b(c05172_eV);
        }
    }

    @C04045_aiH
    private void a(C05162_eL c05162_eL) {
        if (this.brl == null) {
            return;
        }
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            c04184_ako.a(c05162_eL);
        }
    }

    @C04045_aiH
    public void c(C05228_fY c05228_fY) {
        if (this.brl == null) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl)) continue;
            c04184_ako.cM(f2);
        }
    }

    private void aIr() {
        if (this.brl != null) {
            for (C04184_ako c04184_ako : this.brk) {
                if (!c04184_ako.a(this.brl)) continue;
                c04184_ako.aIq();
            }
        }
        this.brl = null;
    }

    public boolean x(C02367_UJ c02367_UJ) {
        if (this.brl == null) {
            return false;
        }
        for (C04184_ako c04184_ako : this.brk) {
            if (!c04184_ako.a(this.brl) || !c04184_ako.x(c02367_UJ)) continue;
            return true;
        }
        return false;
    }
}

