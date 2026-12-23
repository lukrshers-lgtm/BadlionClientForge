/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class C04536_arV
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C04536_arV.class);
    private static C02599_Yd bVi;
    private static Vector3i bVj;
    private static Set<Vector3i> bVk;
    private static Set<Vector3i> bVl;
    private static Set<Vector3i> bVm;

    public C04536_arV() {
        super("TeleportPadSolver", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT && C04617_asx.isInDungeon()) {
            this.aZO();
            this.aZN();
        }
    }

    private void aZN() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null || bVj == null) {
            return;
        }
        int n = C02524_XH.w(c02374_UQ.lO());
        int n2 = 69;
        int n3 = C02524_XH.w(c02374_UQ.lQ());
        C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2, n3));
        if (c02541_XY.alX().akM()) {
            bVl.add(new Vector3i(n, n2, n3));
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableTeleportPadSolver.isTrue();
    }

    private void aZO() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        if (bVi != null && bVi != c02599_Yd) {
            bVi = null;
            bVj = null;
            bVk = null;
            bVl = null;
            bVm = null;
        }
        if (bVj != null) {
            return;
        }
        int n = C02524_XH.w(c02374_UQ.lO());
        int n2 = C02524_XH.w(c02374_UQ.lQ());
        boolean bl = false;
        int n3 = 0;
        int n4 = 69;
        HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
        block0: for (int i = -5; i < 5; ++i) {
            for (int j = -5; j < 5; ++j) {
                C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n + i, n4, n2 + j));
                if (!c02541_XY.alX().akM()) continue;
                hashSet.add(new Vector3i(n + i, n4, n2 + j));
                if (++n3 < 2) continue;
                bl = true;
                continue block0;
            }
        }
        if (bl) {
            HashSet<Vector3i> hashSet2 = new HashSet<Vector3i>();
            for (C02541_XY c02541_XY : new ArrayList(hashSet)) {
                this.a(c02599_Yd, hashSet2, (Vector3i)c02541_XY);
            }
            int n5 = hashSet2.size();
            if (n5 >= 25) {
                bVi = c02599_Yd;
                bVk = hashSet2;
                bVl = new HashSet<Vector3i>();
                bVm = new HashSet<Vector3i>(hashSet2);
                long l = 0L;
                long l2 = 0L;
                for (Vector3i vector3i : hashSet2) {
                    l += (long)vector3i.x;
                    l2 += (long)vector3i.z;
                }
                bVj = new Vector3i((int)(l / (long)n5), n4, (int)(l2 / (long)n5));
                LOGGER.info("[SBA Dungeons] Found " + bVk.size() + " teleport pad locations");
            }
        }
    }

    private void a(C02599_Yd c02599_Yd, Set<Vector3i> set, Vector3i vector3i) {
        this.a(c02599_Yd, set, vector3i.x - 2, vector3i.y, vector3i.z);
        this.a(c02599_Yd, set, vector3i.x + 2, vector3i.y, vector3i.z);
        this.a(c02599_Yd, set, vector3i.x, vector3i.y, vector3i.z - 2);
        this.a(c02599_Yd, set, vector3i.x, vector3i.y, vector3i.z + 2);
        this.a(c02599_Yd, set, vector3i.x - 6, vector3i.y, vector3i.z);
        this.a(c02599_Yd, set, vector3i.x + 6, vector3i.y, vector3i.z);
        this.a(c02599_Yd, set, vector3i.x, vector3i.y, vector3i.z - 6);
        this.a(c02599_Yd, set, vector3i.x, vector3i.y, vector3i.z + 6);
    }

    private void a(C02599_Yd c02599_Yd, Set<Vector3i> set, int n, int n2, int n3) {
        C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2, n3));
        if (c02541_XY.alX().akM()) {
            Vector3i vector3i;
            C02541_XY c02541_XY2 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n + 1, n2, n3 + 1));
            C02541_XY c02541_XY3 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n + 1, n2, n3 - 1));
            C02541_XY c02541_XY4 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n - 1, n2, n3 + 1));
            C02541_XY c02541_XY5 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n - 1, n2, n3 - 1));
            if (c02541_XY2.alX().akY()) {
                vector3i = new Vector3i(n + 1, n2, n3 + 1);
            } else if (c02541_XY3.alX().akY()) {
                vector3i = new Vector3i(n + 1, n2, n3 - 1);
            } else if (c02541_XY4.alX().akY()) {
                vector3i = new Vector3i(n - 1, n2, n3 + 1);
            } else if (c02541_XY5.alX().akY()) {
                vector3i = new Vector3i(n - 1, n2, n3 - 1);
            } else {
                return;
            }
            if (set.add(vector3i)) {
                this.a(c02599_Yd, set, new Vector3i(n, n2, n3));
            }
        }
    }

    public void cM(float f2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || bVj == null) {
            return;
        }
        if (bVj.distanceSquared(C02524_XH.w(c02374_UQ.lO()), C02524_XH.w(c02374_UQ.lP()), C02524_XH.w(c02374_UQ.lQ())) > 900L) {
            return;
        }
        Vector3i vector3i = bVm.size() == 1 ? bVm.iterator().next() : null;
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        C02496_Wg c02496_Wg = C05125_db.ja;
        Vector3i vector3i2 = bVl.iterator();
        while (vector3i2.hasNext()) {
            Vector3i vector3i3 = vector3i2.next();
            C07034_ci.a((Vector3ic)vector3i3, c04083_ait.teleportPadSolverOutlineColor, 2.0f, false, true, f2);
        }
        if (vector3i != null && (vector3i2 = C04536_arV.al(vector3i.x(), 69, vector3i.z())) != null) {
            C07034_ci.a((Vector3ic)vector3i2, c04083_ait.teleportPadSolverCorrectColor, true, false, f2);
        }
        GL11.glLineWidth((float)1.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    public void aZP() {
        if (!this.isEnabled() || !C04617_asx.isInDungeon()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || bVj == null) {
            return;
        }
        int n = C02524_XH.w(c02374_UQ.lO());
        int n2 = 69;
        int n3 = C02524_XH.w(c02374_UQ.lQ());
        boolean bl = false;
        for (Vector3i vector3i : bVk) {
            if (vector3i.distanceSquared(n, n2, n3) != 0L) continue;
            bl = true;
            Vector3i vector3i2 = C04536_arV.al(vector3i.x(), 69, vector3i.z());
            if (vector3i2 == null) break;
            bVl.add(vector3i2);
            break;
        }
        if (!bl) {
            return;
        }
        if (bVm.size() == 1) {
            return;
        }
        if (c02374_UQ.lP() != 69.5 || Math.abs(c02374_UQ.lO() % 1.0) != 0.5 || Math.abs(c02374_UQ.lQ() % 1.0) != 0.5 || bVj.distanceSquared(C02524_XH.w(c02374_UQ.lO()), C02524_XH.w(c02374_UQ.lP()), C02524_XH.w(c02374_UQ.lQ())) > 900L) {
            return;
        }
        Vector3dc vector3dc = c02374_UQ.WN();
        vector3dc = vector3dc.sub(0.0, vector3dc.y(), 0.0, new Vector3d());
        vector3dc = vector3dc.normalize(0.2, new Vector3d());
        double d2 = c02374_UQ.lO() + vector3dc.x() * 5.0;
        double d3 = c02374_UQ.lQ() + vector3dc.z() * 5.0;
        HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
        for (int i = 0; i < 150; ++i) {
            d2 += vector3dc.x();
            d3 += vector3dc.z();
            for (Vector3i vector3i : bVm) {
                if (vector3i.distanceSquared(C02524_XH.w(d2), n2, C02524_XH.w(d3)) != 0L) continue;
                hashSet.add(vector3i);
            }
        }
        bVm = hashSet.isEmpty() ? new HashSet<Vector3i>(bVk) : hashSet;
    }

    private static Vector3i al(int n, int n2, int n3) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n + 1, n2, n3 + 1));
        C02541_XY c02541_XY2 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n + 1, n2, n3 - 1));
        C02541_XY c02541_XY3 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n - 1, n2, n3 + 1));
        C02541_XY c02541_XY4 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n - 1, n2, n3 - 1));
        if (c02541_XY.alX().akM()) {
            return new Vector3i(n + 1, n2, n3 + 1);
        }
        if (c02541_XY2.alX().akM()) {
            return new Vector3i(n + 1, n2, n3 - 1);
        }
        if (c02541_XY3.alX().akM()) {
            return new Vector3i(n - 1, n2, n3 + 1);
        }
        if (c02541_XY4.alX().akM()) {
            return new Vector3i(n - 1, n2, n3 - 1);
        }
        return null;
    }
}

