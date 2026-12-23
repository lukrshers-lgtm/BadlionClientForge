/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;

public enum C05702_oV {
    ALL(C01883_LC.cW("All"), new String[0]),
    SKYBLOCK(C01883_LC.cW("Skyblock"), new String[0]),
    DEFAULT(C01883_LC.cW("Default"), new String[0]),
    DUNGEON(C01883_LC.cW("Dungeons"), C01883_LC.cW("Dungeons"), C01883_LC.cW("Dungeon Map"), C01883_LC.cW("Secrets Guide"), C01883_LC.cW("Profit Calculator"), C01883_LC.cW("Solvers")),
    SKILLS(C01883_LC.cW("Skills"), C01883_LC.cW("Skills"), C01883_LC.cW("Farming"), C01883_LC.cW("Fishing"), C01883_LC.cW("Combat"), C01883_LC.cW("Mining")),
    MISC(C01883_LC.cW("Misc"), C01883_LC.cW("Events"), C01883_LC.cW("Auctions / Bazaar"), C01883_LC.cW("Enchant Colors"), C01883_LC.cW("Fairy Souls"), C01883_LC.cW("Items / Inventory"), C01883_LC.cW("Other"), C01883_LC.cW("Player Stats"), C01883_LC.cW("QoL"), C01883_LC.cW("Slayer"), C01883_LC.cW("The End"), C01883_LC.cW("Crimson Isle"), C01883_LC.cW("Rift"), C01883_LC.cW("Dev"), C01883_LC.cW("HUD")),
    NONE(C01883_LC.cW("None"), new String[0]);

    private static final C05702_oV[] validFilters;
    private final String name;
    private final List<String> categoriesToInclude;
    private String lastRegeneratedLocale = null;
    private Set<String> translatedCategoriesToInclude;
    private String translatedName;

    private C05702_oV(String string2, String ... stringArray) {
        this.name = string2;
        this.categoriesToInclude = Arrays.asList(stringArray);
        this.regenerateTranslations();
    }

    private void regenerateTranslations() {
        if (Objects.equals(this.lastRegeneratedLocale, C05125_db.jM.Mi())) {
            return;
        }
        this.lastRegeneratedLocale = C05125_db.jM.Mi();
        this.translatedName = C01883_LC.translate(this.name, new Object[0]);
        this.translatedCategoriesToInclude = new HashSet<String>(C01883_LC.u(this.categoriesToInclude));
    }

    public String getName() {
        this.regenerateTranslations();
        return this.translatedName;
    }

    public boolean shouldInclude(String string) {
        if (this == SKYBLOCK || this == ALL) {
            return true;
        }
        this.regenerateTranslations();
        return this.translatedCategoriesToInclude.contains(string);
    }

    public static C05702_oV[] getFilters() {
        return validFilters;
    }

    static {
        validFilters = new C05702_oV[]{ALL, SKYBLOCK, DEFAULT, DUNGEON, SKILLS, MISC};
    }
}

