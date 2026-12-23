/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01636_GU;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C03098_aHy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05843_rD;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05855_rP
extends C05843_rD {
    @C02752_aBW
    public static final String MD = C01883_LC.b("Your uploaded profiles", new Object[0]);
    private C06309_zt Bc;
    private List<C02572_YC> profiles = new ArrayList<C02572_YC>();

    public C05855_rP() {
        this.bp(MD);
        this.wc();
    }

    @Override
    public Collection<C06310_zu<?>> vR() {
        this.Bc = (C06309_zt)((C06309_zt)new C06309_zt().bT("profile-upload-modal-center-container")).l(this.wa());
        return Collections.singleton(this.Bc);
    }

    private List<C06310_zu<?>> wa() {
        ArrayList arrayList = new ArrayList();
        for (C02572_YC c02572_YC : this.profiles) {
            arrayList.add(new C01636_GU(this, c02572_YC, true));
        }
        return arrayList;
    }

    public void wb() {
        this.Bc.rE();
        this.Bc.getChildren().clear();
        this.Bc.l(this.wa());
        this.Bc.k(this);
        this.Bc.Bl();
    }

    public void wc() {
        C05125_db.getInstance().fU().a(null, null, C05125_db.minecraft.lT().getPlayerUUID(), C03098_aHy.N04070_a.MOST_RECENT, 0, 30);
    }

    public List<C02572_YC> vZ() {
        return this.profiles;
    }
}

