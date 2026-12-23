/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C02378_UU;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3i;

public class C04390_aoi
extends C04054_aiQ {
    private static final Vector3i[] bDA = new Vector3i[]{new Vector3i(-110, 69, 34), new Vector3i(-109, 69, 35), new Vector3i(-109, 69, 36), new Vector3i(-109, 69, 37), new Vector3i(-110, 69, 38)};
    private static final int bDB = 1;
    private static final int bDC = 8;
    private static final int bDD = 7;
    private int[] bDE = null;

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.bDE == null) {
            return;
        }
        int n = 0;
        for (Vector3i vector3i : bDA) {
            C07034_ci.a((double)vector3i.x + 0.5, vector3i.y + 1, (double)vector3i.z + 0.5, "" + this.bDE[n], false, true, true, false, c05228_fY.lY());
            ++n;
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (!C04617_asx.isInTheRift() || c04083_ait.riftRuneTreeSolver.isFalse()) {
            this.bDE = null;
            return;
        }
        int[] nArray = this.aRe();
        if (nArray == null) {
            return;
        }
        this.bDE = this.o(nArray);
    }

    private int[] o(int[] nArray) {
        for (int i = 0; i < 8; ++i) {
            int n;
            int[] nArray2 = (int[])nArray.clone();
            int[] nArray3 = new int[5];
            nArray3[0] = i;
            this.d(nArray2, 0, i);
            for (n = 1; n < 5; ++n) {
                nArray3[n] = 7 * nArray2[n - 1] % 8;
                this.d(nArray2, n, nArray3[n]);
            }
            n = 1;
            for (int n2 : nArray2) {
                if (n2 == 0) continue;
                n = 0;
            }
            if (n == 0) continue;
            return nArray3;
        }
        return null;
    }

    private void d(int[] nArray, int n, int n2) {
        if (n > 0) {
            nArray[n - 1] = (nArray[n - 1] + n2) % 8;
        }
        nArray[n] = (nArray[n] + n2) % 8;
        if (n < 4) {
            nArray[n + 1] = (nArray[n + 1] + n2) % 8;
        }
    }

    private int[] aRe() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return null;
        }
        int[] nArray = new int[5];
        int n = 0;
        for (Vector3i vector3i : bDA) {
            int n2;
            C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(vector3i.x, vector3i.y, vector3i.z);
            C02378_UU c02378_UU = c02599_Yd.l(c02554_Xl);
            if (c02378_UU == null) {
                return null;
            }
            Integer n3 = c02378_UU.ZE();
            if (n3 == null) {
                return null;
            }
            nArray[n] = n2 = (n3 / 2 + 14) % 8;
            ++n;
        }
        return nArray;
    }
}

