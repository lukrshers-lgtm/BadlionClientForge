/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06994_ba;
import net.badlion.clientcommon.util.C06995_bb;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03207_aKA {
    private static final Logger LOGGER = LogManager.getLogger(C03207_aKA.class);
    private static final Pattern cKV = Pattern.compile("[A-Za-z]+:(?<listContents>\\[(?:0:(?<startDelimiter>.))?[^]].*?(?<endDelimiter>.)?])[,}]");
    private static final Pattern cKW = Pattern.compile("Name:\"(?<name>.*?)\"");
    private static final Map<Integer, String> cKX;

    public static void b(C02426_VP c02426_VP) {
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            return;
        }
        int n = c02426_VP.adB();
        for (int i = 0; i < n; ++i) {
            String string;
            int n2;
            C02425_VO c02425_VO = c02426_VP.cY(i);
            int n3 = n2 = c02425_VO.ej("id") ? (int)c02425_VO.getShort("id") : -1;
            if (n2 == -1 || (string = cKX.get(n2)) == null) continue;
            c02425_VO.eo("id");
            c02425_VO.setString("id", string);
        }
    }

    public static String mO(String string) {
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            Matcher matcher;
            if ((string = C03207_aKA.mP(string)).contains("ench:[]")) {
                string = C05125_db.getInstance().fr().is1_14AndUp() ? string.replace("ench:[]", "Enchantments:[{lvl:1s,id:\"minecraft:protection\"}]") : string.replace("ench:[]", "ench:[{lvl:1s,id:\"minecraft:protection\"}]");
            }
            if (string.contains("HideFlags:254")) {
                string = string.replace("HideFlags:254", "HideFlags:99");
            }
            if (C05125_db.getInstance().fr().is1_14AndUp() && !C05125_db.getInstance().fr().is1_20_6AndUp() && (matcher = cKW.matcher(string)).find()) {
                String string2 = matcher.group("name");
                string = string.replace(matcher.group(), "Name:" + C06942_ab.mr(string2).ajB() + "");
            }
        }
        return string;
    }

    private static String mP(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        ArrayDeque<Boolean> arrayDeque = new ArrayDeque<Boolean>();
        boolean bl = false;
        char c2 = '\n';
        boolean bl2 = false;
        boolean bl3 = false;
        ArrayList<Character> arrayList = new ArrayList<Character>();
        for (char c3 : string.toCharArray()) {
            if (bl) {
                if (!bl2 && c3 == '\"') {
                    bl = false;
                }
            } else {
                switch (c3) {
                    case '\"': {
                        bl = true;
                        break;
                    }
                    case '{': {
                        arrayDeque.push(false);
                        break;
                    }
                    case '[': {
                        arrayDeque.push(true);
                        break;
                    }
                    case ']': {
                        if (!arrayList.isEmpty()) {
                            Iterator iterator = arrayList.iterator();
                            while (iterator.hasNext()) {
                                char c4 = ((Character)iterator.next()).charValue();
                                stringBuilder.append(c4);
                            }
                            arrayList.clear();
                        }
                        bl3 = false;
                        arrayDeque.pop();
                        break;
                    }
                    case '}': {
                        arrayDeque.pop();
                    }
                }
                if (arrayDeque.peek() != null && ((Boolean)arrayDeque.peek()).booleanValue() && (c2 == '[' || c2 == ',')) {
                    bl3 = true;
                }
            }
            bl2 = !bl2 && c3 == '\\';
            c2 = c3;
            if (bl3) {
                if (Character.isDigit(c3)) {
                    arrayList.add(Character.valueOf(c3));
                    continue;
                }
                if (c3 == ':') {
                    bl3 = false;
                    arrayList.clear();
                    continue;
                }
                if (c3 == ',') {
                    arrayList.clear();
                }
            }
            stringBuilder.append(c3);
        }
        return stringBuilder.toString();
    }

    private static List<String> c(String string, String[] stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        Pattern pattern = Pattern.compile(String.format(Locale.ROOT, ":\\%s(?<tagListEntry>.*?)\\%s[,\\]]", stringArray[0], stringArray[1]));
        Matcher matcher = pattern.matcher(string);
        while (matcher.find()) {
            arrayList.add(matcher.group("tagListEntry"));
        }
        return arrayList;
    }

    private static String a(List<String> list, String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder("[");
        if (!list.isEmpty() && stringArray[0] != null && stringArray[1] != null) {
            for (String string : list) {
                stringBuilder.append(stringArray[0]);
                stringBuilder.append(string);
                stringBuilder.append(stringArray[1]);
                stringBuilder.append(",");
            }
            stringBuilder.setLength(stringBuilder.length() - 1);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public static C02444_Vh k(String string, int n, int n2) {
        string = string.replace("minecraft:", "");
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            boolean bl = true;
            int n3 = -1;
            try {
                n3 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                bl = false;
            }
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                String string2 = bl && n3 != -1 ? C06994_ba.idToNewName(n3, n) : C06994_ba.oldNameToNewName(string, n);
                if (string2 == null) {
                    string2 = string;
                }
                if ("potion".equals(string) || "373".equals(string)) {
                    if (n > 16000) {
                        string2 = "splash_potion";
                    }
                    C06995_bb c06995_bb = C06995_bb.fromDamage(n);
                    C02444_Vh c02444_Vh = C05125_db.minecraft.UX().c(string2, n2, n);
                    C02425_VO c02425_VO = C05125_db.jd.abP();
                    c02425_VO.setString("Potion", c06995_bb.toString().toLowerCase(Locale.ROOT));
                    if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
                        c02425_VO.setString("id", "minecraft:potion");
                    }
                    c02444_Vh.e(c02425_VO);
                    return c02444_Vh;
                }
                return C05125_db.minecraft.UX().c(string2, n2, n);
            }
            if (C05125_db.getInstance().fr().is1_12AndUp()) {
                String string3 = string;
                if ("potion".equals(string) || "373".equals(string)) {
                    if (n > 16000) {
                        string3 = "splash_potion";
                    }
                    C06995_bb c06995_bb = C06995_bb.fromDamage(n);
                    n = 0;
                    C02444_Vh c02444_Vh = C05125_db.minecraft.UX().c(string3, n2, n);
                    C02425_VO c02425_VO = C05125_db.jd.abP();
                    c02425_VO.setString("Potion", c06995_bb.toString().toLowerCase(Locale.ROOT));
                    c02444_Vh.e(c02425_VO);
                    return c02444_Vh;
                }
                return C05125_db.minecraft.UX().c(string3, n2, n);
            }
        }
        return C05125_db.minecraft.UX().c(string, n2, n);
    }

    public static void x(C02425_VO c02425_VO) {
        short s = c02425_VO.getShort("id");
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                String string;
                int n = 0;
                if (c02425_VO.ej("Damage")) {
                    n = c02425_VO.getShort("Damage");
                }
                if ((string = C06994_ba.idToNewName(s, n)) != null) {
                    c02425_VO.setString("id", string);
                }
                if (s == 373) {
                    if (n > 16000) {
                        c02425_VO.setString("id", "splash_potion");
                    }
                    C06995_bb c06995_bb = C06995_bb.fromDamage(n);
                    c02425_VO.en("tag").setString("Potion", c06995_bb.toString().toLowerCase(Locale.ROOT));
                }
            } else if (C05125_db.getInstance().fr().is1_12AndUp()) {
                String string = C05125_db.minecraft.UX().cN(s);
                c02425_VO.setString("id", string);
                if (s == 373) {
                    int n = c02425_VO.ek("Damage");
                    if (n > 16000) {
                        c02425_VO.setString("id", "splash_potion");
                    }
                    c02425_VO.o("Damage", 0);
                    C06995_bb c06995_bb = C06995_bb.fromDamage(n);
                    c02425_VO.en("tag").setString("Potion", c06995_bb.toString().toLowerCase(Locale.ROOT));
                }
            }
        }
    }

    public static void ay(C02444_Vh c02444_Vh) {
        if (c02444_Vh.aaN() && c02444_Vh.aaO().ej("SkullOwner")) {
            C02425_VO c02425_VO = c02444_Vh.aaO().en("SkullOwner");
            c02425_VO.setString("Name", "Biscut");
        }
    }

    static {
        Map<Integer, String> map = cKX = new HashMap<Integer, String>();
        map.put(0, "minecraft:protection");
        map.put(1, "minecraft:fire_protection");
        map.put(2, "minecraft:feather_falling");
        map.put(3, "minecraft:blast_protection");
        map.put(4, "minecraft:projectile_protection");
        map.put(5, "minecraft:respiration");
        map.put(6, "minecraft:aqua_affinity");
        map.put(7, "minecraft:thorns");
        map.put(8, "minecraft:depth_strider");
        map.put(9, "minecraft:frost_walker");
        map.put(10, "minecraft:binding_curse");
        map.put(16, "minecraft:sharpness");
        map.put(17, "minecraft:smite");
        map.put(18, "minecraft:bane_of_arthropods");
        map.put(19, "minecraft:knockback");
        map.put(20, "minecraft:fire_aspect");
        map.put(21, "minecraft:looting");
        map.put(22, "minecraft:sweeping");
        map.put(32, "minecraft:efficiency");
        map.put(33, "minecraft:silk_touch");
        map.put(34, "minecraft:unbreaking");
        map.put(35, "minecraft:fortune");
        map.put(48, "minecraft:power");
        map.put(49, "minecraft:punch");
        map.put(50, "minecraft:flame");
        map.put(51, "minecraft:infinity");
        map.put(61, "minecraft:luck_of_the_sea");
        map.put(62, "minecraft:lure");
        map.put(65, "minecraft:loyalty");
        map.put(66, "minecraft:impaling");
        map.put(67, "minecraft:riptide");
        map.put(68, "minecraft:channeling");
        map.put(70, "minecraft:mending");
        map.put(71, "minecraft:vanishing_curse");
    }
}

