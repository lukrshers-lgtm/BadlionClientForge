/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03916_afl;
import net.badlion.a.C03917_afm;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04615_asv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03915_afk
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private List<C03917_afm> overrides = new ArrayList<C03917_afm>();
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean makeHypermaxBold = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean affectUltimateEnchants = new MutableBoolean(false);
    private transient List<C03916_afl> bba = new ArrayList<C03916_afl>();

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        C04238_alp c04238_alp = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Custom Enchant Colors", new Object[0]), c04083_ait.useCustomEnchantColors, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(c04083_ait.useCustomEnchantColors.isTrue(), new C02659_Zk(C01883_LC.b("Normal Enchant Color", new Object[0]), c04083_ait.globalColor).aoL(), new C02659_Zk(C01883_LC.b("Max Enchant Color", new Object[0]), c04083_ait.globalMaxColor).aoL(), new C02659_Zk(C01883_LC.b("HyperMax Enchant Color", new Object[0]), c04083_ait.globalHyperMaxColor).aoL(), new C02657_Zi(C01883_LC.b("Make HyperMax Bold", new Object[0]), this.makeHypermaxBold), new C02657_Zi(C01883_LC.b("Include Ultimate Enchants In Default Colors", new Object[0]), this.affectUltimateEnchants)).b(c04083_ait.useCustomEnchantColors.isTrue(), C01883_LC.b("Add User Custom Color Override", new Object[0]), () -> {
            this.awX();
            runnable.run();
        });
        if (c04083_ait.useCustomEnchantColors.isTrue()) {
            int n = 0;
            for (C03917_afm c03917_afm : this.overrides) {
                C02584_YO[] c02584_YOArray = new C02584_YO[1];
                c02584_YOArray[0] = new C02667_Zs(C01883_LC.b("Custom Enchant Name", new Object[0]), c03917_afm.axk(), c03917_afm::fN);
                c04238_alp.b((C02584_YO<?, ?>)new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enchant Override - {0}", c03917_afm.getName()), c03917_afm.getEnabled()), this.gv("override-" + n), runnable).b(new C02584_YO[]{new C02654_Zf<C04615_asv>(C01883_LC.b("Enchant", new Object[0]), c03917_afm.axa(), C04615_asv.values(), c04615_asv -> {
                    c03917_afm.a((C04615_asv)((Object)c04615_asv));
                    runnable.run();
                }, C04615_asv::getDisplayName)}).b(c03917_afm.axa() == C04615_asv.CUSTOM, c02584_YOArray).b(new C02661_Zm(C01883_LC.b("Max Level", new Object[0]), (c01764_Iq, f2) -> c03917_afm.axh().setValue((int)f2), c03917_afm.axh().floatValue(), 1.0f, 11.0f, 1.0f), new C02661_Zm(C01883_LC.b("HyperMax Level", new Object[0]), (c01764_Iq, f2) -> c03917_afm.axi().setValue((int)f2), c03917_afm.axi().floatValue(), 1.0f, 11.0f, 1.0f), new C02657_Zi(C01883_LC.b("Custom Default Color", new Object[0]), c03917_afm.axe()), new C02659_Zk(C01883_LC.b("Default Color", new Object[0]), c03917_afm.axb()), new C02657_Zi(C01883_LC.b("Custom Max Color", new Object[0]), c03917_afm.axf()), new C02659_Zk(C01883_LC.b("Max Color", new Object[0]), c03917_afm.axc()), new C02657_Zi(C01883_LC.b("Custom HyperMax Color", new Object[0]), c03917_afm.axg()), new C02659_Zk(C01883_LC.b("HyperMax Color", new Object[0]), c03917_afm.axd()), new C02657_Zi(C01883_LC.b("Make HyperMax Bold", new Object[0]), c03917_afm.axj())).c(C01883_LC.b("Delete Override", new Object[0]), () -> {
                    this.overrides.remove(c03917_afm);
                    runnable.run();
                }));
                ++n;
            }
        }
        return c04238_alp;
    }

    private void awX() {
        this.overrides.add(new C03917_afm(C04615_asv.EFFICIENCY));
    }

    public List<C03916_afl> awY() {
        return this.bba;
    }

    @C04049_aiL(aDU=100)
    private void awZ() {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        ArrayList<C03916_afl> arrayList = new ArrayList<C03916_afl>();
        HashSet<C04615_asv> hashSet = new HashSet<C04615_asv>();
        HashSet<String> hashSet2 = new HashSet<String>();
        for (C03917_afm c03917_afm : this.overrides) {
            if (c03917_afm.getEnabled().isFalse()) continue;
            if (c03917_afm.axa() == C04615_asv.CUSTOM) {
                if (hashSet2.contains(c03917_afm.axk())) continue;
                hashSet2.add(c03917_afm.axk());
            } else {
                if (hashSet.contains((Object)c03917_afm.axa())) continue;
                hashSet.add(c03917_afm.axa());
            }
            arrayList.add(new C03916_afl(c03917_afm.axa(), c03917_afm.axk(), c03917_afm.axe().isTrue() ? c03917_afm.axb() : c04083_ait.globalColor, c03917_afm.axf().isTrue() ? c03917_afm.axc() : c04083_ait.globalMaxColor, c03917_afm.axg().isTrue() ? c03917_afm.axd() : c04083_ait.globalHyperMaxColor, c03917_afm.axh().intValue(), c03917_afm.axi().intValue(), c03917_afm.axj().isTrue()));
        }
        for (C04615_asv c04615_asv : C04615_asv.values()) {
            if (c04615_asv == C04615_asv.CUSTOM || hashSet.contains((Object)c04615_asv) || this.affectUltimateEnchants.isFalse() && c04615_asv.isUltimate()) continue;
            arrayList.add(new C03916_afl(c04615_asv, "", c04083_ait.globalColor, c04083_ait.globalMaxColor, c04083_ait.globalHyperMaxColor, c04615_asv.getMaxLevel(), c04615_asv.getHypermaxLevel(), this.makeHypermaxBold.isTrue()));
        }
        this.bba = arrayList;
    }
}

