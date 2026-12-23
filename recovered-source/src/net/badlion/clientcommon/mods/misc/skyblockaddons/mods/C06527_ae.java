/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Optional;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07015_bv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06527_ae
extends C04055_aiR {
    private static final C02444_Vh bJo = C05125_db.minecraft.UX().b(C02449_Vm.FEATHER);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enableQuiverDisplay = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean iconOnly = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    private final transient C01833_KF bJp = new C01833_KF(bJo).j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).k(0.4).k(() -> this.iconOnly.isTrue());
    private final transient C01837_KJ bJq = new C01837_KJ().r(() -> C01883_LC.b("No Arrows Found", new Object[0]));
    private final transient C01878_Ky bHE = new C01831_KD(new C01836_KI(new C01834_KG(C01834_KG.N02625_a.CENTER).b(this.bJp).b(new C01838_KK(this.bJq).v(() -> this.iconOnly.isTrue()))).bz(1.0f)).g(() -> this.backgroundColor);
    private transient String bmg = "";

    public C06527_ae() {
        super("QuiverDisplay", C04053_aiP.HUD_START);
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Quiver Display", new Object[0]), this.enableQuiverDisplay, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enableQuiverDisplay.isTrue(), new C02657_Zi(C01883_LC.b("Compact Mode", new Object[0]), this.iconOnly), new C02668_Zt(C01883_LC.b("Background Color", new Object[0]), this.backgroundColor));
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
        this.e(this.bHE);
    }

    @C04045_aiH
    private void k(C05223_fT c05223_fT) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(8);
        if (c02444_Vh.isEmpty()) {
            return;
        }
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf == null || c02442_Vf.aaC().orElse(null) != C02449_Vm.FEATHER) {
            return;
        }
        String string = "Active Arrow:";
        String string3 = c02444_Vh.dB(false).stream().filter(string2 -> C02489_WZ.getTextWithoutFormattingCodes(string2).contains(string)).findFirst().orElse(null);
        if (string3 == null) {
            return;
        }
        String string4 = string3.replace(string, "").trim();
        this.bJq.cL(string4.replace(" Arrow", ""));
        String[] stringArray = C02489_WZ.getTextWithoutFormattingCodes(string4).split("\\(");
        String string5 = stringArray[0].trim();
        if (stringArray.length == 2) {
            try {
                int n = Integer.parseInt(stringArray[1].replace(")", "").replace(",", ""));
                this.bJp.cK(C07015_bv.aJ(n));
            }
            catch (NumberFormatException numberFormatException) {}
        } else {
            this.bJp.cK("");
        }
        if (!C04083_ait.bhy.aGi() || string5.equals(this.bmg)) {
            return;
        }
        Optional<C02444_Vh> optional = C04083_ait.bhy.aFL().values().stream().filter(c04364_aoI -> c04364_aoI.aSg().equals(string5)).map(C04364_aoI::BB).findFirst();
        if (optional.isPresent()) {
            this.bJp.d(optional.get());
            this.bmg = string5;
        } else {
            this.bJp.d(bJo);
        }
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Quiver Display", new Object[0]);
    }

    @Override
    public void disable() {
        this.enableQuiverDisplay.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && !C04617_asx.isInTheRift() && this.enableQuiverDisplay.isTrue();
    }
}

