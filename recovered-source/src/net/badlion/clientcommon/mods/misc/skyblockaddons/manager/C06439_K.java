/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  org.apache.commons.lang3.math.NumberUtils
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.ImmutableMap;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C03916_afl;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04375_aoT;
import net.badlion.a.C04450_app;
import net.badlion.a.C04451_apq;
import net.badlion.a.C04452_apr;
import net.badlion.a.C04568_asA;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04615_asv;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06440_L;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06993_bZ;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07045_ct;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.math.NumberUtils;
import org.jetbrains.annotations.NotNull;

public class C06439_K {
    public static final TreeSet<Integer> boN = new TreeSet<Integer>(Arrays.asList(0, 50, 100, 250, 500, 1000, 2500, 5500, 10000, 15000));
    private static final Pattern boO = Pattern.compile("^\u00a75\u00a7o((\u00a7[89]|\u00a7d\u00a7l)([\\w \\-]+)(\u00a79, )?){1,3}$");
    private static final Pattern boP = Pattern.compile("\u00a7.\u00a7.(\u00a79[\\w ]+(, )?)+");
    private static final Pattern boQ = Pattern.compile("([\\w -](, )?)+");
    private static final Pattern boR = Pattern.compile("(\\u00A7k)(.+\\u00A7r)(\\u00A7[0-9])?");
    private static final Pattern boS = Pattern.compile("^(?<name>.+?)(?: x(?<size>\\d+))?");
    private static final Map<C04451_apq, String> boT = ImmutableMap.builder().put((Object)C04451_apq.RUBY, (Object)"\u00a77Gain back \u00a7a1%\u00a77 of your missing \u00a7c\u2764 Health").put((Object)C04451_apq.SAPPHIRE, (Object)"\u00a77Gain \u00a7b+5 \u270e Mana").put((Object)C04451_apq.JASPER, (Object)"\u00a77Gain \u00a7c+10 \u2741 Strength\u00a77 for \u00a7a5s").put((Object)C04451_apq.AMETHYST, (Object)"\u00a77Gain \u00a7a+10 \u2748 Defense\u00a77 for \u00a7a5s").put((Object)C04451_apq.AMBER, (Object)"\u00a77Gain \u00a76+30 \u2e15 Mining Speed\u00a77 for \u00a7a5s").put((Object)C04451_apq.OPAL, (Object)"\u00a77Gain \u00a7f+10 \u2742 True Defence\u00a77 for \u00a7a5s").build();
    private static final DateTimeFormatter boU = DateTimeFormatter.ofPattern("M/d/yy h:mm a", Locale.US);
    private static final DateTimeFormatter boV = DateTimeFormatter.ofPattern("d/M/yy HH:mm", Locale.US);
    private static final DateTimeFormatter boW = new DateTimeFormatterBuilder().append(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)).toFormatter();
    private static final C03584_aRf boX = new C03584_aRf().ie(false);
    private final transient Map<C02444_Vh, Double> boY = new WeakHashMap<C02444_Vh, Double>();
    public transient boolean boZ;
    public transient C06908_U bpa;
    public transient C02797_aCO bpb;
    public transient int bpc = -1;
    public transient List<Pair<Pattern, C02797_aCO>> bpd;
    public transient Map<Integer, Pair<C02797_aCO, Integer>> bpe;
    public transient boolean aBX;
    private transient Map<String, Set<String>> bpf = new C06440_L(this);

    public void aHg() {
        this.boZ = false;
        this.bpa = null;
        this.bpb = null;
        this.bpc = -1;
        this.bpd = null;
        this.bpe = null;
        this.aBX = false;
    }

    public void a(@NotNull C02444_Vh c02444_Vh, List<String> list) {
        this.a(false, c02444_Vh, list);
    }

    public void a(boolean bl, @NotNull C02444_Vh c02444_Vh, List<String> list) {
        Optional<C02425_VO> optional;
        Object object;
        Object object2;
        Object object3;
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        if (this.fi(bl)) {
            list.clear();
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = c04083_ait.isEnabled();
        if (bl2) {
            int n;
            c02444_Vh = c04083_ait.aCN().b(bl, c02444_Vh, list);
            if (c04083_ait.hideExCoops.isTrue()) {
                this.X(list);
            }
            if (list.size() > 1 && list.get(1).contains("Power Stone")) {
                this.Y(list);
            }
            if (c04083_ait.hideGreyEnchants.isTrue()) {
                n = 1;
                object3 = C05125_db.minecraft.UT();
                if (object3 != null && object3.afO() && "Enchant Item".equals(object2 = (object = object3.afQ()).ZR())) {
                    n = 0;
                }
                if (n != 0) {
                    for (int i = 1; i <= 3; ++i) {
                        if (i >= list.size() || ((String)(object2 = list.get(i))).startsWith("\u00a75\u00a7o\u00a79") || !((String)object2).contains("Respiration") && !((String)object2).contains("Aqua Affinity") && !((String)object2).contains("Depth Strider") && !((String)object2).contains("Efficiency")) continue;
                        list.remove(object2);
                        --i;
                    }
                }
            }
            if (c04083_ait.replaceRomanNumerals.isTrue()) {
                for (n = 0; n < list.size() - 1; ++n) {
                    list.set(n, C06993_bZ.parseString(list.get(n)));
                }
            }
            if (c04083_ait.organizeEnchantments.isTrue()) {
                int n2;
                ArrayList<String> arrayList = new ArrayList<String>();
                int n3 = -1;
                int n4 = -1;
                for (n2 = 0; n2 < list.size(); ++n2) {
                    if (boP.matcher(list.get(n2)).matches()) {
                        String string = C02489_WZ.getTextWithoutFormattingCodes(list.get(n2));
                        int n5 = string.indexOf(44);
                        if (n5 < 0 || string.length() <= n5 + 2) {
                            arrayList.add(string);
                        } else {
                            arrayList.add(string.substring(0, n5));
                            arrayList.add(string.substring(n5 + 2));
                        }
                        if (n3 >= 0) continue;
                        n3 = n2;
                        continue;
                    }
                    if (n3 < 0) continue;
                    n4 = n2;
                    break;
                }
                if (arrayList.size() > 4) {
                    list.subList(n3, n4).clear();
                    C04083_ait.bhk.Q(arrayList);
                    n2 = arrayList.size() < 15 ? 2 : 3;
                    int n6 = 0;
                    while (!arrayList.isEmpty()) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\u00a75\u00a7o");
                        for (int i = 0; i < n2 && !arrayList.isEmpty(); ++i) {
                            stringBuilder.append("\u00a79");
                            stringBuilder.append((String)arrayList.get(0));
                            stringBuilder.append(", ");
                            arrayList.remove(0);
                        }
                        stringBuilder.setLength(stringBuilder.length() - 2);
                        list.add(n3 + n6, stringBuilder.toString());
                        ++n6;
                    }
                }
            }
            C04083_ait.bid.c(c02444_Vh, list);
        }
        if ((optional = c02444_Vh.aaP()).isPresent()) {
            Object object4;
            int n;
            Object object5;
            object3 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            object = optional.get();
            if (((C02615_Yt)object3).isEnabled() && ((C04083_ait)object3).useCustomEnchantColors.isTrue() && !(object2 = object.en("enchantments")).adz().isEmpty()) {
                if (object2.ej("aiming")) {
                    object2.o("dragon_tracer", object2.ek("aiming"));
                }
                for (C03916_afl c03916_afl : ((C04083_ait)object3).customEnchantColorSettings.awY()) {
                    C04615_asv c04615_asv = c03916_afl.axa();
                    object5 = c04615_asv.getTag();
                    int n7 = object2.ek((String)object5);
                    if (n7 == 0) {
                        n7 = object2.ek(((String)object5).toUpperCase(Locale.ROOT));
                    }
                    if (c03916_afl.eT(n7)) {
                        for (n = 0; n < list.size(); ++n) {
                            object4 = list.get(n);
                            if (!c03916_afl.getPattern().matcher(C02489_WZ.getTextWithoutFormattingCodes((String)object4)).find()) continue;
                            list.set(n, ((String)object4).replace(c03916_afl.getDisplayName(), "\u00a7l" + c03916_afl.getDisplayName()));
                        }
                    }
                    if ((n = n7 != 0 ? 1 : 0) == 0) continue;
                    if (!this.boZ) {
                        this.boZ = true;
                        this.bpd = new ArrayList<Pair<Pattern, C02797_aCO>>();
                    }
                    this.bpd.add(Pair.of(c03916_afl.getPattern(), c03916_afl.eU(n7)));
                }
            }
            if (bl2) {
                int n8 = list.size();
                --n8;
                if (C05125_db.minecraft.getGameSettings().ahr()) {
                    C02425_VO c02425_VO;
                    n8 -= 2;
                    if (c02444_Vh.aaT()) {
                        --n8;
                    }
                    if ((c02425_VO = c02444_Vh.aaO().en("display")) != null && c02425_VO.ej("color")) {
                        int n9 = list.indexOf("\u00a7oDyed");
                        String string = "Color: #" + Integer.toHexString(c02425_VO.ek("color"));
                        if (n9 != -1) {
                            list.remove(n9);
                            list.add(n9, string);
                        } else {
                            list.add(1, string);
                        }
                    }
                }
                if (n8 < 0) {
                    n8 = 0;
                }
                if (c04083_ait.showAnvilUses.isTrue() && object.m("anvil_uses", 3)) {
                    int n10 = object.ek("anvil_uses");
                    if (object.m("hot_potato_count", 3)) {
                        n10 -= object.ek("hot_potato_count");
                    }
                    if (n10 > 0) {
                        list.add(n8++, C01883_LC.b("Anvil Uses: {0}", String.valueOf(n10)));
                    }
                }
                if (c04083_ait.showBrokenFragments.isTrue() && c02444_Vh.getDisplayName().contains("Dragon Fragment") && object.ej("bossId") && object.ej("spawnedFor")) {
                    list.add(n8++, "\u00a7c\u00a7lBROKEN FRAGMENT\u00a7r");
                }
                if (c04083_ait.showBaseStatBoost.isTrue() && object.m("baseStatBoostPercentage", 3)) {
                    int n11 = object.ek("baseStatBoostPercentage");
                    C02489_WZ c02489_WZ = c04083_ait.showBaseStatBoostColor;
                    if (c04083_ait.showBaseStatBoostColorByRarity.isTrue()) {
                        int n12 = n11 / 10;
                        if (n12 < 0) {
                            n12 = 0;
                        }
                        if (n12 >= C04574_asG.values().length) {
                            n12 = C04574_asG.values().length - 1;
                        }
                        c02489_WZ = C04574_asG.values()[n12].getColorCode();
                    }
                    list.add(n8++, "\u00a77Base Stat Boost: " + (Object)((Object)c02489_WZ) + "+" + n11 + "%");
                }
                if (c04083_ait.showExpertiseKills.isTrue() && c02444_Vh.kC().aad() && object.m("expertise_kills", 3)) {
                    int n13 = object.ek("expertise_kills");
                    C02489_WZ c02489_WZ = c04083_ait.showExpertiseKillsColor;
                    if (n13 >= boN.last()) {
                        list.add(n8++, "\u00a77Expertise Kills: " + (Object)((Object)c02489_WZ) + n13 + " (Maxed)");
                    } else {
                        list.add(n8++, "\u00a77Expertise Kills: " + (Object)((Object)c02489_WZ) + n13 + " / " + boN.higher(n13));
                    }
                }
                if (c04083_ait.showSwordKills.isTrue()) {
                    String string = object.getString("uuid");
                    Integer n14 = C04083_ait.bhS.aUK().get(string);
                    if (n14 == null) {
                        C04375_aoT c04375_aoT;
                        Map<String, C04375_aoT> map = C04083_ait.bhy.aGk();
                        if (!map.isEmpty() && object.ej("id") && (c04375_aoT = map.get(object5 = object.getString("id"))) != null && c04375_aoT.mq() != null && c04375_aoT.mq().equals("SWORD")) {
                            if (!object.ej("sword_kills")) {
                                object.o("sword_string", 0);
                            }
                            n = C04083_ait.bhS.iU(string);
                            C04083_ait.bhS.aUK().put(string, n);
                            if (n > 0) {
                                object4 = c04083_ait.showSwordKillsColor;
                                list.add(n8++, "\u00a77Sword Kills: " + object4 + n);
                            }
                        }
                    } else if (n14 > 0) {
                        C02489_WZ c02489_WZ = c04083_ait.showSwordKillsColor;
                        list.add(n8++, "\u00a77Sword Kills: " + (Object)((Object)c02489_WZ) + n14);
                    }
                }
                if (c04083_ait.showItemDungeonFloor.isTrue() && object.m("item_tier", 3)) {
                    int n15 = object.ek("item_tier");
                    C02489_WZ c02489_WZ = c04083_ait.showItemDungeonFloorColor;
                    list.add(n8++, "\u00a77Obtained on Floor: " + (Object)((Object)c02489_WZ) + (n15 == 0 ? "Entrance" : Integer.valueOf(n15)));
                }
                if (c04083_ait.showRarityUpgraded.isTrue() && object.m("rarity_upgrades", 3)) {
                    String string;
                    int n16 = 0;
                    Iterator<String> iterator = list.iterator();
                    while (iterator.hasNext() && !((String)(object5 = (string = iterator.next()).split(" ")[0])).contains("\u00a7ka")) {
                        ++n16;
                    }
                    list.add(n16, (Object)((Object)c04083_ait.showRarityUpgradedColor) + "\u00a7lRARITY UPGRADED");
                }
                if (((C04083_ait)object3).showPowerScrollBuffs.isTrue() && object.adz().contains("power_ability_scroll")) {
                    int n17 = C07038_cm.a("\u29be ", list, false);
                    while (list.size() > n17 + 1 && !C02489_WZ.getTextWithoutFormattingCodes(list.get(n17 + 1)).trim().equals("")) {
                        ++n17;
                    }
                    this.a(list, n17 + 1, (C02425_VO)object);
                }
                if (((C04083_ait)object3).showGemstoneBuffs.isTrue() && object.adz().contains("gems")) {
                    this.a(list, c02444_Vh, object.en("gems"));
                }
                if (c04083_ait.showItemPriceInfo.isTrue() && (bl || c04083_ait.showItemPriceWithKeybind.isFalse() || c04083_ait.isShowItemStackPrice.isTrue())) {
                    int n18;
                    for (n18 = 0; n18 < list.size(); ++n18) {
                        String string = list.get(n18);
                        if (!string.contains("Soulbound ")) continue;
                        list.add((Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Cannot be sold", new Object[0]) + (Object)((Object)C02489_WZ.RESET));
                        break;
                    }
                    if (C04083_ait.bhy.aGj()) {
                        n18 = c02444_Vh.getStackSize();
                        int n19 = -1;
                        C04314_anL.N05484_b n05484_b = C04314_anL.T(c02444_Vh);
                        if (n05484_b != null) {
                            try {
                                object5 = C04574_asG.valueOf(n05484_b.tier);
                                String string = n05484_b.type + ";" + ((Enum)object5).ordinal();
                                this.a(string, list, 1, -1, c02444_Vh);
                            }
                            catch (IllegalArgumentException illegalArgumentException) {}
                        } else {
                            object5 = object.getString("id");
                            if (object5 != null) {
                                if ("ENCHANTED_BOOK".equals(object5)) {
                                    Set<String> set;
                                    C02425_VO c02425_VO;
                                    if (c02444_Vh.aaN() && (c02425_VO = object.en("enchantments")) != null && !(set = c02425_VO.adz()).isEmpty()) {
                                        object4 = set.iterator().next();
                                        object5 = ((String)object4).toUpperCase(Locale.ROOT) + ";" + c02425_VO.ek((String)object4);
                                    }
                                } else if ("RUNE".equals(object5) || "UNIQUE_RUNE".equals(object5)) {
                                    Set<String> set;
                                    C02425_VO c02425_VO;
                                    if (c02444_Vh.aaN() && (c02425_VO = object.en("runes")) != null && !(set = c02425_VO.adz()).isEmpty()) {
                                        object4 = set.iterator().next();
                                        object5 = (String)object5 + ":" + (String)object4 + ":" + c02425_VO.ek((String)object4);
                                    }
                                } else if ("PARTY_HAT_CRAB".equals(object5) || "PARTY_HAT_CRAB_ANIMATED".equals(object5)) {
                                    String string;
                                    if (c02444_Vh.aaN() && (string = object.getString("party_hat_color")) != null) {
                                        object5 = (String)object5 + "_" + string.toUpperCase(Locale.ROOT);
                                    }
                                } else if ("PARTY_HAT_SLOTH".equals(object5)) {
                                    String string;
                                    if (c02444_Vh.aaN() && (string = object.getString("party_hat_emoji")) != null) {
                                        object5 = (String)object5 + "_" + string.toUpperCase(Locale.ROOT);
                                    }
                                } else {
                                    n19 = object.ek("dungeon_item_level");
                                    if (object.ej("upgrade_level")) {
                                        int n20 = object.ek("upgrade_level");
                                        n19 = Math.max(n19, n20);
                                    }
                                }
                                this.a((String)object5, list, n18, n19, c02444_Vh);
                            }
                        }
                    }
                }
            }
        } else if (!c02444_Vh.isEmpty() && c04083_ait.showItemPriceInfo.isTrue() && (c04083_ait.showItemPriceWithKeybind.isFalse() || c04083_ait.isShowItemStackPrice.isTrue()) && C04083_ait.bhy.aGj() && c02444_Vh.aaH()) {
            object3 = C04314_anL.T(c02444_Vh);
            if (object3 != null) {
                try {
                    object = C04574_asG.valueOf(((C04314_anL.N05484_b)object3).tier);
                    object2 = ((C04314_anL.N05484_b)object3).type + ";" + ((Enum)object).ordinal();
                    this.a((String)object2, list, bl ? c02444_Vh.getStackSize() : 1, -1, c02444_Vh);
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            } else {
                object = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
                object2 = boS.matcher((CharSequence)object);
                if (!((Matcher)object2).matches()) {
                    return;
                }
                int n = NumberUtils.toInt((String)((Matcher)object2).group("size"), (int)1);
                if (c02444_Vh.aaG().equals("enchanted_book")) {
                    object = "Enchanted Book;" + (String)object;
                    object = C04083_ait.bhy.hb((String)object);
                } else {
                    object = ((Matcher)object2).group("name");
                    if (((String)object).endsWith(" Essence")) {
                        object = C04083_ait.bhy.hb((String)object);
                    }
                }
                if (object == null) {
                    return;
                }
                this.a((String)object, list, n, -1, c02444_Vh);
            }
        }
        if (bl2 && optional.isPresent()) {
            try {
                object3 = optional.get();
                object = null;
                if (object3.m("timestamp", 4)) {
                    long l = object3.getLong("timestamp");
                    object = ZonedDateTime.ofInstant(Instant.ofEpochMilli(l), ZoneId.systemDefault());
                } else if (object3.m("timestamp", 8)) {
                    String string = object3.getString("timestamp");
                    LocalDateTime localDateTime = string.endsWith("M") ? LocalDateTime.parse(string, boU) : LocalDateTime.parse(string, boV);
                    object = ZonedDateTime.of(localDateTime, ZoneId.of("America/Toronto")).withZoneSameInstant(ZoneId.systemDefault());
                }
                if (object != null) {
                    if (c04083_ait.showItemTimestamp.isTrue() && c04083_ait.showItemAgeKeybind.matches()) {
                        Period period = Period.between(((ZonedDateTime)object).toLocalDate(), LocalDate.now());
                        list.add(C01883_LC.b("Item Age: {0}", (Object)((Object)C02489_WZ.DARK_GRAY) + C07045_ct.a(period)));
                    } else if (c04083_ait.showItemTimestamp.isTrue()) {
                        list.add(C01883_LC.b("Timestamp: {0}", (Object)((Object)C02489_WZ.DARK_GRAY) + ((ZonedDateTime)object).format(boW)));
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void X(List<String> list) {
        String string = C04617_asx.getProfileName();
        Set<String> set = this.bpf.get(string);
        if (set == null || set.isEmpty()) {
            return;
        }
        boolean bl = false;
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String string2;
            String[] stringArray;
            String string3 = C02489_WZ.getTextWithoutFormattingCodes(iterator.next()).trim();
            if (string3.equals("Click to view!")) {
                return;
            }
            if (string3.equals("Co-op Contributions:")) {
                bl = true;
                continue;
            }
            if (!bl || (stringArray = string3.split(":")[0].split(" ")).length == 0 || !set.contains(string2 = stringArray[stringArray.length - 1].toLowerCase(Locale.ROOT))) continue;
            iterator.remove();
        }
    }

    private void b(C02444_Vh c02444_Vh, List<String> list) {
        String[] stringArray;
        if (c02444_Vh.isEmpty()) {
            return;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return;
        }
        String string = "ExtraAttributes: " + this.j(optional.get());
        for (String string2 : stringArray = string.split("\n")) {
            list.add((Object)((Object)C02489_WZ.GRAY) + string2);
        }
    }

    private String j(C02425_VO c02425_VO) {
        String string = C05125_db.minecraft.Vq().x(c02425_VO);
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        for (char c2 : string.toCharArray()) {
            boolean bl = false;
            char c3 = '\n';
            switch (c2) {
                case ']': 
                case '}': {
                    --n;
                    c3 = c2;
                    bl = true;
                    break;
                }
                case ':': {
                    stringBuilder.append(c2);
                    stringBuilder.append(' ');
                    break;
                }
                case '[': 
                case '{': {
                    ++n;
                    bl = true;
                    stringBuilder.append(c2);
                    break;
                }
                case ',': {
                    bl = true;
                    stringBuilder.append(c2);
                    break;
                }
                default: {
                    stringBuilder.append(c2);
                }
            }
            if (bl) {
                stringBuilder.append("\n");
                for (int i = 0; i < n; ++i) {
                    stringBuilder.append("    ");
                }
            }
            if (c3 == 10) continue;
            stringBuilder.append(c3);
        }
        return stringBuilder.toString();
    }

    private void Y(@NotNull List<String> list) {
        String string;
        int n;
        int n2 = -1;
        for (n = 0; n < list.size(); ++n) {
            string = list.get(n);
            if (!string.contains("\u00a76Magical Power")) continue;
            n2 = n;
            break;
        }
        if (n2 == -1) {
            return;
        }
        for (n = n2; n < list.size(); ++n) {
            string = list.get(n);
            if (string.length() < 5) {
                return;
            }
            Matcher matcher = boR.matcher(string);
            if (!matcher.find()) continue;
            String string2 = list.get(n).replace(matcher.group(1), "");
            list.set(n, string2);
        }
    }

    public void a(String string, List<String> list, int n, int n2, C02444_Vh c02444_Vh) {
        Object object;
        Object object2;
        int n3 = n;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.itemStackPriceMode == N07880_a.SINGLE) {
            n = 1;
        }
        if (c04083_ait.itemStackPriceMode == N07880_a.KEYBIND && !c04083_ait.showItemStackPrice.matches()) {
            n = 1;
        }
        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(string);
        String string2 = string;
        if (string2.contains(":")) {
            string2 = string2.split(":")[0];
        }
        if (C04568_asA.isReforged(string)) {
            if (string2.contains(" ")) {
                string2 = string2.substring(string2.indexOf(" ") + 1);
            } else if (string2.contains("_")) {
                string2 = string2.substring(string2.indexOf("_") + 1);
            }
        }
        C06431_C.N07862_a n07862_a2 = C04083_ait.bhy.aGl().get(string2);
        int n4 = list.size();
        if (n07862_a != null) {
            if (n07862_a2 == null) {
                n07862_a2 = n07862_a;
            }
            if (!n07862_a.bazaar) {
                if (c04083_ait.showCurrentLowestBin.isTrue() && n07862_a.currentLowestBin > 0.0) {
                    list.add(this.F("Current Lowest BIN: ", C06431_C.format((double)n * n07862_a.currentLowestBin)));
                }
                if (c04083_ait.showLowestBinAvg.isTrue() && n07862_a.lowestBinAverage > 0.0) {
                    list.add(this.F("Lowest BIN Average: ", C06431_C.format((double)n * n07862_a.lowestBinAverage)));
                }
                if (c04083_ait.showAhAvg.isTrue() && n07862_a.average > 0.0) {
                    list.add(this.F("AH Average: ", C06431_C.format((double)n * n07862_a.average)));
                }
                if (c04083_ait.showCleanLowestBin.isTrue() && n07862_a2.cleanLowestBin > 0.0) {
                    list.add(this.F("Clean Lowest BIN Average: ", C06431_C.format((double)n * n07862_a2.cleanLowestBin)));
                }
                if (c04083_ait.showAhCleanAvg.isTrue() && n07862_a2.cleanAverage > 0.0) {
                    list.add(this.F("AH Clean Average: ", C06431_C.format((double)n * n07862_a2.cleanAverage)));
                }
                if (c04083_ait.showAhSalesPerDay.isTrue() && n07862_a.salesPerDay > 0) {
                    list.add(this.F("AH Sales: ", C06431_C.format(n07862_a.salesPerDay)));
                }
                if (c04083_ait.showCleanAhSalesPerDay.isTrue() && n07862_a2.cleanSalesPerDay > 0) {
                    list.add(this.F("Clean AH Sales: ", C06431_C.format(n07862_a2.cleanSalesPerDay)));
                }
                if (c04083_ait.showEstimatedPrice.isTrue() && n07862_a2.estimatedPrice > 0.0) {
                    list.add(this.F("Estimated Price: ", C06431_C.format(n07862_a2.estimatedPrice)));
                }
            } else {
                if (c04083_ait.showBazaarInstaSell.isTrue() && n07862_a.lowestBin > 0.0) {
                    list.add(this.F("Bazaar Insta-Sell: ", C06431_C.format((double)n * n07862_a.lowestBin)));
                }
                if (c04083_ait.showBazaarInstaBuy.isTrue() && n07862_a.average > 0.0) {
                    list.add(this.F("Bazaar Insta-Buy: ", C06431_C.format((double)n * n07862_a.average)));
                }
            }
        }
        if (c04083_ait.showNetworthValue.isTrue()) {
            if (this.boY.containsKey(c02444_Vh)) {
                object2 = this.boY.get(c02444_Vh);
            } else {
                object = C04083_ait.bgY.a(c02444_Vh.aaO(), boX);
                if (object == null) {
                    this.boY.put(c02444_Vh, null);
                    object2 = null;
                } else {
                    this.boY.put(c02444_Vh, ((C03587_aRi)object).ceK);
                    object2 = ((C03587_aRi)object).ceK;
                }
            }
            if (object2 != null && (Double)object2 > 0.0) {
                list.add(this.F("Networth Value: ", C06431_C.format((Double)object2 * (double)n)));
            }
        }
        if ((object2 = C04083_ait.bhy.aGk().get(string)) != null) {
            if (n2 != -1 && c04083_ait.showDungeonizationPrice.isTrue() && ((C04375_aoT)object2).aSj() != null) {
                object = "Dungenization Price: ";
                Map<String, List<Integer>> map = ((C04375_aoT)object2).aSj().aSp();
                boolean bl = false;
                for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
                    if (entry.getValue().size() <= n2 || entry.getValue().get(n2) == 0) continue;
                    String string3 = C02489_WZ.GOLD.toString() + (Object)((Object)C02489_WZ.BOLD) + entry.getValue().get(n2);
                    string3 = string3 + C02489_WZ.LIGHT_PURPLE.toString() + (Object)((Object)C02489_WZ.BOLD) + " " + entry.getKey().replace("_", " ");
                    if (!bl) {
                        list.add(C02489_WZ.YELLOW.toString() + (Object)((Object)C02489_WZ.BOLD) + (String)object);
                    }
                    list.add((Object)((Object)C02489_WZ.GRAY) + " - " + string3);
                    bl = true;
                }
            }
            if (c04083_ait.showNpcSell.isTrue() && ((C04375_aoT)object2).aSk() > 0.0f) {
                list.add((Object)((Object)C02489_WZ.YELLOW) + "" + (Object)((Object)C02489_WZ.BOLD) + "NPC Sell Price: " + (Object)((Object)C02489_WZ.GOLD) + (Object)((Object)C02489_WZ.BOLD) + C06431_C.format((float)n * ((C04375_aoT)object2).aSk()));
            }
        }
        if (list.size() > n4 && c04083_ait.itemStackPriceMode == N07880_a.KEYBIND && n3 > 1) {
            list.add(n4, c04083_ait.showItemStackPrice.matches() ? "" : "\u00a77[" + c04083_ait.showItemStackPrice.getName() + " show x" + n3 + "]");
        }
    }

    public Map<Integer, Pair<C02797_aCO, Integer>> n(String string, boolean bl) {
        if (this.bpd == null) {
            return null;
        }
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (!boQ.matcher(string2).matches()) {
            return null;
        }
        string2 = C02489_WZ.stripColorCodesIncludingInvalid(string);
        HashMap<Integer, Pair<C02797_aCO, Integer>> hashMap = new HashMap<Integer, Pair<C02797_aCO, Integer>>();
        for (Pair<Pattern, C02797_aCO> pair : this.bpd) {
            Matcher matcher = pair.getA().matcher(string2);
            while (matcher.find()) {
                int n = matcher.start("enchantName");
                int n2 = matcher.end();
                if (bl) {
                    n += C02489_WZ.countColorCodesUntilUnformattedCursor(string, n) * 2;
                    n2 += C02489_WZ.countColorCodesUntilUnformattedCursor(string, n2) * 2;
                }
                pair.getB().awr();
                hashMap.put(n, new Pair<C02797_aCO, Integer>(pair.getB(), n2));
            }
        }
        return hashMap;
    }

    public String F(String string, String string2) {
        return (Object)((Object)C02489_WZ.YELLOW) + "" + (Object)((Object)C02489_WZ.BOLD) + string + (Object)((Object)C02489_WZ.GOLD) + (Object)((Object)C02489_WZ.BOLD) + string2;
    }

    public void Z(List<String> list) {
        if (!this.aHh()) {
            return;
        }
        List<String> list2 = this.aa(list);
        if (list2.isEmpty()) {
            return;
        }
        C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().adx();
        for (String string : list2) {
            String[] stringArray = string.split(" ");
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < stringArray.length - 1; ++i) {
                stringBuilder.append(stringArray[i]).append(" ");
            }
            if (stringBuilder.toString().contains(" ")) {
                stringBuilder.deleteCharAt(stringBuilder.lastIndexOf(" "));
            }
            if (stringArray.length <= 1) continue;
            c02425_VO2.o(stringBuilder.toString().replace(' ', '_').toLowerCase(Locale.ROOT), C06993_bZ.mF(stringArray[stringArray.length - 1]));
        }
        c02425_VO.a("enchantments", c02425_VO2);
        c02425_VO3.a("ExtraAttributes", c02425_VO);
        C02444_Vh c02444_Vh = C05125_db.getInstance().fr().is1_14AndUp() ? C05125_db.minecraft.UX().a(C02382_UY.PLAYER_HEAD, 1, 3) : C05125_db.minecraft.UX().a(C02449_Vm.SKULL, 1, 3);
        c02444_Vh.e(c02425_VO3);
        C04083_ait.bhn.a(c02444_Vh, list);
    }

    private List<String> aa(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < list.size(); ++i) {
            String string = list.get(i);
            String string2 = string.replace("\u00a7r", "");
            if (!boO.matcher(string2).matches()) continue;
            String string3 = C02489_WZ.getTextWithoutFormattingCodes(string);
            int n = string3.indexOf(44);
            if (arrayList.isEmpty() && string3.endsWith(".")) continue;
            if (n < 0 || string3.length() <= n + 2) {
                arrayList.add(string3);
                continue;
            }
            do {
                arrayList.add(string3.substring(0, n));
            } while ((n = (string3 = string3.substring(n + 2)).indexOf(44)) != -1);
            arrayList.add(string3);
        }
        return arrayList;
    }

    public void a(List<String> list, int n, C02425_VO c02425_VO) {
        String string = c02425_VO.getString("power_ability_scroll");
        if (string == null) {
            return;
        }
        C04451_apq c04451_apq = null;
        for (C04451_apq c04451_apq2 : C04451_apq.values()) {
            if (!string.startsWith(c04451_apq2.name())) continue;
            c04451_apq = c04451_apq2;
            break;
        }
        if (c04451_apq == null) {
            return;
        }
        list.add(n++, (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "Power Scroll: " + (Object)((Object)c04451_apq.getColor()) + c04451_apq.getCharacter() + " " + c04451_apq.getName());
        list.add(n++, (Object)((Object)C02489_WZ.GRAY) + "- " + boT.get((Object)c04451_apq));
    }

    public void a(List<String> list, C02444_Vh c02444_Vh, C02425_VO c02425_VO) {
        HashMap<String, Pair<C04451_apq, Double>> hashMap = new HashMap<String, Pair<C04451_apq, Double>>();
        for (String object : c02425_VO.adz()) {
            C04451_apq c04451_apq;
            C04450_app c04450_app;
            for (C04452_apr c04452_apr : C04452_apr.values()) {
                if (!object.startsWith(c04452_apr.name()) || !object.endsWith("_gem")) continue;
                try {
                    c04450_app = C04450_app.valueOf(c02425_VO.getString(object.substring(0, object.length() - 4)));
                    c04451_apq = C04451_apq.valueOf(c02425_VO.getString(object));
                    this.a(c02444_Vh, hashMap, c04450_app, c04451_apq);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            }
            for (Enum enum_ : C04451_apq.values()) {
                if (!object.startsWith(enum_.name())) continue;
                try {
                    c04450_app = C04450_app.valueOf(c02425_VO.getString(object));
                    c04451_apq = C04451_apq.valueOf(object.split("_")[0]);
                    this.a(c02444_Vh, hashMap, c04450_app, c04451_apq);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            }
        }
        if (!hashMap.isEmpty()) {
            list.add((Object)((Object)C02489_WZ.DARK_AQUA) + "Gemstones:");
            for (Map.Entry entry : hashMap.entrySet()) {
                double d2 = (Double)((Pair)entry.getValue()).getB();
                list.add((Object)((Object)C02489_WZ.GRAY) + "- " + (String)entry.getKey() + ": " + (d2 == -1.0 ? "N/A" : C07015_bv.af(d2)) + ((C04451_apq)((Object)((Pair)entry.getValue()).getA())).getCharacter());
            }
        }
    }

    private void a(C02444_Vh c02444_Vh, Map<String, Pair<C04451_apq, Double>> map, C04450_app c04450_app, C04451_apq c04451_apq) {
        String string;
        Pair<C04451_apq, Double> pair;
        C04574_asG c04574_asG = C04574_asG.fromItem(c02444_Vh);
        double d2 = C04451_apq.getGemstoneStats(c04451_apq, c04450_app, c04574_asG);
        if (d2 > 0.0 && C04610_asq.ae(c02444_Vh)) {
            d2 /= 2.0;
        }
        if ((pair = map.get(string = (Object)((Object)c04451_apq.getColor()) + c04450_app.getName() + " " + c04451_apq.getName())) == null) {
            map.put(string, Pair.of(c04451_apq, d2));
        } else {
            map.put(string, Pair.of(c04451_apq, pair.getB() + d2));
        }
    }

    private boolean fi(boolean bl) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return !bl && c04083_ait.enableTerminalSolver.isTrue() && c04083_ait.terminalSolverHideTooltip.isTrue() && c04083_ait.aCL().aUL();
    }

    private boolean aHh() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.useCustomEnchantColors.isTrue() || c04083_ait.hideGreyEnchants.isTrue() || c04083_ait.organizeEnchantments.isTrue() || c04083_ait.replaceRomanNumerals.isTrue();
    }

    public static enum N07880_a {
        SINGLE,
        KEYBIND,
        STACK;

    }
}

