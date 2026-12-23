/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Collections2
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01778_JD;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05609_mi;
import net.badlion.a.C05610_mj;
import net.badlion.a.C06273_zJ;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06310_zu;

public class C05608_mh
extends C01325_Ab<C05608_mh> {
    private final C06310_zu<?> ET;
    private final C01523_EN<?> EU;
    private final Collection<C03840_aeO> EV;

    public C05608_mh(Collection<C03840_aeO> collection) {
        this.EV = collection;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.ET = ((C06285_zV)new C06285_zV().bT("jei-items-list")).l(this.rt());
        c06310_zuArray[0] = this.ET;
        this.EU = this.rv().B(new C05609_mi(this));
        c06310_zuArray[1] = this.EU;
        ((C05608_mh)this.bT("jei-main-container-tiny")).d(c06310_zuArray);
    }

    public boolean rr() {
        return this.EU.Eg().isFocused();
    }

    public boolean rs() {
        float f2 = C05125_db.minecraft.UI();
        float f3 = C05125_db.minecraft.UJ();
        C01778_JD c01778_JD = C05125_db.getInstance().fI().Ae();
        float f4 = c01778_JD.getX() + 10;
        float f5 = c01778_JD.getY() + 20;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 + this.EU.width > f2) {
            f4 = f2 - this.EU.width;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        } else if (f5 + this.EU.height > f3) {
            f5 = f3 - this.EU.height;
        }
        return this.ET.H((int)f4, (int)f5);
    }

    private Collection<C06310_zu<?>> rt() {
        return this.aO("");
    }

    private Collection<C06310_zu<?>> aO(String string) {
        Collection collection;
        ArrayList arrayList = new ArrayList();
        if (string.isEmpty()) {
            collection = this.EV;
        } else {
            String string2 = string.toLowerCase(Locale.ROOT);
            collection = Collections2.filter(this.EV, (Predicate)new C05610_mj(this, string2));
        }
        for (C03840_aeO c03840_aeO : collection) {
            arrayList.add(this.a(c03840_aeO));
        }
        return arrayList;
    }

    private void ru() {
        for (C06310_zu<?> c06310_zu : this.ET.getChildren()) {
            c06310_zu.rE();
        }
        this.ET.getChildren().clear();
    }

    protected C01523_EN<?> rv() {
        return (C01523_EN)new C01523_EN().bT("jei-search-field");
    }

    protected C06273_zJ a(C03840_aeO c03840_aeO) {
        return (C06273_zJ)new C06273_zJ(c03840_aeO).bT("jei-item-stack-tiny");
    }

    static /* synthetic */ void a(C05608_mh c05608_mh) {
        c05608_mh.ru();
    }

    static /* synthetic */ Collection a(C05608_mh c05608_mh, String string) {
        return c05608_mh.aO(string);
    }

    static /* synthetic */ C06310_zu b(C05608_mh c05608_mh) {
        return c05608_mh.ET;
    }
}

