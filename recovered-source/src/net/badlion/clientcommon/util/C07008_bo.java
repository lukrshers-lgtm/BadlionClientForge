/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C07008_bo {
    private String name;
    private final LinkedList<String> mods;
    private Boolean open;

    public C07008_bo(String string) {
        this(string, new LinkedList<String>());
    }

    public C07008_bo(String string, LinkedList<String> linkedList) {
        this.name = string;
        this.mods = linkedList;
    }

    public String getName() {
        return this.name;
    }

    public List<String> bCp() {
        return this.mods;
    }

    public List<C02613_Yr> bCq() {
        ArrayList<C02613_Yr> arrayList = new ArrayList<C02613_Yr>();
        for (String string : this.mods) {
            C02613_Yr c02613_Yr = C05125_db.getInstance().getWrapper().getActiveModProfile().getModFromNameExact(string);
            if (c02613_Yr == null) continue;
            arrayList.add(c02613_Yr);
        }
        return arrayList;
    }

    public void u(C02613_Yr c02613_Yr) {
        this.mods.addFirst(c02613_Yr.getName());
    }

    public void s(C02613_Yr c02613_Yr) {
        this.a(c02613_Yr, false);
    }

    public void a(int n, C02613_Yr c02613_Yr) {
        this.mods.add(n, c02613_Yr.getName());
    }

    public void a(C02613_Yr c02613_Yr, boolean bl) {
        String string = c02613_Yr.getName().toLowerCase(Locale.ROOT);
        if (bl) {
            String string2;
            int n = 0;
            Iterator iterator = this.mods.iterator();
            while (iterator.hasNext() && string.compareTo((string2 = (String)iterator.next()).toLowerCase(Locale.ROOT)) >= 0) {
                ++n;
            }
            this.mods.add(n, c02613_Yr.getName());
        } else {
            this.mods.add(c02613_Yr.getName());
        }
    }

    public int v(C02613_Yr c02613_Yr) {
        return this.mods.indexOf(c02613_Yr.getName());
    }

    public void w(C02613_Yr c02613_Yr) {
        this.mods.remove(c02613_Yr.getName());
    }

    public void setName(String string) {
        this.name = string;
    }

    public boolean isOpen() {
        if (this.open == null) {
            this.open = true;
        }
        return this.open;
    }

    public void bX(boolean bl) {
        this.open = bl;
    }
}

