/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01840_KM;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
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
import net.badlion.a.C04488_aqa;
import net.badlion.a.C04489_aqb;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07015_bv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04434_apZ
extends C04055_aiR {
    private final transient C01878_Ky apf = new C01831_KD(new C01836_KI(new C01840_KM().d(new C01837_KJ((Object)((Object)C02489_WZ.BOLD) + "Trophy Fish Exchange").c(C02489_WZ.GOLD).l(1.1)).b(c01829_KB -> c01829_KB.bq(2.0f).bu(0.0f)).a(new C01837_KJ().cL("Inventory: ").c(C02489_WZ.WHITE), new C01838_KK(new C01834_KG().b(new C01833_KF().cJ("MAGMA_FISH")).b(new C01837_KJ().cL("x").c(C02489_WZ.GRAY)).b(new C01837_KJ().r(() -> C07015_bv.aM(this.bNi)).c(C02489_WZ.GOLD))).v(() -> !this.bNh)).a(new C01837_KJ().cL("Sacks: ").c(C02489_WZ.WHITE), new C01838_KK(new C01834_KG().b(new C01833_KF().cJ("MAGMA_FISH")).b(new C01837_KJ().cL("x").c(C02489_WZ.GRAY)).b(new C01837_KJ().r(() -> C07015_bv.aM(this.bNj)).c(C02489_WZ.GOLD))).v(() -> !this.bNh))).bx(2.0f));
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient boolean bNh;
    private transient int bNi;
    private transient int bNj;

    public C04434_apZ() {
        super("TrophyFishExchange", C04053_aiP.FISHING_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Show Trophy Fish Exchange Rate", new Object[0]), this.enabled);
    }

    @C04045_aiH
    private void d(C05234_fe c05234_fe) {
        this.a(this.apf, true);
    }

    @C04049_aiL(aDU=10)
    private void aVJ() {
        this.bNi = this.aVK();
        this.bNj = this.aVL();
        this.bNh = true;
    }

    private int aVK() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 0;
        }
        return c02374_UQ.YN().getContents().stream().mapToInt(c02444_Vh -> this.je(C04569_asB.ad(c02444_Vh)) * c02444_Vh.getStackSize()).sum();
    }

    private int aVL() {
        return C04083_ait.bhh.baE().entrySet().stream().mapToInt(entry -> this.je((String)entry.getKey()) * (Integer)entry.getValue()).sum();
    }

    private int je(String string) {
        if (string == null) {
            return 0;
        }
        C04488_aqa c04488_aqa = this.jf(string).orElse(null);
        if (c04488_aqa == null) {
            return 0;
        }
        String string2 = string.replace("_" + (Object)((Object)c04488_aqa), "");
        return C04489_aqb.ofId(string2).map(c04489_aqb -> c04489_aqb.getFillet(c04488_aqa)).orElse(0);
    }

    private Optional<C04488_aqa> jf(String string) {
        for (C04488_aqa c04488_aqa : C04488_aqa.values()) {
            if (!string.endsWith("_" + (Object)((Object)c04488_aqa))) continue;
            return Optional.of(c04488_aqa);
        }
        return Optional.empty();
    }

    private boolean aVM() {
        if (!"Trophy Fishing".equals(C04569_asB.bbc().orElse(null))) {
            this.bNh = false;
            return false;
        }
        return true;
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.aVM() && this.enabled.isTrue();
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.MIDDLE_LEFT, 0.1f, 0.5f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Trophy Fish Exchange Rate", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setValue(false);
    }
}

