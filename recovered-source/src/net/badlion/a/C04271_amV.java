/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04270_amU;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3dc;

public class C04271_amV
extends C04054_aiQ {
    private static final float bzh = 10.0f;

    @C04045_aiH
    private void b(C05228_fY c05228_fY) {
        float f2 = C05125_db.minecraft.US().akf();
        if (C05125_db.minecraft.UQ() == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (c02444_Vh == null || c02444_Vh.isEmpty()) {
            return;
        }
        if (!"GYROKINETIC_WAND".equals(C04569_asB.ad(c02444_Vh))) {
            return;
        }
        Vector3dc vector3dc = C04270_amU.fJ(25);
        if (vector3dc == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        int n = c04083_ait.gyroOverlayColor.brd();
        if (c04083_ait.gyroOverlayColor.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n = C06910_W.getChromaColor(c04083_ait.gyroOverlayColor.bre(), 0, 0);
        }
        C06910_W.bindHexColorRGBA(n);
        C07034_ci.a((double)((int)Math.floor(vector3dc.x())) + 0.5, (double)((int)Math.floor(vector3dc.y() + 1.0)), (double)((int)Math.floor(vector3dc.z())) + 0.5, 10.0f, 1.0f, f2);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04054_aiQ.getSkyblockAddons().showGyroOverlay.isTrue();
    }
}

