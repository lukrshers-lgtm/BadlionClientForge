/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.util.glu.Project
 */
package net.minecraft.client.renderer;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import net.badlion.a.C01961_Mb;
import net.badlion.a.C02037_Ny;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03491_aPT;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03636_aaW;
import net.badlion.a.C03658_aas;
import net.badlion.a.C03686_abT;
import net.badlion.a.C03688_abV;
import net.badlion.a.C03897_afS;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04272_amW;
import net.badlion.a.C04997_bF;
import net.badlion.a.C05125_db;
import net.badlion.a.C05205_fB;
import net.badlion.a.C05207_fD;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05229_fZ;
import net.badlion.a.C05236_fg;
import net.badlion.a.C05283_ga;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.mods.render.C06633_aK;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.MapItemRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseFilter;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.biome.BiomeGenBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class EntityRenderer
implements IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation locationRainPng = new ResourceLocation("textures/environment/rain.png");
    private static final ResourceLocation locationSnowPng = new ResourceLocation("textures/environment/snow.png");
    public static boolean anaglyphEnable;
    public static int anaglyphField;
    private Minecraft mc;
    private final IResourceManager resourceManager;
    private Random random = new Random();
    private float farPlaneDistance;
    public final ItemRenderer itemRenderer;
    private final MapItemRenderer theMapItemRenderer;
    private int rendererUpdateCount;
    private Entity pointedEntity;
    public MouseFilter mouseFilterXAxis = new MouseFilter();
    public MouseFilter mouseFilterYAxis = new MouseFilter();
    private float thirdPersonDistance = 4.0f;
    private float thirdPersonDistanceTemp = 4.0f;
    private float smoothCamYaw;
    private float smoothCamPitch;
    private float smoothCamFilterX;
    private float smoothCamFilterY;
    private float smoothCamPartialTicks;
    private float fovModifierHand;
    private float fovModifierHandPrev;
    private float bossColorModifier;
    private float bossColorModifierPrev;
    private boolean cloudFog;
    private boolean renderHand = true;
    private boolean drawBlockOutline = true;
    private long prevFrameTime = Minecraft.getSystemTime();
    private long renderEndNanoTime;
    public final DynamicTexture lightmapTexture;
    private final int[] lightmapColors;
    private final ResourceLocation locationLightMap;
    public boolean lightmapUpdateNeeded;
    private float torchFlickerX;
    private float torchFlickerDX;
    private int rainSoundCounter;
    private float[] rainXCoords = new float[1024];
    private float[] rainYCoords = new float[1024];
    private FloatBuffer fogColorBuffer = GLAllocation.createDirectFloatBuffer(16);
    public float fogColorRed;
    public float fogColorGreen;
    public float fogColorBlue;
    private float fogColor2;
    private float fogColor1;
    private int debugViewDirection = 0;
    private boolean debugView = false;
    private double cameraZoom = 1.0;
    private double cameraYaw;
    private double cameraPitch;
    public ShaderGroup theShaderGroup;
    private static final ResourceLocation[] shaderResourceLocations;
    public static final int shaderCount;
    public int shaderIndex = shaderCount;
    private boolean useShader = false;
    private int frameCount = 0;
    private static final WorldProviderHell WORLD_PROVIDER_HELL;
    private static final WorldProviderSurface WORLD_PROVIDER_OVERWORLD;
    private static final WorldProviderEnd WORLD_PROVIDER_END;
    public boolean fogNormal = false;
    private boolean lightmapSet;
    public ICamera capturedFrustum;
    public boolean lightmap;

    public EntityRenderer(Minecraft minecraft, IResourceManager iResourceManager) {
        this.mc = minecraft;
        this.resourceManager = iResourceManager;
        this.itemRenderer = minecraft.getItemRenderer();
        this.theMapItemRenderer = new MapItemRenderer(minecraft.getTextureManager());
        this.lightmapTexture = new DynamicTexture(16, 16);
        this.locationLightMap = minecraft.getTextureManager().getDynamicTextureLocation("lightMap", this.lightmapTexture);
        this.lightmapColors = this.lightmapTexture.getTextureData();
        this.theShaderGroup = null;
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                float f2 = j - 16;
                float f3 = i - 16;
                float f4 = MathHelper.sqrt_float(f2 * f2 + f3 * f3);
                this.rainXCoords[i << 5 | j] = -f3 / f4;
                this.rainYCoords[i << 5 | j] = f2 / f4;
            }
        }
        Arrays.fill(this.lightmapTexture.getTextureData(), 0, 256, -1);
        this.lightmapTexture.updateDynamicTexture();
        C06920_aF.cGd = this.lightmapTexture.glTextureId;
        C06920_aF.cGa = new Vector3f(0.2f, 1.0f, -0.7f);
        C06920_aF.cGb = new Vector3f(-0.2f, 1.0f, 0.7f);
    }

    public boolean isShaderActive() {
        return OpenGlHelper.shadersSupported && this.theShaderGroup != null;
    }

    public void stopUseShader() {
        if (this.theShaderGroup != null) {
            this.theShaderGroup.deleteShaderGroup();
        }
        this.theShaderGroup = null;
        this.shaderIndex = shaderCount;
    }

    public void switchUseShader() {
        this.useShader = !this.useShader;
    }

    public void loadEntityShader(Entity entity) {
        if (OpenGlHelper.shadersSupported) {
            if (this.theShaderGroup != null) {
                this.theShaderGroup.deleteShaderGroup();
            }
            this.theShaderGroup = null;
            if (entity instanceof EntityCreeper) {
                this.loadShader(new ResourceLocation("shaders/post/creeper.json"));
            } else if (entity instanceof EntitySpider) {
                this.loadShader(new ResourceLocation("shaders/post/spider.json"));
            } else if (entity instanceof EntityEnderman) {
                this.loadShader(new ResourceLocation("shaders/post/invert.json"));
            }
        }
    }

    public void activateNextShader() {
        if (OpenGlHelper.shadersSupported && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            if (this.theShaderGroup != null) {
                this.theShaderGroup.deleteShaderGroup();
            }
            this.shaderIndex = (this.shaderIndex + 1) % (shaderResourceLocations.length + 1);
            if (this.shaderIndex != shaderCount) {
                this.loadShader(shaderResourceLocations[this.shaderIndex]);
            } else {
                this.theShaderGroup = null;
            }
        }
    }

    public void loadShader(ResourceLocation resourceLocation) {
        try {
            this.theShaderGroup = new ShaderGroup(this.mc.getTextureManager(), this.resourceManager, this.mc.getFramebuffer(), resourceLocation);
            this.theShaderGroup.createBindFramebuffers(this.mc.displayWidth, this.mc.displayHeight);
            this.useShader = true;
        }
        catch (IOException iOException) {
            logger.warn("Failed to load shader: " + resourceLocation, (Throwable)iOException);
            this.shaderIndex = shaderCount;
            this.useShader = false;
        }
        catch (JsonSyntaxException jsonSyntaxException) {
            logger.warn("Failed to load shader: " + resourceLocation, (Throwable)jsonSyntaxException);
            this.shaderIndex = shaderCount;
            this.useShader = false;
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        if (this.theShaderGroup != null) {
            this.theShaderGroup.deleteShaderGroup();
        }
        this.theShaderGroup = null;
        if (this.shaderIndex != shaderCount) {
            this.loadShader(shaderResourceLocations[this.shaderIndex]);
        } else {
            this.loadEntityShader(this.mc.getRenderViewEntity());
        }
    }

    public void updateRenderer() {
        float f2;
        float f3;
        if (OpenGlHelper.shadersSupported && ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
            ShaderLinkHelper.setNewStaticShaderLinkHelper();
        }
        this.updateFovModifierHand();
        this.updateTorchFlicker();
        this.fogColor2 = this.fogColor1;
        this.thirdPersonDistanceTemp = this.thirdPersonDistance;
        if (this.mc.gameSettings.smoothCamera) {
            f3 = this.mc.gameSettings.mouseSensitivity * 0.6f + 0.2f;
            f2 = f3 * f3 * f3 * 8.0f;
            this.smoothCamFilterX = this.mouseFilterXAxis.smooth(this.smoothCamYaw, 0.05f * f2);
            this.smoothCamFilterY = this.mouseFilterYAxis.smooth(this.smoothCamPitch, 0.05f * f2);
            this.smoothCamPartialTicks = 0.0f;
            this.smoothCamYaw = 0.0f;
            this.smoothCamPitch = 0.0f;
        } else {
            this.smoothCamFilterX = 0.0f;
            this.smoothCamFilterY = 0.0f;
            this.mouseFilterXAxis.reset();
            this.mouseFilterYAxis.reset();
        }
        if (this.mc.getRenderViewEntity() == null) {
            this.mc.setRenderViewEntity(this.mc.thePlayer);
        }
        f3 = this.mc.theWorld.getLightBrightness(new BlockPos(this.mc.getRenderViewEntity()));
        f2 = (float)this.mc.gameSettings.renderDistanceChunks / 32.0f;
        float f4 = f3 * (1.0f - f2) + f2;
        this.fogColor1 += (f4 - this.fogColor1) * 0.1f;
        ++this.rendererUpdateCount;
        this.itemRenderer.updateEquippedItem();
        this.addRainParticles();
        this.bossColorModifierPrev = this.bossColorModifier;
        if (BossStatus.hasColorModifier) {
            this.bossColorModifier += 0.05f;
            if (this.bossColorModifier > 1.0f) {
                this.bossColorModifier = 1.0f;
            }
            BossStatus.hasColorModifier = false;
        } else if (this.bossColorModifier > 0.0f) {
            this.bossColorModifier -= 0.0125f;
        }
    }

    public ShaderGroup getShaderGroup() {
        return this.theShaderGroup;
    }

    public void updateShaderGroupSize(int n, int n2) {
        if (OpenGlHelper.shadersSupported) {
            if (this.theShaderGroup != null) {
                this.theShaderGroup.createBindFramebuffers(n, n2);
            }
            this.mc.renderGlobal.createBindEntityOutlineFbs(n, n2);
        }
    }

    public void getMouseOver(float f2) {
        Entity entity = this.mc.getRenderViewEntity();
        if (entity != null && this.mc.theWorld != null) {
            this.mc.mcProfiler.startSection("pick");
            this.mc.pointedEntity = null;
            double d2 = this.mc.playerController.getBlockReachDistance();
            this.mc.objectMouseOver = entity.rayTrace(d2, f2);
            double d3 = d2;
            Vec3 vec3 = entity.getPositionEyes(f2);
            boolean bl = false;
            int n = 3;
            if (this.mc.playerController.extendedReach()) {
                d2 = 6.0;
                d3 = 6.0;
            } else if (d2 > 3.0) {
                bl = true;
            }
            if (this.mc.objectMouseOver != null) {
                d3 = this.mc.objectMouseOver.hitVec.distanceTo(vec3);
            }
            Vec3 vec32 = entity.getLook(f2);
            Vec3 vec33 = vec3.addVector(vec32.xCoord * d2, vec32.yCoord * d2, vec32.zCoord * d2);
            this.pointedEntity = null;
            Vec3 vec34 = null;
            float f3 = 1.0f;
            List<Entity> list = this.mc.theWorld.getEntitiesInAABBexcluding(entity, entity.getEntityBoundingBox().addCoord(vec32.xCoord * d2, vec32.yCoord * d2, vec32.zCoord * d2).expand(f3, f3, f3), (Predicate<? super Entity>)Predicates.and(EntitySelectors.NOT_SPECTATING, (Predicate)new Predicate<Entity>(){

                public boolean apply(Entity entity) {
                    return entity.canBeCollidedWith();
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.apply((Entity)object);
                }
            }));
            double d4 = d3;
            EntityVisibilityHooks.removeEntities(list);
            for (int i = 0; i < list.size(); ++i) {
                double d5;
                Entity entity2 = list.get(i);
                float f4 = entity2.getCollisionBorderSize();
                AxisAlignedBB axisAlignedBB = entity2.getEntityBoundingBox().expand(f4, f4, f4);
                MovingObjectPosition movingObjectPosition = axisAlignedBB.calculateIntercept(vec3, vec33);
                if (axisAlignedBB.isVecInside(vec3)) {
                    if (!(d4 >= 0.0)) continue;
                    this.pointedEntity = entity2;
                    vec34 = movingObjectPosition == null ? vec3 : movingObjectPosition.hitVec;
                    d4 = 0.0;
                    continue;
                }
                if (movingObjectPosition == null || !((d5 = vec3.distanceTo(movingObjectPosition.hitVec)) < d4) && d4 != 0.0) continue;
                if (entity2 == entity.ridingEntity) {
                    if (d4 != 0.0) continue;
                    this.pointedEntity = entity2;
                    vec34 = movingObjectPosition.hitVec;
                    continue;
                }
                this.pointedEntity = entity2;
                vec34 = movingObjectPosition.hitVec;
                d4 = d5;
            }
            if (this.pointedEntity != null && bl && vec3.distanceTo(vec34) > 3.0) {
                this.pointedEntity = null;
                this.mc.objectMouseOver = new MovingObjectPosition(MovingObjectPosition.MovingObjectType.MISS, vec34, null, new BlockPos(vec34));
            }
            if (this.pointedEntity != null && (d4 < d3 || this.mc.objectMouseOver == null)) {
                this.mc.objectMouseOver = new MovingObjectPosition(this.pointedEntity, vec34);
                if (this.pointedEntity instanceof EntityLivingBase || this.pointedEntity instanceof EntityItemFrame) {
                    this.mc.pointedEntity = this.pointedEntity;
                }
            }
            this.mc.mcProfiler.endSection();
        }
    }

    private void updateFovModifierHand() {
        float f2 = 1.0f;
        if (this.mc.getRenderViewEntity() instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)this.mc.getRenderViewEntity();
            f2 = abstractClientPlayer.getFovModifier();
        }
        this.fovModifierHandPrev = this.fovModifierHand;
        this.fovModifierHand += (f2 - this.fovModifierHand) * 0.5f;
        float f3 = C03636_aaW.apZ();
        if (this.fovModifierHand > f3) {
            this.fovModifierHand = f3;
        }
        if (this.fovModifierHand < 0.1f) {
            this.fovModifierHand = 0.1f;
        }
        C03636_aaW.tickFov();
    }

    private float getFOVModifier(float f2, boolean bl) {
        Block block;
        float f3;
        float f4;
        if (this.debugView) {
            return 90.0f;
        }
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayw() && c03897_afS.wr() != null && c03897_afS.wr().aBP() != null && (f4 = C04006_ahV.aBF()) != 0.0f && C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().running) {
            return f4;
        }
        Entity entity = this.mc.getRenderViewEntity();
        float f5 = 70.0f;
        if (bl) {
            f5 = C03636_aaW.getDefaultFOV(this.mc.gameSettings.fovSetting);
            f5 *= this.fovModifierHandPrev + (this.fovModifierHand - this.fovModifierHandPrev) * f2;
            f5 = C03636_aaW.getFov(f5, f2);
        }
        if ((f3 = EntityVisibilityHooks.getZoomModFactor()) != -1.0f) {
            f5 /= f3;
        }
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).getHealth() <= 0.0f) {
            float f6 = (float)((EntityLivingBase)entity).deathTime + f2;
            f5 /= (1.0f - 500.0f / (f6 + 500.0f)) * 2.0f + 1.0f;
        }
        if ((block = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, entity, f2)).getMaterial() == Material.water) {
            f5 = f5 * 60.0f / 70.0f;
        }
        return f5;
    }

    private void hurtCameraEffect(float f2) {
        if (this.mc.getRenderViewEntity() instanceof EntityLivingBase) {
            float f3;
            float f4 = Wrapper.getInstance().getActiveModProfile().getAnimations().bdc();
            if (f4 == 0.0f) {
                return;
            }
            EntityLivingBase entityLivingBase = (EntityLivingBase)this.mc.getRenderViewEntity();
            float f5 = (float)entityLivingBase.hurtTime - f2;
            if (entityLivingBase.getHealth() <= 0.0f) {
                f3 = (float)entityLivingBase.deathTime + f2;
                C06920_aF.glRotatef(40.0f - 8000.0f / (f3 + 200.0f), 0.0f, 0.0f, 1.0f);
            }
            if (f5 < 0.0f) {
                return;
            }
            f5 /= (float)entityLivingBase.maxHurtTime;
            f5 = MathHelper.sin(f5 * f5 * f5 * f5 * (float)Math.PI);
            f3 = entityLivingBase.attackedAtYaw;
            C06920_aF.glRotatef(-f3, 0.0f, 1.0f, 0.0f);
            C06920_aF.glRotatef(-(f5 *= f4) * 14.0f, 0.0f, 0.0f, 1.0f);
            C06920_aF.glRotatef(f3, 0.0f, 1.0f, 0.0f);
        }
    }

    private void setupViewBobbing(float f2) {
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            EntityPlayer entityPlayer = (EntityPlayer)this.mc.getRenderViewEntity();
            float f3 = entityPlayer.distanceWalkedModified - entityPlayer.prevDistanceWalkedModified;
            float f4 = -(entityPlayer.distanceWalkedModified + f3 * f2);
            float f5 = entityPlayer.prevCameraYaw + (entityPlayer.cameraYaw - entityPlayer.prevCameraYaw) * f2;
            float f6 = entityPlayer.prevCameraPitch + (entityPlayer.cameraPitch - entityPlayer.prevCameraPitch) * f2;
            C06920_aF.glTranslatef(MathHelper.sin(f4 * (float)Math.PI) * f5 * 0.5f, -Math.abs(MathHelper.cos(f4 * (float)Math.PI) * f5), 0.0f);
            C06920_aF.glRotatef((float)Math.toRadians(MathHelper.sin(f4 * (float)Math.PI) * f5 * 3.0f), 0.0f, 0.0f, 1.0f);
            C06920_aF.glRotatef((float)Math.toRadians(Math.abs(MathHelper.cos(f4 * (float)Math.PI - 0.2f) * f5) * 5.0f), 1.0f, 0.0f, 0.0f);
            C06920_aF.glRotatef((float)Math.toRadians(f6), 1.0f, 0.0f, 0.0f);
        }
    }

    private void orientCamera(float f2) {
        this.orientCamera(f2, false);
    }

    private void orientCamera(float f2, boolean bl) {
        Object object;
        Entity entity = this.mc.getRenderViewEntity();
        float f3 = entity.getEyeHeight();
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        EntityPlayer entityPlayer = null;
        if (entity instanceof EntityPlayer) {
            entityPlayer = (EntityPlayer)entity;
        }
        if (!bl && entityPlayer != null && !entityPlayer.isPlayerSleeping() && Minecraft.getMinecraft().thePlayer == entity && c06804_f.isEnabled() && c06804_f.bcN().isTrue()) {
            c06804_f.dl(entity.getEyeHeight());
            f3 = c06804_f.Zu();
        }
        double d2 = entity.prevPosX + (entity.posX - entity.prevPosX) * (double)f2;
        double d3 = entity.prevPosY + (entity.posY - entity.prevPosY) * (double)f2 + (double)f3;
        double d4 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * (double)f2;
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPlayerSleeping()) {
            f3 = (float)((double)f3 + 1.0);
            C06920_aF.glTranslatef(0.0f, 0.3f, 0.0f);
            if (!this.mc.gameSettings.debugCamEnable) {
                object = new BlockPos(entity);
                IBlockState iBlockState = this.mc.theWorld.getBlockState((BlockPos)object);
                Block block = iBlockState.getBlock();
                if (block == Blocks.bed) {
                    int n = iBlockState.getValue(BlockBed.FACING).getHorizontalIndex();
                    C06920_aF.glRotatef(n * 90, 0.0f, 1.0f, 0.0f);
                }
                C06920_aF.glRotatef(entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * f2 + 180.0f, 0.0f, -1.0f, 0.0f);
                C06920_aF.glRotatef(entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * f2, -1.0f, 0.0f, 0.0f);
            }
        } else if (this.mc.gameSettings.thirdPersonView > 0) {
            double d5 = this.thirdPersonDistanceTemp + (this.thirdPersonDistance - this.thirdPersonDistanceTemp) * f2;
            if (this.mc.gameSettings.debugCamEnable) {
                C06920_aF.glTranslatef(0.0f, 0.0f, (float)(-d5));
            } else {
                float f4 = Perspective.getYaw();
                float f5 = Perspective.getPitch();
                if (this.mc.gameSettings.thirdPersonView == 2) {
                    f5 += 180.0f;
                }
                double d6 = (double)(-MathHelper.sin(f4 / 180.0f * (float)Math.PI) * MathHelper.cos(f5 / 180.0f * (float)Math.PI)) * d5;
                double d7 = (double)(MathHelper.cos(f4 / 180.0f * (float)Math.PI) * MathHelper.cos(f5 / 180.0f * (float)Math.PI)) * d5;
                double d8 = (double)(-MathHelper.sin(f5 / 180.0f * (float)Math.PI)) * d5;
                for (int i = 0; i < 8; ++i) {
                    double d9;
                    MovingObjectPosition movingObjectPosition;
                    float f6 = (i & 1) * 2 - 1;
                    float f7 = (i >> 1 & 1) * 2 - 1;
                    float f8 = (i >> 2 & 1) * 2 - 1;
                    if ((movingObjectPosition = this.mc.theWorld.rayTraceBlocks(new Vec3(d2 + (double)(f6 *= 0.1f), d3 + (double)(f7 *= 0.1f), d4 + (double)(f8 *= 0.1f)), new Vec3(d2 - d6 + (double)f6 + (double)f8, d3 - d8 + (double)f7, d4 - d7 + (double)f8), false, true, false)) == null || !((d9 = movingObjectPosition.hitVec.distanceTo(new Vec3(d2, d3, d4))) < d5)) continue;
                    d5 = d9;
                }
                if (this.mc.gameSettings.thirdPersonView == 2) {
                    C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                }
                C06920_aF.glRotatef(Perspective.getPitch() - f5, 1.0f, 0.0f, 0.0f);
                C06920_aF.glRotatef(Perspective.getYaw() - f4, 0.0f, 1.0f, 0.0f);
                C06920_aF.glTranslatef(0.0f, 0.0f, (float)(-d5 * (double)C03658_aas.getSmoothProgress(f2)));
                C06920_aF.glRotatef(f4 - Perspective.getYaw(), 0.0f, 1.0f, 0.0f);
                C06920_aF.glRotatef(f5 - Perspective.getPitch(), 1.0f, 0.0f, 0.0f);
            }
        } else {
            C06920_aF.glTranslatef(0.0f, 0.0f, -0.1f);
        }
        if (!this.mc.gameSettings.debugCamEnable) {
            Perspective.rotatePitch(entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * f2, 1.0f, 0.0f, 0.0f);
            if (entity instanceof EntityAnimal) {
                object = (EntityAnimal)entity;
                C06920_aF.glRotatef(((EntityAnimal)object).prevRotationYawHead + (((EntityAnimal)object).rotationYawHead - ((EntityAnimal)object).prevRotationYawHead) * f2 + 180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                Perspective.rotateYaw(entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * f2 + 180.0f, 0.0f, 1.0f, 0.0f);
            }
        }
        C06920_aF.glTranslatef(C04272_amW.aOE());
        C06920_aF.glTranslatef(0.0f, -f3, 0.0f);
        d2 = entity.prevPosX + (entity.posX - entity.prevPosX) * (double)f2;
        d3 = entity.prevPosY + (entity.posY - entity.prevPosY) * (double)f2 + (double)f3;
        d4 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * (double)f2;
        this.cloudFog = this.mc.renderGlobal.hasCloudFog(d2, d3, d4, f2);
    }

    private void setupCameraTransform(float f2, int n) {
        float f3;
        this.farPlaneDistance = this.mc.gameSettings.renderDistanceChunks * 16;
        C06920_aF.matrixMode(5889);
        C06920_aF.identity();
        float f4 = 0.07f;
        if (this.mc.gameSettings.anaglyph) {
            C06920_aF.glTranslatef((float)(-(n * 2 - 1)) * f4, 0.0f, 0.0f);
        }
        if (this.cameraZoom != 1.0) {
            C06920_aF.glTranslatef((float)this.cameraYaw, (float)(-this.cameraPitch), 0.0f);
            C06920_aF.glScaled(this.cameraZoom, this.cameraZoom, 1.0);
        }
        C06920_aF.glPerspective(this.getFOVModifier(f2, true), (float)this.mc.displayWidth / (float)this.mc.displayHeight, 0.05f, this.farPlaneDistance * MathHelper.SQRT_2);
        C06920_aF.matrixToBuffer(5889);
        C06920_aF.matrixMode(5888);
        C06920_aF.identity();
        if (this.mc.gameSettings.anaglyph) {
            C06920_aF.glTranslatef((float)(n * 2 - 1) * 0.1f, 0.0f, 0.0f);
        }
        this.hurtCameraEffect(f2);
        if (this.mc.gameSettings.viewBobbing && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getModelBobbingOnly().isFalse()) {
            this.setupViewBobbing(f2);
        }
        if ((f3 = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * f2) > 0.0f) {
            int n2 = 20;
            if (this.mc.thePlayer.isPotionActive(Potion.confusion)) {
                n2 = 7;
            }
            float f5 = 5.0f / (f3 * f3 + 5.0f) - f3 * 0.04f;
            f5 *= f5;
            C06920_aF.glRotatef(((float)this.rendererUpdateCount + f2) * (float)n2, 0.0f, 1.0f, 1.0f);
            C06920_aF.glScalef(1.0f / f5, 1.0f, 1.0f);
            C06920_aF.glRotatef(-((float)this.rendererUpdateCount + f2) * (float)n2, 0.0f, 1.0f, 1.0f);
        }
        this.orientCamera(f2);
        if (this.debugView) {
            switch (this.debugViewDirection) {
                case 0: {
                    C06920_aF.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 1: {
                    C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 2: {
                    C06920_aF.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 3: {
                    C06920_aF.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 4: {
                    C06920_aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
        C06920_aF.matrixToBuffer(5888);
        C06920_aF.setLightMatrix();
    }

    private void renderHand(float f2, int n) {
        if (!this.debugView) {
            boolean bl;
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            float f3 = 0.07f;
            if (this.mc.gameSettings.anaglyph) {
                GlStateManager.translate((float)(-(n * 2 - 1)) * f3, 0.0f, 0.0f);
            }
            Project.gluPerspective((float)this.getFOVModifier(f2, false), (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * 2.0f));
            GlStateManager.matrixMode(5888);
            GlStateManager.loadIdentity();
            if (this.mc.gameSettings.anaglyph) {
                GlStateManager.translate((float)(n * 2 - 1) * 0.1f, 0.0f, 0.0f);
            }
            GlStateManager.pushMatrix();
            this.hurtCameraEffect(f2);
            if (this.mc.gameSettings.viewBobbing) {
                this.setupViewBobbing(f2);
            }
            boolean bl2 = bl = this.mc.getRenderViewEntity() instanceof EntityLivingBase && ((EntityLivingBase)this.mc.getRenderViewEntity()).isPlayerSleeping();
            if (!(this.mc.gameSettings.thirdPersonView != 0 || bl || this.mc.gameSettings.hideGUI || this.mc.playerController.isSpectator())) {
                this.enableLightmap();
                this.itemRenderer.renderItemInFirstPerson(f2);
                this.disableLightmap();
            }
            GlStateManager.popMatrix();
            if (this.mc.gameSettings.thirdPersonView == 0 && !bl) {
                this.itemRenderer.renderOverlays(f2);
                this.hurtCameraEffect(f2);
            }
            if (this.mc.gameSettings.viewBobbing) {
                this.setupViewBobbing(f2);
            }
        }
    }

    public void disableLightmap() {
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        this.lightmap = false;
    }

    public void enableLightmap() {
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        if (!this.lightmapSet) {
            this.lightmapSet = true;
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            GlStateManager.scale(0.00390625f, 0.00390625f, 0.00390625f);
            GlStateManager.translate(8.0f, 8.0f, 8.0f);
            GlStateManager.matrixMode(5888);
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            this.mc.getTextureManager().bindTexture(((C03563_aQm)C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
        } else {
            this.mc.getTextureManager().bindTexture(this.locationLightMap);
        }
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        this.lightmap = true;
    }

    private void updateTorchFlicker() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return;
        }
        this.torchFlickerDX = (float)((double)this.torchFlickerDX + (Math.random() - Math.random()) * Math.random() * Math.random());
        this.torchFlickerDX = (float)((double)this.torchFlickerDX * 0.9);
        this.torchFlickerX += (this.torchFlickerDX - this.torchFlickerX) * 1.0f;
        this.lightmapUpdateNeeded = true;
    }

    private void updateLightmap(float f2) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return;
        }
        if (this.lightmapUpdateNeeded) {
            this.mc.mcProfiler.startSection("lightTex");
            WorldClient worldClient = this.mc.theWorld;
            if (worldClient != null) {
                float f3 = worldClient.getSunBrightness(1.0f);
                float f4 = f3 * 0.95f + 0.05f;
                for (int i = 0; i < 256; ++i) {
                    float f5;
                    float f6;
                    float f7 = worldClient.provider.getLightBrightnessTable()[i / 16] * f4;
                    float f8 = worldClient.provider.getLightBrightnessTable()[i % 16] * (this.torchFlickerX * 0.1f + 1.5f);
                    if (worldClient.getLastLightningBolt() > 0) {
                        f7 = worldClient.provider.getLightBrightnessTable()[i / 16];
                    }
                    float f9 = f7 * (f3 * 0.65f + 0.35f);
                    float f10 = f7 * (f3 * 0.65f + 0.35f);
                    float f11 = f8 * ((f8 * 0.6f + 0.4f) * 0.6f + 0.4f);
                    float f12 = f8 * (f8 * f8 * 0.6f + 0.4f);
                    float f13 = f9 + f8;
                    float f14 = f10 + f11;
                    float f15 = f7 + f12;
                    f13 = f13 * 0.96f + 0.03f;
                    f14 = f14 * 0.96f + 0.03f;
                    f15 = f15 * 0.96f + 0.03f;
                    if (this.bossColorModifier > 0.0f) {
                        f6 = this.bossColorModifierPrev + (this.bossColorModifier - this.bossColorModifierPrev) * f2;
                        f13 = f13 * (1.0f - f6) + f13 * 0.7f * f6;
                        f14 = f14 * (1.0f - f6) + f14 * 0.6f * f6;
                        f15 = f15 * (1.0f - f6) + f15 * 0.6f * f6;
                    }
                    if (worldClient.provider.getDimensionId() == 1) {
                        f13 = 0.22f + f8 * 0.75f;
                        f14 = 0.28f + f11 * 0.75f;
                        f15 = 0.25f + f12 * 0.75f;
                    }
                    if (this.mc.thePlayer.isPotionActive(Potion.nightVision)) {
                        f6 = this.getNightVisionBrightness(this.mc.thePlayer, f2);
                        f5 = 1.0f / f13;
                        if (f5 > 1.0f / f14) {
                            f5 = 1.0f / f14;
                        }
                        if (f5 > 1.0f / f15) {
                            f5 = 1.0f / f15;
                        }
                        f13 = f13 * (1.0f - f6) + f13 * f5 * f6;
                        f14 = f14 * (1.0f - f6) + f14 * f5 * f6;
                        f15 = f15 * (1.0f - f6) + f15 * f5 * f6;
                    }
                    if (f13 > 1.0f) {
                        f13 = 1.0f;
                    }
                    if (f14 > 1.0f) {
                        f14 = 1.0f;
                    }
                    if (f15 > 1.0f) {
                        f15 = 1.0f;
                    }
                    f6 = this.mc.gameSettings.gammaSetting;
                    f5 = 1.0f - f13;
                    float f16 = 1.0f - f14;
                    float f17 = 1.0f - f15;
                    f5 = 1.0f - f5 * f5 * f5 * f5;
                    f16 = 1.0f - f16 * f16 * f16 * f16;
                    f17 = 1.0f - f17 * f17 * f17 * f17;
                    f13 = f13 * (1.0f - f6) + f5 * f6;
                    f14 = f14 * (1.0f - f6) + f16 * f6;
                    f15 = f15 * (1.0f - f6) + f17 * f6;
                    f13 = f13 * 0.96f + 0.03f;
                    f14 = f14 * 0.96f + 0.03f;
                    f15 = f15 * 0.96f + 0.03f;
                    if (f13 > 1.0f) {
                        f13 = 1.0f;
                    }
                    if (f14 > 1.0f) {
                        f14 = 1.0f;
                    }
                    if (f15 > 1.0f) {
                        f15 = 1.0f;
                    }
                    if (f13 < 0.0f) {
                        f13 = 0.0f;
                    }
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    if (f15 < 0.0f) {
                        f15 = 0.0f;
                    }
                    int n = 255;
                    int n2 = (int)(f13 * 255.0f);
                    int n3 = (int)(f14 * 255.0f);
                    int n4 = (int)(f15 * 255.0f);
                    this.lightmapColors[i] = n << 24 | n2 << 16 | n3 << 8 | n4;
                }
                this.lightmapTexture.updateDynamicTexture();
                this.lightmapUpdateNeeded = false;
                this.mc.mcProfiler.endSection();
            }
        }
    }

    private float getNightVisionBrightness(EntityLivingBase entityLivingBase, float f2) {
        if (C04083_ait.bho.shouldOverrideNightVisionBrightness()) {
            return 1.0f;
        }
        int n = entityLivingBase.getActivePotionEffect(Potion.nightVision).getDuration();
        return n > 200 ? 1.0f : 0.7f + MathHelper.sin(((float)n - f2) * (float)Math.PI * 0.2f) * 0.3f;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateCameraAndRender(float f2, long l) {
        int n;
        boolean bl = Display.isActive();
        if (!(bl || !this.mc.gameSettings.pauseOnLostFocus || this.mc.gameSettings.touchscreen && Mouse.isButtonDown((int)1))) {
            if (Minecraft.getSystemTime() - this.prevFrameTime > 500L) {
                this.mc.displayInGameMenu();
            }
        } else {
            this.prevFrameTime = Minecraft.getSystemTime();
        }
        this.mc.mcProfiler.startSection("mouse");
        if (bl && Minecraft.isRunningOnMac && this.mc.inGameHasFocus && !Mouse.isInsideWindow()) {
            Mouse.setGrabbed((boolean)false);
            Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
            Mouse.setGrabbed((boolean)true);
        }
        if (this.mc.inGameHasFocus && bl) {
            this.mc.mouseHelper.mouseXYChange();
            float f3 = this.mc.gameSettings.mouseSensitivity * 0.6f + 0.2f;
            float f4 = f3 * f3 * f3 * 8.0f;
            float f5 = (float)this.mc.mouseHelper.deltaX * f4;
            float f6 = (float)this.mc.mouseHelper.deltaY * f4;
            n = 1;
            if (this.mc.gameSettings.invertMouse) {
                n = -1;
            }
            if (this.mc.gameSettings.smoothCamera) {
                this.smoothCamYaw += f5;
                this.smoothCamPitch += f6;
                float f7 = f2 - this.smoothCamPartialTicks;
                this.smoothCamPartialTicks = f2;
                f5 = this.smoothCamFilterX * f7;
                f6 = this.smoothCamFilterY * f7;
                Perspective.setAngles(f5, f6 * (float)n);
            } else {
                this.smoothCamYaw = 0.0f;
                this.smoothCamPitch = 0.0f;
                Perspective.setAngles(f5, f6 * (float)n);
            }
        }
        this.mc.mcProfiler.endSection();
        if (!this.mc.skipRenderWorld) {
            int n2;
            anaglyphEnable = this.mc.gameSettings.anaglyph;
            final ScaledResolution scaledResolution = new ScaledResolution(this.mc);
            int n3 = scaledResolution.getScaledWidth();
            int n4 = scaledResolution.getScaledHeight();
            final int n5 = Mouse.getX() * n3 / this.mc.displayWidth;
            n = n4 - Mouse.getY() * n4 / this.mc.displayHeight - 1;
            int n6 = this.mc.gameSettings.limitFramerate;
            if (this.mc.theWorld != null) {
                this.mc.mcProfiler.startSection("level");
                n2 = Math.min(Minecraft.getDebugFPS(), n6);
                n2 = Math.max(n2, 60);
                long l2 = System.nanoTime() - l;
                long l3 = Math.max((long)(1000000000 / n2 / 4) - l2, 0L);
                EntityVisibilityHooks.resizeFramebuffer1(this.mc);
                Wrapper.getInstance().getActiveModProfile().passEvent(C05283_ga.rP);
                this.renderWorld(f2, System.nanoTime() + l3);
                Wrapper.getInstance().getActiveModProfile().passEvent(new C05229_fZ());
                EntityVisibilityHooks.resizeFramebuffer2(this.mc);
                if (OpenGlHelper.shadersSupported) {
                    this.mc.renderGlobal.renderEntityOutlineFramebuffer();
                    if (this.theShaderGroup != null && this.useShader) {
                        GlStateManager.matrixMode(5890);
                        GlStateManager.pushMatrix();
                        GlStateManager.loadIdentity();
                        this.theShaderGroup.loadShaderGroup(f2);
                        GlStateManager.enableDepth();
                        GlStateManager.popMatrix();
                    }
                    EntityVisibilityHooks.resizeFramebuffer3(this.mc);
                }
                this.renderEndNanoTime = System.nanoTime();
                this.mc.mcProfiler.endStartSection("gui");
                if (!this.mc.gameSettings.hideGUI || this.mc.currentScreen != null) {
                    GlStateManager.alphaFunc(516, 0.1f);
                    this.mc.ingameGUI.renderGameOverlay(f2);
                }
                this.mc.mcProfiler.endSection();
            } else {
                GlStateManager.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
                GlStateManager.matrixMode(5889);
                GlStateManager.loadIdentity();
                GlStateManager.matrixMode(5888);
                GlStateManager.loadIdentity();
                this.setupOverlayRendering();
                this.renderEndNanoTime = System.nanoTime();
            }
            if (this.mc.currentScreen != null) {
                GlStateManager.clear(256);
                try {
                    n2 = C05125_db.minecraft.UP().acf() ? 1 : 0;
                    try {
                        C05125_db.minecraft.UP().dF(C05125_db.getInstance().getActiveModProfile().getChat().arL() && this.mc.currentScreen instanceof GuiChat);
                        if (C04083_ait.bib.aVV()) {
                            if (!C04083_ait.bib.aVW().aVR()) {
                                int n7 = n5;
                                int n8 = n;
                                if (C04083_ait.bib.aVW().aVS()) {
                                    n8 = -1;
                                    n7 = -1;
                                }
                                this.mc.currentScreen.drawScreen(n7, n8, f2);
                            }
                            C04083_ait.bib.aVW().a((C02508_Ws)new C03491_aPT(this.mc.currentScreen), n5, n, f2);
                        } else {
                            this.mc.currentScreen.drawScreen(n5, n, f2);
                        }
                    }
                    finally {
                        C05125_db.minecraft.UP().dF(n2 != 0);
                    }
                }
                catch (Throwable throwable) {
                    CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Rendering screen");
                    CrashReportCategory crashReportCategory = crashReport.makeCategory("Screen render details");
                    crashReportCategory.addCrashSectionCallable("Screen name", new Callable<String>(){

                        @Override
                        public String call() {
                            return ((EntityRenderer)EntityRenderer.this).mc.currentScreen.getClass().getCanonicalName();
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.call();
                        }
                    });
                    crashReportCategory.addCrashSectionCallable("Mouse location", new Callable<String>(){

                        @Override
                        public String call() {
                            return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", n5, n, Mouse.getX(), Mouse.getY());
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.call();
                        }
                    });
                    crashReportCategory.addCrashSectionCallable("Screen size", new Callable<String>(){

                        @Override
                        public String call() {
                            return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), ((EntityRenderer)EntityRenderer.this).mc.displayWidth, ((EntityRenderer)EntityRenderer.this).mc.displayHeight, scaledResolution.getScaleFactor());
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.call();
                        }
                    });
                    throw new ReportedException(crashReport);
                }
            }
        }
        C05125_db.getInstance().getActiveModProfile().passEvent(new C05207_fD());
    }

    public void renderStreamIndicator(float f2) {
        this.setupOverlayRendering();
        this.mc.ingameGUI.renderStreamIndicator(new ScaledResolution(this.mc));
    }

    private boolean isDrawBlockOutline() {
        boolean bl;
        if (C06405_m.La()) {
            return false;
        }
        if (!this.drawBlockOutline) {
            return false;
        }
        Entity entity = this.mc.getRenderViewEntity();
        boolean bl2 = bl = entity instanceof EntityPlayer && !this.mc.gameSettings.hideGUI;
        if (bl && !((EntityPlayer)entity).capabilities.allowEdit) {
            ItemStack itemStack = ((EntityPlayer)entity).getCurrentEquippedItem();
            if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                BlockPos blockPos = this.mc.objectMouseOver.getBlockPos();
                Block block = this.mc.theWorld.getBlockState(blockPos).getBlock();
                bl = this.mc.playerController.getCurrentGameType() == WorldSettings.GameType.SPECTATOR ? block.hasTileEntity() && this.mc.theWorld.getTileEntity(blockPos) instanceof IInventory : itemStack != null && (itemStack.canDestroy(block) || itemStack.canPlaceOn(block));
            }
        }
        return bl;
    }

    private void renderWorldDirections(float f2) {
        if (this.mc.gameSettings.showDebugInfo && !this.mc.gameSettings.hideGUI && !this.mc.thePlayer.hasReducedDebug() && !this.mc.gameSettings.reducedDebugInfo) {
            Entity entity = this.mc.getRenderViewEntity();
            C06920_aF.matrixMode(5889);
            C06920_aF.glPushMatrix();
            C06920_aF.identity();
            Project.gluPerspective((float)90.0f, (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * 2.0f));
            C06920_aF.matrixMode(5888);
            C06920_aF.glPushMatrix();
            C06920_aF.identity();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GL11.glLineWidth((float)1.0f);
            GlStateManager.disableTexture2D();
            GlStateManager.depthMask(false);
            this.orientCamera(f2, true);
            GlStateManager.translate(0.0f, entity.getEyeHeight(), 0.0f);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
            GlStateManager.depthMask(true);
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
            C06920_aF.glPopMatrix();
            C06920_aF.matrixMode(5889);
            C06920_aF.glPopMatrix();
        }
    }

    public void renderWorld(float f2, long l) {
        this.updateLightmap(f2);
        if (this.mc.getRenderViewEntity() == null) {
            this.mc.setRenderViewEntity(this.mc.thePlayer);
        }
        this.getMouseOver(f2);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.5f);
        this.mc.mcProfiler.startSection("center");
        if (this.mc.gameSettings.anaglyph) {
            anaglyphField = 0;
            GlStateManager.colorMask(false, true, true, false);
            this.renderWorldPass(0, f2, l);
            anaglyphField = 1;
            GlStateManager.colorMask(true, false, false, false);
            this.renderWorldPass(1, f2, l);
            GlStateManager.colorMask(true, true, true, false);
        } else {
            this.renderWorldPass(2, f2, l);
        }
        this.mc.mcProfiler.endSection();
    }

    private void renderWorldPass(int n, float f2, long l) {
        EntityPlayer entityPlayer;
        RenderGlobal renderGlobal = this.mc.renderGlobal;
        EffectRenderer effectRenderer = this.mc.effectRenderer;
        boolean bl = this.isDrawBlockOutline();
        GlStateManager.enableCull();
        this.mc.mcProfiler.endStartSection("clear");
        C06920_aF.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
        C05125_db.getInstance().fY().start();
        this.updateFogColor(f2);
        GlStateManager.clear(16640);
        this.mc.mcProfiler.endStartSection("camera");
        this.setupCameraTransform(f2, n);
        ActiveRenderInfo.updateRenderInfo(this.mc.thePlayer, this.mc.gameSettings.thirdPersonView == 2);
        this.mc.mcProfiler.endStartSection("frustum");
        ClippingHelperImpl.getInstance();
        this.mc.mcProfiler.endStartSection("culling");
        Frustum frustum = new Frustum();
        Entity entity = this.mc.getRenderViewEntity();
        double d2 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f2;
        double d3 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2;
        double d4 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f2;
        frustum.setPosition(d2, d3, d4);
        this.capturedFrustum = frustum;
        if (this.mc.gameSettings.renderDistanceChunks >= 4) {
            C06920_aF.glTranslatef((Vector3fc)C04272_amW.aOE().negate(C04272_amW.bzm));
            this.setupFog(-1, f2);
            this.mc.mcProfiler.endStartSection("sky");
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            Project.gluPerspective((float)this.getFOVModifier(f2, true), (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * 2.0f));
            GlStateManager.matrixMode(5888);
            renderGlobal.renderSky(f2, n);
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            Project.gluPerspective((float)this.getFOVModifier(f2, true), (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * MathHelper.SQRT_2));
            GlStateManager.matrixMode(5888);
            C06920_aF.glTranslatef(C04272_amW.aOE());
        }
        this.setupFog(0, f2);
        GlStateManager.shadeModel(7425);
        if (entity.posY + (double)entity.getEyeHeight() < 128.0) {
            this.renderCloudsCheck(renderGlobal, f2, n);
        }
        this.mc.mcProfiler.endStartSection("prepareterrain");
        this.setupFog(0, f2);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        RenderHelper.disableStandardItemLighting();
        this.mc.mcProfiler.endStartSection("terrain_setup");
        renderGlobal.setupTerrain(entity, f2, frustum, this.frameCount++, this.mc.thePlayer.isSpectator());
        if (n == 0 || n == 2) {
            this.mc.mcProfiler.endStartSection("updatechunks");
            this.mc.renderGlobal.updateChunks(l);
        }
        this.mc.mcProfiler.endStartSection("terrain");
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.disableAlpha();
        C01961_Mb.Nb().setup();
        renderGlobal.renderBlockLayer(EnumWorldBlockLayer.SOLID, f2, n, entity);
        GlStateManager.enableAlpha();
        renderGlobal.renderBlockLayer(EnumWorldBlockLayer.CUTOUT_MIPPED, f2, n, entity);
        this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        renderGlobal.renderBlockLayer(EnumWorldBlockLayer.CUTOUT, f2, n, entity);
        this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
        GlStateManager.shadeModel(7424);
        GlStateManager.alphaFunc(516, 0.1f);
        this.mc.mcProfiler.endStartSection("destroyProgress");
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
        this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        C06920_aF.matrixMode(5889);
        C06920_aF.glPushMatrix();
        C06920_aF.glScalef(1.0f, 1.0f, 0.999f);
        C06920_aF.matrixMode(5888);
        renderGlobal.drawBlockDamageTexture(Tessellator.getInstance(), Tessellator.getInstance().getWorldRenderer(), entity, f2);
        C06920_aF.matrixMode(5889);
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5888);
        this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
        GlStateManager.disableBlend();
        if (!this.debugView) {
            GlStateManager.matrixMode(5888);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            RenderHelper.enableStandardItemLighting();
            this.mc.mcProfiler.endStartSection("entities");
            Wrapper.getInstance().getActiveModProfile().passEvent(C05205_fB.ro);
            renderGlobal.renderEntities(entity, frustum, f2);
            RenderHelper.disableStandardItemLighting();
            this.disableLightmap();
            GlStateManager.matrixMode(5888);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            if (this.mc.objectMouseOver != null && entity.isInsideOfMaterial(Material.water) && bl) {
                entityPlayer = (EntityPlayer)entity;
                GlStateManager.disableAlpha();
                this.mc.mcProfiler.endStartSection("outline");
                renderGlobal.drawSelectionBox(entityPlayer, this.mc.objectMouseOver, 0, f2);
                GlStateManager.enableAlpha();
            }
        }
        if (C05125_db.kG == null) {
            C05125_db.kG = new C02037_Ny();
        }
        C05125_db.kG.render();
        Wrapper.getInstance().getActiveModProfile().passEvent(C05205_fB.rp);
        GlStateManager.matrixMode(5888);
        GlStateManager.popMatrix();
        if (bl && this.mc.objectMouseOver != null && !entity.isInsideOfMaterial(Material.water)) {
            entityPlayer = (EntityPlayer)entity;
            GlStateManager.disableAlpha();
            this.mc.mcProfiler.endStartSection("outline");
            renderGlobal.drawSelectionBox(entityPlayer, this.mc.objectMouseOver, 0, f2);
            GlStateManager.enableAlpha();
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05236_fg());
        if (!this.debugView) {
            this.enableLightmap();
            this.mc.mcProfiler.endStartSection("litParticles");
            effectRenderer.renderLitParticles(entity, f2);
            RenderHelper.disableStandardItemLighting();
            this.setupFog(0, f2);
            this.mc.mcProfiler.endStartSection("particles");
            C05125_db.ju.LK();
            effectRenderer.renderParticles(entity, f2);
            C05125_db.ju.LN();
            this.disableLightmap();
        }
        GlStateManager.depthMask(false);
        GlStateManager.enableCull();
        this.mc.mcProfiler.endStartSection("weather");
        this.renderRainSnow(f2);
        GlStateManager.depthMask(true);
        renderGlobal.renderWorldBorder(entity, f2);
        GlStateManager.disableBlend();
        GlStateManager.enableCull();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.alphaFunc(516, 0.1f);
        this.setupFog(0, f2);
        GlStateManager.enableBlend();
        GlStateManager.depthMask(false);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        GlStateManager.shadeModel(7425);
        this.mc.mcProfiler.endStartSection("translucent");
        renderGlobal.renderBlockLayer(EnumWorldBlockLayer.TRANSLUCENT, f2, n, entity);
        GlStateManager.shadeModel(7424);
        GlStateManager.depthMask(true);
        GlStateManager.enableCull();
        GlStateManager.disableBlend();
        GlStateManager.disableFog();
        if (entity.posY + (double)entity.getEyeHeight() >= 128.0) {
            this.mc.mcProfiler.endStartSection("aboveClouds");
            this.renderCloudsCheck(renderGlobal, f2, n);
        }
        C05125_db.iW.adZ();
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05228_fY());
        C04997_bF.INSTANCE.onRenderWorldLast(f2);
        C05125_db.getInstance().fY().render();
        this.mc.mcProfiler.endStartSection("hand");
        if (this.renderHand && C06405_m.EntityRendererShouldRenderHand()) {
            GlStateManager.clear(256);
            this.renderHand(f2, n);
            this.renderWorldDirections(f2);
        }
    }

    private void renderCloudsCheck(RenderGlobal renderGlobal, float f2, int n) {
        if (this.mc.gameSettings.shouldRenderClouds() != 0) {
            this.mc.mcProfiler.endStartSection("clouds");
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            Project.gluPerspective((float)this.getFOVModifier(f2, true), (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * 4.0f));
            GlStateManager.matrixMode(5888);
            GlStateManager.pushMatrix();
            this.setupFog(0, f2);
            renderGlobal.renderClouds(f2, n);
            GlStateManager.disableFog();
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            Project.gluPerspective((float)this.getFOVModifier(f2, true), (float)((float)this.mc.displayWidth / (float)this.mc.displayHeight), (float)0.05f, (float)(this.farPlaneDistance * MathHelper.SQRT_2));
            GlStateManager.matrixMode(5888);
        }
    }

    private void addRainParticles() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
            return;
        }
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        float f2 = this.mc.theWorld.getRainStrength(1.0f);
        if (!this.mc.gameSettings.fancyGraphics) {
            f2 /= 2.0f;
        }
        if (f2 != 0.0f) {
            this.random.setSeed((long)this.rendererUpdateCount * 312987231L);
            Entity entity = this.mc.getRenderViewEntity();
            WorldClient worldClient = this.mc.theWorld;
            BlockPos blockPos = new BlockPos(entity);
            int n = 10;
            double d2 = 0.0;
            double d3 = 0.0;
            double d4 = 0.0;
            int n2 = 0;
            int n3 = (int)(100.0f * f2 * f2);
            if (this.mc.gameSettings.particleSetting == 1) {
                n3 >>= 1;
            } else if (this.mc.gameSettings.particleSetting == 2) {
                n3 = 0;
            }
            for (int i = 0; i < n3; ++i) {
                BlockPos blockPos2 = worldClient.getPrecipitationHeight(blockPos.add(this.random.nextInt(n) - this.random.nextInt(n), 0, this.random.nextInt(n) - this.random.nextInt(n)));
                BiomeGenBase biomeGenBase = worldClient.getBiomeGenForCoords(blockPos2);
                BlockPos blockPos3 = blockPos2.down();
                Block block = worldClient.getBlockState(blockPos3).getBlock();
                if (!c03688_abV.aso() && (c03688_abV.asp() || blockPos2.getY() > blockPos.getY() + n || blockPos2.getY() < blockPos.getY() - n || !biomeGenBase.canRain() || !(biomeGenBase.getFloatTemperature(blockPos2) >= 0.15f))) continue;
                double d5 = this.random.nextDouble();
                double d6 = this.random.nextDouble();
                if (block.getMaterial() == Material.lava) {
                    this.mc.theWorld.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, (double)blockPos2.getX() + d5, (double)((float)blockPos2.getY() + 0.1f) - block.getBlockBoundsMinY(), (double)blockPos2.getZ() + d6, 0.0, 0.0, 0.0, new int[0]);
                    continue;
                }
                if (block.getMaterial() == Material.air) continue;
                block.setBlockBoundsBasedOnState(worldClient, blockPos3);
                if (this.random.nextInt(++n2) == 0) {
                    d2 = (double)blockPos3.getX() + d5;
                    d3 = (double)((float)blockPos3.getY() + 0.1f) + block.getBlockBoundsMaxY() - 1.0;
                    d4 = (double)blockPos3.getZ() + d6;
                }
                this.mc.theWorld.spawnParticle(EnumParticleTypes.WATER_DROP, (double)blockPos3.getX() + d5, (double)((float)blockPos3.getY() + 0.1f) + block.getBlockBoundsMaxY(), (double)blockPos3.getZ() + d6, 0.0, 0.0, 0.0, new int[0]);
            }
            if (n2 > 0 && this.random.nextInt(3) < this.rainSoundCounter++) {
                this.rainSoundCounter = 0;
                if (d3 > (double)(blockPos.getY() + 1) && worldClient.getPrecipitationHeight(blockPos.getX(), blockPos.getZ()) > MathHelper.floor_float(blockPos.getY())) {
                    this.mc.theWorld.playSound(d2, d3, d4, "ambient.weather.rain", 0.1f, 0.5f, false);
                } else {
                    this.mc.theWorld.playSound(d2, d3, d4, "ambient.weather.rain", 0.2f, 1.0f, false);
                }
            }
        }
    }

    protected void renderRainSnow(float f2) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
            return;
        }
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        float f3 = this.mc.theWorld.getRainStrength(f2);
        if (f3 > 0.0f) {
            this.enableLightmap();
            Entity entity = this.mc.getRenderViewEntity();
            WorldClient worldClient = this.mc.theWorld;
            int n = MathHelper.floor_double(entity.posX);
            int n2 = MathHelper.floor_double(entity.posY);
            int n3 = MathHelper.floor_double(entity.posZ);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            GlStateManager.disableCull();
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.alphaFunc(516, 0.1f);
            double d2 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f2;
            double d3 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2;
            double d4 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f2;
            int n4 = MathHelper.floor_double(d3);
            int n5 = 5;
            if (this.mc.gameSettings.fancyGraphics) {
                n5 = 10;
            }
            int n6 = -1;
            float f4 = (float)this.rendererUpdateCount + f2;
            worldRenderer.setTranslation(-d2, -d3, -d4);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
            for (int i = n3 - n5; i <= n3 + n5; ++i) {
                for (int j = n - n5; j <= n + n5; ++j) {
                    double d5;
                    double d6;
                    double d7;
                    int n7 = (i - n3 + 16) * 32 + j - n + 16;
                    double d8 = (double)this.rainXCoords[n7] * 0.5;
                    double d9 = (double)this.rainYCoords[n7] * 0.5;
                    mutableBlockPos.set(j, 0, i);
                    BiomeGenBase biomeGenBase = worldClient.getBiomeGenForCoords(mutableBlockPos);
                    if (!biomeGenBase.canRain() && !biomeGenBase.getEnableSnow() && !c03688_abV.asm()) continue;
                    int n8 = worldClient.getPrecipitationHeight(j, i);
                    int n9 = n2 - n5;
                    int n10 = n2 + n5;
                    if (n9 < n8) {
                        n9 = n8;
                    }
                    if (n10 < n8) {
                        n10 = n8;
                    }
                    int n11 = n8;
                    if (n8 < n4) {
                        n11 = n4;
                    }
                    if (n9 == n10 && !c03688_abV.asm()) continue;
                    C02797_aCO c02797_aCO = c03688_abV.asl();
                    float f5 = c02797_aCO.bra();
                    float f6 = c02797_aCO.brb();
                    float f7 = c02797_aCO.brc();
                    if (c02797_aCO.brk()) {
                        f5 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), j, i) >> 16 & 0xFF) / 255.0f;
                        f6 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), i, j) >> 8 & 0xFF) / 255.0f;
                        f7 = (float)(C06910_W.getChromaColor(c02797_aCO.bre(), j, i) & 0xFF) / 255.0f;
                    }
                    this.random.setSeed(j * j * 3121 + j * 45238971 ^ i * i * 418711 + i * 13761);
                    mutableBlockPos.set(j, n9, i);
                    float f8 = biomeGenBase.getFloatTemperature(mutableBlockPos);
                    if (!c03688_abV.asp() && worldClient.getWorldChunkManager().getTemperatureAtHeight(f8, n8) >= 0.15f || c03688_abV.aso()) {
                        if (n6 != 0) {
                            if (n6 >= 0) {
                                tessellator.draw();
                            }
                            n6 = 0;
                            this.mc.getTextureManager().bindTexture(locationRainPng);
                            worldRenderer.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                        }
                        d7 = ((double)(this.rendererUpdateCount + j * j * 3121 + j * 45238971 + i * i * 418711 + i * 13761 & 0x1F) + (double)f2) / 32.0 * (3.0 + this.random.nextDouble());
                        d6 = (double)((float)j + 0.5f) - entity.posX;
                        d5 = (double)((float)i + 0.5f) - entity.posZ;
                        float f9 = MathHelper.sqrt_double(d6 * d6 + d5 * d5) / (float)n5;
                        float f10 = ((1.0f - f9 * f9) * 0.5f + 0.5f) * f3;
                        mutableBlockPos.set(j, n11, i);
                        int n12 = worldClient.getCombinedLight(mutableBlockPos, 0);
                        int n13 = n12 >> 16 & 0xFFFF;
                        int n14 = n12 & 0xFFFF;
                        worldRenderer.pos((double)j - d8 + 0.5, n9, (double)i - d9 + 0.5).tex(0.0, (double)n9 * 0.25 + d7).color(f5, f6, f7, f10 *= c02797_aCO.getAlpha()).lightmap(n13, n14).endVertex();
                        worldRenderer.pos((double)j + d8 + 0.5, n9, (double)i + d9 + 0.5).tex(1.0, (double)n9 * 0.25 + d7).color(f5, f6, f7, f10).lightmap(n13, n14).endVertex();
                        worldRenderer.pos((double)j + d8 + 0.5, n10, (double)i + d9 + 0.5).tex(1.0, (double)n10 * 0.25 + d7).color(f5, f6, f7, f10).lightmap(n13, n14).endVertex();
                        worldRenderer.pos((double)j - d8 + 0.5, n10, (double)i - d9 + 0.5).tex(0.0, (double)n10 * 0.25 + d7).color(f5, f6, f7, f10).lightmap(n13, n14).endVertex();
                        continue;
                    }
                    if (n6 != 1) {
                        if (n6 >= 0) {
                            tessellator.draw();
                        }
                        n6 = 1;
                        this.mc.getTextureManager().bindTexture(locationSnowPng);
                        worldRenderer.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                    }
                    d7 = ((float)(this.rendererUpdateCount & 0x1FF) + f2) / 512.0f;
                    d6 = this.random.nextDouble() + (double)f4 * 0.01 * (double)((float)this.random.nextGaussian());
                    d5 = this.random.nextDouble() + (double)(f4 * (float)this.random.nextGaussian()) * 0.001;
                    double d10 = (double)((float)j + 0.5f) - entity.posX;
                    double d11 = (double)((float)i + 0.5f) - entity.posZ;
                    float f11 = MathHelper.sqrt_double(d10 * d10 + d11 * d11) / (float)n5;
                    float f12 = ((1.0f - f11 * f11) * 0.3f + 0.5f) * f3;
                    mutableBlockPos.set(j, n11, i);
                    int n15 = (worldClient.getCombinedLight(mutableBlockPos, 0) * 3 + 0xF000F0) / 4;
                    int n16 = n15 >> 16 & 0xFFFF;
                    int n17 = n15 & 0xFFFF;
                    worldRenderer.pos((double)j - d8 + 0.5, n9, (double)i - d9 + 0.5).tex(0.0 + d6, (double)n9 * 0.25 + d7 + d5).color(f5, f6, f7, f12 *= c02797_aCO.getAlpha()).lightmap(n16, n17).endVertex();
                    worldRenderer.pos((double)j + d8 + 0.5, n9, (double)i + d9 + 0.5).tex(1.0 + d6, (double)n9 * 0.25 + d7 + d5).color(f5, f6, f7, f12).lightmap(n16, n17).endVertex();
                    worldRenderer.pos((double)j + d8 + 0.5, n10, (double)i + d9 + 0.5).tex(1.0 + d6, (double)n10 * 0.25 + d7 + d5).color(f5, f6, f7, f12).lightmap(n16, n17).endVertex();
                    worldRenderer.pos((double)j - d8 + 0.5, n10, (double)i - d9 + 0.5).tex(0.0 + d6, (double)n10 * 0.25 + d7 + d5).color(f5, f6, f7, f12).lightmap(n16, n17).endVertex();
                }
            }
            if (n6 >= 0) {
                tessellator.draw();
            }
            worldRenderer.setTranslation(0.0, 0.0, 0.0);
            GlStateManager.enableCull();
            GlStateManager.disableBlend();
            GlStateManager.alphaFunc(516, 0.1f);
            this.disableLightmap();
        }
    }

    public void setupOverlayRendering() {
        ScaledResolution scaledResolution = new ScaledResolution(this.mc);
        GlStateManager.clear(256);
        GlStateManager.matrixMode(5889);
        GlStateManager.loadIdentity();
        GlStateManager.ortho(0.0, scaledResolution.getScaledWidth_double(), scaledResolution.getScaledHeight_double(), 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.loadIdentity();
        GlStateManager.translate(0.0f, 0.0f, -2000.0f);
    }

    private void updateFogColor(float f2) {
        float f3;
        float f4;
        float f5;
        Object object;
        WorldClient worldClient = this.mc.theWorld;
        Entity entity = this.mc.getRenderViewEntity();
        float f6 = 0.25f + 0.75f * (float)this.mc.gameSettings.renderDistanceChunks / 32.0f;
        f6 = 1.0f - (float)Math.pow(f6, 0.25);
        Vec3 vec3 = this.getSkyColor(worldClient, entity, f2);
        float f7 = (float)vec3.xCoord;
        float f8 = (float)vec3.yCoord;
        float f9 = (float)vec3.zCoord;
        Vec3 vec32 = this.getFogColor(f2);
        this.fogColorRed = (float)vec32.xCoord;
        this.fogColorGreen = (float)vec32.yCoord;
        this.fogColorBlue = (float)vec32.zCoord;
        if (C06633_aK.bex().bew()) {
            GlStateManager.clearColor(this.fogColorRed, this.fogColorGreen, this.fogColorBlue, 0.0f);
            return;
        }
        C03686_abT c03686_abT = C05125_db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (!(c03686_abT.isEnabled() && c03686_abT.asi() != C03686_abT.N04769_a.REGULAR || this.mc.gameSettings.renderDistanceChunks < 4)) {
            float[] fArray;
            double d2 = -1.0;
            object = MathHelper.sin(worldClient.getCelestialAngleRadians(f2)) > 0.0f ? new Vec3(d2, 0.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
            f5 = (float)entity.getLook(f2).dotProduct((Vec3)object);
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 > 0.0f && (fArray = worldClient.provider.calcSunriseSunsetColors(worldClient.getCelestialAngle(f2), f2)) != null) {
                this.fogColorRed = this.fogColorRed * (1.0f - (f5 *= fArray[3])) + fArray[0] * f5;
                this.fogColorGreen = this.fogColorGreen * (1.0f - f5) + fArray[1] * f5;
                this.fogColorBlue = this.fogColorBlue * (1.0f - f5) + fArray[2] * f5;
            }
        }
        this.fogColorRed += (f7 - this.fogColorRed) * f6;
        this.fogColorGreen += (f8 - this.fogColorGreen) * f6;
        this.fogColorBlue += (f9 - this.fogColorBlue) * f6;
        float f10 = ((World)worldClient).getRainStrength(f2);
        if (f10 > 0.0f) {
            f4 = 1.0f - f10 * 0.5f;
            float f11 = 1.0f - f10 * 0.4f;
            this.fogColorRed *= f4;
            this.fogColorGreen *= f4;
            this.fogColorBlue *= f11;
        }
        if ((f4 = ((World)worldClient).getThunderStrength(f2)) > 0.0f) {
            float f12 = 1.0f - f4 * 0.5f;
            this.fogColorRed *= f12;
            this.fogColorGreen *= f12;
            this.fogColorBlue *= f12;
        }
        object = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, entity, f2);
        if (this.cloudFog) {
            Vec3 vec33 = worldClient.getCloudColour(f2);
            this.fogColorRed = (float)vec33.xCoord;
            this.fogColorGreen = (float)vec33.yCoord;
            this.fogColorBlue = (float)vec33.zCoord;
        } else if (((Block)object).getMaterial() == Material.water) {
            f5 = (float)EnchantmentHelper.getRespiration(entity) * 0.2f;
            if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPotionActive(Potion.waterBreathing)) {
                f5 = f5 * 0.3f + 0.6f;
            }
            this.fogColorRed = 0.02f + f5;
            this.fogColorGreen = 0.02f + f5;
            this.fogColorBlue = 0.2f + f5;
        } else if (((Block)object).getMaterial() == Material.lava) {
            this.fogColorRed = 0.6f;
            this.fogColorGreen = 0.1f;
            this.fogColorBlue = 0.0f;
        }
        float f13 = this.fogColor2 + (this.fogColor1 - this.fogColor2) * f2;
        this.fogColorRed *= f13;
        this.fogColorGreen *= f13;
        this.fogColorBlue *= f13;
        double d3 = (entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2) * worldClient.provider.getVoidFogYFactor();
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPotionActive(Potion.blindness)) {
            int n = ((EntityLivingBase)entity).getActivePotionEffect(Potion.blindness).getDuration();
            d3 = n < 20 ? (d3 *= (double)(1.0f - (float)n / 20.0f)) : 0.0;
        }
        if (d3 < 1.0) {
            if (d3 < 0.0) {
                d3 = 0.0;
            }
            d3 *= d3;
            this.fogColorRed = (float)((double)this.fogColorRed * d3);
            this.fogColorGreen = (float)((double)this.fogColorGreen * d3);
            this.fogColorBlue = (float)((double)this.fogColorBlue * d3);
        }
        if (this.bossColorModifier > 0.0f) {
            float f14 = this.bossColorModifierPrev + (this.bossColorModifier - this.bossColorModifierPrev) * f2;
            this.fogColorRed = this.fogColorRed * (1.0f - f14) + this.fogColorRed * 0.7f * f14;
            this.fogColorGreen = this.fogColorGreen * (1.0f - f14) + this.fogColorGreen * 0.6f * f14;
            this.fogColorBlue = this.fogColorBlue * (1.0f - f14) + this.fogColorBlue * 0.6f * f14;
        }
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPotionActive(Potion.nightVision)) {
            float f15 = this.getNightVisionBrightness((EntityLivingBase)entity, f2);
            f3 = 1.0f / this.fogColorRed;
            if (f3 > 1.0f / this.fogColorGreen) {
                f3 = 1.0f / this.fogColorGreen;
            }
            if (f3 > 1.0f / this.fogColorBlue) {
                f3 = 1.0f / this.fogColorBlue;
            }
            this.fogColorRed = this.fogColorRed * (1.0f - f15) + this.fogColorRed * f3 * f15;
            this.fogColorGreen = this.fogColorGreen * (1.0f - f15) + this.fogColorGreen * f3 * f15;
            this.fogColorBlue = this.fogColorBlue * (1.0f - f15) + this.fogColorBlue * f3 * f15;
        }
        if (this.mc.gameSettings.anaglyph) {
            float f16 = (this.fogColorRed * 30.0f + this.fogColorGreen * 59.0f + this.fogColorBlue * 11.0f) / 100.0f;
            f3 = (this.fogColorRed * 30.0f + this.fogColorGreen * 70.0f) / 100.0f;
            float f17 = (this.fogColorRed * 30.0f + this.fogColorBlue * 70.0f) / 100.0f;
            this.fogColorRed = f16;
            this.fogColorGreen = f3;
            this.fogColorBlue = f17;
        }
        GlStateManager.clearColor(this.fogColorRed, this.fogColorGreen, this.fogColorBlue, 0.0f);
    }

    private void setupFog(int n, float f2) {
        this.fogNormal = false;
        Entity entity = this.mc.getRenderViewEntity();
        boolean bl = false;
        if (entity instanceof EntityPlayer) {
            bl = ((EntityPlayer)entity).capabilities.isCreativeMode;
        }
        C02428_VR.y(this.fogColorRed, this.fogColorGreen, this.fogColorBlue, 1.0f);
        GL11.glFog((int)2918, (FloatBuffer)this.setFogColorBuffer(this.fogColorRed, this.fogColorGreen, this.fogColorBlue, 1.0f));
        GL11.glNormal3f((float)0.0f, (float)-1.0f, (float)0.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        Block block = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, entity, f2);
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPotionActive(Potion.blindness)) {
            float f3 = 5.0f;
            int n2 = ((EntityLivingBase)entity).getActivePotionEffect(Potion.blindness).getDuration();
            if (n2 < 20) {
                f3 = 5.0f + (this.farPlaneDistance - 5.0f) * (1.0f - (float)n2 / 20.0f);
            }
            GlStateManager.setFog(9729);
            if (n == -1) {
                GlStateManager.setFogStart(0.0f);
                GlStateManager.setFogEnd(f3 * 0.8f);
            } else {
                GlStateManager.setFogStart(f3 * 0.25f);
                GlStateManager.setFogEnd(f3);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GL11.glFogi((int)34138, (int)34139);
            }
        } else if (this.cloudFog) {
            GlStateManager.setFog(2048);
            GlStateManager.setFogDensity(0.1f);
        } else if (block.getMaterial() == Material.water) {
            Wrapper.getInstance().getActiveModProfile().getClearWater().setupWaterFog(entity);
        } else if (block.getMaterial() == Material.lava) {
            GlStateManager.setFog(2048);
            GlStateManager.setFogDensity(2.0f);
        } else {
            this.fogNormal = true;
            float f4 = this.farPlaneDistance;
            f4 = C06633_aK.bex().dr(f4);
            GlStateManager.setFog(9729);
            if (n == -1) {
                GlStateManager.setFogStart(0.0f);
                GlStateManager.setFogEnd(f4);
            } else {
                GlStateManager.setFogStart(C06633_aK.bex().dq(f4 * 0.75f));
                GlStateManager.setFogEnd(f4);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GL11.glFogi((int)34138, (int)34139);
            }
            if (this.mc.theWorld.provider.doesXZShowFog((int)entity.posX, (int)entity.posZ)) {
                GlStateManager.setFogStart(C06633_aK.bex().ds(f4));
                GlStateManager.setFogEnd(C06633_aK.bex().dt(Math.min(f4, 192.0f)));
            }
        }
        GlStateManager.enableColorMaterial();
        GlStateManager.enableFog();
        GlStateManager.colorMaterial(1028, 4608);
    }

    private FloatBuffer setFogColorBuffer(float f2, float f3, float f4, float f5) {
        this.fogColorBuffer.clear();
        this.fogColorBuffer.put(f2).put(f3).put(f4).put(f5);
        this.fogColorBuffer.flip();
        return this.fogColorBuffer;
    }

    public MapItemRenderer getMapItemRenderer() {
        return this.theMapItemRenderer;
    }

    private Vec3 getFogColor(float f2) {
        C02797_aCO c02797_aCO = C06633_aK.bex().bev();
        if (c02797_aCO != null) {
            return new Vec3(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc());
        }
        C03686_abT c03686_abT = C05125_db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        WorldClient worldClient = this.mc.theWorld;
        if (!c03686_abT.isEnabled() || worldClient.provider.getDimensionId() != 0) {
            return worldClient.getFogColor(f2);
        }
        if (c03686_abT.asi() == C03686_abT.N04769_a.NETHER) {
            return WORLD_PROVIDER_HELL.getFogColor(worldClient.getCelestialAngle(f2), f2);
        }
        if (c03686_abT.asi() == C03686_abT.N04769_a.REGULAR) {
            return WORLD_PROVIDER_OVERWORLD.getFogColor(worldClient.getCelestialAngle(f2), f2);
        }
        if (c03686_abT.asi() == C03686_abT.N04769_a.END) {
            return WORLD_PROVIDER_END.getFogColor(worldClient.getCelestialAngle(f2), f2);
        }
        return worldClient.getFogColor(f2);
    }

    private Vec3 getSkyColor(World world, Entity entity, float f2) {
        C03686_abT c03686_abT = C05125_db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (!c03686_abT.isEnabled() || world.provider.getDimensionId() != 0) {
            return world.getSkyColor(entity, f2);
        }
        if (c03686_abT.asi() == C03686_abT.N04769_a.NETHER) {
            return new Vec3(0.0, 0.0, 0.0);
        }
        return world.getSkyColor(entity, f2);
    }

    static {
        shaderResourceLocations = new ResourceLocation[]{new ResourceLocation("shaders/post/notch.json"), new ResourceLocation("shaders/post/fxaa.json"), new ResourceLocation("shaders/post/art.json"), new ResourceLocation("shaders/post/bumpy.json"), new ResourceLocation("shaders/post/blobs2.json"), new ResourceLocation("shaders/post/pencil.json"), new ResourceLocation("shaders/post/color_convolve.json"), new ResourceLocation("shaders/post/deconverge.json"), new ResourceLocation("shaders/post/flip.json"), new ResourceLocation("shaders/post/invert.json"), new ResourceLocation("shaders/post/ntsc.json"), new ResourceLocation("shaders/post/outline.json"), new ResourceLocation("shaders/post/phosphor.json"), new ResourceLocation("shaders/post/scan_pincushion.json"), new ResourceLocation("shaders/post/sobel.json"), new ResourceLocation("shaders/post/bits.json"), new ResourceLocation("shaders/post/desaturate.json"), new ResourceLocation("shaders/post/green.json"), new ResourceLocation("shaders/post/blur.json"), new ResourceLocation("shaders/post/wobble.json"), new ResourceLocation("shaders/post/blobs.json"), new ResourceLocation("shaders/post/antialias.json"), new ResourceLocation("shaders/post/creeper.json"), new ResourceLocation("shaders/post/spider.json")};
        shaderCount = shaderResourceLocations.length;
        WORLD_PROVIDER_HELL = new WorldProviderHell();
        WORLD_PROVIDER_OVERWORLD = new WorldProviderSurface();
        WORLD_PROVIDER_END = new WorldProviderEnd();
    }
}

