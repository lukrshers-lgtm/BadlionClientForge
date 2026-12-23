/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04395_aon;
import net.badlion.a.C04397_aop;
import net.badlion.a.C04398_aoq;
import net.badlion.a.C04400_aos;
import net.badlion.a.C04401_aot;
import net.badlion.a.C04402_aou;

public class C04396_aoo
extends C04054_aiQ {
    @C02746_aBQ
    @C04056_aiS
    private final C04395_aon effigyWaypoints = new C04395_aon();
    @C02746_aBQ
    @C04056_aiS
    private final C04398_aoq vampireSlayerBox = new C04398_aoq();
    @C02746_aBQ
    @C04056_aiS
    private final C04401_aot vampireSlayerSteakStakeAlert = new C04401_aot();
    @C02746_aBQ
    @C04056_aiS
    private final C04402_aou vampireSlayerTwinclawsAlert = new C04402_aou();
    @C02746_aBQ
    @C04056_aiS
    private final C04400_aos vampireSlayerKillerSpringHighlight = new C04400_aos();
    @C02746_aBQ
    @C04056_aiS
    private final C04397_aop vampireSlayerBloodIchorHighlight = new C04397_aop();

    public C04396_aoo() {
        super(C04053_aiP.RIFT);
    }

    @Override
    public List<C02584_YO<?, ?>> D(Runnable runnable) {
        return Collections.singletonList(this.B(runnable));
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        this.aDX().forEach(c04054_aiQ -> arrayList.addAll(c04054_aiQ.D(runnable)));
        return new C04238_alp(C01883_LC.b("Vampire Slayer", new Object[0]), this.aDW(), runnable).ae(arrayList);
    }
}

