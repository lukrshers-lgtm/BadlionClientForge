/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01831_KD;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05097_d;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04551_ark
extends C04055_aiR {
    private final transient C01878_Ky apf = new C01831_KD(new C01836_KI(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01833_KF().cJ("PEST_REPELLENT").cV(true).j(1.5)).b(new C01837_KJ().r(() -> " " + this.bMO).t(() -> this.bMP))).bx(4.0f));
    private transient String bMO = "";
    private transient C02489_WZ bMP = C02489_WZ.AQUA;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);

    public C04551_ark() {
        super("PestRepellentDuration", C04053_aiP.HUD_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Pest Repellent Duration", new Object[0]), this.enabled);
    }

    private long aZc() {
        return C04083_ait.bhB.iA("Pests").flatMap(c04447_apm -> c04447_apm.iF("Repellent")).map(string -> {
            String[] stringArray = string.split(" ");
            if (stringArray.length < 2) {
                return 0;
            }
            String string2 = stringArray[1].replace("(", "").replace(")", "");
            return C04569_asB.kf(string2) * 1000;
        }).orElse(0).intValue();
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
        this.e(this.apf);
    }

    @C04049_aiL(aDU=20)
    private void update() {
        long l = this.aZc();
        this.bMP = this.ag(l);
        this.bMO = this.af(l);
    }

    private String af(long l) {
        if (l <= 0L) {
            return C01883_LC.b("Expired!", new Object[0]);
        }
        return l / 60000L + "m";
    }

    private C02489_WZ ag(long l) {
        if (l <= 0L) {
            return C02489_WZ.RED;
        }
        if (l <= 600000L) {
            return C02489_WZ.YELLOW;
        }
        return C02489_WZ.GREEN;
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_RIGHT, 0.9953125f, 0.6f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Pest Repellent Duration", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue();
    }
}

