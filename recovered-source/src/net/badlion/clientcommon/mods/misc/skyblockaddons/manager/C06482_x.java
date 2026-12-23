/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04421_apM;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06483_y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06574_f;
import net.badlion.clientcommon.util.C06942_ab;
import org.joml.Vector3i;

public class C06482_x
extends C04054_aiQ {
    private static final Pattern bmI = Pattern.compile("\\[NPC] Puzzler: ([\u25b2\u25b6\u25bc\u25c0]+)");
    private static final Pattern bmJ = Pattern.compile("\\[NPC] Puzzler: \u270c\u2713");
    public static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    private static final List<Pattern> bmK = Arrays.asList(Pattern.compile(" \u263a You found a ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a Some ([a-zA-Z]+) Jerry was hiding, but you found it!"), Pattern.compile(" \u263a A wild ([a-zA-Z]+) Jerry spawned!"), Pattern.compile(" \u263a A ([a-zA-Z]+) Jerry appeared!"), Pattern.compile(" \u263a You located a hidden ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a There is a ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a You discovered a ([a-zA-Z]+) Jerry!"));
    private Vector3i bmL;
    @C04045_aiH
    private final C04170_aka.N05315_a bmM = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "PET DROP! Scatha").a((c04171_akb, matcher) -> {
        String string = c04171_akb.qE.ajr().split(" ")[2];
        C04574_asG c04574_asG = C04574_asG.getRarityColorFromString(string);
        C04054_aiQ.getSkyblockAddons().aCQ().c(c04574_asG);
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmN = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "HEART OF THE MOUNTAIN TIER ").a((c04171_akb, matcher) -> C04361_aoF.aRU().aRS().fE(false));
    @C04045_aiH
    private final C04170_aka.N05315_a bmO = new C04170_aka.N05315_a().aHX().b(Pattern.compile("((\\[(\u270c|[0-9]*)\\] )?([^\\w\\[\\]] )?|Party > |Guild > )*(\\[([a-zA-Z+])*\\] )?(?<name>\\w+)( \\[([a-zA-Z])*\\])?: x: (?<valueX>[\\+\\-0-9.]+), y: (?<valueY>[\\+\\-0-9.]+), z: (?<valueZ>[+\\-0-9.]+)( \\| (?<location>[\u23e3a-zA-Z \\[\\]!]*))?")).a((c04171_akb, matcher) -> {
        String string = matcher.group("location");
        C04054_aiQ.getSkyblockAddons().aDs().a(matcher.group("name"), Float.parseFloat(matcher.group("valueX")), Float.parseFloat(matcher.group("valueY")), Float.parseFloat(matcher.group("valueZ")), string);
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmP = new C04170_aka.N05315_a().aHX().b(Pattern.compile(" \u2620 (?<username>\\w+) (?<causeOfDeath>.+)\\.")).a((c04171_akb, matcher) -> {
        String string = matcher.group("causeOfDeath");
        if (!string.equals("reconnected")) {
            C02374_UQ c02374_UQ;
            String string2 = matcher.group("username");
            if (string2.equals("You")) {
                Map<String, Set<C04116_ajZ>> map;
                String string3;
                if (C04054_aiQ.getSkyblockAddons().preventMovementOnDeath.isTrue()) {
                    C05125_db.jI.cK();
                }
                if ((string3 = C04083_ait.bhB.getProfileName()) != null && (map = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().profileEnabledChallenges).containsKey(string3)) {
                    String string4;
                    Set<C04116_ajZ> set = map.get(string3);
                    if (set.contains((Object)C04116_ajZ.HARDCORE)) {
                        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("You died while hardcore mode was enabled. Your SkyblockAddons hardcore status has been removed.", new Object[0]), C02489_WZ.RED);
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        set.remove((Object)C04116_ajZ.HARDCORE);
                    } else if (set.contains((Object)C04116_ajZ.SOFTCORE) && !(string4 = matcher.group(1)).equals("fell into the void.") && !string4.equals("died.")) {
                        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("You died while softcore mode was enabled. Your SkyblockAddons softcore status has been removed.", new Object[0]), C02489_WZ.RED);
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        set.remove((Object)C04116_ajZ.SOFTCORE);
                    }
                }
                c02374_UQ = C05125_db.minecraft.UQ();
                C04083_ait.bhZ.gM(string);
                C04083_ait.bhE.aJB().ifPresent(c04246_alx -> c04246_alx.aKW().aLx());
            } else {
                c02374_UQ = C05125_db.minecraft.kA().eU(string2);
                C04083_ait.bhE.aJB().flatMap(c04246_alx -> c04246_alx.hE(string2)).ifPresent(C04199_alC::aLx);
            }
            if (c02374_UQ != null) {
                C04083_ait.bhE.a(c02374_UQ, string);
            }
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmQ = new C04170_aka.N05315_a().aHX().b(Pattern.compile("\\[NPC] Wizard: Oh my lovely crystal ball, mi so happy")).a((c04171_akb, matcher) -> C04054_aiQ.getSkyblockAddons().aCM().aTv());
    @C04045_aiH
    private final C04170_aka.N05315_a bmR = new C04170_aka.N05315_a().aHW().b(Pattern.compile("^(?:\u00a7r)?\u00a7eYou added a minute of rain!")).a((c04171_akb, matcher) -> {
        C06574_f c06574_f = C04054_aiQ.getSkyblockAddons().aCI();
        if (c06574_f.aTa() == -1L || c06574_f.aTa() < System.currentTimeMillis()) {
            c06574_f.ac(System.currentTimeMillis() + 60000L);
        } else {
            c06574_f.ac(c06574_f.aTa() + 60000L);
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmS = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH).ab(Arrays.asList("Warped to ", "Warped from ", "This Teleport Pad does not have a destination set!")).a(() -> C04054_aiQ.getSkyblockAddons().disableTeleportPadMessages.isTrue()).a((c04171_akb, matcher) -> null);
    @C04045_aiH
    private final C04170_aka.N05315_a bmT = new C04170_aka.N05315_a().aHX().ab(Arrays.asList("I feel like I can fly!", "What was in that soup?", "Hmm\u2026 tasty!", "Hmm... tasty!", "You can now fly for 2 minutes.", "Your flight has been extended for 2 extra minutes.", "You can now fly for 200 minutes.", "Your flight has been extended for 200 extra minutes.")).a(() -> C04054_aiQ.getSkyblockAddons().disableMagicalSoupMessages.isTrue()).a((c04171_akb, matcher) -> null);
    @C04045_aiH
    private final C04170_aka.N05315_a bmU = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "[Bazaar] Cancelled").b(Pattern.compile("\\[Bazaar] Cancelled! Refunded ((?<refund>[0-9.,]+) coins|(?<amount>[0-9,]+)x (?<item>.+)) from cancelling (Buy Order|Sell Offer)!")).a((c04171_akb, matcher) -> {
        String string = c04171_akb.bqA;
        double d2 = 0.0;
        int n = 0;
        String string2 = "";
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (string.endsWith("Buy Order!")) {
            d2 = Double.parseDouble(matcher.group("refund").replaceAll(",", ""));
            if (d2 >= 10000.0) {
                d2 = Math.round(d2);
            }
        } else if (string.endsWith("Sell Offer!")) {
            n = Integer.parseInt(matcher.group("amount"));
            string2 = matcher.group("item");
        }
        for (int i = 0; i < c04083_ait.aCA().aVj().size(); ++i) {
            C04421_apM.N05614_a n05614_a = c04083_ait.aCA().aVj().get(i);
            if (string.endsWith("Buy Order!") && n05614_a.aVp()) {
                if (BigDecimal.valueOf(d2 >= 10000.0 ? (double)Math.round(n05614_a.aVn()) : n05614_a.aVn()).compareTo(BigDecimal.valueOf(d2)) != 0) continue;
                c04083_ait.aCA().aVj().remove(i);
                break;
            }
            if (!string.endsWith("Sell Offer!") || n05614_a.aVp() || !n05614_a.getProduct().equalsIgnoreCase(string2) || n05614_a.aVo() != n) continue;
            c04083_ait.aCA().aVj().remove(i);
            break;
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmV = new C04170_aka.N05315_a().aHW().b(Pattern.compile("(?:\u00a7r)?\u00a76\u00a7lRARE DROP! \u00a7r\u00a75Summoning Eye\u00a7r")).a((c04171_akb, matcher) -> {
        UUID uUID;
        PersistentValuesManager.a a2;
        PersistentValuesManager.b b2;
        if (C04054_aiQ.getSkyblockAddons().alertSummoningEye.isTrue()) {
            C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
            C04083_ait.bhb.a(C06479_u.N07948_a.SUMMONING_EYE_ALERT, System.currentTimeMillis());
        }
        if ((b2 = (a2 = C04083_ait.bhr.aFf()).z(uUID = C05125_db.getInstance().getActiveModProfile().getModProfileInfo().anI())) == null) {
            if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                a2.kills = 0;
                a2.totalKills = 0;
                a2.summoningEyeCount = 0;
            } else {
                b2 = new PersistentValuesManager.b();
            }
            a2.a(b2);
        }
        ++b2.summoningEyeCount;
        C04083_ait.bhr.save();
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmW = new C04170_aka.N05315_a().aHW().b(Pattern.compile("(?:\u00a7r)?\u00a7aA special \u00a7r\u00a75Zealot \u00a7r\u00a7ahas spawned nearby!\u00a7r")).a((c04171_akb, matcher) -> {
        UUID uUID;
        PersistentValuesManager.a a2;
        PersistentValuesManager.b b2;
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (c04083_ait.alertSpecialZealot.isTrue()) {
            C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
            C04083_ait.bhb.a(C06479_u.N07948_a.SPECIAL_ZEALOT_ALERT, System.currentTimeMillis());
        }
        if ((b2 = (a2 = C04083_ait.bhr.aFf()).z(uUID = C05125_db.getInstance().getActiveModProfile().getModProfileInfo().anI())) == null) {
            if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                a2.kills = 0;
                a2.totalKills = 0;
                a2.summoningEyeCount = 0;
            } else {
                b2 = new PersistentValuesManager.b();
            }
            a2.a(b2);
        }
        int n = b2.kills;
        b2.totalKills += n;
        b2.kills = -1;
        C04083_ait.bhr.save();
        if (c04083_ait.zealotCounter.isTrue()) {
            C02555_Xm c02555_Xm = C06942_ab.a(" (" + n + ")", C02489_WZ.GRAY);
            c04171_akb.qE.s(c02555_Xm);
            return c04171_akb.qE;
        }
        return null;
    });

    public C02555_Xm b(C02555_Xm c02555_Xm, int n) {
        String string = c02555_Xm.ajr();
        String string2 = c02555_Xm.ajp();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (n == 0) {
            String string3 = C02489_WZ.getTextWithoutFormattingCodes(string);
            C06483_y.gW(string2);
            if (c04083_ait.isEnabled()) {
                if (c04083_ait.jerrySpawnAlert.isTrue() || c04083_ait.jerrySpawnTracker.isTrue() || c04083_ait.jerrySpawnCooldown.isTrue()) {
                    block18: for (Pattern object2 : bmK) {
                        C06479_u.N07948_a n4;
                        Matcher n2 = object2.matcher(string3);
                        if (!n2.matches()) continue;
                        String n3 = n2.group(1);
                        PersistentValuesManager.a a2 = C04083_ait.bhr.aFf();
                        switch (n3.toLowerCase(Locale.ROOT)) {
                            case "green": {
                                if (c04083_ait.jerrySpawnTracker.isTrue()) {
                                    ++a2.greenJerryBoxes;
                                }
                                n4 = C06479_u.N07948_a.GREEN_JERRY_SPAWN;
                                break;
                            }
                            case "blue": {
                                if (c04083_ait.jerrySpawnTracker.isTrue()) {
                                    ++a2.blueJerryBoxes;
                                }
                                n4 = C06479_u.N07948_a.BLUE_JERRY_SPAWN;
                                break;
                            }
                            case "purple": {
                                if (c04083_ait.jerrySpawnTracker.isTrue()) {
                                    ++a2.purpleJerryBoxes;
                                }
                                n4 = C06479_u.N07948_a.PURPLE_JERRY_SPAWN;
                                break;
                            }
                            case "golden": {
                                if (c04083_ait.jerrySpawnTracker.isTrue()) {
                                    ++a2.goldenJerryBoxes;
                                }
                                n4 = C06479_u.N07948_a.GOLDEN_JERRY_SPAWN;
                                break;
                            }
                            default: {
                                break block18;
                            }
                        }
                        long l = System.currentTimeMillis();
                        if (c04083_ait.jerrySpawnAlert.isTrue()) {
                            C04083_ait.bhb.a(n4, l);
                        }
                        if (c04083_ait.jerrySpawnCooldown.isTrue()) {
                            a2.lastJerryBoxTime = l;
                        }
                        if (!c04083_ait.jerrySpawnTracker.isTrue() && !c04083_ait.jerrySpawnCooldown.isTrue()) break;
                        C04083_ait.bhr.save();
                        break;
                    }
                }
                if (C04617_asx.getCurrentLocation() == C04617_asx.DWARVEN_MINES && c04083_ait.puzzlerSolver.isTrue() && string3.startsWith("[NPC] Puzzler:")) {
                    Object object = bmI.matcher(string3);
                    if (((Matcher)object).matches()) {
                        String string4 = ((Matcher)object).group(1);
                        int n2 = 181;
                        int n3 = 195;
                        int n4 = 135;
                        block19: for (Object object2 : (PersistentValuesManager.a)string4.toCharArray()) {
                            switch (object2) {
                                case 9650: {
                                    ++n4;
                                    continue block19;
                                }
                                case 9654: {
                                    --n2;
                                    continue block19;
                                }
                                case 9660: {
                                    --n4;
                                    continue block19;
                                }
                                case 9664: {
                                    ++n2;
                                }
                            }
                        }
                        this.bmL = new Vector3i(n2, n3, n4);
                    } else {
                        object = bmJ.matcher(string3);
                        if (((Matcher)object).matches()) {
                            this.bmL = null;
                        }
                    }
                }
            }
        }
        return c02555_Xm;
    }

    public Vector3i aFN() {
        return this.bmL;
    }
}

