/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06452_c;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06499_N
extends C04084_aiu {
    private static final C02797_aCO bIr = new C02797_aCO(-1);
    private final transient MutableInt[] bHM = new MutableInt[25];
    private final transient C04708_aui bFN = new C04708_aui(this);
    @C02746_aBQ
    public final MutableBoolean showFishingUtilities = new MutableBoolean(false);
    private transient int bGH;
    private transient int bGI;

    public C06499_N() {
        super("Fishing Utilities", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.TOP_LEFT, 0.5f, 0.5f, 1.0f));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void reset() {
        this.showFishingUtilities.setValue(false);
        super.reset();
        this.graphicModeSettings.jh().setEnabled(false);
        this.graphicModeSettings.jg().setEnabled(false);
    }

    @Override
    public boolean isEnabled() {
        boolean bl = C05125_db.getInstance().fD().isOpen();
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled() && this.showFishingUtilities.isTrue() && C04617_asx.isOnSkyblock() && (bl || C04083_ait.bhL.aOf());
    }

    @Override
    public void setDisabled() {
        this.showFishingUtilities.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Fishing Utilities", new Object[0]);
    }

    @Override
    protected void eF(boolean bl) {
        double d2;
        String string;
        if (!this.isEnabled()) {
            return;
        }
        if (C04083_ait.bhB.getProfileName() == null) {
            return;
        }
        if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
        }
        C06452_c c06452_c = C04083_ait.bhL;
        C06452_c.N07904_a n07904_a = c06452_c.aOi();
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (!bl2 && n07904_a == null) {
            return;
        }
        this.bn(this.bGH, this.bGI);
        int n = 0;
        double d3 = 0.0;
        double d4 = 0.0;
        List<Pair<String, String>> list = this.a(n07904_a);
        int n2 = 3;
        for (Pair<String, String> pair : list) {
            string = pair.getA();
            int n3 = n++;
            d2 = this.a(this.bHM[n3], 3.0f, (float)n2, string, bIr);
            if (d2 > d3) {
                d3 = d2;
            }
            n2 += 10;
        }
        n2 = 3;
        for (Pair<String, String> pair : list) {
            string = pair.getB();
            if (!string.isEmpty()) {
                int n4 = n++;
                d2 = this.a(this.bHM[n4], (float)(3.0 + d3), (float)n2, string, bIr);
                if (d2 > d4) {
                    d4 = d2;
                }
            }
            n2 += 10;
        }
        int n5 = (int)(d3 + 6.0 + d4) * 2;
        int n6 = n2 * 2 + 10;
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.bFN.c(0.0f, 0.0f, n5, n6, this.graphicModeSettings.jg());
        }
        this.aEa();
        this.bGH = n5;
        this.bGI = n6;
    }

    public List<Pair<String, String>> a(C06452_c.N07904_a n07904_a) {
        C02444_Vh c02444_Vh;
        Optional<C02425_VO> optional;
        C04602_asi.N05844_a n05844_a;
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        boolean bl = !C04083_ait.bhL.aOj() && C04083_ait.bhL.aOk() + 240000L < System.currentTimeMillis();
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C02489_WZ.BOLD.toString() + C01883_LC.b("Fishing Utilities", new Object[0]), ""));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Fishing Time", new Object[0]) + ": ", (Object)((Object)(bl ? C02489_WZ.RED : C02489_WZ.AQUA)) + (n07904_a == null ? "Preview" : C04600_asg.formatTime(System.currentTimeMillis() - n07904_a.aOp()))));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Sea Creatures", new Object[0]) + ": ", (Object)((Object)C02489_WZ.YELLOW) + String.valueOf(n07904_a == null ? "Preview" : Integer.valueOf(n07904_a.aOo()))));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Milestones", new Object[0]) + ": ", (Object)((Object)C02489_WZ.LIGHT_PURPLE) + String.valueOf(n07904_a == null ? "Preview" : Integer.valueOf(C04083_ait.bhr.aFf().seaCreaturesKilled))));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Session XP", new Object[0]) + ": ", (Object)((Object)C02489_WZ.GREEN) + (n07904_a == null ? "Preview" : C07038_cm.O(n07904_a.aOq()))));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Last Session XP", new Object[0]) + ": ", (Object)((Object)C02489_WZ.DARK_GREEN) + (n07904_a == null ? "Preview" : C07038_cm.O(C04083_ait.bhL.aOl()))));
        C04318_anP c04318_anP = C04083_ait.bhK.aQg().orElse(null);
        String string = c04318_anP == null ? "\u00a7cNone" : (!C04083_ait.bhL.a(c04318_anP) ? "\u00a7cNo fishing pet" : "\u00a78[\u00a77Lv." + c04318_anP.aQA() + "\u00a78] " + c04318_anP.fH(false));
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Pet", new Object[0]) + ": ", n07904_a == null ? "\u00a76Preview" : string));
        if (n07904_a == null || c04318_anP != null && c04318_anP.aQC().gS("DOLPHIN")) {
            arrayList.add(Pair.of((Object)((Object)C02489_WZ.BLUE) + C01883_LC.b("Dolphin Boost", new Object[0]) + ": ", (Object)((Object)C02489_WZ.BLUE) + (n07904_a == null ? "Preview" : this.d(c04318_anP))));
        }
        String string2 = (n05844_a = C04083_ait.bhg.g(C04115_ajY.FISHING)).getLevel() == n05844_a.bav().getMaxLevelCap() ? (Object)((Object)C02489_WZ.RED) + "MAX" : (Object)((Object)C02489_WZ.DARK_AQUA) + C07038_cm.O(n05844_a.baz() / n05844_a.baA() * 100.0) + "%";
        arrayList.add(Pair.of((Object)((Object)C02489_WZ.DARK_AQUA) + C01883_LC.b("Fishing {0}", n05844_a.getLevel()) + ":", string2));
        if (C04083_ait.bhx.aEn() && !C05125_db.minecraft.UQ().YN().abn().isEmpty() && (optional = (c02444_Vh = C05125_db.minecraft.UQ().YN().abn()).aaP()).isPresent() && optional.get().m("expertise_kills", 3)) {
            int n = optional.get().ek("expertise_kills");
            Integer n2 = C06439_K.boN.higher(n);
            if (n2 == null) {
                return arrayList;
            }
            String string3 = n2 == 0 ? "1" : (n2 == 50 ? "2" : (n2 == 100 ? "3" : (n2 == 250 ? "4" : (n2 == 500 ? "5" : (n2 == 1000 ? "6" : (n2 == 2500 ? "7" : (n2 == 5500 ? "8" : (n2 == 10000 ? "9" : (n2 == 15000 ? "10" : "0")))))))));
            arrayList.add(Pair.of((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Expertise {0}", string3) + ": ", (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "" + n + " / " + n2));
        }
        return arrayList;
    }

    public String d(C04318_anP c04318_anP) {
        double d2 = (double)c04318_anP.aQA() * (c04318_anP.aQz() == C04574_asG.COMMON ? 0.03 : (c04318_anP.aQz() == C04574_asG.UNCOMMON ? 0.04 : (c04318_anP.aQz() == C04574_asG.RARE ? 0.04 : (c04318_anP.aQz() == C04574_asG.EPIC ? 0.05 : (c04318_anP.aQz() == C04574_asG.LEGENDARY ? 0.05 : 0.03)))));
        double d3 = c04318_anP.aQz() == C04574_asG.COMMON ? 15.0 : (c04318_anP.aQz() == C04574_asG.UNCOMMON ? 20.0 : (c04318_anP.aQz() == C04574_asG.RARE ? 20.0 : (c04318_anP.aQz() == C04574_asG.EPIC ? 25.0 : (c04318_anP.aQz() == C04574_asG.LEGENDARY ? 25.0 : 15.0))));
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        List<C02374_UQ> list = C05125_db.minecraft.UQ().kA().anh();
        int n = 0;
        for (C02374_UQ c02374_UQ2 : list) {
            if (c02374_UQ2.lb() || !c02374_UQ2.WD() || C04619_asz.Z(c02374_UQ2) || !(c02374_UQ2.c(c02374_UQ) <= 100.0)) continue;
            ++n;
        }
        double d4 = d2 * (double)n;
        if (d4 > d3) {
            return C07038_cm.O(d3) + "%";
        }
        return C07038_cm.O(d4) + "%";
    }

    public MutableBoolean aUf() {
        return this.showFishingUtilities;
    }
}

