/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05125_db;

public class C04905_ayT {
    private final Set<String> cor = new HashSet<String>();
    private final String name;
    private final String description;
    private final List<C02618_Yw> HA;
    private C02474_WK iconTexture;
    private String iconTextureKey;

    C04905_ayT(String string, String string2, C02618_Yw ... c02618_YwArray) {
        this.name = string;
        this.description = string2;
        this.HA = Arrays.asList(c02618_YwArray);
    }

    private void bnc() {
        if (this.iconTexture == null) {
            try {
                this.iconTexture = C05125_db.jd.dY(this.getIconPath());
                URL uRL = this.getClass().getResource("/assets/minecraft/" + this.iconTexture.ait());
                if (uRL != null) {
                    this.iconTextureKey = C05125_db.jl.ad("mod-icon-" + this.getName(), this.iconTexture.ait());
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private String getIconPath() {
        return "blc/textures/mod/menu/icon/" + this.name.replace(" ", "").toLowerCase(Locale.US) + ".png";
    }

    public boolean isFavorite() {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            if (!c02613_Yr.isFavorite()) continue;
            return true;
        }
        return false;
    }

    public void setFavorite(boolean bl) {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            c02613_Yr.setFavorite(bl);
        }
    }

    public void s(C02613_Yr c02613_Yr) {
        this.cor.add(c02613_Yr.getName());
    }

    public String getName() {
        return this.name;
    }

    public Collection<C02613_Yr> bnd() {
        ArrayList<C02613_Yr> arrayList = new ArrayList<C02613_Yr>();
        for (String string : this.cor) {
            C02613_Yr c02613_Yr = C05125_db.getInstance().getWrapper().getActiveModProfile().getModFromName(string);
            if (c02613_Yr == null) continue;
            arrayList.add(c02613_Yr);
        }
        return arrayList;
    }

    public C02474_WK getIconTexture() {
        this.bnc();
        return this.iconTexture;
    }

    public String getIconTextureKey() {
        this.bnc();
        return this.iconTextureKey;
    }

    public boolean bne() {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            if (!c02613_Yr.isForceAdded()) continue;
            return false;
        }
        return true;
    }

    public void gQ(boolean bl) {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            c02613_Yr.setModAdded(bl);
        }
    }

    public boolean bnf() {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            if (!c02613_Yr.isModAdded()) continue;
            return true;
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public List<C02618_Yw> getFilters() {
        return this.HA;
    }

    public void disable() {
        for (C02613_Yr c02613_Yr : this.bnd()) {
            c02613_Yr.setEnabled(false);
        }
    }

    public String toString() {
        return "ModSection(name=" + this.name + ")";
    }
}

