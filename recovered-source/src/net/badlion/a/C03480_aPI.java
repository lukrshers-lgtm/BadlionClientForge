/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02494_We;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03442_aOX;
import net.badlion.a.C03479_aPH;
import net.badlion.a.C03481_aPJ;
import net.badlion.a.C03563_aQm;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06771_cq;
import net.badlion.clientcommon.util.C06936_aV;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import org.jetbrains.annotations.NotNull;

public class C03480_aPI
implements C02494_We {
    public static boolean cVL = false;
    private static final EntityPlayer cVM = new C03481_aPJ(new WorldClient(null, new WorldSettings(0L, WorldSettings.GameType.SURVIVAL, false, false, WorldType.DEFAULT), 0, null, null), new GameProfile(new UUID(0L, 0L), ""));
    private final RenderItem cVN;
    private final RenderPlayer cVO;

    public C03480_aPI(RenderItem renderItem) {
        this.cVN = renderItem;
        this.cVO = new RenderPlayer(null);
    }

    @Override
    public void a(@NotNull C02444_Vh c02444_Vh, int n, int n2) {
        this.a(c02444_Vh, n, n2, true, true);
    }

    @Override
    public void a(@NotNull C02444_Vh c02444_Vh, int n, int n2, boolean bl, boolean bl2) {
        GlStateManager.enableDepth();
        GlStateManager.pushMatrix();
        this.cVN.textureManager.bindTexture(TextureMap.locationBlocksTexture);
        this.cVN.textureManager.getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.enableGUIStandardItemLighting();
        ItemStack itemStack = ((C03434_aOP)c02444_Vh).bJj();
        IBakedModel iBakedModel = this.cVN.getItemModelMesher().getItemModel(itemStack);
        GlStateManager.translate(n, n2, 0.0f);
        GlStateManager.translate(8.0f, 8.0f, 0.0f);
        GlStateManager.scale(1.0f, 1.0f, -1.0f);
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        if (iBakedModel.isGui3d()) {
            GlStateManager.scale(40.0f, 40.0f, 40.0f);
            GlStateManager.rotate(210.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.rotate(-135.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.enableLighting();
        } else {
            GlStateManager.scale(64.0f, 64.0f, 64.0f);
            GlStateManager.rotate(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.disableLighting();
        }
        iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GUI);
        C02932_aEr.setTransform(bl2 ? C06936_aV.GUI : null);
        C06771_cq c06771_cq = Wrapper.getInstance().getActiveModProfile().getShinypots();
        c06771_cq.cdM = bl;
        this.cVN.renderItem(itemStack, iBakedModel);
        c06771_cq.cdM = false;
        GlStateManager.disableAlpha();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableLighting();
        GlStateManager.popMatrix();
        this.cVN.textureManager.bindTexture(TextureMap.locationBlocksTexture);
        this.cVN.textureManager.getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableDepth();
    }

    @Override
    public void a(C02457_Vu c02457_Vu, C02444_Vh c02444_Vh, int n, int n2, String string) {
        this.cVN.renderItemOverlayIntoGUI(((C03442_aOX)c02457_Vu).bJl(), ((C03434_aOP)c02444_Vh).bJj(), n, n2, string);
    }

    @Override
    public void a(@NotNull C02444_Vh c02444_Vh, C02492_Wc c02492_Wc) {
        ItemStack itemStack = ((C03434_aOP)c02444_Vh).bJj();
        cVM.setCurrentItemOrArmor(3, itemStack);
        new LayerCustomHead(((C03479_aPH)c02492_Wc).bJu()).doRenderLayer(cVM, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        cVM.setCurrentItemOrArmor(3, null);
    }

    public C03563_aQm b(@NotNull C02444_Vh c02444_Vh, int n, String string) {
        for (LayerRenderer layerRenderer : this.cVO.getLayerRenderers()) {
            if (!(layerRenderer instanceof LayerArmorBase)) continue;
            ItemStack itemStack = ((C03434_aOP)c02444_Vh).bJj();
            return new C03563_aQm(((LayerArmorBase)layerRenderer).getArmorResource(null, itemStack, n, string));
        }
        return null;
    }

    @Override
    public /* synthetic */ C02474_WK a(@NotNull C02444_Vh c02444_Vh, int n, String string) {
        return this.b(c02444_Vh, n, string);
    }
}

