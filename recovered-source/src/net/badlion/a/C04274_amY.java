/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04273_amX;
import net.badlion.a.C04275_amZ;
import net.badlion.a.C04329_ana;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04611_asr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;

public class C04274_amY
extends C04054_aiQ {
    private static final Pattern aVw = Pattern.compile("Party ?> (?:\\[[\\w+]+\\] )?(?<name>\\w{3,16}): (?<msg>.+)");
    private static final C02797_aCO bzs = new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f);
    private final List<C04275_amZ> bzt = new ArrayList<C04275_amZ>();
    private final List<C04329_ana> bzu = new ArrayList<C04329_ana>();
    private C04273_amX bzv = null;
    private int adj = 0;
    private Pair<C04611_asr.N05861_a, C04611_asr.N05861_a> bzw = null;
    private List<N05433_a> bzx = new ArrayList<N05433_a>();
    private C02367_UJ bzy = null;
    private float bzz = -1.0f;

    public C04274_amY() {
        this.bzu.add(new C04329_ana(-110, -106));
        this.bzu.add(new C04329_ana(-106, -99));
        this.bzu.add(new C04329_ana(-98, -99));
        this.bzu.add(new C04329_ana(-106, -113));
        this.bzu.add(new C04329_ana(-98, -113));
        this.bzu.add(new C04329_ana(-94, -106));
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        String string;
        if (C05125_db.minecraft.kA() == null) {
            this.bzv = null;
        }
        if (this.bzv == null) {
            this.bzw = null;
            this.bzx.clear();
            return;
        }
        this.bzw = C04054_aiQ.getSkyblockAddons().showKuudraPearlMarkers.isTrue() && (this.bzv == C04273_amX.SUPPLIES || this.bzv == C04273_amX.FUEL_BALLISTA) && C05125_db.minecraft.UQ() != null ? ("ENDER_PEARL".equals(string = C04569_asB.ad(C05125_db.minecraft.UQ().YL())) || "ELLE_SUPPLIES".equals(string) ? this.aOG() : null) : null;
        ++this.adj;
        if (this.adj >= 5) {
            this.adj = 0;
            this.aOF();
            this.aOH();
            if (this.bzv == C04273_amX.SUPPLIES) {
                this.aOI();
            } else {
                this.bzt.clear();
            }
        }
        if (this.bzv == C04273_amX.BUILD_BALLISTA) {
            this.bzx.retainAll(this.bzx.stream().filter(N05433_a::isActive).collect(Collectors.toList()));
        } else {
            this.bzx.clear();
        }
    }

    private void aOF() {
        if (this.bzy != null && this.bzy.isDead()) {
            this.bzy = null;
            this.bzz = -1.0f;
        }
        double d2 = Double.NEGATIVE_INFINITY;
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!c02367_UJ.WS() || c02367_UJ.WT() != 30 || c02367_UJ.lP() < d2) continue;
            d2 = c02367_UJ.lP();
            this.bzy = c02367_UJ;
            if (this.bzy.Xw() != 1024.0f) {
                this.bzz = this.bzy.Xw();
                continue;
            }
            if (this.bzz != -1.0f) continue;
            this.bzz = 100000.0f;
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        float f2 = c05228_fY.lY();
        if (this.bzv == null) {
            return;
        }
        if (this.bzv == C04273_amX.SUPPLIES || this.bzv == C04273_amX.BUILD_BALLISTA) {
            for (C04275_amZ object : this.bzt) {
                object.cM(f2);
            }
            for (C04329_ana c04329_ana : this.bzu) {
                c04329_ana.cM(f2);
            }
            for (C04329_ana c04329_ana : this.bzu) {
                c04329_ana.dg(f2);
            }
        }
        if (this.bzv == C04273_amX.SUPPLIES) {
            this.df(f2);
        }
        if (this.bzv == C04273_amX.BUILD_BALLISTA) {
            this.de(f2);
            this.dd(f2);
        }
        if (C05125_db.minecraft.UQ() != null && this.bzw != null) {
            this.a(this.bzw.getA().baI(), this.bzw.getA().baJ(), f2);
            this.a(this.bzw.getB().baI(), this.bzw.getB().baJ(), f2);
        }
        this.dc(f2);
    }

    private void dc(float f2) {
        if (this.bzy == null || C04054_aiQ.getSkyblockAddons().showKuudraHp.isFalse()) {
            return;
        }
        float f3 = this.bzz == -1.0f ? this.bzy.Xw() : this.bzz;
        String string = String.format("\u00a7c%,.0f / 100,000 \u2764", Float.valueOf(f3));
        C02552_Xj c02552_Xj = this.bzy.XG();
        C07034_ci.a((c02552_Xj.ajf() + c02552_Xj.aji()) / 2.0, (c02552_Xj.ajg() + c02552_Xj.ajj()) / 2.0, (c02552_Xj.ajh() + c02552_Xj.ajk()) / 2.0, string, false, true, false, true, f2);
    }

    private void dd(float f2) {
        for (N05433_a n05433_a : this.bzx) {
            n05433_a.cM(f2);
        }
    }

    private void a(Vector3d vector3d, Integer n, float f2) {
        double d2 = C05125_db.minecraft.UQ().bV(f2) + vector3d.get(0);
        double d3 = C05125_db.minecraft.UQ().bW(f2) + (double)C05125_db.minecraft.UQ().Zu() + vector3d.get(1);
        double d4 = C05125_db.minecraft.UQ().bX(f2) + vector3d.get(2);
        C07034_ci.a(d2 - 0.1, d3 - 0.1, d4 - 0.1, 0.2, 0.2, 0.2, new C02797_aCO(0.0f, 0.0f, 1.0f, 1.0f), true, false, f2);
        C07034_ci.a(d2, d3, d4, (float)n.intValue() / 20.0f + "s", false, true, false, true, f2);
    }

    private Pair<C04611_asr.N05861_a, C04611_asr.N05861_a> aOG() {
        C04329_ana c04329_ana = null;
        double d2 = Double.MAX_VALUE;
        for (C04329_ana c04329_ana2 : this.bzu) {
            double d3;
            if (c04329_ana2.aOJ() || !((d3 = c04329_ana2.g(C05125_db.minecraft.UQ().lO(), C05125_db.minecraft.UQ().lQ())) < d2)) continue;
            d2 = d3;
            c04329_ana = c04329_ana2;
        }
        if (c04329_ana == null) {
            return null;
        }
        return C04611_asr.i(new Vector3d(c04329_ana.getX(), 79.0, c04329_ana.lg()));
    }

    private void de(float f2) {
        if (C04054_aiQ.getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
            return;
        }
        int n = 0;
        for (C04329_ana c04329_ana : this.bzu) {
            n += c04329_ana.aOK();
        }
        Object object = C02489_WZ.RED.toString();
        if ((n /= 6) > 50) {
            object = C02489_WZ.GOLD.toString();
        }
        if (n > 65) {
            object = C02489_WZ.YELLOW.toString();
        }
        if (n > 90) {
            object = C02489_WZ.GREEN.toString();
        }
        C07034_ci.a(-101.5, 82.0, -105.5, (String)object + n + "%", false, true, false, true, 4.0f, f2);
    }

    private void df(float f2) {
        if (C04054_aiQ.getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
            return;
        }
        int n = 0;
        for (C04329_ana c04329_ana : this.bzu) {
            if (!c04329_ana.aOJ()) continue;
            ++n;
        }
        C07034_ci.a(-101.5, 80.0, -105.5, (Object)((Object)C02489_WZ.YELLOW) + "Collected: " + (Object)((Object)C02489_WZ.GRAY) + n + "/6", false, true, false, true, 2.0f, f2);
    }

    public boolean x(C02367_UJ c02367_UJ) {
        if (C04054_aiQ.getSkyblockAddons().kuudraCleanVisuals.isFalse() || this.bzv == null || c02367_UJ == null || c02367_UJ.WR() == null) {
            return false;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
        return string.equals("SUPPLIES") || string.equals("HOOK CLOSER") || string.equals("CLICK TO PICK UP") || string.equals("Collect supply chests from the") || string.equals("lava and bring them to the") || string.equals("center!") || string.equals("\u2713 SUPPLIES RECEIVED \u2713") || string.startsWith("PROGRESS: ") || string.equals("BRING SUPPLY CHEST HERE") || string.equals("SUPPLY PILE") || string.equals("SNEAK + PUNCH") || string.equals("CANNON") || string.equals("RIGHT-CLICK TO MOUNT") || string.startsWith("[Lv") || string.equals("Perk Shop") || string.equals("Collected: 0/6") || string.equals("Collected: 1/6") || string.equals("Collected: 2/6") || string.equals("Collected: 3/6") || string.equals("Collected: 4/6") || string.equals("Collected: 5/6") || string.equals("Collected: 6/6");
    }

    private void aOH() {
        for (C04329_ana c04329_ana : this.bzu) {
            c04329_ana.update();
        }
    }

    public void aOI() {
        this.bzt.clear();
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!c02367_UJ.zM() || !c02367_UJ.Xj() || c02367_UJ.isDead() || c02367_UJ.Xw() != 20.0f || c02367_UJ.getHeight() != 1.95f || c02367_UJ.WL() != 0.0f || c02367_UJ.lP() > 77.0 || c02367_UJ.lP() < 75.0) continue;
            boolean bl = false;
            for (C04275_amZ c04275_amZ : this.bzt) {
                if (!c04275_amZ.F(c02367_UJ)) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            this.bzt.add(new C04275_amZ(c02367_UJ));
        }
    }

    @C04045_aiH
    private void g(C05165_eO c05165_eO) {
        Object object;
        Object object2;
        String string = c05165_eO.kE().ajq();
        if (string.equals("[NPC] Elle: Okay adventurers, I will go and fish up Kuudra!")) {
            this.bzv = C04273_amX.SUPPLIES;
        }
        if (string.equals("[NPC] Elle: OMG! Great work collecting my supplies!")) {
            this.bzv = C04273_amX.BUILD_BALLISTA;
        }
        if (string.equals("[NPC] Elle: Phew! The Ballista is finally ready! It should be strong enough to tank Kuudra's blows now!")) {
            this.bzv = C04273_amX.FUEL_BALLISTA;
        }
        if (string.endsWith("recovered a Fuel Cell and charged the Ballista! (100%)")) {
            this.bzv = C04273_amX.SHOOT_KUUDRA;
        }
        if (string.equals("[NPC] Elle: What just happened!? Is this Kuudra's real lair?")) {
            this.bzv = C04273_amX.KILL_KUUDRA;
        }
        if (string.equals("[NPC] Elle: POW! SURELY THAT'S IT! I don't think he has any more in him!") || string.contains("        KUUDRA DOWN!") || string.contains("        DEFEAT")) {
            this.bzv = null;
            object2 = this.bzu.iterator();
            while (object2.hasNext()) {
                object = object2.next();
                ((C04329_ana)object).reset();
            }
        }
        if (string.equals("Your Fresh Tools Perk bonus doubles your building speed for the next 10 seconds!") && C04054_aiQ.getSkyblockAddons().kuudraFreshToolsVisual.isTrue()) {
            C05125_db.minecraft.UQ().dP("/pc FRESH!");
        }
        if (this.bzv == C04273_amX.BUILD_BALLISTA && C04054_aiQ.getSkyblockAddons().kuudraFreshToolsVisual.isTrue() && ((Matcher)(object2 = aVw.matcher(string))).matches()) {
            C02374_UQ c02374_UQ;
            object = ((Matcher)object2).group("name");
            String string2 = ((Matcher)object2).group("msg");
            if (string2.startsWith("FRESH!") && (c02374_UQ = C05125_db.minecraft.kA().eU((String)object)) != null) {
                this.bzx.add(new N05433_a(c02374_UQ, System.currentTimeMillis() + 10000L));
            }
        }
    }

    private static class N05433_a {
        private final C02374_UQ ri;
        private final long bzA;

        public N05433_a(C02374_UQ c02374_UQ, long l) {
            this.ri = c02374_UQ;
            this.bzA = l;
        }

        public boolean isActive() {
            return System.currentTimeMillis() < this.bzA;
        }

        public void cM(float f2) {
            if (this.ri.lb()) {
                return;
            }
            C07034_ci.a(this.ri, 1.0, 2.0, bzs, 3.0f, false, false, f2);
        }
    }
}

