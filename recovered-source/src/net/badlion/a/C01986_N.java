/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01885_LE;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02877_aDp;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C03202_aJw;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06924_aJ;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.Vec3i;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class C01986_N {
    public static boolean dC = false;
    public static boolean dD = false;
    private static final Matrix4f dv = new Matrix4f();

    public static boolean h(ItemStack itemStack) {
        List<C02804_aCV> list;
        Object object;
        if (dD) {
            return false;
        }
        if (itemStack == null || itemStack.getItem() == null) {
            return false;
        }
        boolean bl = C01885_LE.Mm();
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        if (C02932_aEr.uuid != null && itemStack.getItem() != null && (itemStack.getItem() instanceof ItemSword || itemStack.getItem() instanceof ItemBow) && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().getValue().booleanValue() && (object = C02932_aEr.uuid.equals(C05125_db.minecraft.lT().getPlayerUUID()) ? ((list = c02807_aCY.bsd()) == null ? null : ((C06869_a)((Object)list)).bwQ()) : (C02877_aDp)c02807_aCY.bsb().getIfPresent((Object)C02932_aEr.uuid)) != null) {
            for (C02804_aCV c02804_aCV : ((C02877_aDp)object).buF()) {
                C03379_aNN c03379_aNN = c02807_aCY.a(c02804_aCV.brL());
                if (c03379_aNN == null || !c03379_aNN.bHR()) continue;
                return false;
            }
            list = itemStack.getItem() instanceof ItemSword ? ((C02877_aDp)object).f(C03374_aNI.SWORD) : ((C02877_aDp)object).f(C03374_aNI.BOW);
            return bl && (list == null || list.isEmpty());
        }
        if (itemStack != null) {
            object = itemStack.getItem();
            if (object instanceof ItemMonsterPlacer) {
                return false;
            }
            if ((object == Items.snowball || object == Items.ender_pearl || object == Items.ender_eye || object == Items.egg || object == Items.potionitem || object == Items.experience_bottle || object == Items.fireworks) && itemStack.hasEffect()) {
                return false;
            }
        }
        return bl;
    }

    public static boolean a(ItemStack itemStack, IBakedModel iBakedModel, int n) {
        if (!ModelBatchRenderer.Ok().Og() || !C01885_LE.Mm()) {
            return true;
        }
        if (C06920_aF.cFS || itemStack == null) {
            return false;
        }
        Matrix4f matrix4f = ModelBatchRenderer.Ok().Oh().a(dv.identity());
        if (matrix4f == null) {
            return true;
        }
        int n2 = C06920_aF.cGe.y >> 4 << 8 | C06920_aF.cGe.x >> 4;
        boolean bl = true;
        RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
        Item item = itemStack.getItem();
        Block block = Block.getBlockFromItem(item);
        if (renderItem.shouldRenderItemIn3D(itemStack) && block != null && block.getBlockLayer() == EnumWorldBlockLayer.TRANSLUCENT) {
            bl = false;
        }
        boolean bl2 = false;
        if (itemStack.hasEffect()) {
            bl2 = true;
            dC = true;
        }
        C01986_N.a(n, n2, bl2, bl, iBakedModel, itemStack, matrix4f);
        return false;
    }

    public static void a(int n, int n2, boolean bl, boolean bl2, IBakedModel iBakedModel, ItemStack itemStack, Matrix4f matrix4f) {
        C01885_LE c01885_LE = C05125_db.kH;
        C01885_LE.N02686_c n02686_c = c01885_LE.m(iBakedModel);
        if (n02686_c == null) {
            C06924_aJ c06924_aJ = c01885_LE.Mk();
            boolean bl3 = false;
            for (EnumFacing object : EnumFacing.VALUES) {
                for (BakedQuad bakedQuad : iBakedModel.getFaceQuads(object)) {
                    C01986_N.a(c06924_aJ, bakedQuad);
                    bl3 |= bakedQuad.hasTintIndex();
                }
            }
            for (BakedQuad bakedQuad : iBakedModel.getGeneralQuads()) {
                C01986_N.a(c06924_aJ, bakedQuad);
                bl3 |= bakedQuad.hasTintIndex();
            }
            n02686_c = c01885_LE.b(iBakedModel, bl3);
        }
        int n3 = -1;
        if (n02686_c.Mn()) {
            C06924_aJ c06924_aJ = c01885_LE.Ml();
            n3 = c06924_aJ.getByteBuffer().position() / 4;
            for (EnumFacing enumFacing : EnumFacing.VALUES) {
                for (BakedQuad bakedQuad : iBakedModel.getFaceQuads(enumFacing)) {
                    if (bakedQuad.hasTintIndex()) {
                        C01986_N.a(c06924_aJ, itemStack.getItem().getColorFromItemStack(itemStack, bakedQuad.getTintIndex()));
                        continue;
                    }
                    C01986_N.a(c06924_aJ, n);
                }
            }
            for (BakedQuad bakedQuad : iBakedModel.getGeneralQuads()) {
                if (bakedQuad.hasTintIndex()) {
                    C01986_N.a(c06924_aJ, itemStack.getItem().getColorFromItemStack(itemStack, bakedQuad.getTintIndex()));
                    continue;
                }
                C01986_N.a(c06924_aJ, n);
            }
        }
        C02797_aCO c02797_aCO = Wrapper.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor(itemStack.getItem());
        c01885_LE.a(n, n2, bl, c02797_aCO, bl2, n02686_c, new Matrix4f((Matrix4fc)matrix4f), n3);
    }

    private static void a(C06924_aJ c06924_aJ, int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        if (C03202_aJw.cJH) {
            c06924_aJ.putInt(0xFF000000 | n4 << 16 | n3 << 8 | n2);
        } else {
            c06924_aJ.putInt(n2 << 24 | n3 << 16 | n4 << 8 | 0xFF);
        }
    }

    private static void a(C06924_aJ c06924_aJ, BakedQuad bakedQuad) {
        int[] nArray = bakedQuad.getVertexData();
        for (int i = 0; i < 4; ++i) {
            int n = i * 7;
            int n2 = nArray[n];
            int n3 = nArray[n + 1];
            int n4 = nArray[n + 2];
            int n5 = nArray[n + 4];
            int n6 = nArray[n + 5];
            Vec3i vec3i = bakedQuad.getFace().getDirectionVec();
            int n7 = (byte)((float)vec3i.getX() * 127.0f) & 0xFF;
            int n8 = (byte)((float)vec3i.getY() * 127.0f) & 0xFF;
            int n9 = (byte)((float)vec3i.getZ() * 127.0f) & 0xFF;
            int n10 = n9 << 16 | n8 << 8 | n7;
            c06924_aJ.ec(Float.intBitsToFloat(n2));
            c06924_aJ.ec(Float.intBitsToFloat(n3));
            c06924_aJ.ec(Float.intBitsToFloat(n4));
            c06924_aJ.ec(Float.intBitsToFloat(n5));
            c06924_aJ.ec(Float.intBitsToFloat(n6));
            c06924_aJ.ec(Float.intBitsToFloat(n10));
        }
    }
}

