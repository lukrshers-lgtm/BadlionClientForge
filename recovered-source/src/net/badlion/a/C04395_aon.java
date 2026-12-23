/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04612_ass;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04395_aon
extends C04054_aiQ {
    private static final Vector3ic[] bDX = new Vector3ic[]{new Vector3i(150, 73, 95), new Vector3i(193, 87, 119), new Vector3i(235, 104, 147), new Vector3i(293, 90, 134), new Vector3i(262, 93, 94), new Vector3i(240, 123, 118)};
    private final transient List<Vector3ic> bDY = new ArrayList<Vector3ic>();
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Effigy waypoints", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=20)
    private void update() {
        this.bDY.clear();
        block0: for (C04612_ass.N05863_a n05863_a : C04612_ass.aSz()) {
            if (!n05863_a.baP().startsWith("Effigies: ")) continue;
            String[] stringArray = n05863_a.baN().split(": ");
            if (stringArray.length != 2) {
                return;
            }
            String string = stringArray[1].replaceAll("[^\u00a7a-zA-Z1-9]", "");
            String[] stringArray2 = string.split("\u00a7");
            int n = 0;
            for (String string2 : stringArray2) {
                if (string2.isEmpty() || string2.charAt(0) == 'r') continue;
                if (string2.charAt(0) == '7') {
                    this.bDY.add(bDX[n]);
                }
                if (++n >= bDX.length) continue block0;
            }
        }
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        for (Vector3ic vector3ic : this.bDY) {
            C07034_ci.a((double)vector3ic.x(), (double)vector3ic.y(), (double)vector3ic.z(), 1.0, 7.0, 1.0, C02489_WZ.RED.getModColor(), false, 3.0f, false, c05228_fY.lY());
        }
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

