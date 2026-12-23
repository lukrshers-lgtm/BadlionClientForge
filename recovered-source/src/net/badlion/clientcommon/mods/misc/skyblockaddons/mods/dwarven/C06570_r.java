/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07002_bi;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class C06570_r
extends C04084_aiu {
    private final transient MutableInt[] bHM = new MutableInt[3];
    private transient C04083_ait bGg;

    public C06570_r() {
        super("MetalDetectorDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.6594f, 0.375f, 265.0f, 84.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        if (C05125_db.getInstance().fD().isOpen() && C04617_asx.isOnSkyblock()) {
            return this.bGg.isEnabled() && this.bGg.minesOfDivanMetalDetectorHelper.isTrue();
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return this.bGg.isEnabled() && c04617_asx == C04617_asx.MINES_OF_DIVAN && this.bGg.minesOfDivanMetalDetectorHelper.isTrue();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Metal Detector Helper", new Object[0]);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.minesOfDivanMetalDetectorHelper.setValue(false);
        c04083_ait.minesOfDivanAllToolsAlert.setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            String string;
            this.aDZ();
            int n = 3;
            int n2 = 0;
            Set<Vector3i> set = C04083_ait.bhu.aEe();
            double d2 = C04083_ait.bhu.aEg();
            String string2 = C01883_LC.b("Possible Blocks: {0}", set.size());
            String string3 = d2 == 0.0 ? C01883_LC.b("Hold the metal detector", new Object[0]) : C01883_LC.b("Pinged Distance: {0}", d2);
            if (set.isEmpty()) {
                string = C01883_LC.b("Move to another block", new Object[0]);
            } else if (set.size() != 1) {
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                Vector3d vector3d = C07002_bi.Z(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ());
                string = C04083_ait.bhu.aEf().contains(vector3d) || set.size() > 1 ? C01883_LC.b("Move to another block", new Object[0]) : C01883_LC.b("Stand still", new Object[0]);
            } else {
                string = C01883_LC.b("Predicted Distance: {0}", this.c(set.iterator().next()));
            }
            this.a(this.bHM[n2++], 15.0f, (float)n, string2, set.size() == 1 ? C02489_WZ.GREEN.getModColor() : C02489_WZ.RED.getModColor());
            this.a(this.bHM[n2++], 15.0f, (float)(n + 13), string3, d2 != 0.0 ? C02489_WZ.GREEN.getModColor() : C02489_WZ.RED.getModColor());
            this.a(this.bHM[n2], 15.0f, (float)(n + 26), string, set.size() == 1 ? C02489_WZ.GREEN.getModColor() : C02489_WZ.RED.getModColor());
            this.aEa();
        }
    }

    private String c(Vector3i vector3i) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        double d2 = c02374_UQ.lO() - (double)vector3i.x;
        double d3 = c02374_UQ.lP() - (double)vector3i.y;
        double d4 = c02374_UQ.lQ() - (double)vector3i.z;
        double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        StringBuilder stringBuilder = new StringBuilder();
        int n = (int)d5;
        int n2 = (int)((d5 - (double)n) * 10.0);
        stringBuilder.append(n);
        if (n2 != 0) {
            stringBuilder.append(".").append(n2);
        }
        stringBuilder.append("m");
        return stringBuilder.toString();
    }
}

