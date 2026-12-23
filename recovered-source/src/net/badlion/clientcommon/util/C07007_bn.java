/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07008_bo;

@C02744_aBO
public class C07007_bn {
    private final LinkedList<C07008_bo> categories = new LinkedList();

    public C07007_bn() {
        this.categories.add(new C07008_bo("Favorites"));
        this.categories.add(new C07008_bo("Default"));
    }

    public LinkedList<C07008_bo> bCj() {
        this.bCo();
        this.bCn();
        this.bCm();
        return this.categories;
    }

    public C07008_bo mw(String string) {
        C07008_bo c07008_bo = this.mx(string);
        if (c07008_bo == null) {
            c07008_bo = new C07008_bo(string);
            this.categories.add(c07008_bo);
            return c07008_bo;
        }
        return null;
    }

    public void a(C07008_bo c07008_bo, String string) {
        c07008_bo.setName(string);
    }

    public void f(C07008_bo c07008_bo) {
        this.categories.remove(c07008_bo);
        this.bCk().bCp().addAll(c07008_bo.bCp());
    }

    private C07008_bo mx(String string) {
        for (C07008_bo c07008_bo : this.categories) {
            if (!c07008_bo.bCp().contains(string)) continue;
            return c07008_bo;
        }
        return null;
    }

    public C07008_bo bCk() {
        for (C07008_bo c07008_bo : this.categories) {
            if (!"Default".equals(c07008_bo.getName())) continue;
            return c07008_bo;
        }
        C07008_bo c07008_bo = new C07008_bo("Default");
        this.categories.add(c07008_bo);
        return c07008_bo;
    }

    public C07008_bo bCl() {
        for (C07008_bo c07008_bo : this.categories) {
            if (!"Favorites".equals(c07008_bo.getName())) continue;
            return c07008_bo;
        }
        C07008_bo c07008_bo = new C07008_bo("Favorites");
        this.categories.addFirst(c07008_bo);
        return c07008_bo;
    }

    private void bCm() {
        C07008_bo c07008_bo = this.bCk();
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            C07008_bo c07008_bo2;
            if (!c02613_Yr.isShowInModslist() || (c07008_bo2 = this.mx(c02613_Yr.getName())) != null) continue;
            c07008_bo.a(c02613_Yr, true);
        }
    }

    private void bCn() {
        C07008_bo c07008_bo = this.bCl();
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            C07008_bo c07008_bo2;
            if (!c02613_Yr.isShowInModslist() || !c02613_Yr.isFavorite() || (c07008_bo2 = this.mx(c02613_Yr.getName())) == null || !c07008_bo2.getName().equals("Default")) continue;
            c07008_bo2.w(c02613_Yr);
            c07008_bo.a(c02613_Yr, true);
        }
    }

    private void bCo() {
        Object object;
        HashSet<String> hashSet = new HashSet<String>();
        Iterator iterator = this.categories.iterator();
        while (iterator.hasNext()) {
            object = (C07008_bo)iterator.next();
            if (hashSet.add(((C07008_bo)object).getName())) continue;
            iterator.remove();
        }
        object = new HashSet();
        for (C07008_bo c07008_bo : this.categories) {
            Iterator<String> iterator2 = c07008_bo.bCp().iterator();
            while (iterator2.hasNext()) {
                String string = iterator2.next();
                if (object.add(string)) continue;
                iterator2.remove();
            }
        }
    }

    public C07008_bo my(String string) {
        for (C07008_bo c07008_bo : this.categories) {
            if (!c07008_bo.getName().equals(string)) continue;
            return c07008_bo;
        }
        return null;
    }
}

