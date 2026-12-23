/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04481_aqT
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO color = new C02797_aCO(-1899524);
    private transient C02367_UJ bQI;

    public C04481_aqT() {
        super(C04053_aiP.DUNGEONS);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Spirit Bear Highlight", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enabled.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.color));
    }

    @C04045_aiH
    private void g(C05244_fo c05244_fo) {
        if (c05244_fo.lb()) {
            this.bQI = null;
        }
    }

    @C04049_aiL(aDU=5)
    private void aXF() {
        if (this.bQI != null) {
            return;
        }
        C02402_Us c02402_Us = C05125_db.minecraft;
        if (c02402_Us.UQ() == null) {
            return;
        }
        this.bQI = c02402_Us.kA().getEntities().stream().filter(c02367_UJ -> {
            if (c02367_UJ.XS() && c02367_UJ.WP() && c02367_UJ.WQ()) {
                return C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR()).startsWith("Spirit Bear");
            }
            return false;
        }).findFirst().orElse(null);
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        this.color.awr();
        if (this.bQI == null) {
            return;
        }
        if (this.bQI.isDead()) {
            this.bQI = null;
            return;
        }
        C07034_ci.a(this.bQI, 1.0, -2.09, this.color, 2.0f, false, true, c05228_fY.lY());
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && C04617_asx.isInDungeon();
    }
}

