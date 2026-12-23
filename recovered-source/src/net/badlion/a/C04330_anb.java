/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04331_anc;
import net.badlion.a.C04332_and;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04576_asI;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class C04330_anb
extends C04054_aiQ {
    public static int bAr = 0;
    private final transient Map<C02554_Xl, C04332_and> bAs = new HashMap<C02554_Xl, C04332_and>();
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    public MutableBoolean clientSideSound = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    public MutableBoolean customSound = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    public MutableFloat customSoundVolume = new MutableFloat(1.0f);
    @C02746_aBQ
    @C04051_aiN
    public String customSoundSound = "none.random.orb";
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean removeExpSound = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean clientSideBreakAnim = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    public MutableFloat miningDelay = new MutableFloat(0.0f);
    private transient long bAt = 0L;

    public C04330_anb() {
        super(C04053_aiP.MINING);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (C04576_asI c04576_asI : C04577_asJ.bbo()) {
            hashMap.put(c04576_asI.bbl(), c04576_asI.bbl().replaceFirst("^none\\.", ""));
        }
        C02584_YO[] c02584_YOArray = new C02584_YO[2];
        c02584_YOArray[0] = new C02654_Zf<String>(C01883_LC.b("Custom Sound", new Object[0]), this.customSoundSound, hashMap.keySet().toArray(new String[0]), string -> {
            this.customSoundSound = string;
        }, hashMap::get);
        c02584_YOArray[1] = new C02661_Zm(C01883_LC.b("Custom Sound Volume", new Object[0]), this.customSoundVolume, 0.0f, 1.0f, 0.1f);
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Client Side Mining Prediction", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enabled.isTrue(), new C02657_Zi(C01883_LC.b("Client Side Block Break Sound", new Object[0]), this.clientSideSound, mutableBoolean -> runnable.run())).b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new C02657_Zi(C01883_LC.b("Custom Sound", new Object[0]), this.customSound, mutableBoolean -> runnable.run())).b(this.enabled.isTrue() && this.clientSideSound.isTrue() && this.customSound.isTrue(), c02584_YOArray).b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new C02657_Zi(C01883_LC.b("Remove Exp Gain Sound", new Object[0]), this.removeExpSound)).b(this.enabled.isTrue(), new C02657_Zi(C01883_LC.b("Client Side Block Break Animation", new Object[0]), this.clientSideBreakAnim), new C02661_Zm(C01883_LC.b("Mining Delay (Ticks) (Incase Of Server Lag Spikes)", new Object[0]), this.miningDelay, 0.0f, 10.0f, 1.0f));
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        this.aPn();
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (C04332_and c04332_and : this.bAs.values()) {
            if (!c04332_and.aPs()) continue;
            arrayList.add(c04332_and.ZC());
        }
        arrayList.forEach(this.bAs::remove);
    }

    @C04045_aiH
    private void c(C05221_fR c05221_fR) {
        if (this.clientSideSound.isFalse()) {
            return;
        }
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)(c05221_fR.lO() - 0.5), (int)(c05221_fR.lP() - 0.5), (int)(c05221_fR.lQ() - 0.5));
        C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T((int)(c05221_fR.lO() - 0.5), (int)(c05221_fR.lP() - 1.5), (int)(c05221_fR.lQ() - 0.5));
        C04332_and c04332_and = this.bAs.get(c02554_Xl);
        C04332_and c04332_and2 = this.bAs.get(c02554_Xl2);
        if (c04332_and != null && c04332_and.aPw() || c04332_and2 != null && c04332_and2.aPw()) {
            c05221_fR.setCancelled(true);
        } else if (this.removeExpSound.isTrue() && (c05221_fR.lN().equals("random.orb") || c05221_fR.lN().equals("entity.experience_orb.pickup")) && this.bAs.values().stream().anyMatch(C04332_and::aPw)) {
            c05221_fR.setCancelled(true);
        }
    }

    private void aPn() {
        C04083_ait.bhB.iA("Stats").flatMap(c04447_apm -> c04447_apm.iF("Mining Speed")).ifPresent(string -> {
            try {
                bAr = Integer.parseInt(string.substring(1));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        });
    }

    public void a(int n, C02554_Xl c02554_Xl, int n2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.WC() != n || !this.fF(false)) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l > this.bAt + 30000L && !C04083_ait.bhB.iA("Stats").flatMap(c04447_apm -> c04447_apm.iF("Mining Speed")).isPresent()) {
            this.bAt = l;
            c02374_UQ.f(C06942_ab.mr((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("[BLC]{0} To use the client side mining feature please enable the stats tablist widget & show mining speed in tablist. {1}[CLICK HERE]{2} to open the settings!", new Object[]{C02489_WZ.RED, C02489_WZ.YELLOW, C02489_WZ.RED})).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Click to open tablist settings!", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/tab"));
            return;
        }
        this.bAs.computeIfAbsent(c02554_Xl, C04332_and::new).aPr();
    }

    public Collection<C04331_anc> s(Collection<C04331_anc> collection) {
        if (!this.fF(true)) {
            return collection;
        }
        HashMap<C02554_Xl, C04331_anc> hashMap = new HashMap<C02554_Xl, C04331_anc>();
        for (C04331_anc object : collection) {
            hashMap.put(object.kB(), object);
        }
        for (C04332_and c04332_and : this.bAs.values()) {
            if (!c04332_and.aPv()) {
                if (!c04332_and.aPt()) continue;
                hashMap.remove(c04332_and.ZC());
                continue;
            }
            C04331_anc c04331_anc = (C04331_anc)hashMap.remove(c04332_and.ZC());
            int n = c04332_and.fT(c04331_anc == null ? Integer.MIN_VALUE : c04331_anc.aPp());
            hashMap.put(c04332_and.ZC(), new C04331_anc(c04332_and.ZC(), n));
        }
        return hashMap.values();
    }

    private boolean fF(boolean bl) {
        if (this.enabled.isFalse()) {
            return false;
        }
        if (!super.isEnabled()) {
            return false;
        }
        if (!C04330_anb.b(C04617_asx.getCurrentLocation())) {
            return false;
        }
        if (C05125_db.minecraft.UQ() == null) {
            return false;
        }
        if (bl && !C04083_ait.bhB.iA("Stats").flatMap(c04447_apm -> c04447_apm.iF("Mining Speed")).isPresent()) {
            return false;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null) {
            return false;
        }
        String string = C04569_asB.ad(c02444_Vh);
        return c02444_Vh.kC().aai() || string != null && (string.endsWith("_DRILL") || string.contains("_DRILL_"));
    }

    @Override
    public boolean isEnabled() {
        return this.fF(true);
    }

    private static boolean b(C04617_asx c04617_asx) {
        if (c04617_asx == null) {
            return false;
        }
        C04617_asx.N05870_b n05870_b = c04617_asx.getIsland();
        return c04617_asx.isDwarvenMines() || c04617_asx.isInNether() || c04617_asx.isGlaciteMineshaftsArea() || c04617_asx == C04617_asx.GLACITE_MINESHAFT || n05870_b == C04617_asx.N05870_b.GOLD_MINE || n05870_b == C04617_asx.N05870_b.DEEP_CAVERNS;
    }

    public static C04330_anb aPo() {
        return C04054_aiQ.getSkyblockAddons().clientSideMining;
    }
}

