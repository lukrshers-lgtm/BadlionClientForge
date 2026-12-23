/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02368_UK;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04061_aiX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04494_aqg;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04571_asD;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06444_b;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04343_ano
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04343_ano.class);
    private static final List<String> bAK = Arrays.asList("Antique Remedies", "Tiger Plushie", "Turtle Shelmet", "Minos Relic", "Chimera", "Daedalus Stick", "Washed-up Souvenir");
    private static final C02797_aCO bAL = new C02797_aCO(-16711936);
    private static final C02797_aCO bAM = new C02797_aCO(1694564096);
    private static final List<Pair<String, Vector3d>> bAN = Lists.newArrayList((Object[])new Pair[]{Pair.of("castle", new Vector3d(-250.0, 130.0, 45.0)), Pair.of("da", new Vector3d(91.0, 75.0, 176.0)), Pair.of("museum", new Vector3d(-75.0, 76.0, 80.0)), Pair.of("hub", new Vector3d(-2.0, 70.0, -69.0))});
    private static final Set<String> bAO = bAN.stream().map(Pair::getA).collect(Collectors.toSet());
    private final List<Pair<Long, Vector3d>> bAP = new ArrayList<Pair<Long, Vector3d>>();
    private final Map<C02554_Xl, N05519_b> bAQ = new HashMap<C02554_Xl, N05519_b>();
    private transient N05519_b bAR;
    private transient N05521_d bAS;
    private final transient List<N05518_a> bAT = new ArrayList<N05518_a>();
    private transient Vector3d bAU = null;
    private transient Vector3d bAV = null;
    private transient long bAW = 0L;
    private final transient Map<C02367_UJ, Pair<Integer, Float>> bAX = new HashMap<C02367_UJ, Pair<Integer, Float>>();
    private final transient C04571_asD<C02367_UJ> bAY = new C04571_asD(1);
    private final Map<String, Set<String>> bAZ = new HashMap<String, Set<String>>();
    private transient long bBa = 0L;
    private transient float bBb;
    @C04045_aiH
    private final C04170_aka.N05315_a bBc = new C04170_aka.N05315_a().aHX().ab(Arrays.asList("You died", "You were killed")).a(C04175_akf.STARTS_WITH).a((c04171_akb, matcher) -> this.fG(true));
    @C04045_aiH
    private final C04170_aka.N05315_a bBd = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "You dug out a Griffin Burrow! (").a((c04171_akb, matcher) -> this.fG(false));
    @C04045_aiH
    private final C04170_aka.N05315_a bBe = new C04170_aka.N05315_a().aHX().a(C04175_akf.CONTAINS, "You dug out ").a((c04171_akb, matcher) -> {
        if (!c04171_akb.bqA.contains("Griffin")) {
            this.aPN();
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bBf = new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "You finished the Griffin burrow chain! (4/4)").a((c04171_akb, matcher) -> this.fG(false));

    private void M(double d2, double d3, double d4) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !c04083_ait.mythologicalRitualShowBurrowInChat.isTrue() && !c04083_ait.mythologicalRitualPingNearbyParticles.isTrue()) {
            return;
        }
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub()) {
            return;
        }
        if (!C04083_ait.bhM.a(C04301_amz.N05468_c.MYTHOLOGICAL_RITUAL)) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator<Pair<Long, Vector3d>> iterator = this.bAP.iterator();
        while (iterator.hasNext()) {
            Pair<Long, Vector3d> pair = iterator.next();
            if (pair.getA() < l) {
                iterator.remove();
                continue;
            }
            double d5 = pair.getB().x - d2;
            double d6 = pair.getB().y - d3;
            double d7 = pair.getB().z - d4;
            double d8 = d5 * d5 + d6 * d6 + d7 * d7;
            if (!(d8 < 100.0)) continue;
            return;
        }
        this.bAP.add(Pair.of(l + 30000L, new Vector3d(d2, d3, d4)));
        if (c04083_ait.mythologicalRitualShowBurrowInChat.isTrue()) {
            C05125_db.minecraft.UQ().f(C06942_ab.a(C01883_LC.b("Burrow nearby!", new Object[0]), C02489_WZ.AQUA));
        }
        if (c04083_ait.mythologicalRitualPingNearbyParticles.isTrue()) {
            this.e("/assets/skyblockaddons/sounds/foundburrow.wav", c04083_ait.mythologicalRitualSoundVolume.floatValue());
        }
    }

    @C04045_aiH
    private void d(C05249_ft c05249_ft) {
        C02554_Xl c02554_Xl;
        N05519_b n05519_b;
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub()) {
            return;
        }
        C02368_UK c02368_UK = c05249_ft.lq();
        if (c02368_UK.Yb() || c02368_UK.Yd() && C05125_db.getInstance().fr().is1_14AndUp() && (double)c02368_UK.Yg() > 0.5 && (double)c02368_UK.Yh() > 0.5 && (double)c02368_UK.Yi() > 0.5) {
            double d2 = 0.3;
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                d2 = 0.1;
            }
            if (c02368_UK.lP() % 1.0 < 0.05 || c02368_UK.lP() % 1.0 > 0.07 || !C02524_XH.F(Math.abs(c02368_UK.lO()) % 1.0, 0.5, d2) || !C02524_XH.F(Math.abs(c02368_UK.lQ()) % 1.0, 0.5, d2)) {
                return;
            }
            C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T((int)Math.floor(c02368_UK.lO()), (int)Math.floor(c02368_UK.lP()) - 1, (int)Math.floor(c02368_UK.lQ()));
            N05519_b n05519_b2 = this.bAQ.get(c02554_Xl2);
            if (n05519_b2 != null) {
                if (!c02368_UK.Yd()) {
                    n05519_b2.c(c02368_UK);
                }
                C02554_Xl c02554_Xl3 = C05125_db.minecraft.Vs().T((int)Math.floor(c02368_UK.lO()), (int)Math.floor(c02368_UK.lP()), (int)Math.floor(c02368_UK.lQ()));
                if (!n05519_b2.bBk && C04569_asB.I(c02554_Xl3)) {
                    n05519_b2.bBk = true;
                    this.M(n05519_b2.bjC.getX(), n05519_b2.bjC.getY(), n05519_b2.bjC.getZ());
                }
            } else if (System.currentTimeMillis() > this.bAW) {
                this.bAQ.put(c02554_Xl2, new N05519_b(c02554_Xl2));
            }
        }
        if ((c02368_UK.Yd() || c02368_UK.Yc()) && (n05519_b = this.bAQ.get(c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c02368_UK.lO()), (int)Math.floor(c02368_UK.lP()) - 1, (int)Math.floor(c02368_UK.lQ())))) != null) {
            n05519_b.c(c02368_UK);
        }
        if (c02368_UK.Yc() && (C05125_db.getInstance().fr().is1_12AndUp() || c02368_UK.Yg() == 1.0f && c02368_UK.Yh() == 0.0f && c02368_UK.Yi() == 0.0f) && this.bAS != null) {
            N05518_a n05518_a = new N05518_a(this.bAS, c02368_UK.lO(), c02368_UK.lP(), c02368_UK.lQ());
            this.bAT.add(n05518_a);
            this.bAS = null;
            this.aPL();
        }
    }

    private void aPL() {
        Vector3d vector3d;
        if (this.bAT.size() < 2) {
            return;
        }
        N05518_a n05518_a = this.bAT.get(0);
        N05518_a n05518_a2 = this.bAT.get(this.bAT.size() - 1);
        double d2 = (n05518_a2.bBh.bBm - n05518_a.bBh.bBm) / (double)this.bAT.size();
        double d3 = Math.E / d2;
        N05518_a n05518_a3 = this.bAT.get(this.bAT.size() - 2);
        Vector3d vector3d2 = new Vector3d(n05518_a3.x, n05518_a3.y, n05518_a3.z);
        this.bAV = vector3d = new Vector3d(n05518_a2.x, n05518_a2.y, n05518_a2.z).sub((Vector3dc)vector3d2).normalize(d3 - this.bAU.distance((Vector3dc)vector3d2)).add((Vector3dc)vector3d2);
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        Map.Entry<C02367_UJ, Pair<Integer, Float>> entry2;
        Iterator<N05519_b> iterator;
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub()) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (this.bAV != null && c04083_ait.mythologicalRitualShowGuess.isTrue()) {
            iterator = C05125_db.minecraft.UQ();
            Vector3d object2 = new Vector3d(iterator.lO(), this.bAV.get(1), iterator.lQ());
            entry2 = this.aPO().map(string -> "\u00a77 (/warp " + string + ")").orElse("");
            int n = Math.min(255, 100 + (int)object2.distanceSquared((Vector3dc)this.bAV));
            C07034_ci.a(new Vector3d(-0.5, 0.0, -0.5).add((Vector3dc)this.bAV), new C02797_aCO(1.0f, 1.0f, 0.0f, (float)n / 255.0f), true, true, f2);
            C07034_ci.a(this.bAV, (Object)((Object)C02489_WZ.YELLOW) + "Guess!" + (String)((Object)entry2), false, true, false, true, f2);
        }
        if (c04083_ait.mythologicalRitualGiaShield.isTrue()) {
            iterator = new ArrayList();
            for (Map.Entry<C02367_UJ, Pair<Integer, Float>> entry2 : this.bAX.entrySet()) {
                if (C02524_XH.F(entry2.getValue().getB().floatValue(), 0.0, 0.1) && ((C02367_UJ)entry2.getKey()).Xw() > 100000.0f) {
                    iterator.add((N05519_b)entry2.getKey());
                }
                C02489_WZ c02489_WZ = (Integer)((Pair)entry2.getValue()).getA() == 0 ? C02489_WZ.GREEN : ((Integer)((Pair)entry2.getValue()).getA() < 3 ? C02489_WZ.YELLOW : C02489_WZ.RED);
                double d2 = ((C02367_UJ)entry2.getKey()).Xy() + (((C02367_UJ)entry2.getKey()).lO() - ((C02367_UJ)entry2.getKey()).Xy()) * (double)f2;
                double d3 = ((C02367_UJ)entry2.getKey()).Xz() + (((C02367_UJ)entry2.getKey()).lP() - ((C02367_UJ)entry2.getKey()).Xz()) * (double)f2;
                double d4 = ((C02367_UJ)entry2.getKey()).XA() + (((C02367_UJ)entry2.getKey()).lQ() - ((C02367_UJ)entry2.getKey()).XA()) * (double)f2;
                C07034_ci.a(d2, d3 + 2.0, d4, c02489_WZ.toString() + ((Pair)entry2.getValue()).getA() + " hits", false, true, false, true, f2);
            }
            Iterator iterator2 = iterator.iterator();
            while (iterator2.hasNext()) {
                entry2 = (C02367_UJ)iterator2.next();
                this.bAX.compute((C02367_UJ)((Object)entry2), (arg_0, arg_1) -> C04343_ano.a((C02367_UJ)((Object)entry2), arg_0, arg_1));
            }
        }
        if (c04083_ait.mythologicalRitualShowWaypoints.isFalse()) {
            return;
        }
        for (N05519_b n05519_b : this.bAQ.values()) {
            n05519_b.dh(f2);
        }
    }

    @C04045_aiH
    private void b(C05221_fR c05221_fR) {
        C02367_UJ c02367_UJ;
        N05521_d n05521_d;
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub()) {
            return;
        }
        if ((c05221_fR.lM().equals("random.anvil_land") || c05221_fR.lM().equals("block.anvil.land")) && c05221_fR.lR() == 0.8f) {
            if (c05221_fR.lS() == this.bBb) {
                return;
            }
            this.bBb = c05221_fR.lS();
            n05521_d = new Vector3d(c05221_fR.lO(), c05221_fR.lP(), c05221_fR.lQ());
            c02367_UJ = null;
            double d2 = 625.0;
            for (C02367_UJ c02367_UJ2 : this.bAX.keySet()) {
                double d3 = n05521_d.distance(c02367_UJ2.lO(), c02367_UJ2.lP(), c02367_UJ2.lQ());
                if (!(d3 < d2)) continue;
                d2 = d3;
                c02367_UJ = c02367_UJ2;
            }
            if (c02367_UJ != null) {
                Pair<Integer, Float> pair = this.bAX.get(c02367_UJ);
                int n = (Integer)pair.getA();
                if (--n == -1) {
                    n = c02367_UJ.Xw() > ((Float)pair.getB()).floatValue() * 2.0f / 3.0f ? 5 : (c02367_UJ.Xw() > ((Float)pair.getB()).floatValue() / 3.0f ? 6 : 7);
                }
                this.bAX.put(c02367_UJ, Pair.of(n, pair.getB()));
            }
        }
        if (!c05221_fR.lM().equals("note.harp") && !c05221_fR.lM().equals("block.note_block.harp") && !c05221_fR.lM().equals("block.note.harp") || c05221_fR.lR() != 1.0f) {
            return;
        }
        this.bAS = n05521_d = new N05521_d(c05221_fR);
        if (this.bAT.size() > 0 && System.currentTimeMillis() - this.bAT.get((int)(this.bAT.size() - 1)).timestamp > 500L) {
            this.bAT.clear();
        }
        if (this.bAT.size() > 0 && n05521_d.bBm < this.bAT.get((int)(this.bAT.size() - 1)).bBh.bBm) {
            this.bAT.clear();
        }
        if (this.bAT.size() == 0) {
            Vector3d vector3d;
            c02367_UJ = C05125_db.minecraft.UQ();
            this.bAU = vector3d = new Vector3d(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
        }
    }

    @C04045_aiH
    private void b(C05172_eV c05172_eV) {
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub()) {
            return;
        }
        C02367_UJ c02367_UJ = c05172_eV.kw();
        if (c02367_UJ.Xt() && !this.bAX.containsKey(c02367_UJ)) {
            this.bAX.put(c02367_UJ, Pair.of(5, Float.valueOf(0.0f)));
            this.bBb = 0.0f;
        }
        this.bAY.add(c02367_UJ);
    }

    public void a(C04083_ait c04083_ait, List<C04268_amS> list) {
        if (!c04083_ait.isEnabled()) {
            return;
        }
        for (C04268_amS c04268_amS : list) {
            String string = c04268_amS.getDisplayName();
            for (String string2 : bAK) {
                if (!string.contains(string2)) continue;
                this.a(c04083_ait, c04268_amS);
            }
        }
    }

    @C04045_aiH
    private void f(C05223_fT c05223_fT) {
        if (C04617_asx.isOnSkyblock()) {
            this.aPM();
        }
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInHub() || C05125_db.minecraft.kA() == null) {
            return;
        }
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (Map.Entry<C02554_Xl, N05519_b> object2 : this.bAQ.entrySet()) {
            if (!object2.getValue().aEl()) continue;
            arrayList.add(object2.getKey());
        }
        for (C02554_Xl c02554_Xl : arrayList) {
            this.bAQ.remove(c02554_Xl);
        }
        ArrayList arrayList2 = new ArrayList();
        for (C02367_UJ c02367_UJ : this.bAX.keySet()) {
            boolean bl = false;
            for (C02367_UJ c02367_UJ2 : C05125_db.minecraft.kA().e(c02367_UJ.lO() - 1.0, c02367_UJ.lP(), c02367_UJ.lQ() - 1.0, c02367_UJ.lO() + 1.0, c02367_UJ.lP() + 5.0, c02367_UJ.lQ() + 1.0)) {
                if (c02367_UJ2.WR() == null || !c02367_UJ2.WR().contains("Deep Sea Protector")) continue;
                bl = true;
                break;
            }
            if (!c02367_UJ.isDead() && !bl) continue;
            arrayList2.add(c02367_UJ);
        }
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            C02367_UJ c02367_UJ;
            c02367_UJ = (C02367_UJ)iterator.next();
            this.bAX.remove(c02367_UJ);
        }
        for (C02367_UJ c02367_UJ : this.bAY.bbg()) {
            String string;
            if (!c02367_UJ.WQ() || !(string = c02367_UJ.WR()).toLowerCase(Locale.ROOT).contains("inquis") || string.contains("'") || !(c02367_UJ.f(C05125_db.minecraft.UQ()) < 49.0)) continue;
            boolean bl = false;
            for (N05519_b n05519_b : this.bAQ.values()) {
                if (!(c02367_UJ.a(n05519_b.bjC) < 36.0)) continue;
                bl = true;
            }
            if (!bl) continue;
            C04083_ait.bhY.b(C06444_b.N07890_b.INQUISITOR);
        }
    }

    private void aPM() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        if (!"Hub Warps".equals(string2)) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.bBa < 500L) {
            return;
        }
        this.bBa = l;
        for (C02444_Vh c02444_Vh : c02437_Va.getContents()) {
            String string3;
            String string4;
            List<String> list;
            if (c02444_Vh.isEmpty() || (list = c02444_Vh.dB(false)).size() <= 1 || !(string4 = C02489_WZ.getTextWithoutFormattingCodes(list.get(1))).startsWith("/warp ") || !bAO.contains(string3 = string4.replace("/warp ", "")) || !list.stream().anyMatch(string -> C02489_WZ.getTextWithoutFormattingCodes(string).contains("Click to warp!"))) continue;
            this.aPP().add(string3);
        }
    }

    private void fG(boolean bl) {
        if (bl && this.bAR != null) {
            this.bAQ.remove(this.bAR.bjC);
            this.bAR = null;
            return;
        }
        this.bAW = System.currentTimeMillis() + 1000L;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        double d2 = c02374_UQ.lO();
        double d3 = c02374_UQ.lP();
        double d4 = c02374_UQ.lQ();
        double d5 = 100.0;
        N05519_b n05519_b = null;
        for (N05519_b n05519_b2 : this.bAQ.values()) {
            double d6 = n05519_b2.N(d2, d3, d4);
            if (!(d6 < d5)) continue;
            d5 = d6;
            n05519_b = n05519_b2;
        }
        if (n05519_b != null) {
            this.bAQ.remove(n05519_b.bjC);
        }
    }

    private void aPN() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        double d2 = c02374_UQ.lO();
        double d3 = c02374_UQ.lP();
        double d4 = c02374_UQ.lQ();
        for (N05519_b n05519_b : this.bAQ.values()) {
            if (!(n05519_b.N(d2, d3, d4) <= 100.0)) continue;
            this.bAR = n05519_b;
        }
    }

    public void aEP() {
        this.bAP.clear();
        this.bAQ.clear();
        this.bAV = null;
        this.bAX.clear();
        this.bAT.clear();
    }

    private void a(C04083_ait c04083_ait, C04268_amS c04268_amS) {
        if (c04083_ait.mythologicalRitualAnnounceMythosLoot.isTrue()) {
            this.e("/assets/skyblockaddons/sounds/rareloot.wav", c04083_ait.mythologicalRitualSoundVolume.floatValue());
            C05125_db.minecraft.UQ().f(C06942_ab.mp(C01883_LC.b("RARE DROP! {0}", c04268_amS.getDisplayName())).a(C02489_WZ.GOLD, 2));
        }
    }

    private void e(String string, float f2) {
        InputStream inputStream = C04343_ano.class.getResourceAsStream(string);
        if (inputStream == null) {
            LOGGER.warn("Failed to play sound " + string + ": not found");
            return;
        }
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(inputStream);){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            FloatControl floatControl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            floatControl.setValue(f2 - 30.0f);
            clip.start();
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to play sound " + string + ": " + exception.getMessage(), (Throwable)exception);
        }
    }

    private Optional<String> aPO() {
        if (C05125_db.minecraft.UQ() == null || this.bAV == null) {
            return Optional.empty();
        }
        Vector3d vector3d = C05125_db.minecraft.UQ().Zq();
        String string = null;
        double d2 = vector3d.distanceSquared((Vector3dc)this.bAV) - 2500.0;
        for (Pair<String, Vector3d> pair : bAN) {
            double d3;
            if (!this.aPP().contains(pair.getA()) || !((d3 = this.bAV.distanceSquared((Vector3dc)pair.getB())) < d2)) continue;
            string = pair.getA();
            d2 = d3;
        }
        return Optional.ofNullable(string);
    }

    private Set<String> aPP() {
        return this.bAZ.computeIfAbsent(C04617_asx.getProfileName(), string -> new HashSet());
    }

    public void aPQ() {
        if (this.aPP().isEmpty()) {
            this.aPR();
            return;
        }
        Optional<String> optional = this.aPO();
        if (!optional.isPresent()) {
            return;
        }
        if (C05125_db.minecraft.UQ() == null) {
            return;
        }
        C05125_db.minecraft.UQ().dP("/warp " + optional.get());
    }

    private void aPR() {
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}To use the warp to nearest keybind, we need to find what warps are unlocked, {2}CLICK HERE{1} to do this!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN, C02489_WZ.YELLOW, C02489_WZ.GREEN}));
        c02555_Xm.b(C02380_UW.N03246_a.RUN_COMMAND, C04061_aiX.F(C04494_aqg::aqR));
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    private static /* synthetic */ Pair a(C02367_UJ c02367_UJ, C02367_UJ c02367_UJ2, Pair pair) {
        return Pair.of(pair.getA(), Float.valueOf(c02367_UJ.Xw()));
    }

    public class N05518_a {
        public long timestamp = System.currentTimeMillis();
        public N05521_d bBh;
        public double x;
        public double y;
        public double z;

        public N05518_a(N05521_d n05521_d, double d2, double d3, double d4) {
            this.bBh = n05521_d;
            this.x = d2;
            this.y = d3;
            this.z = d4;
        }
    }

    public static class N05521_d {
        private final double bBm;
        private final double x;
        private final double y;
        private final double z;

        public N05521_d(C05221_fR c05221_fR) {
            this.bBm = c05221_fR.lS();
            this.x = c05221_fR.lO();
            this.y = c05221_fR.lP();
            this.z = c05221_fR.lQ();
        }
    }

    public static class N05519_b {
        public C02554_Xl bjC;
        public N05520_c bBj;
        public boolean bBk = false;
        private long bBl;

        public N05519_b(C02554_Xl c02554_Xl) {
            this.bjC = c02554_Xl;
            this.bBj = null;
            this.bBl = System.currentTimeMillis();
        }

        public boolean aEl() {
            return System.currentTimeMillis() - this.bBl > 30000L;
        }

        public double y(C02554_Xl c02554_Xl) {
            return this.N(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        }

        public double N(double d2, double d3, double d4) {
            double d5 = d2 - (double)this.bjC.getX();
            double d6 = d3 - (double)this.bjC.getY();
            double d7 = d4 - (double)this.bjC.getZ();
            return d5 * d5 + d6 * d6 + d7 * d7;
        }

        public void dh(float f2) {
            if (!this.bBk) {
                return;
            }
            C07034_ci.a(this.bjC, bAL, 3.0f, true, f2);
            C07034_ci.a(this.bjC, bAM, true, true, f2);
            String string = "Unknown";
            if (this.bBj != null) {
                switch (this.bBj) {
                    case START: {
                        string = "Start";
                        break;
                    }
                    case MOB: {
                        string = "Mob";
                        break;
                    }
                    case TREASURE: {
                        string = "Treasure";
                    }
                }
            }
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            double d2 = (double)this.bjC.getX() + 0.5;
            double d3 = (double)this.bjC.getY() + 1.5;
            double d4 = (double)this.bjC.getZ() + 0.5;
            double d5 = (double)this.bjC.getX() + 0.5 - c02460_Vx.act();
            double d6 = (double)this.bjC.getY() + 0.5 - c02460_Vx.acu();
            double d7 = (double)this.bjC.getZ() + 0.5 - c02460_Vx.acv();
            double d8 = Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
            String string2 = (int)d8 + "m\u00a7r";
            String string3 = string + " [" + string2 + "]";
            C07034_ci.a(d2, d3, d4, string3, false, true, false, true, f2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N05519_b n05519_b = (N05519_b)object;
            return this.bjC.equals(n05519_b.bjC);
        }

        public int hashCode() {
            return Objects.hash(this.bjC);
        }

        public void c(C02368_UK c02368_UK) {
            this.bBl = System.currentTimeMillis();
            if (this.bBj != null) {
                return;
            }
            if (c02368_UK.Yd()) {
                if (C02524_XH.F(c02368_UK.Yg(), 0.23, 0.1) && C02524_XH.F(c02368_UK.Yh(), 0.55, 0.1) && C02524_XH.F(c02368_UK.Yi(), 0.7, 0.1)) {
                    this.bBj = N05520_c.START;
                }
                if (C02524_XH.F(c02368_UK.Yg(), 0.75, 0.1) && C02524_XH.F(c02368_UK.Yh(), 0.7, 0.1) && C02524_XH.F(c02368_UK.Yi(), 0.7, 0.1)) {
                    this.bBj = N05520_c.MOB;
                }
            }
            if (c02368_UK.Yc()) {
                this.bBj = N05520_c.TREASURE;
            }
        }
    }

    public static enum N05520_c {
        MOB,
        TREASURE,
        START;

    }
}

