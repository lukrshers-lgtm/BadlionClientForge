/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05156_eF;
import net.badlion.a.C05158_eH;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05680_o;
import net.badlion.a.C05892_s;
import net.badlion.a.C05998_u;
import net.badlion.a.C06051_v;
import net.badlion.a.C06157_x;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import org.joml.Vector4f;

public class C05839_r
implements C05158_eH {
    public EntityLivingBase cL;
    public C05680_o controller;

    public C05839_r(C05680_o c05680_o) {
        this.controller = c05680_o;
    }

    @Override
    public Vector4f a(C05152_eB c05152_eB, float f2, float f3, float f4, float f5) {
        return this.controller.a(this.cL, c05152_eB, f2, f3, f4, f5);
    }

    @Override
    public C05193_eq q(String string) {
        return this.controller.cr.meshes.get(string);
    }

    @Override
    public C05156_eF.N06506_a cE() {
        return this.controller.cm.oY;
    }

    @Override
    public C02367_UJ cF() {
        return new C03462_aOr(this.cL);
    }

    @Override
    public void a(C05152_eB c05152_eB) {
        this.controller.a(c05152_eB);
    }

    @Override
    public void a(C02444_Vh c02444_Vh) {
        this.controller.cE = c02444_Vh == null ? null : (ItemStack)c02444_Vh.aaW();
    }

    @Override
    public void o(float f2) {
        this.controller.cF = f2;
    }

    @Override
    public void l(boolean bl) {
        this.controller.cG = bl;
    }

    @Override
    public void a(C03456_aOl c03456_aOl, double d2, double d3, double d4, double d5, double d6, double d7) {
        if (c03456_aOl == C03456_aOl.POPCORN) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C06051_v(this.cL.worldObj, d2, d3, d4, d6));
        } else if (c03456_aOl == C03456_aOl.SALT) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C06157_x(this.cL.worldObj, d2, d3, d4, d5, d6, d7));
        } else if (c03456_aOl == C03456_aOl.END_ROD) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C05998_u(this.cL.worldObj, d2, d3, d4, d5, d6, d7));
        } else {
            EnumParticleTypes enumParticleTypes = EffectRenderer.getParticle(c03456_aOl);
            if (enumParticleTypes != null) {
                this.cL.worldObj.spawnParticle(enumParticleTypes, d2, d3, d4, d5, d6, d7, new int[0]);
            }
        }
    }

    @Override
    public void a(C02444_Vh c02444_Vh, double d2, double d3, double d4, double d5, double d6, double d7) {
        int n;
        EnumParticleTypes enumParticleTypes;
        if (c02444_Vh == null) {
            return;
        }
        Item item = ((ItemStack)c02444_Vh.aaW()).getItem();
        if (item instanceof ItemBlock) {
            enumParticleTypes = EnumParticleTypes.BLOCK_CRACK;
            n = Block.getIdFromBlock(((ItemBlock)item).getBlock());
        } else {
            enumParticleTypes = EnumParticleTypes.ITEM_CRACK;
            n = Item.getIdFromItem(item);
        }
        this.cL.worldObj.spawnParticle(enumParticleTypes, d2, d3, d4, d5, d6, d7, n, c02444_Vh.aaJ());
    }

    @Override
    public void b(C02444_Vh c02444_Vh) {
        Item item = ((ItemStack)c02444_Vh.aaW()).getItem();
        if (item instanceof ItemBlock) {
            BlockRendererDispatcher blockRendererDispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
            Minecraft.getMinecraft().getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            blockRendererDispatcher.renderBlockBrightness(((ItemBlock)item).getBlock().getDefaultState(), 1.0f);
        }
    }

    @Override
    public void b(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.controller.cq.add(new C05892_s(this, d2, d3, d4, d5, d6, d7));
    }

    @Override
    public void a(double d2, double d3, double d4, double d5, double d6, double d7, C02425_VO c02425_VO) {
        if (c02425_VO == null) {
            return;
        }
        this.cL.worldObj.makeFireworks(d2, d3, d4, d5, d6, d7, ((C03522_aPy)c02425_VO).bJq());
    }
}

