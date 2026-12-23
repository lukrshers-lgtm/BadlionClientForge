/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector2i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04553_arm;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector2i;

public class C04552_arl
extends C04054_aiQ {
    private static final int bSu = 94;
    private static final C02797_aCO brp = new C02797_aCO(-65536);
    private static final C02797_aCO bSv = new C02797_aCO(0x55FF0000);
    private static final C02797_aCO bSw = new C02797_aCO(0x22FF0000);
    private static final Map<Integer, Vector2i> bSx = new C04553_arm();
    private final transient List<Integer> bSy = new ArrayList<Integer>();
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient boolean bSz;

    public C04552_arl() {
        super(C04053_aiP.FARMING_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Garden Plots With Pests", new Object[0]), this.enabled), this.aDW(), runnable).b(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Warp To Plot With Pests Keybind", new Object[0]), C04054_aiQ.getSkyblockAddons().warpInfectedGardenPlotKeybind)});
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && this.bSz;
    }

    @C04049_aiL(aDU=10, aDS=true)
    private void aZd() {
        if (this.enabled.isFalse() || !super.isEnabled()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            this.bSz = false;
            return;
        }
        for (int i = 0; i < 9; ++i) {
            C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(i);
            String string = C04569_asB.ad(c02444_Vh);
            if (string == null || !string.endsWith("_VACUUM") && !string.contains("_VACUUM_")) continue;
            this.bSz = true;
            return;
        }
        this.bSz = false;
    }

    @C04049_aiL(aDU=10)
    private void update() {
        String string = C04083_ait.bhB.iA("Pests").flatMap(c04447_apm -> c04447_apm.iF("Plots")).orElse("");
        String[] stringArray = string.split(", ");
        this.bSy.clear();
        for (String string2 : stringArray) {
            C07015_bv.mB(string2).ifPresent(this.bSy::add);
        }
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        for (int n : this.bSy) {
            Vector2i vector2i = bSx.get(n);
            if (vector2i == null) continue;
            C02797_aCO c02797_aCO = bSv;
            if (c02374_UQ.lO() > (double)vector2i.x() && c02374_UQ.lO() < (double)(vector2i.x() + 94) && c02374_UQ.lQ() > (double)vector2i.y() && c02374_UQ.lQ() < (double)(vector2i.y() + 94)) {
                c02797_aCO = bSw;
            }
            C07034_ci.a((double)vector2i.x(), 67.0, (double)vector2i.y(), 94.0, 10.0, 94.0, c02797_aCO, true, 3.0f, true, c05228_fY.lY());
            C07034_ci.a((double)vector2i.x(), 67.0, (double)vector2i.y(), 94.0, 10.0, 94.0, brp, false, 3.0f, false, c05228_fY.lY());
        }
    }

    public void aZe() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.bSy.isEmpty()) {
            C05125_db.minecraft.UQ().f(C06942_ab.mr(C01883_LC.b("{0}You don't have any active pests in your garden!", new Object[]{C02489_WZ.RED})));
            return;
        }
        C05125_db.minecraft.UQ().dP("/plottp " + this.bSy.get(0));
    }
}

