/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.text.WordUtils
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04251_amB;
import net.badlion.a.C04252_amC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06930_aP;
import org.apache.commons.lang3.text.WordUtils;

public class C06458_l
extends C04054_aiQ {
    private static final List<String> bkC = Collections.unmodifiableList(Arrays.asList("smite", "bane of arthropods", "knockback", "fire aspect", "venomous", "thorns", "growth", "protection", "depth strider", "respiration", "aqua affinity", "lure", "caster", "luck of the sea", "blessing", "angler", "frail", "magnet", "spiked hook", "dragon hunter", "power", "snipe", "piercing", "aiming", "infinite quiver", "sharpness", "critical", "first strike", "giant killer", "execute", "lethality", "ender slayer", "cubism", "impaling", "vampirism", "life steal", "looting", "luck", "scavenger", "experience", "cleave", "thunderlord", "punch", "flame", "telekinesis"));
    private static final Pattern bkD = Pattern.compile(" \\* (?<enchantment>[A-Za-z0-9 ]*)");
    private final List<C04251_amB> bkE;
    private List<String> bkF = new LinkedList<String>();
    private List<String> bkG = new LinkedList<String>();
    private C04251_amB bkH;
    private String bkI;
    private String bkJ;
    @C04045_aiH
    private final C04170_aka.N05315_a bkK = new C04170_aka.N05315_a().aHX().b(Pattern.compile("You applied the (?<reforge>\\w+) reforge to (?:\\d+) accessories in your Accessory Bag!")).a(() -> C04054_aiQ.getSkyblockAddons().showEnchantmentsReforges.isTrue()).a((c04171_akb, matcher) -> {
        this.bkI = matcher.group("reforge");
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bkL = new C04170_aka.N05315_a().aHX().b(Pattern.compile("You selected the (?<power>\\w+) power for your Accessory Bag!")).a((c04171_akb, matcher) -> {
        this.bkJ = matcher.group("power");
        C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDw().aUe();
    });

    public C06458_l() {
        this.bkE = new LinkedList<C04251_amB>();
    }

    public void a(String string, int n, int n2, int n3, C02444_Vh c02444_Vh) {
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.isEnabled() && c04083_ait.showEnchantmentsReforges.isTrue()) {
            Object object;
            List<String> list;
            float f2 = 0.8f;
            if (c02444_Vh != null && c02444_Vh.aaH()) {
                int n4;
                if (c02444_Vh.getDisplayName().startsWith((Object)((Object)C02489_WZ.GREEN) + "Enchant Item")) {
                    Matcher matcher;
                    list = c02444_Vh.dB(false);
                    if (list.size() > 2 && (matcher = bkD.matcher(C02489_WZ.getTextWithoutFormattingCodes((String)(object = (String)list.get(2))))).matches()) {
                        String string2 = matcher.group("enchantment");
                        n4 = C02489_WZ.YELLOW.getColor();
                        if (!this.bkF.isEmpty() && this.gH(string2)) {
                            n4 = C02489_WZ.RED.getColor();
                        }
                        boolean bl = false;
                        boolean bl2 = false;
                        int n5 = C05125_db.minecraft.UP().cq(string2);
                        float f3 = 23.0f;
                        if (n3 == 29) {
                            f3 = 38.0f;
                            if (n5 > 50) {
                                bl = true;
                            }
                        } else if (n3 == 33) {
                            f3 = 38.0f;
                            if (n5 > 50) {
                                bl2 = true;
                            }
                        }
                        float f4 = ((float)n2 + f3) / f2;
                        float f5 = bl ? (float)(n + 32 - 2) / f2 - (float)n5 : (bl2 ? (float)(n - 16 + 2) / f2 : (float)(n + 8) / f2 - (float)n5 / 2.0f);
                        this.bkE.add(new C04251_amB(f5, f4, string2, n4));
                    }
                } else if (n3 == 13) {
                    list = null;
                    if (C04252_amC.getCurrentInventoryType() == C04252_amC.BASIC_REFORGING) {
                        list = this.G(c02444_Vh);
                    } else if (C04252_amC.getCurrentInventoryType() == C04252_amC.BASIC_ACCESSORY_BAG_REFORGING) {
                        list = C04083_ait.bhk.aEL();
                    }
                    if (list != null) {
                        int n6 = C02489_WZ.YELLOW.getColor();
                        if (this.bkF.size() > 0 && this.gH((String)((Object)list))) {
                            n6 = C02489_WZ.RED.getColor();
                        }
                        int n7 = C05125_db.minecraft.UP().cq((String)((Object)list));
                        float f6 = (float)(n - 28) - (float)n7 / 2.0f;
                        n4 = n2 + 22;
                        this.bkH = new C04251_amB(f6, n4, (String)((Object)list), n6);
                    }
                }
            }
            if (n3 == 53) {
                C05125_db.iW.aet();
                C05125_db.iW.adX();
                C05125_db.iW.adY();
                C05125_db.iW.aeb();
                if (this.bkH != null) {
                    C06458_l.D(this.bkH.getX(), this.bkH.getY(), C05125_db.minecraft.UP().cq(this.bkH.aNj()), 8.0f);
                    C05125_db.minecraft.UP().c(this.bkH.aNj(), this.bkH.getX(), this.bkH.getY(), this.bkH.getColor(), true);
                    this.bkH = null;
                }
                C05125_db.iW.r(f2, f2, 1.0f);
                list = this.bkE.iterator();
                while (list.hasNext()) {
                    object = (C04251_amB)list.next();
                    C06458_l.D(((C04251_amB)object).getX(), ((C04251_amB)object).getY(), C05125_db.minecraft.UP().cq(((C04251_amB)object).aNj()), 8.0f);
                    C05125_db.minecraft.UP().c(((C04251_amB)object).aNj(), ((C04251_amB)object).getX(), ((C04251_amB)object).getY(), ((C04251_amB)object).getColor(), true);
                    list.remove();
                }
                C05125_db.iW.adW();
                C05125_db.iW.adZ();
                C05125_db.iW.aeu();
            }
        }
    }

    private static void D(float f2, float f3, float f4, float f5) {
        int n = -267386864;
        C06930_aP.c(f2 - 3.0f, f3 - 4.0f, f2 + f4 + 3.0f, f3 - 3.0f, n);
        C06930_aP.c(f2 - 3.0f, f3 + f5 + 3.0f, f2 + f4 + 3.0f, f3 + f5 + 4.0f, n);
        C06930_aP.c(f2 - 3.0f, f3 - 3.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f, n);
        C06930_aP.c(f2 - 4.0f, f3 - 3.0f, f2 - 3.0f, f3 + f5 + 3.0f, n);
        C06930_aP.c(f2 + f4 + 3.0f, f3 - 3.0f, f2 + f4 + 4.0f, f3 + f5 + 3.0f, n);
        int n2 = 0x505000FF;
        C06930_aP.c(f2 - 3.0f, f3 - 3.0f + 1.0f, f2 - 3.0f + 1.0f, f3 + f5 + 3.0f - 1.0f, n2);
        C06930_aP.c(f2 + f4 + 2.0f, f3 - 3.0f + 1.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f - 1.0f, n2);
        C06930_aP.c(f2 - 3.0f, f3 - 3.0f, f2 + f4 + 3.0f, f3 - 3.0f + 1.0f, n2);
        C06930_aP.c(f2 - 3.0f, f3 + f5 + 2.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f, n2);
    }

    public boolean gH(String string) {
        string = string.toLowerCase(Locale.ROOT);
        for (String string2 : this.bkF) {
            if ((string2 = string2.trim().toLowerCase(Locale.ROOT)).equals("") || !string.contains(string2)) continue;
            boolean bl = false;
            for (String string3 : this.bkG) {
                if ((string3 = string3.trim().toLowerCase(Locale.ROOT)).equals("") || !string.contains(string3)) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            return true;
        }
        return false;
    }

    public String G(C02444_Vh c02444_Vh) {
        C02425_VO c02425_VO;
        Optional<C02425_VO> optional;
        if (c02444_Vh.aaN() && (optional = c02444_Vh.aaP()).isPresent() && (c02425_VO = optional.get()).ej("modifier")) {
            String string = WordUtils.capitalizeFully((String)c02425_VO.getString("modifier"));
            string = string.replace("_sword", "");
            string = string.replace("_bow", "");
            return string;
        }
        return null;
    }

    void Q(List<String> list) {
        TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();
        for (int i = 0; i < list.size(); ++i) {
            int n;
            int n2 = list.get(i).lastIndexOf(32);
            if (n2 < 0) {
                n2 = list.get(i).length();
            }
            if ((n = bkC.indexOf(list.get(i).substring(0, n2).toLowerCase(Locale.US))) < 0) {
                n = 100 + i;
            }
            treeMap.put(n, list.get(i));
        }
        list.clear();
        list.addAll(treeMap.values());
    }

    public List<String> aEJ() {
        return this.bkF;
    }

    public void R(List<String> list) {
        this.bkF = list;
    }

    public List<String> aEK() {
        return this.bkG;
    }

    public void S(List<String> list) {
        this.bkG = list;
    }

    public String aEL() {
        return this.bkI;
    }

    public String aEM() {
        return this.bkJ;
    }

    public void gI(String string) {
        this.bkJ = string;
    }
}

