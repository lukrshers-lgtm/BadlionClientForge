/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04096_ajF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;

public class C04095_ajE
extends C04096_ajF {
    public C04095_ajE() {
        super("Skill Stats", "pskills", new String[0]);
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        C03119_aIS.N04126_x n04126_x = c03119_aIS.playerSkills;
        list.add(this.a(C01883_LC.b("Social", new Object[0]), n04126_x.social));
        list.add(C06942_ab.bBb());
        list.add(this.a(C01883_LC.b("Rune Crafting", new Object[0]), n04126_x.runecrafting));
        list.add(this.a(C01883_LC.b("Combat", new Object[0]), n04126_x.combat));
        list.add(this.a(C01883_LC.b("Mining", new Object[0]), n04126_x.mining));
        list.add(this.a(C01883_LC.b("Alchemy", new Object[0]), n04126_x.alchemy));
        list.add(this.a(C01883_LC.b("Farming", new Object[0]), n04126_x.farming));
        list.add(this.a(C01883_LC.b("Taming", new Object[0]), n04126_x.taming));
        list.add(this.a(C01883_LC.b("Enchanting", new Object[0]), n04126_x.enchanting));
        list.add(this.a(C01883_LC.b("Fishing", new Object[0]), n04126_x.fishing));
        list.add(this.a(C01883_LC.b("Foraging", new Object[0]), n04126_x.foraging));
        list.add(this.a(C01883_LC.b("Carpentry", new Object[0]), n04126_x.carpentry));
    }
}

