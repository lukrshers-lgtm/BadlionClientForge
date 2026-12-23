/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04414_apF;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07038_cm;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C06443_a
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06443_a.class);
    private static final Pattern bji = Pattern.compile("\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<current>[0-9.,]+)/(?<total>[0-9.,]+(k|M)?)\\))");
    private static final Pattern bjj = Pattern.compile("\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<currentPercent>[0-9.,%]+))\\)");
    private static final Pattern bjk = Pattern.compile(".*?(-0*[1-9]\\d{0,2}).*");
    private static final Pattern bjl = Pattern.compile(".*?(-0*[1-9]\\d{0,2} Mana \\(Soulcry\\)).*");
    private static final Vector3i[] bjm = new Vector3i[]{new Vector3i(-7, 26, -2), new Vector3i(-15, 26, 31), new Vector3i(-17, 26, 19), new Vector3i(47, 25, 33), new Vector3i(36, 26, 45), new Vector3i(48, 27, 45), new Vector3i(45, 27, -13), new Vector3i(-38, 26, 21), new Vector3i(42, 26, 27), new Vector3i(29, 27, -7), new Vector3i(22, 26, -15), new Vector3i(-7, 27, -26), new Vector3i(-2, 26, -6), new Vector3i(43, 27, -21), new Vector3i(10, 26, -11), new Vector3i(17, 26, 49), new Vector3i(19, 26, -17), new Vector3i(-35, 27, 35), new Vector3i(25, 27, 5), new Vector3i(-37, 24, 46), new Vector3i(-24, 26, 49), new Vector3i(-7, 26, 48), new Vector3i(-14, 27, -24), new Vector3i(-18, 27, 44), new Vector3i(-1, 26, -23), new Vector3i(41, 25, -37), new Vector3i(19, 26, -38), new Vector3i(-7, 27, 27), new Vector3i(42, 26, 19), new Vector3i(42, 26, 19), new Vector3i(-33, 27, 31), new Vector3i(6, 27, 25), new Vector3i(-2, 26, -17), new Vector3i(-15, 27, 5), new Vector3i(-20, 27, -12), new Vector3i(-25, 26, 30), new Vector3i(28, 27, -35), new Vector3i(-19, 27, -22), new Vector3i(4, 26, -15), new Vector3i(36, 26, 17)};
    private transient Vector3i bjn = null;
    private C04083_ait skyblockAddons;
    private final Set<Vector3i> bjo = new HashSet<Vector3i>();
    private final Set<Vector3d> bjp = new HashSet<Vector3d>();
    private Vector3d bjq = null;
    private double bjr = 0.0;
    private int bjs = 0;
    private transient long bjt;
    private transient int bju;
    @C04045_aiH
    public final C04170_aka.N05315_a bjv = new C04170_aka.N05315_a().aHY().aHV().aHX().a(C04175_akf.STARTS_WITH, "You found").a(() -> {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.minesOfDivanMetalDetectorHelper.isTrue();
    }).a((C04171_akb c04171_akb, Matcher matcher) -> C04083_ait.bhu.aEh());
    @C04045_aiH
    public final C04170_aka.N05315_a bjw = new C04170_aka.N05315_a().aHY().aHV().aHZ().a((C04171_akb c04171_akb, Matcher matcher) -> {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        String string = c04171_akb.qE.ajp();
        String string2 = C04083_ait.bhu.gz(string);
        if (C04617_asx.isInDungeon()) {
            C04083_ait.bhE.hy(string2);
            if (c04083_ait.showDungeonSecretDisplay.isTrue()) {
                string2 = C04083_ait.bhE.hx(string2);
            }
        }
        C04083_ait.bhi.jW(string2);
        return C06942_ab.mp(string2);
    });

    @C04045_aiH
    public void a(C05244_fo c05244_fo) {
        if (c05244_fo.kw().lb()) {
            C04083_ait.bhu.aEh();
        }
    }

    private String gz(String string) {
        this.skyblockAddons = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (this.bju > 0) {
            --this.bju;
        }
        String[] stringArray = string.split(" {2,}");
        LinkedList<String> linkedList = new LinkedList<String>();
        C04083_ait.bhf.ff(true);
        C04083_ait.bhf.fl(-1);
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (string.contains("\u2764") && !string.contains("\u2748") && !bjk.matcher(string2).matches()) {
            C04083_ait.bhf.fk(this.bjs);
        }
        if ((this.skyblockAddons.showVoidgloomInfo.isTrue() || this.skyblockAddons.enableFerocityIndicator.isTrue()) && bjl.matcher(string2).matches()) {
            C04083_ait.bhp.x("SOUL_CRY", 4);
        }
        for (String string3 : stringArray) {
            try {
                String string4 = this.gA(string3);
                if (string4 == null) continue;
                linkedList.add(string4);
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
                linkedList.add(string3);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string5 : linkedList) {
            stringBuilder.append(string5);
            if (Objects.equals(string5, linkedList.get(linkedList.size() - 1))) continue;
            stringBuilder.append(C04569_asB.repeat(" ", 5));
        }
        return stringBuilder.toString();
    }

    private String gA(String string) {
        String string2 = C04569_asB.kb(C02489_WZ.getTextWithoutFormattingCodes(string)).trim();
        String[] stringArray = string2.split("/");
        if (string.contains("\u2764")) {
            return this.a(string, stringArray);
        }
        if (string.contains("\u2748")) {
            return this.E(string, string2);
        }
        if (string.contains("\u270e")) {
            return this.b(string, stringArray);
        }
        if (bjk.matcher(string).matches()) {
            return string;
        }
        if (string.contains("(")) {
            return this.gB(string);
        }
        if (string.contains("\u24c4") || string.contains("\u24e9")) {
            return this.gC(string);
        }
        if (string.contains("TREASURE:")) {
            return this.gD(string);
        }
        if (string.contains("\u0444")) {
            boolean bl = this.skyblockAddons.enableRiftTimerBar.isTrue() || this.skyblockAddons.enableRiftTimerText.isTrue();
            return bl ? "" : string;
        }
        return string;
    }

    private String a(String string, String[] stringArray) {
        int n;
        int n2;
        boolean bl = this.skyblockAddons.isEnabled() && (this.skyblockAddons.showHealthBar.isTrue() || this.skyblockAddons.showHealthText.isTrue());
        String string2 = string;
        if (string.startsWith("\u00a76")) {
            string = string.substring(2);
        }
        if (string.contains("+")) {
            String[] stringArray2 = string.split("\\+");
            String[] stringArray3 = C04569_asB.kb(stringArray2[0]).split("/");
            n2 = Integer.parseInt(stringArray3[0]);
            n = Integer.parseInt(stringArray3[1]);
            if (bl) {
                string2 = "\u00a7c+" + stringArray2[1];
            }
        } else {
            n2 = Integer.parseInt(stringArray[0]);
            n = Integer.parseInt(stringArray[1]);
            if (bl) {
                string2 = null;
            }
        }
        C04083_ait.bhf.fj(n2);
        C04083_ait.bhf.fi(n);
        return string2;
    }

    private String b(String string, String[] stringArray) {
        String[] stringArray2 = stringArray[1].split(" ");
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray2[0]);
        C04083_ait.bhf.fg(n);
        C04083_ait.bhf.fh(n2);
        C04083_ait.bhf.ff(false);
        if (this.skyblockAddons.isEnabled() && (this.skyblockAddons.showManaBar.isTrue() || this.skyblockAddons.showManaText.isTrue())) {
            int n3;
            if (stringArray2.length > 1 && (n3 = string.indexOf(stringArray2[1]) - 2) >= 0) {
                return string.substring(n3);
            }
            return null;
        }
        return string;
    }

    private String E(String string, String string2) {
        int n;
        this.bjs = n = Integer.parseInt(string2);
        C04083_ait.bhf.fk(n);
        if (this.skyblockAddons.isEnabled() && (this.skyblockAddons.showDefenceText.isTrue() || this.skyblockAddons.showDefencePercentage.isTrue())) {
            return null;
        }
        return string;
    }

    private String gB(String string) {
        Matcher matcher = bji.matcher(C02489_WZ.getTextWithoutFormattingCodes(string));
        Matcher matcher2 = bjj.matcher(C02489_WZ.getTextWithoutFormattingCodes(string));
        C04414_apF c04414_apF = this.skyblockAddons.aDD();
        StringBuilder stringBuilder = new StringBuilder();
        if (matcher.matches()) {
            boolean bl;
            if (this.skyblockAddons.showSkillXPGained.isTrue()) {
                stringBuilder.append("+").append(matcher.group("gained"));
            }
            String string2 = matcher.group("skillName");
            double d2 = Double.parseDouble(matcher.group("gained").replaceAll(",", ""));
            double d3 = Double.parseDouble(matcher.group("current").replaceAll(",", ""));
            C04115_ajY c04115_ajY = C04115_ajY.getFromString(string2);
            if (c04115_ajY == null) {
                return string;
            }
            c04414_apF.iY(stringBuilder.toString());
            String string3 = matcher.group("total").replaceAll(",", "");
            String string4 = string3.substring(string3.length() - 1).toLowerCase(Locale.ROOT);
            boolean bl2 = false;
            if (string3.contains(".")) {
                bl2 = true;
                string3 = string3.replace(".", "");
            }
            switch (string4) {
                case "k": {
                    string3 = string3.replace(string4, "00" + (bl2 ? "" : "0"));
                    break;
                }
                case "m": {
                    string3 = string3.replace(string4, "00000" + (bl2 ? "" : "0"));
                }
            }
            int n = Integer.parseInt(string3);
            int n2 = C04602_asi.ao(n);
            if (n == 0) {
                n2 = C04083_ait.bhg.g(c04115_ajY).getLevel();
                n2 = Math.max(n2, c04115_ajY.getDefaultLevelCap());
            }
            int n3 = (int)Math.ceil(((double)n - d3) / d2);
            boolean bl3 = bl = n == 0;
            if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
                String string5 = bl ? "100%" : C07038_cm.O(d3 / (double)n * 100.0);
                stringBuilder.append(" ").append(string5).append("%");
            } else {
                stringBuilder.append(" ").append(matcher.group("progress"));
            }
            if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && !bl) {
                stringBuilder.append(" - ").append(C01883_LC.b("{0} Left", n3));
            }
            if (this.bju == 0) {
                C04083_ait.bhg.g(c04115_ajY).b(d2, C04602_asi.N05846_c.ACTIONBAR);
                this.bju = 3;
            }
            double d4 = C04602_asi.gM(n2);
            C04083_ait.bhg.g(c04115_ajY).a(d4 + d3, C04602_asi.N05846_c.ACTIONBAR);
            if (c04414_apF.isEnabled()) {
                return "";
            }
            if (this.skyblockAddons.showExpGlobes.isTrue()) {
                return string;
            }
            if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aDa().showFishingUtilities.isTrue()) {
                return string;
            }
        } else if (matcher2.matches()) {
            String string6;
            C04115_ajY c04115_ajY;
            this.skyblockAddons.aDD().iY(stringBuilder.toString());
            if (this.skyblockAddons.showSkillXPGained.isTrue()) {
                stringBuilder.append("+").append(matcher2.group("gained"));
            }
            if ((c04115_ajY = C04115_ajY.getFromString(string6 = matcher2.group("skillName"))) == null) {
                return string;
            }
            double d5 = Double.parseDouble(matcher2.group("gained").replaceAll(",", ""));
            C04602_asi.N05844_a n05844_a = C04083_ait.bhg.g(c04115_ajY);
            if (this.bju == 0) {
                n05844_a.b(d5, C04602_asi.N05846_c.ACTIONBAR);
                this.bju = 3;
            }
            double d6 = Double.parseDouble(matcher2.group("currentPercent").replaceAll(",", "").replace("%", ""));
            if (n05844_a.isKnown()) {
                double d7 = (double)C04602_asi.gM(n05844_a.getLevel()) + n05844_a.baA() * Math.max(0.0, d6 - 0.005) / 100.0;
                double d8 = d7 + n05844_a.baA() * 0.01 / 100.0;
                n05844_a.a(d7, d8, C04602_asi.N05846_c.ACTIONBAR);
            }
            if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
                stringBuilder.append(" ").append(C07038_cm.O(d6)).append("%");
            } else {
                stringBuilder.append(" ").append("(").append(String.format("%,.0f", n05844_a.baz())).append("/").append(String.format("%,.0f", n05844_a.baA())).append(")");
            }
            if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && n05844_a.baA() != 0.0) {
                stringBuilder.append(" - ").append(C01883_LC.b("{0} Left", (int)Math.ceil((n05844_a.baA() - n05844_a.baz()) / d5)));
            }
            c04414_apF.iY(stringBuilder.toString());
            if (c04414_apF.isEnabled()) {
                return "";
            }
            if (this.skyblockAddons.showExpGlobes.isTrue()) {
                return string;
            }
            if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aDa().showFishingUtilities.isTrue()) {
                return string;
            }
        }
        return string;
    }

    private String gC(String string) {
        C04083_ait.bhf.fl(0);
        C04083_ait.bhf.fm(0);
        boolean bl = false;
        for (char c2 : string.toCharArray()) {
            if (!(bl || c2 != '7' && c2 != '2' && c2 != '6')) {
                bl = true;
                continue;
            }
            if (c2 != '\u24c4' && c2 != '\u24e9') continue;
            if (!bl) {
                C04083_ait.bhf.fl(C04083_ait.bhf.aED() + 1);
            }
            C04083_ait.bhf.fm(C04083_ait.bhf.aEE() + 1);
        }
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.showTickerChargesDisplay.isTrue()) {
            return null;
        }
        return string;
    }

    private String gD(String string) {
        C02374_UQ c02374_UQ;
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanAllToolsAlert.isTrue()) {
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            for (C02444_Vh c02444_Vh : C05125_db.minecraft.UQ().YN().getContents()) {
                if (c02444_Vh.isEmpty()) continue;
                if (c02444_Vh.getDisplayName().contains("Scavenged Lapis")) {
                    bl = true;
                }
                if (c02444_Vh.getDisplayName().contains("Scavenged Diamond")) {
                    bl2 = true;
                }
                if (c02444_Vh.getDisplayName().contains("Scavenged Emerald")) {
                    bl3 = true;
                }
                if (!c02444_Vh.getDisplayName().contains("Scavenged Golden")) continue;
                bl4 = true;
            }
            if (bl4 && bl && bl2 && bl3) {
                C04083_ait.bhb.a(C06479_u.N07949_b.DIVANS_ALL_TOOLS, System.currentTimeMillis());
            }
        }
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanMetalDetectorHelper.isTrue() && (c02374_UQ = C05125_db.minecraft.UQ()) != null) {
            if (this.bjn == null) {
                this.aEd();
            }
            if (this.bjn != null) {
                C02444_Vh c02444_Vh;
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
                String string3 = string2.split(" ")[1];
                double d2 = Double.parseDouble(string3.substring(0, string3.length() - 1));
                c02444_Vh = new Vector3d(C05125_db.minecraft.UQ().lO(), C05125_db.minecraft.UQ().lP(), C05125_db.minecraft.UQ().lQ());
                if (Objects.equals(c02444_Vh, this.bjq)) {
                    this.bjo.clear();
                    for (Vector3i vector3i : bjm) {
                        Vector3i vector3i2 = this.bjn.sub((Vector3ic)vector3i, new Vector3i());
                        double d3 = c02444_Vh.distance(vector3i2.x(), vector3i2.y() + 1, vector3i2.z());
                        if (!(d3 > d2 - 0.05) || !(d3 < d2 + 0.05)) continue;
                        this.bjo.add(vector3i2);
                    }
                }
                this.bjr = d2;
                this.bjq = c02444_Vh;
            }
        }
        return string;
    }

    private void aEd() {
        if (System.currentTimeMillis() - this.bjt < 5000L) {
            return;
        }
        this.bjt = System.currentTimeMillis();
        for (int i = -50; i < 50; ++i) {
            for (int j = -30; j < 30; ++j) {
                for (int k = -50; k < 50; ++k) {
                    C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)C05125_db.minecraft.UQ().lO() + i, (int)C05125_db.minecraft.UQ().lP() + j, (int)C05125_db.minecraft.UQ().lQ() + k);
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
                    if (!c02541_XY.alX().akZ().equals("minecraft:quartz_stairs")) continue;
                    C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T((int)C05125_db.minecraft.UQ().lO() + i, (int)C05125_db.minecraft.UQ().lP() + j + 13, (int)C05125_db.minecraft.UQ().lQ() + k);
                    C02541_XY c02541_XY2 = C05125_db.minecraft.kA().k(c02554_Xl2);
                    if (!c02541_XY2.alX().akZ().equals("minecraft:barrier")) continue;
                    Vector3i vector3i = new Vector3i((int)C05125_db.minecraft.UQ().lO() + i, (int)C05125_db.minecraft.UQ().lP() + j + 13, (int)C05125_db.minecraft.UQ().lQ() + k);
                    while (C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(vector3i.x() + 1, vector3i.y(), vector3i.z())).alX().akZ().equals("minecraft:barrier")) {
                        ++vector3i.x;
                    }
                    while (C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(vector3i.x(), vector3i.y() - 1, vector3i.z())).alX().akZ().equals("minecraft:barrier")) {
                        --vector3i.y;
                    }
                    while (C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(vector3i.x() - 1, vector3i.y(), vector3i.z() + 1)).alX().akZ().equals("minecraft:barrier")) {
                        ++vector3i.z;
                    }
                    this.bjn = vector3i;
                    return;
                }
            }
        }
    }

    public Set<Vector3i> aEe() {
        return this.bjo;
    }

    public Set<Vector3d> aEf() {
        return this.bjp;
    }

    public double aEg() {
        return this.bjr;
    }

    private void aEh() {
        this.bjn = null;
        this.bjo.clear();
        this.bjp.clear();
        this.bjr = 0.0;
    }
}

