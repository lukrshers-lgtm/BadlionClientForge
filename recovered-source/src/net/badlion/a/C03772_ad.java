/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.C03825_ae;
import net.badlion.a.C03878_af;
import net.badlion.a.C03931_ag;
import net.badlion.a.C03984_ah;
import net.badlion.a.C04037_ai;
import net.badlion.a.C04090_aj;
import net.badlion.a.C04143_ak;
import net.badlion.a.C04196_al;
import net.badlion.a.C04249_am;
import net.badlion.a.C05125_db;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03772_ad {
    private static final Logger LOGGER = LogManager.getLogger(C03772_ad.class);

    public static void a(TextureMap textureMap, IResourceManager iResourceManager, Map.Entry<String, TextureAtlasSprite> entry, Stitcher stitcher, CountDownLatch countDownLatch) {
        C05125_db.jp.l(new C03825_ae(entry, textureMap, iResourceManager, stitcher, countDownLatch));
    }

    public static void a(Map<ResourceLocation, ModelBlock> map, ModelBakery modelBakery, ResourceLocation resourceLocation, ModelResourceLocation modelResourceLocation, Phaser phaser) {
        phaser.register();
        C05125_db.jp.l(new C03878_af(map, resourceLocation, modelBakery, modelResourceLocation, phaser));
    }

    public static void a(ModelBakery modelBakery, ModelResourceLocation modelResourceLocation, CountDownLatch countDownLatch) {
        C05125_db.jp.l(new C03931_ag(modelBakery, modelResourceLocation, countDownLatch));
    }

    public static void a(ModelBakery modelBakery, ResourceLocation resourceLocation, ModelBlock modelBlock, Phaser phaser) {
        phaser.register();
        C05125_db.jp.l(new C03984_ah(modelBakery, modelBlock, resourceLocation, phaser));
    }

    public static void a(ModelBakery modelBakery, Map.Entry<ModelResourceLocation, ModelBlockDefinition.Variants> entry, RegistrySimple<ModelResourceLocation, IBakedModel> registrySimple, CountDownLatch countDownLatch) {
        C05125_db.jp.l(new C04037_ai(entry, modelBakery, registrySimple, countDownLatch));
    }

    public static void b(ModelBakery modelBakery, Map.Entry<String, ResourceLocation> entry, RegistrySimple<ModelResourceLocation, IBakedModel> registrySimple, CountDownLatch countDownLatch) {
        C05125_db.jp.l(new C04090_aj(entry, modelBakery, registrySimple, countDownLatch));
    }

    public static void a(ModelManager modelManager) {
        C05125_db.jp.l(new C04143_ak(modelManager));
    }

    public static ResourceLocation a(String string, ResourceLocation resourceLocation, int n) {
        if (n == 0) {
            return new ResourceLocation(resourceLocation.getResourceDomain(), string + '/' + resourceLocation.getResourcePath() + ".png");
        }
        return new ResourceLocation(resourceLocation.getResourceDomain(), string + "/mipmaps/" + resourceLocation.getResourcePath() + '.' + n + ".png");
    }

    public static void a(IImageBuffer iImageBuffer) {
        if (iImageBuffer != null) {
            C05125_db.jp.m(new C04196_al(iImageBuffer));
        }
    }

    public static void a(ModelBakery modelBakery, Item item, Phaser phaser) {
        phaser.register();
        C05125_db.jp.l(new C04249_am(modelBakery, item, phaser));
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

