/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02658_Zj;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04447_apm;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04550_arj
extends C04055_aiR {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    @C02746_aBQ
    @C04051_aiN
    private C02489_WZ prefixColor = C02489_WZ.WHITE;
    @C02746_aBQ
    @C04051_aiN
    private C02489_WZ valueColor = C02489_WZ.WHITE;
    private transient int bSs = 0;
    private transient long bSt = -1L;
    private final transient C01878_Ky bHE = new C01831_KD(new C01836_KI(new C01834_KG(true).b(new C01834_KG().b(new C01836_KI(new C01837_KJ().r(() -> C01883_LC.b("Visitors:{0}", " ")).t(() -> this.prefixColor)).by(2.0f)).b(new C01837_KJ().r(() -> String.valueOf(this.bSs)).t(() -> this.valueColor))).b(new C01834_KG().b(new C01836_KI(new C01837_KJ().r(() -> (Object)((Object)C02489_WZ.STRIKETHROUGH) + "---------------").t(() -> this.prefixColor)).by(2.0f))).b(new C01834_KG().b(new C01838_KK(new C01836_KI(new C01837_KJ().r(() -> C01883_LC.b("Next Visitor:", new Object[0])).t(() -> this.prefixColor)).by(2.0f)).v(this::aYS))).b(new C01834_KG().b(new C01836_KI(new C01837_KJ().r(() -> this.bSt <= -1L ? C01883_LC.b("Queue Full!", new Object[0]) : C01883_LC.b("Regular:{0}", " ")).t(() -> this.aYS() ? C02489_WZ.RED : this.prefixColor)).by(2.0f)).b(new C01834_KG(true).b(new C01838_KK(new C01837_KJ().r(() -> C07045_ct.a(this.bSt, true)).t(() -> this.aYS() ? C02489_WZ.RED : this.valueColor)).v(() -> this.bSt <= -1L)))).b(new C01838_KK(new C01834_KG().b(new C01836_KI(new C01837_KJ().r(() -> C01883_LC.b("Active:{0}", " ")).t(() -> this.prefixColor)).by(2.0f)).b(new C01837_KJ().r(() -> C07045_ct.a(this.bSt / 3L, true)).t(() -> this.valueColor))).v(this::aYS))).bx(4.0f)).g(() -> this.backgroundColor);

    public C04550_arj() {
        super("GardenVisitorDisplay", C04053_aiP.FARMING);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Visitor Display", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enabled.isTrue(), new C02668_Zt(C01883_LC.b("Background Color", new Object[0]), this.backgroundColor), new C02658_Zj(C01883_LC.b("Prefix Color", new Object[0]), this.prefixColor, c02489_WZ -> {
            this.prefixColor = c02489_WZ;
        }), new C02658_Zj(C01883_LC.b("Value Color", new Object[0]), this.valueColor, c02489_WZ -> {
            this.valueColor = c02489_WZ;
        }));
    }

    @C04045_aiH
    private void d(C05227_fX c05227_fX) {
        this.bSt = -1L;
    }

    @C04045_aiH
    private void c(C05206_fC c05206_fC) {
        this.e(this.bHE);
    }

    @C04049_aiL(aDU=5)
    private void aXF() {
        Optional<C04447_apm> optional = C04083_ait.bhB.iA("Visitors");
        if (!optional.isPresent()) {
            return;
        }
        C04447_apm c04447_apm = optional.get();
        this.bSs = (int)c04447_apm.aSL().stream().filter(string -> !string.trim().startsWith("Next Visitor: ")).count();
        Optional<String> optional2 = c04447_apm.iF("Next Visitor");
        if (!optional2.isPresent()) {
            this.bSt = -1L;
            return;
        }
        String string2 = optional2.get();
        int n = C04569_asB.kf(string2);
        if (n == 0) {
            this.bSt = -1L;
            return;
        }
        this.bSt = (long)n * 1000L;
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Visitor Display", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && this.enabled.isTrue();
    }

    private boolean aYS() {
        return this.bSt == -1L;
    }
}

