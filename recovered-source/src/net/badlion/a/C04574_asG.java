/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;

public enum C04574_asG {
    COMMON("COMMON", C02489_WZ.WHITE),
    UNCOMMON("UNCOMMON", C02489_WZ.GREEN),
    RARE("RARE", C02489_WZ.BLUE),
    EPIC("EPIC", C02489_WZ.DARK_PURPLE),
    LEGENDARY("LEGENDARY", C02489_WZ.GOLD),
    MYTHIC("MYTHIC", C02489_WZ.LIGHT_PURPLE),
    DIVINE("DIVINE", C02489_WZ.AQUA),
    SUPREME("SUPREME", C02489_WZ.DARK_RED),
    SPECIAL("SPECIAL", C02489_WZ.RED),
    VERY_SPECIAL("VERY SPECIAL", C02489_WZ.RED),
    ULTIMATE("ULTIMATE", C02489_WZ.DARK_RED),
    ADMIN("ADMIN", C02489_WZ.DARK_RED);

    private static final Pattern RARITY_PATTERN;
    private static final Pattern PET_RARITY_PATTERN;
    private static final C04574_asG[] VALUES;
    private static final Cache<C02444_Vh, Optional<C04574_asG>> RARITY_CACHE;
    private final String loreName;
    private final C02489_WZ colorCode;

    private C04574_asG(String string2, C02489_WZ c02489_WZ) {
        this.loreName = string2;
        this.colorCode = c02489_WZ;
    }

    public static C04574_asG getRarityColorFromString(String string) {
        if (string.contains("\u00a7a")) {
            return UNCOMMON;
        }
        if (string.contains("\u00a79")) {
            return RARE;
        }
        if (string.contains("\u00a75")) {
            return EPIC;
        }
        if (string.contains("\u00a76")) {
            return LEGENDARY;
        }
        if (string.contains("\u00a7d")) {
            return MYTHIC;
        }
        if (string.contains("\u00a7b")) {
            return DIVINE;
        }
        if (string.contains("\u00a74")) {
            return ULTIMATE;
        }
        if (string.contains("\u00a7c")) {
            return SPECIAL;
        }
        return COMMON;
    }

    public static C04574_asG fromItem(C02444_Vh c02444_Vh2) {
        if (c02444_Vh2 == null) {
            return null;
        }
        Optional optional = (Optional)RARITY_CACHE.get((Object)c02444_Vh2, c02444_Vh -> {
            String string;
            List<String> list;
            if (c02444_Vh.aaH() && c02444_Vh.getDisplayName().contains("Auto-Craft Slot") && (list = c02444_Vh.dB(false)).size() > 1 && (string = list.get(1)).contains("Item: ")) {
                return Optional.of(C04574_asG.getRarityColorFromString(string.split("Item: ")[1]));
            }
            if (c02444_Vh.aaH() && ((Matcher)((Object)(list = PET_RARITY_PATTERN.matcher(c02444_Vh.getDisplayName())))).find()) {
                return Optional.of(C04574_asG.getRarityColorFromString(((Matcher)((Object)list)).group(0)));
            }
            list = c02444_Vh.dB(false);
            return Optional.ofNullable(C04574_asG.fromLore(list));
        });
        return optional.orElse(null);
    }

    public static C04574_asG fromLore(List<String> list) {
        for (int i = list.size() - 1; i >= 0; --i) {
            Matcher matcher = RARITY_PATTERN.matcher(list.get(i));
            if (!matcher.find()) continue;
            String string = matcher.group("rarity");
            if (string.startsWith("SHINY ")) {
                string = string.replace("SHINY ", "");
            }
            for (C04574_asG c04574_asG : VALUES) {
                if (!string.startsWith(c04574_asG.loreName)) continue;
                return c04574_asG;
            }
        }
        return null;
    }

    public static C04574_asG fromColorCode(C02489_WZ c02489_WZ) {
        for (C04574_asG c04574_asG : VALUES) {
            if (c04574_asG.getColorCode() != c02489_WZ) continue;
            return c04574_asG;
        }
        return null;
    }

    public C02489_WZ getColorCode() {
        return this.colorCode;
    }

    static {
        RARITY_PATTERN = Pattern.compile("(\u00a7[0-9a-f]\u00a7l\u00a7ka\u00a7r )?([\u00a70-9a-fk-or]+)(?<rarity>[A-Z]+( [A-Z]+)*)");
        PET_RARITY_PATTERN = Pattern.compile("\u00a77\\[Lvl \\d+] (\u00a7\\w)*\\w+");
        VALUES = C04574_asG.values();
        RARITY_CACHE = Caffeine.newBuilder().expireAfterWrite(5000L, TimeUnit.MILLISECONDS).build();
    }
}

