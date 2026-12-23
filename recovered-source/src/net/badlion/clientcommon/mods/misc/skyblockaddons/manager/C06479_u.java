/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04172_akc;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05240_fk;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05253_fx;
import net.badlion.clientcommon.util.C07027_cb;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C06479_u
extends C04054_aiQ {
    private static final Pattern blU = Pattern.compile("\u00a7cI can't reach any (?<mobName>[A-Za-z]*)(?:s)");
    private static final Pattern blV = Pattern.compile("([0-9])s ([0-9]) hits");
    private static final Object blW = new Object();
    private final Cache<Integer, Object> blX = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private N07948_a blY = null;
    private long blZ = -1L;
    private N07949_b bma = null;
    private String bmb = null;
    private String bmc = null;
    private long bmd = -1L;
    private C02797_aCO titleColor;
    private C02797_aCO bme;
    private int bmf = -1;
    private String bmg = "";
    private long bmh = -1L;
    private long bmi = -1L;
    private boolean bmj = false;
    private String bmk = "";
    @C04045_aiH
    private final C04170_aka.N05315_a bml = new C04170_aka.N05315_a().aHX().a(() -> C04054_aiQ.getSkyblockAddons().showDungeon3FireFreezeTimer.isTrue()).hq("[BOSS] The Professor: Oh? You found my Guardians' one weakness?").aHX().a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.bmh = System.currentTimeMillis() + 5100L;
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmm = new C04170_aka.N05315_a().a(() -> C04054_aiQ.getSkyblockAddons().betterBatphone.isTrue() && this.bmj).a(C04175_akf.STARTS_WITH, "\u00a7a\u2706").a((C04171_akb c04171_akb, Matcher matcher) -> {
        for (C02555_Xm c02555_Xm : c04171_akb.qE.ajs()) {
            C02380_UW c02380_UW = c02555_Xm.ajx().ajN();
            if (c02380_UW == null || !c02380_UW.ZJ() || c02380_UW.getValue() == null || !c02380_UW.getValue().startsWith("/cb ") || !c02380_UW.getValue().contains("-")) continue;
            this.bmk = c02380_UW.getValue();
            this.a(N07949_b.SLAYER_BOSS_FINISHED_REMINDER, System.currentTimeMillis());
            this.bmj = false;
            return;
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmn = new C04170_aka.N05315_a().aHX().b(Pattern.compile("QUIVER! You have run out of (?<type>\\w+) Arrows!")).a(C04172_akc.bqG).a(() -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue()).a((C04171_akb c04171_akb, Matcher matcher) -> {
        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
        this.fo(-1);
        this.gU(matcher.group("type"));
        this.a(N07949_b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmo = new C04170_aka.N05315_a().aHX().b(Pattern.compile("QUIVER! You only have (?<arrows>[0-9]+) (?<type>\\w+) Arrows left!")).a(C04172_akc.bqG).a(() -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue()).a((C04171_akb c04171_akb, Matcher matcher) -> {
        int n = Integer.parseInt(matcher.group("arrows"));
        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
        this.fo(n);
        this.gU(matcher.group("type"));
        this.a(N07949_b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
    });
    @C04045_aiH
    private C04170_aka.N05315_a bmp = new C04170_aka.N05315_a().aHX().hq("Mining Speed Boost is now available!").a(() -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().showMiningBoostAlert.isTrue()).a((C04171_akb c04171_akb, Matcher matcher) -> {
        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
        this.a(N07949_b.MINING_SPEED_BOOST, System.currentTimeMillis());
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmq = new C04170_aka.N05315_a().aHX().hq("New day! Your Sky Mall buff changed!").a(() -> C04054_aiQ.getSkyblockAddons().skyMallBuffWarning.isTrue()).a(() -> C04617_asx.getCurrentLocation() != null).a(() -> C04617_asx.getCurrentLocation().isDwarvenMines() || C04617_asx.getCurrentLocation() == C04617_asx.GLACITE_MINESHAFT).a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.bmd = System.currentTimeMillis();
        this.bma = N07949_b.NEW_SKYBLOCK_DAY;
        C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
    });

    @C04045_aiH
    private void a(C05240_fk c05240_fk) {
        if (c05240_fk.kR() == C02606_Yk.PICKUP && c05240_fk.kS() != null) {
            C02437_Va c02437_Va;
            C02444_Vh c02444_Vh = c05240_fk.kS().abu().cJ(c05240_fk.kS().abt());
            if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO() && (c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi()).ZR() != null && c02437_Va.ZR().startsWith("Abiphone ") && !c02444_Vh.isEmpty() && c02444_Vh.aaH() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).trim().equals("Maddox the Slayer")) {
                this.bmj = true;
            }
        }
    }

    @C04045_aiH
    private void a(C05169_eS c05169_eS) {
        C02444_Vh c02444_Vh;
        if (c05169_eS.kI() == 1 && !(c02444_Vh = C05125_db.minecraft.UQ().YL()).isEmpty() && c02444_Vh.getDisplayName().equals("\u00a7aMaddox Batphone") && !this.bmj) {
            this.bmj = true;
        }
    }

    @C04045_aiH
    private void a(C05230_fa c05230_fa) {
        if (C05125_db.minecraft.UU().afu() != null && c05230_fa.kM() == 0 && !this.bmk.isEmpty() && C05125_db.minecraft.UQ() != null) {
            C05125_db.minecraft.UQ().dP(this.bmk);
            this.bmk = "";
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        Object object;
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (this.bmh != -1L) {
            if (this.bmh < System.currentTimeMillis()) {
                this.bmh = -1L;
                this.a(N07949_b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
                this.gV((Object)((Object)C02489_WZ.GREEN) + "NOW!");
            } else {
                this.a(N07949_b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
                object = String.format(Locale.ROOT, "%.2f", (double)(this.bmh - System.currentTimeMillis()) / 1000.0);
                this.gV((Object)((Object)C02489_WZ.RED) + (String)object + "s");
            }
        }
        if (c04083_ait.showDungeon4BearSpawnTimer.isTrue() && C05125_db.minecraft.kA() != null && C04617_asx.isInDungeon() && C04083_ait.bhE.aJf() != null && C04083_ait.bhE.aJf() == C04146_akC.FLOOR_IV) {
            object = C05125_db.minecraft.kA().k(C04083_ait.aDu()).alX();
            if (this.bmi == -1L) {
                if (object.akT()) {
                    this.bmi = System.currentTimeMillis() + 3500L;
                }
            } else if (object.akW()) {
                this.bmi = -1L;
            }
            if (this.bmi > 0L) {
                if (this.bmi < System.currentTimeMillis()) {
                    this.a(N07949_b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
                    this.gV((Object)((Object)C02489_WZ.GREEN) + "NOW!");
                    if (System.currentTimeMillis() - this.bmi > 1000L) {
                        this.a(N07949_b.SPIRIT_BEAR_SPAWN, 0L);
                        this.bmi = 0L;
                    }
                } else {
                    this.a(N07949_b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
                    String string = String.format(Locale.ROOT, "%.2f", (double)(this.bmi - System.currentTimeMillis()) / 1000.0);
                    this.gV((Object)((Object)C02489_WZ.RED) + string + "s");
                }
            }
        }
    }

    @C04049_aiL(aDU=5)
    private void aFz() {
        long l = System.currentTimeMillis();
        int n = C04054_aiQ.getSkyblockAddons().warningCooldown.intValue() * 1000;
        long l2 = l - this.blZ;
        if (this.blY != null) {
            if (l2 > (long)n) {
                this.blY = null;
            } else {
                return;
            }
        }
        if (l2 < (long)(n + 5000)) {
            return;
        }
        if (C04054_aiQ.getSkyblockAddons().alertInventoryFull.isTrue() && C05125_db.minecraft.UT() == null && C04083_ait.aCw() && C04083_ait.bhc.aFS()) {
            C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
            this.blY = N07948_a.FULL_INVENTORY_WARNING;
            this.blZ = l;
        }
    }

    @C04045_aiH
    private void c(C05246_fq c05246_fq) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        long l = System.currentTimeMillis();
        int n = c04083_ait.warningCooldown.intValue() * 1000;
        long l2 = l - this.bmd;
        if (this.bma != null && l2 > (long)n) {
            this.bma = null;
            this.bmc = null;
        }
        boolean bl = c04083_ait.alertFullMinions.isTrue();
        boolean bl2 = c04083_ait.alertStoppedMinions.isTrue();
        boolean bl3 = c04083_ait.alertVoidgloomBeacon.isTrue();
        for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
            Object object;
            double d2;
            Object object2;
            double d3;
            if (c02367_UJ.WD() && !c02367_UJ.lb() && c04083_ait.hidePlayersNearNPCs.isTrue() && c02367_UJ.Xd() < 5) {
                float f2 = c02367_UJ.Xw();
                if (C04619_asz.baT().containsKey(c02367_UJ.WM())) {
                    if (f2 != 20.0f) {
                        C04619_asz.baT().remove(c02367_UJ.WM());
                    }
                } else if (C04619_asz.Z(c02367_UJ)) {
                    C04619_asz.baT().put(c02367_UJ.WM(), (Vector3dc)new Vector3d(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ()));
                }
            }
            if (this.bma != null && this.bma != N07949_b.FIRE_PILLAR_ALERT && l2 < (long)n) continue;
            if (c02367_UJ.WP()) {
                C04083_ait.bhs.G(c02367_UJ);
                if (c02367_UJ.WQ()) {
                    String string = c02367_UJ.WR();
                    if (l2 >= (long)(n + 5000) && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND) {
                        Matcher matcher;
                        if (bl && string.equals("\u00a7cMy storage is full! :(")) {
                            this.bmd = l;
                            C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
                            this.bma = N07949_b.MINION_FULL_WARNING;
                        } else if (bl2 && (matcher = blU.matcher(string)).matches()) {
                            this.bmd = l;
                            C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
                            this.bma = N07949_b.MINION_STOP_WARNING;
                            this.bmb = matcher.group("mobName");
                        }
                    }
                }
            }
            if (C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd() && c02367_UJ instanceof C02373_UP && c02367_UJ.Xo() && (d3 = c02367_UJ.f(C05125_db.minecraft.UQ())) < 225.0 && (d3 < 90.0 || this.blX.getIfPresent((Object)c02367_UJ.WC()) != null) && (object2 = ((C02373_UP)c02367_UJ).Yp()) != null && object2.alX().aay()) {
                if (bl3) {
                    this.bmd = l;
                    C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
                    this.bma = N07949_b.VOIDGLOOM_BEACON;
                }
                if (c04083_ait.voidgloomBeaconHighlight.isTrue() || c04083_ait.voidgloomBeaconRedScreen.isTrue()) {
                    C04083_ait.bhG.b(c02367_UJ, c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
                }
            }
            if (C04083_ait.bhG.aGK() != C04377_aoV.INFERNO_DEMONLORD || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInNether() || !c02367_UJ.WP() || !((d2 = c02367_UJ.f(C05125_db.minecraft.UQ())) < 400.0) || !c02367_UJ.WQ() || (object2 = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR())) == null) continue;
            if (((String)object2).contains("Inferno Demonlord") || ((String)object2).contains("\u2620 \u24c6\u24ca\u24b6\u24cf\u24be\u24be") || ((String)object2).contains("\u2620 \u24c9\u24ce\u24c5\u24bd\u24c4\u24ba\u24ca\u24c8")) {
                object = c02367_UJ.kA().e(c02367_UJ.lO() - 1.0, c02367_UJ.lP() - 1.0, c02367_UJ.lQ() - 1.0, c02367_UJ.lO() + 1.0, c02367_UJ.lP() + 1.0, c02367_UJ.lQ() + 1.0);
                C02367_UJ c02367_UJ2 = null;
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    C02367_UJ c02367_UJ3 = (C02367_UJ)iterator.next();
                    if (!c02367_UJ3.WU() && !c02367_UJ3.WV() && !c02367_UJ3.WX()) continue;
                    if (c02367_UJ2 == null) {
                        c02367_UJ2 = c02367_UJ3;
                        continue;
                    }
                    c02367_UJ2 = null;
                    break;
                }
                if (c02367_UJ2 == null) continue;
                C04083_ait.bhG.w(c02367_UJ2);
                continue;
            }
            object = blV.matcher((CharSequence)object2);
            if (!((Matcher)object).matches()) continue;
            try {
                C04083_ait.bhG.a(c04083_ait, c02367_UJ, Integer.parseInt(((Matcher)object).group(1)), Integer.parseInt(((Matcher)object).group(2)));
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    @C04045_aiH
    private void a(C05162_eL c05162_eL) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (!(!C04054_aiQ.getSkyblockAddons().enableTitaniumAlert.isTrue() || c02599_Yd == null || c02374_UQ == null || C04617_asx.getCurrentLocation() == C04617_asx.MINES_OF_DIVAN || c05162_eL.ky().amn() || !c05162_eL.kz().amn() || !(c02374_UQ.b(c05162_eL.kx()) < 100.0) || c02599_Yd.k(c05162_eL.kx().M(1, 0, 0)).amo() && c02599_Yd.k(c05162_eL.kx().M(-1, 0, 0)).amo() && c02599_Yd.k(c05162_eL.kx().M(0, 1, 0)).amo() && c02599_Yd.k(c05162_eL.kx().M(0, -1, 0)).amo() && c02599_Yd.k(c05162_eL.kx().M(0, 0, 1)).amo() && c02599_Yd.k(c05162_eL.kx().M(0, 0, -1)).amo())) {
            this.a(N07948_a.TITANIUM_SPAWNED, System.currentTimeMillis());
        }
    }

    @C04045_aiH
    private void b(C05253_fx c05253_fx) {
        this.blX.put((Object)c05253_fx.lu().WC(), blW);
    }

    @C04045_aiH
    private void b(C05206_fC c05206_fC) {
        N07948_a n07948_a = this.blY;
        if (n07948_a != null) {
            int n = C07027_cb.bCV();
            int n2 = C07027_cb.bCX();
            String string = null;
            switch (n07948_a) {
                case FULL_INVENTORY_WARNING: {
                    string = C01883_LC.b("Full Inventory!", new Object[0]);
                    break;
                }
                case MAGMA_BOSS_WARNING: {
                    string = C01883_LC.b("Magma Cube Boss!", new Object[0]);
                    break;
                }
                case SUMMONING_EYE_ALERT: {
                    string = C01883_LC.b("Summoning Eye!", new Object[0]);
                    break;
                }
                case SPECIAL_ZEALOT_ALERT: {
                    string = C01883_LC.b("Special Zealot!", new Object[0]);
                    break;
                }
                case LEGENDARY_SEA_CREATURE_WARNING: {
                    string = C01883_LC.b("Legendary Sea Creature Warning", new Object[0]);
                    break;
                }
                case BOSS_APPROACH_ALERT: {
                    string = C01883_LC.b("You are close to spawning a boss!", new Object[0]);
                    break;
                }
                case GREEN_JERRY_SPAWN: {
                    string = C01883_LC.b("Green Jerry spawning!", new Object[0]);
                    break;
                }
                case BLUE_JERRY_SPAWN: {
                    string = C01883_LC.b("Blue Jerry spawning!", new Object[0]);
                    break;
                }
                case PURPLE_JERRY_SPAWN: {
                    string = C01883_LC.b("Purple Jerry spawning!", new Object[0]);
                    break;
                }
                case GOLDEN_JERRY_SPAWN: {
                    string = C01883_LC.b("Golden Jerry spawning!", new Object[0]);
                    break;
                }
                case DUNGEON_270_REACHED: {
                    string = C01883_LC.b("270 Score Reached!", new Object[0]);
                    break;
                }
                case INQUISITOR_SPAWN: {
                    string = C01883_LC.b("Minios Inquisitor Spawned!", new Object[0]);
                    break;
                }
                case WORM_SPAWNING: {
                    string = C01883_LC.b("Worm Spawning...", new Object[0]);
                    break;
                }
                case WORM_SPAWNED: {
                    string = C01883_LC.b("Worm Spawned!", new Object[0]);
                    break;
                }
                case SCATHA_SPAWNED: {
                    string = C01883_LC.b("Scatha Spawned!", new Object[0]);
                    break;
                }
                case DIMENSIONAL_SLASH: {
                    string = C01883_LC.b("Dimensional Slash!", new Object[0]);
                    break;
                }
                case TITANIUM_SPAWNED: {
                    string = C01883_LC.b("Titanium Spawned!", new Object[0]);
                    break;
                }
                case WATCHER_FINISHED: {
                    string = C01883_LC.b("Watcher Finished Spawning!", new Object[0]);
                    break;
                }
                case STEAK_STAKE: {
                    string = C01883_LC.b("Steak Stake!", new Object[0]);
                    break;
                }
                case DUNGEON_300_REACHED: {
                    string = C01883_LC.b("300 Score Reached!", new Object[0]);
                    break;
                }
                case THUNDER_BOTTLE_FULL: {
                    string = C01883_LC.b("Thunder Bottle Full", new Object[0]);
                    break;
                }
                case TOTEM_OF_CORRUPTION_EXPIRING: {
                    string = C01883_LC.b("Totem Of Corruption Expires Soon!", new Object[0]);
                }
            }
            C05125_db.iW.aet();
            C05125_db.iW.s(n / 2, n2 / 2, 0.0f);
            C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
            int n3 = c02457_Vu.cq(string);
            float f2 = 4.0f;
            if ((float)n3 * f2 > (float)n * 0.9f) {
                f2 = (float)n * 0.9f / (float)n3;
            }
            C05125_db.iW.r(f2, f2, f2);
            int n4 = C04054_aiQ.getSkyblockAddons().alertsColor.brd();
            if (this.titleColor != null) {
                n4 = this.titleColor.brd();
            }
            c02457_Vu.c(string, -c02457_Vu.cq(string) / 2, -20.0f, n4, true);
            C05125_db.iW.aeu();
        }
        N07949_b n07949_b = this.bma;
        String string = this.bmb;
        if (n07949_b != null) {
            int n = C07027_cb.bCV();
            int n5 = C07027_cb.bCX();
            C05125_db.iW.aet();
            C05125_db.iW.s(n / 2, n5 / 2, 0.0f);
            C05125_db.iW.r(2.0f, 2.0f, 2.0f);
            String string2 = null;
            switch (n07949_b) {
                case MINION_STOP_WARNING: {
                    string2 = C01883_LC.b("A {0} minion cannot reach and has stopped spawning!", string);
                    break;
                }
                case MINION_FULL_WARNING: {
                    string2 = C01883_LC.b("A minion on your island is full!", new Object[0]);
                    break;
                }
                case NO_ARROWS_LEFT_ALERT: {
                    if (this.bmf == -1) {
                        string2 = C01883_LC.b("No {0} Arrows Left!", this.bmg);
                        break;
                    }
                    string2 = C01883_LC.b("Only {0} {1} arrows left!", this.bmf, this.bmg);
                    break;
                }
                case SLAYER_BOSS_FINISHED_REMINDER: {
                    string2 = C01883_LC.b("Click on screen to open Batphone", this.bmf);
                    break;
                }
                case VOIDGLOOM_BEACON: {
                    string2 = C01883_LC.b("The boss is holding a beacon!", new Object[0]);
                    break;
                }
                case VOIDGLOOM_BEACON_BEHIND: {
                    string2 = C01883_LC.b("The beacon is behind you!", new Object[0]);
                    break;
                }
                case VOIDGLOOM_SKULL: {
                    string2 = C01883_LC.b("The boss threw a skull!", new Object[0]);
                    break;
                }
                case NEW_SKYBLOCK_DAY: {
                    string2 = C01883_LC.b("SkyMall buff has changed!", new Object[0]);
                    break;
                }
                case FIRE_PILLAR_ALERT: {
                    string2 = C01883_LC.b("A fire pillar has spawned!", new Object[0]);
                    break;
                }
                case FIRE_PIT_ALERT: {
                    string2 = C01883_LC.b("A fire pit has spawned!", new Object[0]);
                    break;
                }
                case HYPERION_BROKEN_ALERT: {
                    string2 = C01883_LC.b("Necron's blade broken!", new Object[0]);
                    break;
                }
                case DROPSHIP_ALERT: {
                    string2 = C01883_LC.b("A dropship is exploding!", new Object[0]);
                    break;
                }
                case FIRE_FREEZE_ALERT: {
                    string2 = C01883_LC.b("Use fire freeze staff in:", new Object[0]);
                    break;
                }
                case SPIRIT_BEAR_SPAWN: {
                    string2 = C01883_LC.b("Spirit Bear Spawning In:", new Object[0]);
                    break;
                }
                case ITEM_FATIGUE: {
                    string2 = C01883_LC.b("Block Removing Item Fatigued!", new Object[0]);
                    break;
                }
                case ITEM_NO_FATIGUE: {
                    string2 = C01883_LC.b("Block Removing Item No Longer Fatigued!", new Object[0]);
                    break;
                }
                case POTION_RUNNING_OUT_SOON: {
                    string2 = C01883_LC.b("Potion about to run out!", new Object[0]);
                    break;
                }
                case POTION_RAN_OUT: {
                    string2 = C01883_LC.b("Potion ran out!", new Object[0]);
                    break;
                }
                case MINIBOSS_SPAWN: {
                    string2 = C01883_LC.b("Miniboss Spawned!", new Object[0]);
                    break;
                }
                case DRAGON_SPAWNING: {
                    string2 = C01883_LC.b("Dragon Spawning!", new Object[0]);
                    break;
                }
                case DRAGON_NEAR: {
                    string2 = C01883_LC.b("Dragon Near!", new Object[0]);
                    break;
                }
                case TWINCLAWS: {
                    string2 = C01883_LC.b("Twinclaws!", new Object[0]);
                    break;
                }
                case DIVANS_ALL_TOOLS: {
                    string2 = C01883_LC.b("All tools in inventory!", new Object[0]);
                    break;
                }
                case MINING_SPEED_BOOST: {
                    string2 = C01883_LC.b("Mining Speed Boost is now available!", new Object[0]);
                }
            }
            int n6 = C04054_aiQ.getSkyblockAddons().minionWarningsColor.brd();
            if (this.bme != null) {
                n6 = this.bme.brd();
            }
            C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
            c02457_Vu.c(string2, -c02457_Vu.cq(string2) / 2, -23.0f, n6, true);
            C05125_db.iW.aeu();
            C05125_db.iW.aet();
            C05125_db.iW.s(n / 2, n5 / 2, 0.0f);
            C05125_db.iW.r(1.5f, 1.5f, 1.5f);
            if (this.bmc != null) {
                c02457_Vu.c(this.bmc, -c02457_Vu.cq(this.bmc) / 2, -15.0f, n6, true);
            }
            C05125_db.iW.aeu();
        }
    }

    N07948_a aFA() {
        return this.blY;
    }

    N07949_b aFB() {
        return this.bma;
    }

    public void a(N07948_a n07948_a, long l) {
        this.E((C02797_aCO)null);
        this.blY = n07948_a;
        this.blZ = l;
    }

    public void a(N07949_b n07949_b, long l) {
        this.F(null);
        this.bma = n07949_b;
        this.bmd = l;
        this.gV(null);
    }

    long aFC() {
        return this.blZ;
    }

    private void fo(int n) {
        this.bmf = n;
    }

    private void gU(String string) {
        this.bmg = string;
    }

    public void gV(String string) {
        this.bmc = string;
    }

    public void E(C02797_aCO c02797_aCO) {
        this.titleColor = c02797_aCO;
    }

    public void F(C02797_aCO c02797_aCO) {
        this.bme = c02797_aCO;
    }

    public static enum N07949_b {
        MINION_FULL_WARNING,
        MINION_STOP_WARNING,
        NO_ARROWS_LEFT_ALERT,
        SLAYER_BOSS_FINISHED_REMINDER,
        VOIDGLOOM_BEACON,
        VOIDGLOOM_SKULL,
        NEW_SKYBLOCK_DAY,
        VOIDGLOOM_BEACON_BEHIND,
        FIRE_PILLAR_ALERT,
        FIRE_PIT_ALERT,
        HYPERION_BROKEN_ALERT,
        DROPSHIP_ALERT,
        FIRE_FREEZE_ALERT,
        SPIRIT_BEAR_SPAWN,
        ITEM_NO_FATIGUE,
        ITEM_FATIGUE,
        POTION_RUNNING_OUT_SOON,
        POTION_RAN_OUT,
        MINIBOSS_SPAWN,
        DRAGON_SPAWNING,
        DRAGON_NEAR,
        TWINCLAWS,
        DIVANS_ALL_TOOLS,
        MINING_SPEED_BOOST;

    }

    public static enum N07948_a {
        FULL_INVENTORY_WARNING,
        MAGMA_BOSS_WARNING,
        SUMMONING_EYE_ALERT,
        SPECIAL_ZEALOT_ALERT,
        LEGENDARY_SEA_CREATURE_WARNING,
        BOSS_APPROACH_ALERT,
        GREEN_JERRY_SPAWN,
        BLUE_JERRY_SPAWN,
        PURPLE_JERRY_SPAWN,
        GOLDEN_JERRY_SPAWN,
        DUNGEON_270_REACHED,
        INQUISITOR_SPAWN,
        WORM_SPAWNING,
        WORM_SPAWNED,
        SCATHA_SPAWNED,
        DIMENSIONAL_SLASH,
        TITANIUM_SPAWNED,
        TOTEM_OF_CORRUPTION_EXPIRING,
        WATCHER_FINISHED,
        STEAK_STAKE,
        THUNDER_BOTTLE_FULL,
        DUNGEON_300_REACHED;

    }
}

