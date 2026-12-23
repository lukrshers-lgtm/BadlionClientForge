/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.stream.Collectors;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03477_aPF;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C04272_amW;
import net.badlion.a.C05125_db;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.AxisAlignedBB;

public class C03500_aPc
implements C02460_Vx {
    private final RenderManager ef;

    public C03500_aPc(RenderManager renderManager) {
        this.ef = renderManager;
    }

    @Override
    public double act() {
        return this.ef.renderPosX - (double)C04272_amW.aOE().x();
    }

    @Override
    public double acu() {
        return this.ef.renderPosY - (double)C04272_amW.aOE().y();
    }

    @Override
    public double acv() {
        return this.ef.renderPosZ - (double)C04272_amW.aOE().z();
    }

    @Override
    public float getPlayerViewY() {
        if (C05125_db.minecraft.getGameSettings().ahg() == 2) {
            return 180.0f + Perspective.getYaw();
        }
        return Perspective.getYaw();
    }

    @Override
    public float getPlayerViewX() {
        if (C05125_db.minecraft.getGameSettings().ahg() == 2) {
            return -Perspective.getPitch();
        }
        return Perspective.getPitch();
    }

    @Override
    public float acw() {
        return this.getPlayerViewX();
    }

    @Override
    public float acx() {
        return this.getPlayerViewY();
    }

    @Override
    public float acy() {
        return this.getPlayerViewX();
    }

    @Override
    public float acz() {
        return this.getPlayerViewY();
    }

    @Override
    public void dG(boolean bl) {
        this.ef.debugBoundingBox = bl;
    }

    @Override
    public C02491_Wb acA() {
        Render render = this.ef.getEntityRenderObject(Minecraft.getMinecraft().thePlayer);
        if (render instanceof RenderPlayer) {
            return new C03477_aPF(((RenderPlayer)render).getMainModel());
        }
        return null;
    }

    @Override
    public double g(C02367_UJ c02367_UJ) {
        return c02367_UJ.f(this.ef.livingPlayer.getBadlionEntity());
    }

    @Override
    public boolean h(C02367_UJ c02367_UJ) {
        return this.a(c02367_UJ.XG());
    }

    @Override
    public boolean a(C02552_Xj c02552_Xj) {
        if (Minecraft.getMinecraft().entityRenderer.capturedFrustum == null) {
            return true;
        }
        return Minecraft.getMinecraft().entityRenderer.capturedFrustum.isBoundingBoxInFrustum((AxisAlignedBB)c02552_Xj.ajl());
    }

    @Override
    public boolean c(float f2, float f3, float f4, float f5, float f6, float f7) {
        return false;
    }

    @Override
    public boolean d(float f2, float f3, float f4, float f5, float f6, float f7) {
        return false;
    }

    @Override
    public int i(C02367_UJ c02367_UJ) {
        float f2 = C05125_db.minecraft.US().akf();
        return ((C03462_aOr)c02367_UJ).bJf().getBrightnessForRender(f2);
    }

    @Override
    public List<Pair<C02554_Xl, Integer>> acB() {
        return Minecraft.getMinecraft().renderGlobal.damagedBlocks.values().stream().map(destroyBlockProgress -> Pair.of(new C03571_aQu(destroyBlockProgress.getPosition()), destroyBlockProgress.getPartialBlockDamage())).collect(Collectors.toList());
    }

    @Override
    public double acC() {
        return 0.0;
    }
}

