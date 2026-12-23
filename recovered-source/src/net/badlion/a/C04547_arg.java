/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01833_KF;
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
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04547_arg
extends C04055_aiR {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean timerEnabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean iconOnly = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    @C02746_aBQ
    @C04051_aiN
    private C02489_WZ prefixColor = C02489_WZ.WHITE;
    @C02746_aBQ
    @C04051_aiN
    private C02489_WZ timerColor = C02489_WZ.WHITE;
    private transient long bSe = 0L;
    private final transient C01878_Ky bHE = new C01831_KD(new C01836_KI(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01833_KF().cJ("SPRAYONATOR").j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).cV(true)).b(new C01838_KK(new C01836_KI(new C01837_KJ().r(() -> C01883_LC.b("Last Pest:", new Object[0])).t(() -> this.prefixColor)).by(2.0f)).v(() -> this.iconOnly.isTrue())).b(new C01836_KI(new C01837_KJ().r(() -> {
        long l = this.bSe == 0L ? 0L : System.currentTimeMillis() - this.bSe;
        return " " + C07045_ct.formatTime(l);
    }).t(() -> this.bSe == 0L ? C02489_WZ.RED : this.timerColor)).o(() -> Float.valueOf(this.iconOnly.isTrue() ? 1.0f : 0.0f)))).bx(4.0f)).g(() -> this.backgroundColor);
    @C04045_aiH
    private transient C04170_aka.N05315_a bSf = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH).ab(Arrays.asList("GROSS! ", "EWW! ", "YUCK! ")).aHV().a((c04171_akb, matcher) -> {
        String string = c04171_akb.bqA;
        if (!string.contains("Pest") || string.contains("While you were offline")) {
            return;
        }
        this.bSe = System.currentTimeMillis();
    });

    public C04547_arg() {
        super("PestTimer", C04053_aiP.FARMING);
    }

    @C04045_aiH
    private void d(C05227_fX c05227_fX) {
        this.bSe = 0L;
    }

    @C04045_aiH
    private void c(C05206_fC c05206_fC) {
        this.e(this.bHE);
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Pest Spawn Timer", new Object[0]), this.timerEnabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.timerEnabled.isTrue(), new C02657_Zi(C01883_LC.b("Compact Mode", new Object[0]), this.iconOnly, mutableBoolean -> runnable.run()), new C02668_Zt(C01883_LC.b("Background Color", new Object[0]), this.backgroundColor)).b(this.iconOnly.isFalse(), new C02658_Zj(C01883_LC.b("Prefix Color", new Object[0]), this.prefixColor, c02489_WZ -> {
            this.prefixColor = c02489_WZ;
        })).b((C02584_YO<?, ?>)new C02658_Zj(C01883_LC.b("Timer Color", new Object[0]), this.timerColor, c02489_WZ -> {
            this.timerColor = c02489_WZ;
        }));
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Pest Spawn Timer", new Object[0]);
    }

    @Override
    public void disable() {
        this.timerEnabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && this.timerEnabled.isTrue();
    }
}

