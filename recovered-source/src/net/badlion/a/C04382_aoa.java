/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04383_aob;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04382_aoa
extends C04054_aiQ {
    private static final String bCO = "blc/skyblock/rift/mirrorverse.json";
    private static final Logger LOGGER = LogManager.getLogger(C04382_aoa.class);
    private static final C02797_aCO bCW = new C02797_aCO(-16711936);
    private static final C02797_aCO bCX = new C02797_aCO(-65536);
    private static final C02797_aCO bCY = new C02797_aCO(-12255488);
    private final Set<Integer> bCZ = new HashSet<Integer>();
    private N05567_b[] bDa = new N05567_b[0];
    private N05566_a[] bDb = new N05566_a[0];
    private N05568_c[] bDc = new N05568_c[0];

    public C04382_aoa() {
        InputStream inputStream = C07072_x.getResourceAsStream(bCO);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                int[] nArray;
                int n;
                Map map = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C04383_aob(this).getType());
                List list = (List)map.get("lavaParkour");
                List list2 = (List)map.get("lavaMaze");
                List list3 = (List)map.get("lazarBlocks");
                this.bDa = new N05567_b[list.size()];
                for (n = 0; n < list.size(); ++n) {
                    nArray = (int[])list.get(n);
                    this.bDa[n] = new N05567_b(nArray[0], nArray[1], nArray[2]);
                }
                this.bDb = new N05566_a[list2.size()];
                for (n = 0; n < list2.size(); ++n) {
                    nArray = (int[])list2.get(n);
                    this.bDb[n] = new N05566_a(nArray[0], nArray[1]);
                }
                this.bDc = new N05568_c[list3.size()];
                for (n = 0; n < list3.size(); ++n) {
                    nArray = (int[])list3.get(n);
                    this.bDc[n] = new N05568_c(nArray[0], nArray[1], nArray[2]);
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the mirrorverse file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the mirrorverse file!");
        }
    }

    /*
     * WARNING - void declaration
     */
    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        void var9_16;
        if (C04617_asx.getCurrentLocation() != C04617_asx.MIRROR_VERSE) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.mirrorVerseSolverEnabled.isFalse()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        for (N05566_a object : this.bDb) {
            object.cM(f2);
        }
        for (N05568_c d2 : this.bDc) {
            d2.cM(f2);
        }
        if (c02374_UQ.lO() >= -121.0) {
            this.bCZ.clear();
        }
        int n = 0;
        N05567_b[] n05567_bArray = this.bDa;
        int n2 = n05567_bArray.length;
        boolean bl = false;
        while (var9_16 < n2) {
            N05567_b n05567_b = n05567_bArray[var9_16];
            boolean bl2 = n05567_b.l(c02374_UQ);
            if (bl2) {
                this.bCZ.add(n);
            }
            if (bl2 || !this.bCZ.contains(n)) {
                n05567_b.cM(f2);
            }
            ++n;
            ++var9_16;
        }
        for (C02367_UJ c02367_UJ : c02599_Yd.e(-118.0, 51.0, -128.0, -107.0, 60.0, -117.0)) {
            if (c02367_UJ.Xe() || c02367_UJ.WD() || c02367_UJ.WP()) continue;
            double d2 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
            double d3 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2 + 0.02;
            double d4 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
            double d5 = 1.0;
            double d6 = c02367_UJ.getHeight();
            if (c02367_UJ.Xj()) {
                d5 = 0.5;
                d6 /= 2.0;
            }
            d4 = -116.5 - (d4 + 116.5);
            C02797_aCO c02797_aCO = c02367_UJ.Xj() ? bCY : (c02367_UJ.Xr() ? bCX : bCW);
            C07034_ci.a(d2 - d5 / 2.0, d3, d4 - d5 / 2.0, d5, d6, d5, c02797_aCO, false, 3.0f, true, f2);
        }
    }

    private static class N05568_c {
        private static final C02797_aCO akT = new C02797_aCO(-16711936);
        private static final C02797_aCO bDe = new C02797_aCO(0x5500FF00);
        public final int x;
        public final int y;
        public final int z;

        public N05568_c(int n, int n2, int n3) {
            this.x = n;
            this.y = n2;
            this.z = n3;
        }

        public void cM(float f2) {
            C07034_ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, akT, false, 3.0f, true, f2);
            C07034_ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, bDe, true, true, f2);
        }
    }

    private static class N05566_a {
        private static final C02797_aCO akT = new C02797_aCO(0x6600FF00);
        public final int x;
        public final int z;

        public N05566_a(int n, int n2) {
            this.x = n;
            this.z = n2;
        }

        public void cM(float f2) {
            C07034_ci.a((double)this.x + 0.01, 52.0, (double)this.z + 0.01, 0.98, 0.0, 0.98, akT, true, true, f2);
        }
    }

    private static class N05567_b {
        private static final C02797_aCO akT = new C02797_aCO(0x6600FF00);
        public final int x;
        public final int y;
        public final int z;

        public N05567_b(int n, int n2, int n3) {
            this.x = n;
            this.y = n2;
            this.z = n3;
        }

        public void cM(float f2) {
            C07034_ci.a((double)(this.x - 1), (double)this.y, (double)(this.z - 1), 2.0, 1.0, 2.0, akT, true, true, f2);
        }

        public boolean l(C02374_UQ c02374_UQ) {
            return c02374_UQ.lO() > (double)(this.x - 1) && c02374_UQ.lP() > (double)this.y && c02374_UQ.lQ() > (double)(this.z - 1) && c02374_UQ.lO() < (double)(this.x + 1) && c02374_UQ.lP() < (double)(this.y + 2) && c02374_UQ.lQ() < (double)(this.z + 1);
        }
    }
}

