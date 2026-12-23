/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04477_aqP
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO color = new C02797_aCO(-256);
    @C02754_aBY(bpX="4.4.1")
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean hideNonStarredMobsNametags = new MutableBoolean(false);
    private final transient List<C02367_UJ> bQq = new ArrayList<C02367_UJ>();

    public C04477_aqP() {
        super(C04053_aiP.DUNGEONS);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Starred Mobs", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Non-Starred Mobs Nametags", new Object[0]), this.hideNonStarredMobsNametags)}).b(this.enabled.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.color));
    }

    @C04045_aiH
    private void b(C05227_fX c05227_fX) {
        this.bQq.clear();
    }

    @C04049_aiL(aDU=5)
    private void aXF() {
        this.bQq.clear();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!c02367_UJ.XS() || !c02367_UJ.WP() || !c02367_UJ.WQ() || !c02367_UJ.WR().contains("\u272f") || !c02367_UJ.WR().contains("\u2764")) continue;
            this.bQq.add(c02367_UJ);
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        this.color.awr();
        for (C02367_UJ c02367_UJ : this.bQq) {
            if (c02367_UJ.isDead()) continue;
            double d2 = -2.09;
            if (c02367_UJ.WR().contains("Fels")) {
                d2 = -3.09;
            } else if (c02367_UJ.WR().contains("Wither")) {
                d2 = -2.49;
            }
            C07034_ci.a(c02367_UJ, 1.0, d2, this.color, 2.0f, false, true, c05228_fY.lY());
        }
    }

    public boolean U(C02367_UJ c02367_UJ) {
        if (C04617_asx.isInDungeon() && c02367_UJ != null && c02367_UJ.WP() && !C04083_ait.bhE.aJD().aKr() && this.hideNonStarredMobsNametags.isTrue() && c02367_UJ.WQ()) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
            return !string.startsWith("\u272f") && string.contains("\u2764") && !string.contains("Shadow Assassin");
        }
        return false;
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && C04617_asx.isInDungeon();
    }
}

