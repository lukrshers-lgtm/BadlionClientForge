/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02406_Uw;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06910_W;

public class C06394_b {
    public static void a(C02541_XY c02541_XY, C02554_Xl c02554_Xl, double d2, double d3, double d4) {
        Object object;
        C02406_Uw c02406_Uw;
        List<List<C02554_Xl>> list = C04083_ait.bho.b(c02541_XY, c02554_Xl);
        RenderDirection renderDirection = C05125_db.minecraft.UV().ajY();
        boolean bl = C05125_db.iW.adV();
        if (bl) {
            C05125_db.iW.adX();
        }
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02797_aCO c02797_aCO = c04083_ait.jungleAxeAOEIndicatorColor;
        if (list != null) {
            for (C02554_Xl object22 : list.get(0)) {
                c02406_Uw = new C02406_Uw(object22).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
                C06394_b.a(renderDirection, c02406_Uw, c02797_aCO, true);
            }
            for (C02554_Xl c02554_Xl2 : list.get(1)) {
                object = c04083_ait.jungleAxeAOEIndicatorColor.brl();
                ((C02797_aCO)object).dL(c02797_aCO.getAlpha());
                c02406_Uw = new C02406_Uw(c02554_Xl2).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
                C06394_b.a(renderDirection, c02406_Uw, c02797_aCO, true);
            }
        }
        Object object3 = C04083_ait.bho.a(c02554_Xl, renderDirection);
        c02797_aCO = c04083_ait.showBuildersWandOverlayColor;
        Iterator iterator = object3.iterator();
        while (iterator.hasNext()) {
            object = (C02554_Xl)iterator.next();
            c02406_Uw = new C02406_Uw((C02554_Xl)object).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
            C06394_b.a(renderDirection, c02406_Uw, c02797_aCO, false);
        }
        float f2 = C05125_db.minecraft.Vk().WK();
        object = RenderDirection.getHorizontal(C02524_XH.w((double)(f2 * 4.0f / 360.0f) + 0.5) & 3);
        c02797_aCO = c04083_ait.showBuildersRulerOverlayColor;
        if (C05125_db.minecraft.UQ().lL()) {
            c02797_aCO = c04083_ait.showBuildersRulerOverlayRemoveColor;
        }
        if (!(object3 = C04083_ait.bho.b(c02554_Xl, (RenderDirection)((Object)object))).isEmpty()) {
            C02554_Xl c02554_Xl3 = (C02554_Xl)object3.get(object3.size() - 1);
            C02406_Uw c02406_Uw2 = new C02406_Uw(c02554_Xl3).u(0.002f, 0.002f, 0.002f);
            c02406_Uw = new C02406_Uw((C02554_Xl)object3.get(0)).u(0.002f, 0.002f, 0.002f).a(c02406_Uw2).v(-d2, -d3, -d4);
            C06394_b.a((RenderDirection)((Object)object), c02406_Uw, c02797_aCO, false);
        }
        C05125_db.iW.aen();
        if (bl) {
            C05125_db.iW.adW();
        }
    }

    private static void a(RenderDirection renderDirection, C02406_Uw c02406_Uw, C02797_aCO c02797_aCO, boolean bl) {
        C02496_Wg c02496_Wg = C05125_db.ja;
        boolean bl2 = !bl && C05125_db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay().getOneSideOnly().booleanValue();
        float f2 = c02797_aCO.bra();
        float f3 = c02797_aCO.brb();
        float f4 = c02797_aCO.brc();
        float f5 = c02797_aCO.getAlpha();
        if (c02797_aCO.brk()) {
            f2 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ) >> 16 & 0xFF) / 255.0f;
            f3 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.maxZ) >> 8 & 0xFF) / 255.0f;
            f4 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.maxZ) & 0xFF) / 255.0f;
        }
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        if (renderDirection == RenderDirection.SOUTH || !bl2) {
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl2) {
                c02496_Wg.RI();
                return;
            }
        }
        if (renderDirection == RenderDirection.NORTH || !bl2) {
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            if (bl2) {
                c02496_Wg.RI();
                return;
            }
        }
        if (renderDirection == RenderDirection.UP || !bl2) {
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            if (bl2) {
                c02496_Wg.RI();
                return;
            }
        }
        if (renderDirection == RenderDirection.DOWN || !bl2) {
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl2) {
                c02496_Wg.RI();
                return;
            }
        }
        if (renderDirection == RenderDirection.EAST || !bl2) {
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl2) {
                c02496_Wg.RI();
                return;
            }
        }
        if (renderDirection == RenderDirection.WEST || !bl2) {
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.maxZ).B(f2, f3, f4, f5).endVertex();
            c02496_Wg.A(c02406_Uw.minX, c02406_Uw.maxY, c02406_Uw.minZ).B(f2, f3, f4, f5).endVertex();
        }
        c02496_Wg.RI();
    }
}

