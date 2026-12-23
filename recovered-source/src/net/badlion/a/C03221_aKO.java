/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02414_VD;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06960_at;
import net.badlion.clientcommon.util.C06961_au;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03221_aKO {
    private static final Logger LOGGER = LogManager.getLogger(C03221_aKO.class);
    private static C02414_VD cLA = null;
    private static volatile boolean active = false;

    public static void update(boolean bl) {
        active = bl;
    }

    public static boolean isActive() {
        return active;
    }

    public static C02414_VD a(C02414_VD c02414_VD) {
        cLA = c02414_VD;
        return cLA;
    }

    public static C02414_VD bEK() {
        if (cLA == null) {
            return null;
        }
        return cLA;
    }

    public static boolean f(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
        return C03221_aKO.j(c02541_XY) && C03221_aKO.M(c02554_Xl);
    }

    private static boolean M(C02554_Xl c02554_Xl) {
        boolean bl;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02599_Yd c02599_Yd = c02374_UQ.kA();
        if (c02599_Yd == null) {
            return false;
        }
        try {
            bl = c02599_Yd.k(c02554_Xl.a(RenderDirection.NORTH, 1)).alX().alu() || c02599_Yd.k(c02554_Xl.a(RenderDirection.SOUTH, 1)).alX().alu() || c02599_Yd.k(c02554_Xl.a(RenderDirection.WEST, 1)).alX().alu() || c02599_Yd.k(c02554_Xl.a(RenderDirection.EAST, 1)).alX().alu();
        }
        catch (Throwable throwable) {
            LOGGER.error(c02554_Xl.toString(), throwable);
            return false;
        }
        if (bl) {
            C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl.a(RenderDirection.DOWN, 1));
            if (c02541_XY.amo()) {
                return true;
            }
            C02540_XX c02540_XX = c02541_XY.alX();
            if (c02540_XX.akS()) {
                return c02541_XY.alZ() == C06961_au.TOP;
            }
            if (c02540_XX.akY()) {
                return c02541_XY.alY() == C06961_au.TOP;
            }
        }
        return false;
    }

    private static boolean j(C02541_XY c02541_XY) {
        C02540_XX c02540_XX = c02541_XY.alX();
        if (c02540_XX.alv()) {
            return false;
        }
        if (c02540_XX.alw()) {
            return true;
        }
        if (!(c02540_XX.ald() || c02540_XX.akv() || c02540_XX.alx() || c02540_XX.aly() || c02540_XX.alz() || c02540_XX.alh())) {
            if (c02540_XX.akS()) {
                return c02541_XY.alZ() == C06961_au.TOP;
            }
            if (c02540_XX.akY()) {
                return c02541_XY.alY() == C06961_au.TOP;
            }
            if (c02540_XX.isButton()) {
                return c02541_XY.ama() != C06960_at.FLOOR;
            }
            if (c02540_XX.alA() || c02540_XX.aas() || c02540_XX.akB() || c02540_XX.all() || c02540_XX.alB()) {
                return true;
            }
            return c02540_XX.alC();
        }
        return true;
    }
}

