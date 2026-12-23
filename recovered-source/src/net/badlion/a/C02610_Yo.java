/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.a.C02579_YJ;
import net.badlion.a.C02611_Yp;
import net.badlion.a.C02623_ZA;
import net.badlion.a.C02627_ZE;
import net.badlion.a.C02628_ZF;
import net.badlion.a.C02638_ZP;
import net.badlion.a.C02639_ZQ;
import net.badlion.a.C02670_Zv;
import net.badlion.a.C02673_Zy;
import net.badlion.a.C02674_Zz;
import net.badlion.a.C03647_aah;
import net.badlion.a.C03648_aai;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03658_aas;
import net.badlion.a.C04643_atW;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.badlion.clientcommon.mods.render.C06675_b;
import net.badlion.clientcommon.mods.render.C06728_c;
import net.badlion.clientcommon.mods.render.C06785_d;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class C02610_Yo
implements C02579_YJ {
    @Override
    public C06675_b dh() {
        return new C02627_ZE();
    }

    @Override
    public C03651_aal di() {
        return new C02623_ZA();
    }

    @Override
    public C03648_aai dj() {
        return new C02673_Zy();
    }

    @Override
    public C06622_a dk() {
        return new C02674_Zz();
    }

    @Override
    public C03658_aas dl() {
        return new C02639_ZQ();
    }

    @Override
    public C06785_d dm() {
        return new C02638_ZP();
    }

    @Override
    public C06728_c dn() {
        return new C02628_ZF();
    }

    @Override
    public C03647_aah do() {
        return new C02670_Zv();
    }

    @Override
    public Supplier<C04643_atW> dp() {
        return new C02611_Yp(this);
    }
}

