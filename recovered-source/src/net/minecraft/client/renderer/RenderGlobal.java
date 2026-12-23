/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.Vector3f
 *  org.lwjgl.util.vector.Vector4f
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;
import net.badlion.a.C01885_LE;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C03245_aKm;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C03605_aS;
import net.badlion.a.C03686_abT;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04330_anb;
import net.badlion.a.C04331_anc;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05053_cI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05236_fg;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.clientcommon.hooks.C06396_d;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07070_v;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.ChunkRenderContainer;
import net.minecraft.client.renderer.DestroyBlockProgress;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderList;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VboChunkFactory;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemRecord;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.util.Vector3d;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class RenderGlobal
implements IWorldAccess,
IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation locationMoonPhasesPng = new ResourceLocation("textures/environment/moon_phases.png");
    private static final ResourceLocation locationSunPng = new ResourceLocation("textures/environment/sun.png");
    private static final ResourceLocation locationCloudsPng = new ResourceLocation("textures/environment/clouds.png");
    private static final ResourceLocation locationEndSkyPng = new ResourceLocation("textures/environment/end_sky.png");
    private static final ResourceLocation locationForcefieldPng = new ResourceLocation("textures/misc/forcefield.png");
    private final Minecraft mc;
    private final TextureManager renderEngine;
    private final RenderManager renderManager;
    private WorldClient theWorld;
    public Set<RenderChunk> chunksToUpdate = Sets.newLinkedHashSet();
    private List<ContainerLocalRenderInformation> renderInfos = Lists.newArrayListWithCapacity((int)69696);
    private final Set<TileEntity> setTileEntities = Sets.newHashSet();
    public ViewFrustum viewFrustum;
    private int starGLCallList = -1;
    private int glSkyList = -1;
    private int glSkyList2 = -1;
    private VertexFormat vertexBufferFormat;
    private VertexBuffer starVBO;
    private VertexBuffer skyVBO;
    private VertexBuffer sky2VBO;
    private int cloudTickCounter;
    public final Map<Integer, DestroyBlockProgress> damagedBlocks = Maps.newHashMap();
    private final Map<BlockPos, ISound> mapSoundPositions = Maps.newHashMap();
    private final TextureAtlasSprite[] destroyBlockIcons = new TextureAtlasSprite[10];
    private Framebuffer entityOutlineFramebuffer;
    private ShaderGroup entityOutlineShader;
    private double frustumUpdatePosX = Double.MIN_VALUE;
    private double frustumUpdatePosY = Double.MIN_VALUE;
    private double frustumUpdatePosZ = Double.MIN_VALUE;
    private int frustumUpdatePosChunkX = Integer.MIN_VALUE;
    private int frustumUpdatePosChunkY = Integer.MIN_VALUE;
    private int frustumUpdatePosChunkZ = Integer.MIN_VALUE;
    private double lastViewEntityX = Double.MIN_VALUE;
    private double lastViewEntityY = Double.MIN_VALUE;
    private double lastViewEntityZ = Double.MIN_VALUE;
    private double lastViewEntityPitch = Double.MIN_VALUE;
    private double lastViewEntityYaw = Double.MIN_VALUE;
    private final ChunkRenderDispatcher renderDispatcher = new ChunkRenderDispatcher();
    private ChunkRenderContainer renderContainer;
    private int renderDistanceChunks = -1;
    private int renderEntitiesStartupCounter = 2;
    private int countEntitiesTotal;
    private int countEntitiesRendered;
    private int countEntitiesHidden;
    private boolean debugFixTerrainFrustum = false;
    private ClippingHelper debugFixedClippingHelper;
    private final Vector4f[] debugTerrainMatrix = new Vector4f[8];
    private final Vector3d debugTerrainFrustumPosition = new Vector3d();
    private boolean vboEnabled = false;
    IRenderChunkFactory renderChunkFactory;
    private double prevRenderSortX;
    private double prevRenderSortY;
    private double prevRenderSortZ;
    private boolean displayListEntitiesDirty = true;
    public C06412_c tileEntityData;
    public boolean renderingTileEntities = false;

    public RenderGlobal(Minecraft minecraft) {
        this.mc = minecraft;
        this.renderManager = minecraft.getRenderManager();
        this.renderEngine = minecraft.getTextureManager();
        this.renderEngine.bindTexture(locationForcefieldPng);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        GlStateManager.bindTexture(0);
        this.updateDestroyBlockIcons();
        this.vboEnabled = OpenGlHelper.useVbo();
        if (this.vboEnabled) {
            this.renderContainer = new VboRenderList();
            this.renderChunkFactory = new VboChunkFactory();
        } else {
            this.renderContainer = new RenderList();
            this.renderChunkFactory = new ListChunkFactory();
        }
        this.vertexBufferFormat = new VertexFormat();
        this.vertexBufferFormat.addElement(new VertexFormatElement(0, VertexFormatElement.EnumType.FLOAT, VertexFormatElement.EnumUsage.POSITION, 3));
        this.generateStars();
        this.generateSky();
        this.generateSky2();
        if (C03245_aKm.cKu) {
            this.tileEntityData = new C06412_c("te-vbo", false);
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        C05125_db.jo.Qi();
        this.updateDestroyBlockIcons();
    }

    private void updateDestroyBlockIcons() {
        TextureMap textureMap = this.mc.getTextureMapBlocks();
        for (int i = 0; i < this.destroyBlockIcons.length; ++i) {
            this.destroyBlockIcons[i] = textureMap.getAtlasSprite("minecraft:blocks/destroy_stage_" + i);
        }
    }

    public void makeEntityOutlineShader() {
        if (OpenGlHelper.shadersSupported) {
            if (ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
                ShaderLinkHelper.setNewStaticShaderLinkHelper();
            }
            ResourceLocation resourceLocation = new ResourceLocation("shaders/post/entity_outline.json");
            try {
                this.entityOutlineShader = new ShaderGroup(this.mc.getTextureManager(), this.mc.getResourceManager(), this.mc.getFramebuffer(), resourceLocation);
                this.entityOutlineShader.createBindFramebuffers(this.mc.displayWidth, this.mc.displayHeight);
                this.entityOutlineFramebuffer = this.entityOutlineShader.getFramebufferRaw("final");
            }
            catch (IOException iOException) {
                logger.warn("Failed to load shader: " + resourceLocation, (Throwable)iOException);
                this.entityOutlineShader = null;
                this.entityOutlineFramebuffer = null;
            }
            catch (JsonSyntaxException jsonSyntaxException) {
                logger.warn("Failed to load shader: " + resourceLocation, (Throwable)jsonSyntaxException);
                this.entityOutlineShader = null;
                this.entityOutlineFramebuffer = null;
            }
        } else {
            this.entityOutlineShader = null;
            this.entityOutlineFramebuffer = null;
        }
    }

    public void renderEntityOutlineFramebuffer() {
        if (this.isRenderEntityOutlines()) {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            this.entityOutlineFramebuffer.framebufferRenderExt(this.mc.displayWidth, this.mc.displayHeight, false);
            GlStateManager.disableBlend();
            GlStateManager.enableDepth();
        }
    }

    protected boolean isRenderEntityOutlines() {
        if (this.entityOutlineFramebuffer == null || this.entityOutlineShader == null || this.mc.thePlayer == null) {
            return false;
        }
        if (!C04617_asx.isOnSkyblock()) {
            return this.mc.thePlayer.isSpectator() && this.mc.gameSettings.keyBindSpectatorOutlines.isKeyDown();
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && (c04083_ait.aCz() || c04083_ait.glowingDungeonTeammates.isTrue() || c04083_ait.realLividTracker.isTrue());
    }

    private void generateSky2() {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        if (this.sky2VBO != null) {
            this.sky2VBO.deleteGlBuffers();
        }
        if (this.glSkyList2 >= 0) {
            GLAllocation.deleteDisplayLists(this.glSkyList2);
            this.glSkyList2 = -1;
        }
        if (this.vboEnabled) {
            this.sky2VBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderSky(worldRenderer, -16.0f, true);
            worldRenderer.finishDrawing();
            worldRenderer.reset();
            this.sky2VBO.bufferData(worldRenderer.getByteBuffer());
        } else {
            this.glSkyList2 = GLAllocation.generateDisplayLists(1);
            GL11.glNewList((int)this.glSkyList2, (int)4864);
            this.renderSky(worldRenderer, -16.0f, true);
            tessellator.draw();
            GL11.glEndList();
        }
    }

    private void generateSky() {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        if (this.skyVBO != null) {
            this.skyVBO.deleteGlBuffers();
        }
        if (this.glSkyList >= 0) {
            GLAllocation.deleteDisplayLists(this.glSkyList);
            this.glSkyList = -1;
        }
        if (this.vboEnabled) {
            this.skyVBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderSky(worldRenderer, 16.0f, false);
            worldRenderer.finishDrawing();
            worldRenderer.reset();
            this.skyVBO.bufferData(worldRenderer.getByteBuffer());
        } else {
            this.glSkyList = GLAllocation.generateDisplayLists(1);
            GL11.glNewList((int)this.glSkyList, (int)4864);
            this.renderSky(worldRenderer, 16.0f, false);
            tessellator.draw();
            GL11.glEndList();
        }
    }

    private void renderSky(WorldRenderer worldRenderer, float f2, boolean bl) {
        int n = 64;
        int n2 = 6;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION);
        for (int i = -384; i <= 384; i += 64) {
            for (int j = -384; j <= 384; j += 64) {
                float f3 = i;
                float f4 = i + 64;
                if (bl) {
                    f4 = i;
                    f3 = i + 64;
                }
                worldRenderer.pos(f3, f2, j).endVertex();
                worldRenderer.pos(f4, f2, j).endVertex();
                worldRenderer.pos(f4, f2, j + 64).endVertex();
                worldRenderer.pos(f3, f2, j + 64).endVertex();
            }
        }
    }

    private void generateStars() {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        if (this.starVBO != null) {
            this.starVBO.deleteGlBuffers();
        }
        if (this.starGLCallList >= 0) {
            GLAllocation.deleteDisplayLists(this.starGLCallList);
            this.starGLCallList = -1;
        }
        if (this.vboEnabled) {
            this.starVBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderStars(worldRenderer);
            worldRenderer.finishDrawing();
            worldRenderer.reset();
            this.starVBO.bufferData(worldRenderer.getByteBuffer());
        } else {
            this.starGLCallList = GLAllocation.generateDisplayLists(1);
            GlStateManager.pushMatrix();
            GL11.glNewList((int)this.starGLCallList, (int)4864);
            this.renderStars(worldRenderer);
            tessellator.draw();
            GL11.glEndList();
            GlStateManager.popMatrix();
        }
    }

    private void renderStars(WorldRenderer worldRenderer) {
        Random random = new Random(10842L);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION);
        for (int i = 0; i < 1500; ++i) {
            double d2 = random.nextFloat() * 2.0f - 1.0f;
            double d3 = random.nextFloat() * 2.0f - 1.0f;
            double d4 = random.nextFloat() * 2.0f - 1.0f;
            double d5 = 0.15f + random.nextFloat() * 0.1f;
            double d6 = d2 * d2 + d3 * d3 + d4 * d4;
            if (!(d6 < 1.0) || !(d6 > 0.01)) continue;
            d6 = 1.0 / Math.sqrt(d6);
            double d7 = (d2 *= d6) * 100.0;
            double d8 = (d3 *= d6) * 100.0;
            double d9 = (d4 *= d6) * 100.0;
            double d10 = Math.atan2(d2, d4);
            double d11 = Math.sin(d10);
            double d12 = Math.cos(d10);
            double d13 = Math.atan2(Math.sqrt(d2 * d2 + d4 * d4), d3);
            double d14 = Math.sin(d13);
            double d15 = Math.cos(d13);
            double d16 = random.nextDouble() * Math.PI * 2.0;
            double d17 = Math.sin(d16);
            double d18 = Math.cos(d16);
            for (int j = 0; j < 4; ++j) {
                double d19 = 0.0;
                double d20 = (double)((j & 2) - 1) * d5;
                double d21 = (double)((j + 1 & 2) - 1) * d5;
                double d22 = 0.0;
                double d23 = d20 * d18 - d21 * d17;
                double d24 = d21 * d18 + d20 * d17;
                double d25 = d23 * d14 + 0.0 * d15;
                double d26 = 0.0 * d14 - d23 * d15;
                double d27 = d26 * d11 - d24 * d12;
                double d28 = d24 * d11 + d26 * d12;
                worldRenderer.pos(d7 + d27, d8 + d25, d9 + d28).endVertex();
            }
        }
    }

    public void setWorldAndLoadRenderers(WorldClient worldClient) {
        C07070_v.a(C07070_v.N08670_b.cDp);
        if (this.theWorld != null) {
            this.theWorld.removeWorldAccess(this);
        }
        this.frustumUpdatePosX = Double.MIN_VALUE;
        this.frustumUpdatePosY = Double.MIN_VALUE;
        this.frustumUpdatePosZ = Double.MIN_VALUE;
        this.frustumUpdatePosChunkX = Integer.MIN_VALUE;
        this.frustumUpdatePosChunkY = Integer.MIN_VALUE;
        this.frustumUpdatePosChunkZ = Integer.MIN_VALUE;
        this.renderManager.set(worldClient);
        this.theWorld = worldClient;
        if (worldClient != null) {
            worldClient.addWorldAccess(this);
            this.loadRenderers();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void loadRenderers() {
        if (this.theWorld != null) {
            this.displayListEntitiesDirty = true;
            Blocks.leaves.setGraphicsLevel(this.mc.gameSettings.fancyGraphics);
            Blocks.leaves2.setGraphicsLevel(this.mc.gameSettings.fancyGraphics);
            this.renderDistanceChunks = this.mc.gameSettings.renderDistanceChunks;
            boolean bl = this.vboEnabled;
            this.vboEnabled = OpenGlHelper.useVbo();
            if (bl && !this.vboEnabled) {
                this.renderContainer = new RenderList();
                this.renderChunkFactory = new ListChunkFactory();
            } else if (!bl && this.vboEnabled) {
                this.renderContainer = new VboRenderList();
                this.renderChunkFactory = new VboChunkFactory();
            }
            if (bl != this.vboEnabled) {
                this.generateStars();
                this.generateSky();
                this.generateSky2();
            }
            if (this.viewFrustum != null) {
                this.viewFrustum.deleteGlResources();
            }
            this.stopChunkUpdates();
            Object object = this.setTileEntities;
            synchronized (object) {
                this.setTileEntities.clear();
            }
            this.viewFrustum = new ViewFrustum(this.theWorld, this.mc.gameSettings.renderDistanceChunks, this, this.renderChunkFactory);
            if (this.theWorld != null && (object = this.mc.getRenderViewEntity()) != null) {
                this.viewFrustum.updateChunkPositions(((Entity)object).posX, ((Entity)object).posZ);
            }
            this.renderEntitiesStartupCounter = 2;
        }
    }

    protected void stopChunkUpdates() {
        this.chunksToUpdate.clear();
        this.renderDispatcher.stopChunkUpdates();
    }

    public void createBindEntityOutlineFbs(int n, int n2) {
        if (OpenGlHelper.shadersSupported && this.entityOutlineShader != null) {
            this.entityOutlineShader.createBindFramebuffers(n, n2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderEntities(Entity entity, ICamera iCamera, float f2) {
        if (this.renderEntitiesStartupCounter > 0) {
            --this.renderEntitiesStartupCounter;
        } else {
            int tileEntity;
            int n2;
            int n3;
            double d2 = entity.prevPosX + (entity.posX - entity.prevPosX) * (double)f2;
            double d3 = entity.prevPosY + (entity.posY - entity.prevPosY) * (double)f2;
            double d4 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * (double)f2;
            this.theWorld.theProfiler.startSection("prepare");
            C05143_dt.w("prepare");
            TileEntityRendererDispatcher.instance.cacheActiveRenderInfo(this.theWorld, this.mc.getTextureManager(), this.mc.fontRendererObj, this.mc.getRenderViewEntity(), f2);
            this.renderManager.cacheActiveRenderInfo(this.theWorld, this.mc.fontRendererObj, this.mc.getRenderViewEntity(), this.mc.pointedEntity, this.mc.gameSettings, f2);
            this.countEntitiesTotal = 0;
            this.countEntitiesRendered = 0;
            this.countEntitiesHidden = 0;
            Entity entity2 = this.mc.getRenderViewEntity();
            double d5 = entity2.lastTickPosX + (entity2.posX - entity2.lastTickPosX) * (double)f2;
            double d6 = entity2.lastTickPosY + (entity2.posY - entity2.lastTickPosY) * (double)f2;
            double d7 = entity2.lastTickPosZ + (entity2.posZ - entity2.lastTickPosZ) * (double)f2;
            TileEntityRendererDispatcher.staticPlayerX = d5;
            TileEntityRendererDispatcher.staticPlayerY = d6;
            TileEntityRendererDispatcher.staticPlayerZ = d7;
            this.renderManager.setRenderPosition(d5, d6, d7);
            this.mc.entityRenderer.enableLightmap();
            C05143_dt.x("prepare");
            this.theWorld.theProfiler.endStartSection("global");
            List<Entity> list = this.theWorld.getLoadedEntityList();
            this.countEntitiesTotal = list.size();
            if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.mc.entityRenderer.fogNormal) {
                GlStateManager.disableFog();
            }
            RenderManager renderManager = this.renderManager;
            WorldClient worldClient = this.theWorld;
            Minecraft minecraft = this.mc;
            int n4 = minecraft.gameSettings.thirdPersonView;
            EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
            C05143_dt.w("weather");
            List list2 = worldClient.weatherEffects;
            for (n3 = 0; n3 < list2.size(); ++n3) {
                Entity entity3 = (Entity)list2.get(n3);
                ++this.countEntitiesRendered;
                if (!entity3.isInRangeToRender3d(d2, d3, d4)) continue;
                renderManager.renderEntitySimple(entity3, f2);
            }
            C05143_dt.x("weather");
            if (this.isRenderEntityOutlines()) {
                GlStateManager.depthFunc(519);
                GlStateManager.disableFog();
                this.entityOutlineFramebuffer.framebufferClear();
                this.entityOutlineFramebuffer.bindFramebuffer(false);
                this.theWorld.theProfiler.endStartSection("entityOutlines");
                C05143_dt.w("outline");
                RenderHelper.disableStandardItemLighting();
                this.renderManager.setRenderOutlines(true);
                n3 = entity2 instanceof EntityLivingBase && ((EntityLivingBase)entity2).isPlayerSleeping() ? 1 : 0;
                boolean bl = this.mc.gameSettings.keyBindSpectatorOutlines.isKeyDown();
                for (n2 = 0; n2 < list.size(); ++n2) {
                    boolean list3;
                    Entity entity4 = list.get(n2);
                    boolean bl2 = list3 = entity4.isInRangeToRender3d(d2, d3, d4) && (entity4.ignoreFrustumCheck || iCamera.isBoundingBoxInFrustum(entity4.getEntityBoundingBox()) || entity4.riddenByEntity == this.mc.thePlayer);
                    if (!list3) continue;
                    tileEntity = 0;
                    if (C04617_asx.isOnSkyblock()) {
                        if (!C03605_aS.a(this.mc, entity4)) continue;
                        tileEntity = 1;
                    } else if (!bl || !(entity4 instanceof EntityPlayer)) continue;
                    if (entity4 != this.mc.getRenderViewEntity() || this.mc.gameSettings.thirdPersonView != 0 || n3 != 0) {
                        this.renderManager.renderEntitySimple(entity4, f2);
                    }
                    if (tileEntity == 0) continue;
                    C03605_aS.dT();
                }
                this.renderManager.setRenderOutlines(false);
                RenderHelper.enableStandardItemLighting();
                GlStateManager.depthMask(false);
                this.entityOutlineShader.loadShaderGroup(f2);
                GlStateManager.enableLighting();
                GlStateManager.depthMask(true);
                this.mc.getFramebuffer().bindFramebuffer(false);
                GlStateManager.enableFog();
                GlStateManager.enableBlend();
                GlStateManager.enableColorMaterial();
                GlStateManager.depthFunc(515);
                GlStateManager.enableDepth();
                GlStateManager.enableAlpha();
                C05143_dt.x("outline");
            }
            this.theWorld.theProfiler.endStartSection("entities");
            C05143_dt.w("entities");
            n3 = this.countEntitiesRendered;
            boolean bl = entity2 instanceof EntityLivingBase && ((EntityLivingBase)entity2).isPlayerSleeping();
            int n5 = list.size();
            for (n2 = 0; n2 < n5; ++n2) {
                Entity tileEntity2 = list.get(n2);
                if (n4 > 0 && tileEntity2 == entity2) {
                    AxisAlignedBB object2 = tileEntity2.getEntityBoundingBox();
                    tileEntity2.setEntityBoundingBox(object2.union(object2.offset(-tileEntity2.posX + tileEntity2.lastTickPosX, -tileEntity2.posY + tileEntity2.lastTickPosY, -tileEntity2.posZ + tileEntity2.lastTickPosZ)));
                    tileEntity = renderManager.shouldRender(tileEntity2, iCamera, d2, d3, d4) || tileEntity2.riddenByEntity == entityPlayerSP ? 1 : 0;
                    tileEntity2.setEntityBoundingBox(object2);
                } else {
                    int n = tileEntity = renderManager.shouldRender(tileEntity2, iCamera, d2, d3, d4) || tileEntity2.riddenByEntity == entityPlayerSP ? 1 : 0;
                }
                if (tileEntity != 0) {
                    if (tileEntity2 == entity2 && n4 == 0 && !bl || !(tileEntity2.posY < 0.0) && !(tileEntity2.posY >= 256.0) && !worldClient.isBlockLoaded(MathHelper.floor_double(tileEntity2.posX), MathHelper.floor_double(tileEntity2.posY), MathHelper.floor_double(tileEntity2.posZ))) continue;
                    ++n3;
                    renderManager.renderEntitySimple(tileEntity2, f2);
                    continue;
                }
                if (!(tileEntity2 instanceof EntityWitherSkull)) continue;
                renderManager.renderWitherSkull(tileEntity2, f2);
            }
            this.countEntitiesRendered = n3;
            C05125_db.getInstance().fc().JM();
            C05143_dt.x("entities");
            if (C05125_db.kH == null) {
                C05125_db.kH = new C01885_LE();
            }
            if (C01885_LE.Mm()) {
                GlStateManager.setActiveTexture(33985);
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
                    this.mc.getTextureManager().bindTexture(((C03563_aQm)C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
                } else {
                    GlStateManager.bindTexture(Minecraft.getMinecraft().entityRenderer.lightmapTexture.getGlTextureId());
                }
                GlStateManager.setActiveTexture(33984);
                GlStateManager.bindTexture(Minecraft.getMinecraft().getTextureManager().getTexture(TextureMap.locationBlocksTexture).getGlTextureId());
                C05125_db.kH.render();
            }
            this.theWorld.theProfiler.endStartSection("blockentities");
            RenderHelper.enableStandardItemLighting();
            C05143_dt.w("render-tile-entities");
            this.startTileEntities();
            for (ContainerLocalRenderInformation containerLocalRenderInformation : this.renderInfos) {
                List<TileEntity> blockPos = containerLocalRenderInformation.renderChunk.getCompiledChunk().getTileEntities();
                if (blockPos.isEmpty()) continue;
                int n = blockPos.size();
                for (tileEntity = 0; tileEntity < n; ++tileEntity) {
                    TileEntity tileEntity3 = blockPos.get(tileEntity);
                    if (tileEntity3 instanceof TileEntitySkull && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSkulls().getValue().booleanValue()) continue;
                    TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity3, f2, -1);
                }
            }
            C05143_dt.x("render-tile-entities");
            Wrapper.getInstance().getActiveModProfile().passEvent(new C05236_fg());
            C05143_dt.w("set-tile-entities");
            Set<TileEntity> set = this.setTileEntities;
            synchronized (set) {
                for (TileEntity tileEntity4 : this.setTileEntities) {
                    TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity4, f2, -1);
                }
            }
            this.finishTileEntities();
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                boolean bl4 = C07056_h.cCy;
                C07056_h.cCy = true;
                C05125_db.jn.b(C07004_bk.N08588_b.SIGN);
                C07056_h.cCy = bl4;
            }
            C05143_dt.x("set-tile-entities");
            C05143_dt.w("destroy-progress");
            this.preRenderDamagedBlocks();
            for (C04331_anc c04331_anc : this.getRenderedDamagedBlocks()) {
                Object object;
                BlockPos blockPos = (BlockPos)c04331_anc.kB().ajm();
                TileEntity tileEntity5 = this.theWorld.getTileEntity(blockPos);
                if (tileEntity5 instanceof TileEntityChest) {
                    object = (TileEntityChest)tileEntity5;
                    if (((TileEntityChest)object).adjacentChestXNeg != null) {
                        blockPos = blockPos.offset(EnumFacing.WEST);
                        tileEntity5 = this.theWorld.getTileEntity(blockPos);
                    } else if (((TileEntityChest)object).adjacentChestZNeg != null) {
                        blockPos = blockPos.offset(EnumFacing.NORTH);
                        tileEntity5 = this.theWorld.getTileEntity(blockPos);
                    }
                }
                object = this.theWorld.getBlockState(blockPos).getBlock();
                if (tileEntity5 == null || !(object instanceof BlockChest) && !(object instanceof BlockEnderChest) && !(object instanceof BlockSign) && !(object instanceof BlockSkull)) continue;
                TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity5, f2, c04331_anc.aPq());
            }
            this.postRenderDamagedBlocks();
            this.mc.entityRenderer.disableLightmap();
            this.mc.mcProfiler.endSection();
            C05143_dt.x("destroy-progress");
        }
    }

    public Collection<C04331_anc> getRenderedDamagedBlocks() {
        Collection collection = this.damagedBlocks.values().stream().map(destroyBlockProgress -> new C04331_anc(new C03571_aQu(destroyBlockProgress.getPosition()), destroyBlockProgress.getPartialBlockDamage())).collect(Collectors.toList());
        return C04330_anb.aPo().s(collection);
    }

    public String getDebugInfoRenders() {
        int n = this.viewFrustum.renderChunks.length;
        int n2 = 0;
        for (ContainerLocalRenderInformation containerLocalRenderInformation : this.renderInfos) {
            CompiledChunk compiledChunk = containerLocalRenderInformation.renderChunk.compiledChunk;
            if (compiledChunk == CompiledChunk.DUMMY || compiledChunk.isEmpty()) continue;
            ++n2;
        }
        return String.format("C: %d/%d %sD: %d, %s", n2, n, this.mc.renderChunksMany ? "(s) " : "", this.renderDistanceChunks, this.renderDispatcher.getDebugInfo());
    }

    public String getDebugInfoEntities() {
        return "E: " + this.countEntitiesRendered + "/" + this.countEntitiesTotal + ", B: " + this.countEntitiesHidden + ", I: " + (this.countEntitiesTotal - this.countEntitiesHidden - this.countEntitiesRendered);
    }

    public void setupTerrain(Entity entity, double d2, ICamera object, int n, boolean bl) {
        Object object2;
        Object object4;
        boolean bl2;
        Object object5;
        if (this.mc.gameSettings.renderDistanceChunks != this.renderDistanceChunks) {
            this.loadRenderers();
        }
        bl |= C05125_db.getInstance().fC().wr().aBQ();
        this.theWorld.theProfiler.startSection("camera");
        double d3 = entity.posX - this.frustumUpdatePosX;
        double d4 = entity.posY - this.frustumUpdatePosY;
        double d5 = entity.posZ - this.frustumUpdatePosZ;
        if (this.frustumUpdatePosChunkX != entity.chunkCoordX || this.frustumUpdatePosChunkY != entity.chunkCoordY || this.frustumUpdatePosChunkZ != entity.chunkCoordZ || d3 * d3 + d4 * d4 + d5 * d5 > 16.0) {
            this.frustumUpdatePosX = entity.posX;
            this.frustumUpdatePosY = entity.posY;
            this.frustumUpdatePosZ = entity.posZ;
            this.frustumUpdatePosChunkX = entity.chunkCoordX;
            this.frustumUpdatePosChunkY = entity.chunkCoordY;
            this.frustumUpdatePosChunkZ = entity.chunkCoordZ;
            this.viewFrustum.updateChunkPositions(entity.posX, entity.posZ);
        }
        this.theWorld.theProfiler.endStartSection("renderlistcamera");
        double d6 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * d2;
        double d7 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * d2;
        double d8 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * d2;
        this.renderContainer.initialize(d6, d7, d8);
        this.theWorld.theProfiler.endStartSection("cull");
        if (this.debugFixedClippingHelper != null) {
            object5 = new Frustum(this.debugFixedClippingHelper);
            ((Frustum)object5).setPosition(this.debugTerrainFrustumPosition.x, this.debugTerrainFrustumPosition.y, this.debugTerrainFrustumPosition.z);
            object = object5;
        }
        this.mc.mcProfiler.endStartSection("culling");
        object5 = new BlockPos(d6, d7 + (double)entity.getEyeHeight(), d8);
        RenderChunk renderChunk = this.viewFrustum.getRenderChunk((BlockPos)object5);
        BlockPos blockPos = new BlockPos(MathHelper.floor_double(d6 / 16.0) * 16, MathHelper.floor_double(d7 / 16.0) * 16, MathHelper.floor_double(d8 / 16.0) * 16);
        this.displayListEntitiesDirty = this.displayListEntitiesDirty || !this.chunksToUpdate.isEmpty();
        this.lastViewEntityX = entity.posX;
        this.lastViewEntityY = entity.posY;
        this.lastViewEntityZ = entity.posZ;
        this.lastViewEntityPitch = entity.rotationPitch;
        this.lastViewEntityYaw = entity.rotationYaw;
        if (C06396_d.a(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, entity.rotationPitch, this.displayListEntitiesDirty, this.mc.gameSettings.thirdPersonView > 0)) {
            this.mc.mcProfiler.endSection();
            return;
        }
        this.displayListEntitiesDirty = true;
        boolean bl3 = bl2 = this.debugFixedClippingHelper != null;
        if (!bl2 && this.displayListEntitiesDirty) {
            Object object3;
            Set<EnumFacing> set;
            Object object6;
            this.displayListEntitiesDirty = false;
            this.renderInfos = Lists.newArrayList();
            object4 = Lists.newLinkedList();
            boolean bl4 = this.mc.renderChunksMany;
            RenderChunk object32 = this.viewFrustum.getRenderChunk(MathHelper.floor_double(entity.posX), MathHelper.floor_double(Math.min(248.0, Math.max(0.0, entity.posY))), MathHelper.floor_double(entity.posZ));
            if (renderChunk != null) {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
                    object2 = new ContainerLocalRenderInformation(renderChunk, null, 0);
                    if (bl && this.theWorld.getBlockState((BlockPos)object5).getBlock().isOpaqueCube()) {
                        bl4 = false;
                    }
                    renderChunk.setFrameIndex(n);
                    object4.add(object2);
                    if (this.mc.gameSettings.thirdPersonView > 0 && object32 != null && !object32.equals(renderChunk)) {
                        object32.setFrameIndex(n);
                        object4.add(new ContainerLocalRenderInformation(object32, null, 0));
                    }
                } else {
                    boolean bl5 = false;
                    object6 = new ContainerLocalRenderInformation(renderChunk, null, 0);
                    set = this.getVisibleFacings((BlockPos)object5);
                    if (set.size() == 1) {
                        object3 = this.getViewVector(entity, d2);
                        EnumFacing[] enumFacingArray = EnumFacing.getFacingFromVector(((Vector3f)object3).x, ((Vector3f)object3).y, ((Vector3f)object3).z).getOpposite();
                        set.remove(enumFacingArray);
                    }
                    if (set.isEmpty()) {
                        bl5 = true;
                    }
                    if (bl5 && !bl) {
                        this.renderInfos.add((ContainerLocalRenderInformation)object6);
                    } else {
                        if (bl && this.theWorld.getBlockState((BlockPos)object5).getBlock().isOpaqueCube()) {
                            bl4 = false;
                        }
                        renderChunk.setFrameIndex(n);
                        object4.add(object6);
                        if (this.mc.gameSettings.thirdPersonView > 0 && object32 != null && !object32.equals(renderChunk)) {
                            object32.setFrameIndex(n);
                            object4.add(new ContainerLocalRenderInformation(object32, null, 0));
                        }
                    }
                }
            } else {
                int n2 = ((Vec3i)object5).getY() > 0 ? 248 : 8;
                for (int i = -this.renderDistanceChunks; i <= this.renderDistanceChunks; ++i) {
                    for (int j = -this.renderDistanceChunks; j <= this.renderDistanceChunks; ++j) {
                        object3 = this.viewFrustum.getRenderChunk((i << 4) + 8, n2, (j << 4) + 8);
                        if (object3 == null || !object.isBoundingBoxInFrustum(((RenderChunk)object3).boundingBox)) continue;
                        ((RenderChunk)object3).setFrameIndex(n);
                        object4.add(new ContainerLocalRenderInformation((RenderChunk)object3, null, 0));
                    }
                }
                if (this.mc.gameSettings.thirdPersonView > 0 && object32 != null && !object.isBoundingBoxInFrustum(object32.boundingBox)) {
                    object32.setFrameIndex(n);
                    object4.add(new ContainerLocalRenderInformation(object32, null, 0));
                }
            }
            while (!object4.isEmpty()) {
                object2 = (ContainerLocalRenderInformation)object4.poll();
                object6 = ((ContainerLocalRenderInformation)object2).renderChunk;
                set = ((ContainerLocalRenderInformation)object2).facing;
                object3 = ((RenderChunk)object6).getPosition();
                this.renderInfos.add((ContainerLocalRenderInformation)object2);
                for (EnumFacing enumFacing : EnumFacing.VALUES) {
                    RenderChunk renderChunk2 = this.getRenderChunkOffset(blockPos, (RenderChunk)object6, enumFacing);
                    if (bl4 && ((ContainerLocalRenderInformation)object2).setFacing.contains(enumFacing.getOpposite()) || bl4 && set != null && !((RenderChunk)object6).getCompiledChunk().isVisible(((EnumFacing)((Object)set)).getOpposite(), enumFacing) || renderChunk2 == null || !renderChunk2.setFrameIndex(n) || !object.isBoundingBoxInFrustum(renderChunk2.boundingBox) || !Wrapper.getInstance().shouldRenderChunk(renderChunk2)) continue;
                    ContainerLocalRenderInformation containerLocalRenderInformation = new ContainerLocalRenderInformation(renderChunk2, enumFacing, ((ContainerLocalRenderInformation)object2).counter + 1);
                    containerLocalRenderInformation.setFacing.addAll(((ContainerLocalRenderInformation)object2).setFacing);
                    containerLocalRenderInformation.setFacing.add(enumFacing);
                    object4.add(containerLocalRenderInformation);
                }
            }
        }
        if (this.debugFixTerrainFrustum) {
            this.fixTerrainFrustum(d6, d7, d8);
            this.debugFixTerrainFrustum = false;
        }
        if (C03964_agg.aAb()) {
            this.chunksToUpdate.clear();
            for (ContainerLocalRenderInformation containerLocalRenderInformation : this.renderInfos) {
                RenderChunk renderChunk3 = containerLocalRenderInformation.renderChunk;
                if (!renderChunk3.isNeedsUpdate() && renderChunk3.compiledChunk != null && renderChunk3.compiledChunk != CompiledChunk.DUMMY) continue;
                this.displayListEntitiesDirty = true;
                this.renderDispatcher.updateChunkNow(renderChunk3);
                if (renderChunk3.compiledChunk != null && renderChunk3.compiledChunk != CompiledChunk.DUMMY) {
                    renderChunk3.setNeedsUpdate(false);
                    continue;
                }
                renderChunk3.setNeedsUpdate(true);
            }
            this.renderDispatcher.clearChunkUpdates();
            return;
        }
        this.renderDispatcher.clearChunkUpdates();
        object4 = this.chunksToUpdate;
        this.chunksToUpdate = Sets.newLinkedHashSet();
        for (ContainerLocalRenderInformation containerLocalRenderInformation : this.renderInfos) {
            object2 = containerLocalRenderInformation.renderChunk;
            if (!((RenderChunk)object2).isNeedsUpdate() && (object4.isEmpty() || !object4.contains(object2))) continue;
            this.displayListEntitiesDirty = true;
            if (this.isPositionInRenderChunk(blockPos, containerLocalRenderInformation.renderChunk)) {
                this.mc.mcProfiler.startSection("build near");
                this.renderDispatcher.updateChunkNow((RenderChunk)object2);
                ((RenderChunk)object2).setNeedsUpdate(false);
                this.mc.mcProfiler.endSection();
                continue;
            }
            this.chunksToUpdate.add((RenderChunk)object2);
        }
        this.chunksToUpdate.addAll((Collection<RenderChunk>)object4);
        this.mc.mcProfiler.endSection();
    }

    private boolean isPositionInRenderChunk(BlockPos blockPos, RenderChunk renderChunk) {
        BlockPos blockPos2 = renderChunk.getPosition();
        return MathHelper.abs_int(blockPos.getX() - blockPos2.getX()) > 16 ? false : (MathHelper.abs_int(blockPos.getY() - blockPos2.getY()) > 16 ? false : MathHelper.abs_int(blockPos.getZ() - blockPos2.getZ()) <= 16);
    }

    private Set<EnumFacing> getVisibleFacings(BlockPos blockPos) {
        VisGraph visGraph = new VisGraph();
        BlockPos blockPos2 = new BlockPos(blockPos.getX() >> 4 << 4, blockPos.getY() >> 4 << 4, blockPos.getZ() >> 4 << 4);
        Chunk chunk = this.theWorld.getChunkFromBlockCoords(blockPos2);
        for (BlockPos.MutableBlockPos mutableBlockPos : BlockPos.getAllInBoxMutable(blockPos2, blockPos2.add(15, 15, 15))) {
            if (!chunk.getBlock(mutableBlockPos).isOpaqueCube()) continue;
            visGraph.func_178606_a(mutableBlockPos);
        }
        return visGraph.func_178609_b(blockPos);
    }

    private RenderChunk getRenderChunkOffset(BlockPos blockPos, RenderChunk renderChunk, EnumFacing enumFacing) {
        BlockPos blockPos2 = renderChunk.getBlockPosOffset16(enumFacing);
        return MathHelper.abs_int(blockPos.getX() - blockPos2.getX()) > this.renderDistanceChunks * 16 ? null : (blockPos2.getY() >= 0 && blockPos2.getY() < 256 ? (MathHelper.abs_int(blockPos.getZ() - blockPos2.getZ()) > this.renderDistanceChunks * 16 ? null : this.viewFrustum.getRenderChunk(blockPos2)) : null);
    }

    private void fixTerrainFrustum(double d2, double d3, double d4) {
        this.debugFixedClippingHelper = new ClippingHelperImpl();
        ((ClippingHelperImpl)this.debugFixedClippingHelper).init();
        net.minecraft.util.Matrix4f matrix4f = new net.minecraft.util.Matrix4f(this.debugFixedClippingHelper.modelviewMatrix);
        matrix4f.transpose();
        net.minecraft.util.Matrix4f matrix4f2 = new net.minecraft.util.Matrix4f(this.debugFixedClippingHelper.projectionMatrix);
        matrix4f2.transpose();
        net.minecraft.util.Matrix4f matrix4f3 = new net.minecraft.util.Matrix4f();
        net.minecraft.util.Matrix4f.mul((Matrix4f)matrix4f2, (Matrix4f)matrix4f, (Matrix4f)matrix4f3);
        matrix4f3.invert();
        this.debugTerrainFrustumPosition.x = d2;
        this.debugTerrainFrustumPosition.y = d3;
        this.debugTerrainFrustumPosition.z = d4;
        this.debugTerrainMatrix[0] = new Vector4f(-1.0f, -1.0f, -1.0f, 1.0f);
        this.debugTerrainMatrix[1] = new Vector4f(1.0f, -1.0f, -1.0f, 1.0f);
        this.debugTerrainMatrix[2] = new Vector4f(1.0f, 1.0f, -1.0f, 1.0f);
        this.debugTerrainMatrix[3] = new Vector4f(-1.0f, 1.0f, -1.0f, 1.0f);
        this.debugTerrainMatrix[4] = new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f);
        this.debugTerrainMatrix[5] = new Vector4f(1.0f, -1.0f, 1.0f, 1.0f);
        this.debugTerrainMatrix[6] = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.debugTerrainMatrix[7] = new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i < 8; ++i) {
            net.minecraft.util.Matrix4f.transform((Matrix4f)matrix4f3, (Vector4f)this.debugTerrainMatrix[i], (Vector4f)this.debugTerrainMatrix[i]);
            this.debugTerrainMatrix[i].x /= this.debugTerrainMatrix[i].w;
            this.debugTerrainMatrix[i].y /= this.debugTerrainMatrix[i].w;
            this.debugTerrainMatrix[i].z /= this.debugTerrainMatrix[i].w;
            this.debugTerrainMatrix[i].w = 1.0f;
        }
    }

    protected Vector3f getViewVector(Entity entity, double d2) {
        float f2 = (float)((double)entity.prevRotationPitch + (double)(entity.rotationPitch - entity.prevRotationPitch) * d2);
        float f3 = (float)((double)entity.prevRotationYaw + (double)(entity.rotationYaw - entity.prevRotationYaw) * d2);
        if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 2) {
            f2 += 180.0f;
        }
        float f4 = MathHelper.cos(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        float f5 = MathHelper.sin(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        float f6 = -MathHelper.cos(-f2 * ((float)Math.PI / 180));
        float f7 = MathHelper.sin(-f2 * ((float)Math.PI / 180));
        return new Vector3f(f5 * f6, f7, f4 * f6);
    }

    public int renderBlockLayer(EnumWorldBlockLayer enumWorldBlockLayer, double d2, int n, Entity entity) {
        RenderHelper.disableStandardItemLighting();
        if (enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
            this.mc.mcProfiler.startSection("translucent_sort");
            double d3 = entity.posX - this.prevRenderSortX;
            double d4 = entity.posY - this.prevRenderSortY;
            double d5 = entity.posZ - this.prevRenderSortZ;
            if (d3 * d3 + d4 * d4 + d5 * d5 > 1.0) {
                this.prevRenderSortX = entity.posX;
                this.prevRenderSortY = entity.posY;
                this.prevRenderSortZ = entity.posZ;
                int n2 = 0;
                List<ContainerLocalRenderInformation> list = this.renderInfos;
                int n3 = list.size();
                for (int i = 0; i < n3; ++i) {
                    ContainerLocalRenderInformation containerLocalRenderInformation = list.get(i);
                    if (n2 == 16) break;
                    if (!containerLocalRenderInformation.renderChunk.compiledChunk.isLayerStarted(enumWorldBlockLayer) || n2++ >= 15) continue;
                    this.renderDispatcher.updateTransparencyLater(containerLocalRenderInformation.renderChunk);
                }
            }
            this.mc.mcProfiler.endSection();
        }
        this.mc.mcProfiler.startSection("filterempty");
        int n4 = 0;
        boolean bl = enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT;
        int n5 = bl ? this.renderInfos.size() - 1 : 0;
        int n6 = bl ? -1 : this.renderInfos.size();
        int n7 = bl ? -1 : 1;
        for (int i = n5; i != n6; i += n7) {
            RenderChunk renderChunk = this.renderInfos.get((int)i).renderChunk;
            if (renderChunk.getCompiledChunk().isLayerEmpty(enumWorldBlockLayer)) continue;
            ++n4;
            this.renderContainer.addRenderChunk(renderChunk, enumWorldBlockLayer);
        }
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.mc.entityRenderer.fogNormal) {
            GlStateManager.disableFog();
        }
        this.mc.mcProfiler.endStartSection("render_" + (Object)((Object)enumWorldBlockLayer));
        this.renderBlockLayer(enumWorldBlockLayer);
        this.mc.mcProfiler.endSection();
        return n4;
    }

    private void renderBlockLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
        this.mc.entityRenderer.enableLightmap();
        if (OpenGlHelper.useVbo()) {
            GL11.glEnableClientState((int)32884);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
            GL11.glEnableClientState((int)32888);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
            GL11.glEnableClientState((int)32888);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
            GL11.glEnableClientState((int)32886);
        }
        this.renderContainer.renderChunkLayer(enumWorldBlockLayer);
        if (OpenGlHelper.useVbo()) {
            for (VertexFormatElement vertexFormatElement : DefaultVertexFormats.BLOCK.getElements()) {
                VertexFormatElement.EnumUsage enumUsage = vertexFormatElement.getUsage();
                int n = vertexFormatElement.getIndex();
                switch (enumUsage) {
                    case POSITION: {
                        GL11.glDisableClientState((int)32884);
                        break;
                    }
                    case UV: {
                        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + n);
                        GL11.glDisableClientState((int)32888);
                        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                        break;
                    }
                    case COLOR: {
                        GL11.glDisableClientState((int)32886);
                        GlStateManager.resetColor();
                    }
                }
            }
        }
        this.mc.entityRenderer.disableLightmap();
    }

    private void cleanupDamagedBlocks(Iterator<DestroyBlockProgress> iterator) {
        while (iterator.hasNext()) {
            DestroyBlockProgress destroyBlockProgress = iterator.next();
            int n = destroyBlockProgress.getCreationCloudUpdateTick();
            if (this.cloudTickCounter - n <= 400) continue;
            iterator.remove();
        }
    }

    public void updateClouds() {
        ++this.cloudTickCounter;
        if (this.cloudTickCounter % 20 == 0) {
            this.cleanupDamagedBlocks(this.damagedBlocks.values().iterator());
        }
    }

    private void renderSkyEnd() {
        GlStateManager.disableFog();
        GlStateManager.disableAlpha();
        if (!this.mc.theWorld.provider.isSurfaceWorld()) {
            GlStateManager.enableBlend();
        }
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.depthMask(false);
        this.renderEngine.bindTexture(locationEndSkyPng);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        for (int i = 0; i < 6; ++i) {
            GlStateManager.pushMatrix();
            if (i == 1) {
                GlStateManager.rotate(90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 2) {
                GlStateManager.rotate(-90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 3) {
                GlStateManager.rotate(180.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 4) {
                GlStateManager.rotate(90.0f, 0.0f, 0.0f, 1.0f);
            }
            if (i == 5) {
                GlStateManager.rotate(-90.0f, 0.0f, 0.0f, 1.0f);
            }
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            worldRenderer.pos(-100.0, -100.0, -100.0).tex(0.0, 0.0).color(40, 40, 40, 255).endVertex();
            worldRenderer.pos(-100.0, -100.0, 100.0).tex(0.0, 16.0).color(40, 40, 40, 255).endVertex();
            worldRenderer.pos(100.0, -100.0, 100.0).tex(16.0, 16.0).color(40, 40, 40, 255).endVertex();
            worldRenderer.pos(100.0, -100.0, -100.0).tex(16.0, 0.0).color(40, 40, 40, 255).endVertex();
            tessellator.draw();
            GlStateManager.popMatrix();
        }
        GlStateManager.depthMask(true);
        GlStateManager.enableTexture2D();
        GlStateManager.enableAlpha();
    }

    public void renderSky(float f2, int n) {
        Object object;
        Object object2;
        if (Wrapper.getInstance().getActiveModProfile().getPackTweaks().ars()) {
            object2 = new C03563_aQm(locationSunPng);
            object = new C03563_aQm(locationMoonPhasesPng);
            if (C05125_db.jz.a(this.theWorld.getBadlionWorld(), (C02474_WK)object2, (C02474_WK)object, f2)) {
                return;
            }
        }
        if (this.mc.theWorld.provider.getDimensionId() == 1) {
            this.renderSkyEnd();
        } else if (this.mc.theWorld.provider.isSurfaceWorld()) {
            float f3;
            float f4;
            int n2;
            int n3;
            float f5;
            float f6;
            float f7;
            object2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
            if (((C02615_Yt)object2).isEnabled()) {
                if (((C03686_abT)object2).asi() == C03686_abT.N04769_a.NETHER) {
                    return;
                }
                if (((C03686_abT)object2).asi() == C03686_abT.N04769_a.END) {
                    this.renderSkyEnd();
                    return;
                }
            }
            GlStateManager.disableTexture2D();
            object = this.theWorld.getSkyColor(this.mc.getRenderViewEntity(), f2);
            float f8 = (float)((Vec3)object).xCoord;
            float f9 = (float)((Vec3)object).yCoord;
            float f10 = (float)((Vec3)object).zCoord;
            if (n != 2) {
                float f11 = (f8 * 30.0f + f9 * 59.0f + f10 * 11.0f) / 100.0f;
                float f12 = (f8 * 30.0f + f9 * 70.0f) / 100.0f;
                float f13 = (f8 * 30.0f + f10 * 70.0f) / 100.0f;
                f8 = f11;
                f9 = f12;
                f10 = f13;
            }
            GlStateManager.color(f8, f9, f10);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            GlStateManager.depthMask(false);
            GlStateManager.enableFog();
            GlStateManager.color(f8, f9, f10);
            if (this.vboEnabled) {
                this.skyVBO.bindBuffer();
                GL11.glEnableClientState((int)32884);
                GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                this.skyVBO.drawArrays(7);
                this.skyVBO.unbindBuffer();
                GL11.glDisableClientState((int)32884);
            } else {
                GlStateManager.callList(this.glSkyList);
            }
            GlStateManager.disableFog();
            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.disableStandardItemLighting();
            float[] fArray = this.theWorld.provider.calcSunriseSunsetColors(this.theWorld.getCelestialAngle(f2), f2);
            if (fArray != null) {
                GlStateManager.disableTexture2D();
                GlStateManager.shadeModel(7425);
                GlStateManager.pushMatrix();
                GlStateManager.rotate(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.rotate(MathHelper.sin(this.theWorld.getCelestialAngleRadians(f2)) < 0.0f ? 180.0f : 0.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.rotate(90.0f, 0.0f, 0.0f, 1.0f);
                f7 = fArray[0];
                f6 = fArray[1];
                float f14 = fArray[2];
                if (n != 2) {
                    float f15 = (f7 * 30.0f + f6 * 59.0f + f14 * 11.0f) / 100.0f;
                    float f16 = (f7 * 30.0f + f6 * 70.0f) / 100.0f;
                    f5 = (f7 * 30.0f + f14 * 70.0f) / 100.0f;
                    f7 = f15;
                    f6 = f16;
                    f14 = f5;
                }
                worldRenderer.begin(6, DefaultVertexFormats.POSITION_COLOR);
                worldRenderer.pos(0.0, 100.0, 0.0).color(f7, f6, f14, fArray[3]).endVertex();
                n3 = 16;
                for (n2 = 0; n2 <= 16; ++n2) {
                    f5 = (float)n2 * (float)Math.PI * 2.0f / 16.0f;
                    f4 = MathHelper.sin(f5);
                    f3 = MathHelper.cos(f5);
                    worldRenderer.pos(f4 * 120.0f, f3 * 120.0f, -f3 * 40.0f * fArray[3]).color(fArray[0], fArray[1], fArray[2], 0.0f).endVertex();
                }
                tessellator.draw();
                GlStateManager.popMatrix();
                GlStateManager.shadeModel(7424);
            }
            GlStateManager.enableTexture2D();
            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            GlStateManager.pushMatrix();
            f7 = 1.0f - this.theWorld.getRainStrength(f2);
            GlStateManager.color(1.0f, 1.0f, 1.0f, f7);
            GlStateManager.rotate(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(this.theWorld.getCelestialAngle(f2) * 360.0f, 1.0f, 0.0f, 0.0f);
            f6 = 30.0f;
            this.renderEngine.bindTexture(locationSunPng);
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos(-f6, 100.0, -f6).tex(0.0, 0.0).endVertex();
            worldRenderer.pos(f6, 100.0, -f6).tex(1.0, 0.0).endVertex();
            worldRenderer.pos(f6, 100.0, f6).tex(1.0, 1.0).endVertex();
            worldRenderer.pos(-f6, 100.0, f6).tex(0.0, 1.0).endVertex();
            tessellator.draw();
            f6 = 20.0f;
            this.renderEngine.bindTexture(locationMoonPhasesPng);
            int n4 = this.theWorld.getMoonPhase();
            n3 = n4 % 4;
            n2 = n4 / 4 % 2;
            f5 = (float)(n3 + 0) / 4.0f;
            f4 = (float)(n2 + 0) / 2.0f;
            f3 = (float)(n3 + 1) / 4.0f;
            float f17 = (float)(n2 + 1) / 2.0f;
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos(-f6, -100.0, f6).tex(f3, f17).endVertex();
            worldRenderer.pos(f6, -100.0, f6).tex(f5, f17).endVertex();
            worldRenderer.pos(f6, -100.0, -f6).tex(f5, f4).endVertex();
            worldRenderer.pos(-f6, -100.0, -f6).tex(f3, f4).endVertex();
            tessellator.draw();
            GlStateManager.disableTexture2D();
            float f18 = this.theWorld.getStarBrightness(f2) * f7;
            if (f18 > 0.0f) {
                GlStateManager.color(f18, f18, f18, f18);
                if (this.vboEnabled) {
                    this.starVBO.bindBuffer();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    this.starVBO.drawArrays(7);
                    this.starVBO.unbindBuffer();
                    GL11.glDisableClientState((int)32884);
                } else {
                    GlStateManager.callList(this.starGLCallList);
                }
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.enableFog();
            GlStateManager.popMatrix();
            GlStateManager.disableTexture2D();
            GlStateManager.color(0.0f, 0.0f, 0.0f);
            double d2 = this.mc.thePlayer.getPositionEyes((float)f2).yCoord - this.theWorld.getHorizon();
            if (d2 < 0.0) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(0.0f, 12.0f, 0.0f);
                if (this.vboEnabled) {
                    this.sky2VBO.bindBuffer();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    this.sky2VBO.drawArrays(7);
                    this.sky2VBO.unbindBuffer();
                    GL11.glDisableClientState((int)32884);
                } else {
                    GlStateManager.callList(this.glSkyList2);
                }
                GlStateManager.popMatrix();
                float f19 = 1.0f;
                float f20 = -((float)(d2 + 65.0));
                float f21 = -1.0f;
                worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
                worldRenderer.pos(-1.0, f20, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, f20, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, f20, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, f20, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, f20, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, f20, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, f20, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, f20, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                tessellator.draw();
            }
            if (this.theWorld.provider.isSkyColored()) {
                GlStateManager.color(f8 * 0.2f + 0.04f, f9 * 0.2f + 0.04f, f10 * 0.6f + 0.1f);
            } else {
                GlStateManager.color(f8, f9, f10);
            }
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0f, -((float)(d2 - 16.0)), 0.0f);
            GlStateManager.callList(this.glSkyList2);
            GlStateManager.popMatrix();
            GlStateManager.enableTexture2D();
            GlStateManager.depthMask(true);
        }
    }

    public void renderClouds(float f2, int n) {
        C03686_abT c03686_abT = C05125_db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (this.mc.theWorld.provider.isSurfaceWorld() && (!c03686_abT.isEnabled() || c03686_abT.asi() == C03686_abT.N04769_a.REGULAR)) {
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            GlStateManager.disableCull();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            Vec3 vec3 = this.theWorld.getCloudColour(f2);
            float f3 = (float)(this.mc.getRenderViewEntity().lastTickPosY + (this.mc.getRenderViewEntity().posY - this.mc.getRenderViewEntity().lastTickPosY) * (double)f2);
            float f4 = (float)vec3.xCoord;
            float f5 = (float)vec3.yCoord;
            float f6 = (float)vec3.zCoord;
            float f7 = this.theWorld.provider.getCloudHeight() - f3 + 0.33f;
            if (n != 2) {
                float f8 = (f4 * 30.0f + f5 * 59.0f + f6 * 11.0f) / 100.0f;
                float f9 = (f4 * 30.0f + f5 * 70.0f) / 100.0f;
                float f10 = (f4 * 30.0f + f6 * 70.0f) / 100.0f;
                f4 = f8;
                f5 = f9;
                f6 = f10;
            }
            double d2 = (float)this.cloudTickCounter + f2;
            double d3 = this.mc.getRenderViewEntity().prevPosX + (this.mc.getRenderViewEntity().posX - this.mc.getRenderViewEntity().prevPosX) * (double)f2 + d2 * (double)0.03f;
            double d4 = this.mc.getRenderViewEntity().prevPosZ + (this.mc.getRenderViewEntity().posZ - this.mc.getRenderViewEntity().prevPosZ) * (double)f2 + 3.96;
            int n2 = 12;
            float f11 = (float)n2 * 256.0f;
            int n3 = MathHelper.floor_double(d3 / (double)f11);
            int n4 = MathHelper.floor_double(d4 / (double)f11);
            d3 -= (double)((float)n3 * f11);
            d4 -= (double)((float)n4 * f11);
            this.renderEngine.bindTexture(locationCloudsPng);
            if (this.mc.gameSettings.shouldRenderClouds() == 2) {
                for (int i = 0; i < 2; ++i) {
                    if (i == 0) {
                        GlStateManager.colorMask(false, false, false, false);
                    } else {
                        switch (n) {
                            case 0: {
                                GlStateManager.colorMask(false, true, true, true);
                                break;
                            }
                            case 1: {
                                GlStateManager.colorMask(true, false, false, true);
                                break;
                            }
                            case 2: {
                                GlStateManager.colorMask(true, true, true, true);
                            }
                        }
                    }
                    C05053_cI.a(worldRenderer, (float)d3, f7, (float)d4, f4, f5, f6, true, n2);
                }
            } else {
                C05053_cI.a(worldRenderer, (float)d3, f7, (float)d4, f4, f5, f6, false, n2);
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableBlend();
            GlStateManager.enableCull();
        }
    }

    public boolean hasCloudFog(double d2, double d3, double d4, float f2) {
        return false;
    }

    public void updateChunks(long l) {
        this.displayListEntitiesDirty |= this.renderDispatcher.runChunkUploads(l);
        if (!this.chunksToUpdate.isEmpty()) {
            RenderChunk renderChunk;
            Iterator<RenderChunk> iterator = this.chunksToUpdate.iterator();
            while (iterator.hasNext() && this.renderDispatcher.updateChunkLater(renderChunk = iterator.next())) {
                renderChunk.setNeedsUpdate(false);
                iterator.remove();
                long l2 = l - System.nanoTime();
                if (l2 >= 0L) continue;
                break;
            }
        }
    }

    public void renderWorldBorder(Entity entity, float f2) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        WorldBorder worldBorder = this.theWorld.getWorldBorder();
        double d2 = this.mc.gameSettings.renderDistanceChunks * 16;
        if (entity.posX >= worldBorder.maxX() - d2 || entity.posX <= worldBorder.minX() + d2 || entity.posZ >= worldBorder.maxZ() - d2 || entity.posZ <= worldBorder.minZ() + d2) {
            float f3;
            double d3;
            double d4;
            float f4;
            double d5 = 1.0 - worldBorder.getClosestDistance(entity) / d2;
            d5 = Math.pow(d5, 4.0);
            double d6 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f2;
            double d7 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2;
            double d8 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f2;
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            this.renderEngine.bindTexture(locationForcefieldPng);
            GlStateManager.depthMask(false);
            GlStateManager.pushMatrix();
            int n = worldBorder.getStatus().getID();
            float f5 = (float)(n >> 16 & 0xFF) / 255.0f;
            float f6 = (float)(n >> 8 & 0xFF) / 255.0f;
            float f7 = (float)(n & 0xFF) / 255.0f;
            GlStateManager.color(f5, f6, f7, (float)d5);
            GlStateManager.doPolygonOffset(-3.0f, -3.0f);
            GlStateManager.enablePolygonOffset();
            GlStateManager.alphaFunc(516, 0.1f);
            GlStateManager.enableAlpha();
            GlStateManager.disableCull();
            float f8 = (float)(Minecraft.getSystemTime() % 3000L) / 3000.0f;
            float f9 = 0.0f;
            float f10 = 0.0f;
            float f11 = 128.0f;
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.setTranslation(-d6, -d7, -d8);
            double d9 = Math.max((double)MathHelper.floor_double(d8 - d2), worldBorder.minZ());
            double d10 = Math.min((double)MathHelper.ceiling_double_int(d8 + d2), worldBorder.maxZ());
            if (d6 > worldBorder.maxX() - d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    worldRenderer.pos(worldBorder.maxX(), 256.0, d4).tex(f8 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(worldBorder.maxX(), 256.0, d4 + d3).tex(f8 + f3 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(worldBorder.maxX(), 0.0, d4 + d3).tex(f8 + f3 + f4, f8 + 128.0f).endVertex();
                    worldRenderer.pos(worldBorder.maxX(), 0.0, d4).tex(f8 + f4, f8 + 128.0f).endVertex();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            if (d6 < worldBorder.minX() + d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    worldRenderer.pos(worldBorder.minX(), 256.0, d4).tex(f8 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(worldBorder.minX(), 256.0, d4 + d3).tex(f8 + f3 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(worldBorder.minX(), 0.0, d4 + d3).tex(f8 + f3 + f4, f8 + 128.0f).endVertex();
                    worldRenderer.pos(worldBorder.minX(), 0.0, d4).tex(f8 + f4, f8 + 128.0f).endVertex();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            d9 = Math.max((double)MathHelper.floor_double(d6 - d2), worldBorder.minX());
            d10 = Math.min((double)MathHelper.ceiling_double_int(d6 + d2), worldBorder.maxX());
            if (d8 > worldBorder.maxZ() - d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    worldRenderer.pos(d4, 256.0, worldBorder.maxZ()).tex(f8 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(d4 + d3, 256.0, worldBorder.maxZ()).tex(f8 + f3 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(d4 + d3, 0.0, worldBorder.maxZ()).tex(f8 + f3 + f4, f8 + 128.0f).endVertex();
                    worldRenderer.pos(d4, 0.0, worldBorder.maxZ()).tex(f8 + f4, f8 + 128.0f).endVertex();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            if (d8 < worldBorder.minZ() + d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    worldRenderer.pos(d4, 256.0, worldBorder.minZ()).tex(f8 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(d4 + d3, 256.0, worldBorder.minZ()).tex(f8 + f3 + f4, f8 + 0.0f).endVertex();
                    worldRenderer.pos(d4 + d3, 0.0, worldBorder.minZ()).tex(f8 + f3 + f4, f8 + 128.0f).endVertex();
                    worldRenderer.pos(d4, 0.0, worldBorder.minZ()).tex(f8 + f4, f8 + 128.0f).endVertex();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            tessellator.draw();
            worldRenderer.setTranslation(0.0, 0.0, 0.0);
            GlStateManager.enableCull();
            GlStateManager.disableAlpha();
            GlStateManager.doPolygonOffset(0.0f, 0.0f);
            GlStateManager.disablePolygonOffset();
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
            GlStateManager.popMatrix();
            GlStateManager.depthMask(true);
        }
    }

    private void preRenderDamagedBlocks() {
        GlStateManager.tryBlendFuncSeparate(774, 768, 1, 0);
        GlStateManager.enableBlend();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.doPolygonOffset(-3.0f, -3.0f);
        GlStateManager.enablePolygonOffset();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableAlpha();
        GlStateManager.pushMatrix();
    }

    private void postRenderDamagedBlocks() {
        GlStateManager.disableAlpha();
        GlStateManager.doPolygonOffset(0.0f, 0.0f);
        GlStateManager.disablePolygonOffset();
        GlStateManager.enableAlpha();
        GlStateManager.depthMask(true);
        GlStateManager.popMatrix();
    }

    public void drawBlockDamageTexture(Tessellator tessellator, WorldRenderer worldRenderer, Entity entity, float f2) {
        double d2 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f2;
        double d3 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2;
        double d4 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f2;
        Collection<C04331_anc> collection = this.getRenderedDamagedBlocks();
        if (!collection.isEmpty()) {
            this.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
            this.preRenderDamagedBlocks();
            worldRenderer.begin(7, DefaultVertexFormats.BLOCK);
            worldRenderer.setTranslation(-d2, -d3, -d4);
            worldRenderer.noColor();
            Iterator<C04331_anc> iterator = collection.iterator();
            while (iterator.hasNext()) {
                C04331_anc c04331_anc = iterator.next();
                BlockPos blockPos = (BlockPos)c04331_anc.kB().ajm();
                double d5 = (double)blockPos.getX() - d2;
                double d6 = (double)blockPos.getY() - d3;
                double d7 = (double)blockPos.getZ() - d4;
                Block block = this.theWorld.getBlockState(blockPos).getBlock();
                if (block instanceof BlockChest || block instanceof BlockEnderChest || block instanceof BlockSign || block instanceof BlockSkull) continue;
                if (d5 * d5 + d6 * d6 + d7 * d7 > 1024.0) {
                    iterator.remove();
                    continue;
                }
                IBlockState iBlockState = this.theWorld.getBlockState(blockPos);
                if (iBlockState.getBlock().getMaterial() == Material.air) continue;
                int n = c04331_anc.aPq();
                TextureAtlasSprite textureAtlasSprite = this.destroyBlockIcons[n];
                BlockRendererDispatcher blockRendererDispatcher = this.mc.getBlockRendererDispatcher();
                blockRendererDispatcher.renderBlockDamage(iBlockState, blockPos, textureAtlasSprite, this.theWorld);
            }
            tessellator.draw();
            worldRenderer.setTranslation(0.0, 0.0, 0.0);
            this.postRenderDamagedBlocks();
        }
    }

    public void drawSelectionBox(EntityPlayer entityPlayer, MovingObjectPosition movingObjectPosition, int n, float f2) {
        if (!BlockOverlay.drawSelectionBox(movingObjectPosition, n) && n == 0 && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.color(0.0f, 0.0f, 0.0f, 0.4f);
            GL11.glLineWidth((float)2.0f);
            GlStateManager.disableTexture2D();
            GlStateManager.depthMask(false);
            float f3 = 0.002f;
            BlockPos blockPos = movingObjectPosition.getBlockPos();
            Block block = this.theWorld.getBlockState(blockPos).getBlock();
            if (block.getMaterial() != Material.air && this.theWorld.getWorldBorder().contains(blockPos)) {
                block.setBlockBoundsBasedOnState(this.theWorld, blockPos);
                double d2 = entityPlayer.lastTickPosX + (entityPlayer.posX - entityPlayer.lastTickPosX) * (double)f2;
                double d3 = entityPlayer.lastTickPosY + (entityPlayer.posY - entityPlayer.lastTickPosY) * (double)f2;
                double d4 = entityPlayer.lastTickPosZ + (entityPlayer.posZ - entityPlayer.lastTickPosZ) * (double)f2;
                RenderGlobal.drawSelectionBoundingBox(block.getSelectedBoundingBox(this.theWorld, blockPos).expand(0.002f, 0.002f, 0.002f).offset(-d2, -d3, -d4));
            }
            GlStateManager.depthMask(true);
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
        }
    }

    public static void drawSelectionBoundingBox(AxisAlignedBB axisAlignedBB) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(3, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
        tessellator.draw();
        worldRenderer.begin(3, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
        tessellator.draw();
        worldRenderer.begin(1, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
        tessellator.draw();
    }

    public static void drawOutlinedBoundingBox(AxisAlignedBB axisAlignedBB, int n, int n2, int n3, int n4) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(3, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        tessellator.draw();
        worldRenderer.begin(3, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        tessellator.draw();
        worldRenderer.begin(1, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).color(n, n2, n3, n4).endVertex();
        tessellator.draw();
    }

    private void markBlocksForUpdate(int n, int n2, int n3, int n4, int n5, int n6) {
        this.viewFrustum.markBlocksForUpdate(n, n2, n3, n4, n5, n6);
    }

    @Override
    public void markBlockForUpdate(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.markBlocksForUpdate(n - 1, n2 - 1, n3 - 1, n + 1, n2 + 1, n3 + 1);
    }

    @Override
    public void notifyLightSet(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.markBlocksForUpdate(n - 1, n2 - 1, n3 - 1, n + 1, n2 + 1, n3 + 1);
    }

    @Override
    public void markBlockRangeForRenderUpdate(int n, int n2, int n3, int n4, int n5, int n6) {
        this.markBlocksForUpdate(n - 1, n2 - 1, n3 - 1, n4 + 1, n5 + 1, n6 + 1);
    }

    @Override
    public void playRecord(String string, BlockPos blockPos) {
        ISound iSound = this.mapSoundPositions.get(blockPos);
        if (iSound != null) {
            this.mc.getSoundHandler().stopSound(iSound);
            this.mapSoundPositions.remove(blockPos);
        }
        if (string != null) {
            ItemRecord itemRecord = ItemRecord.getRecord(string);
            if (itemRecord != null) {
                this.mc.ingameGUI.setRecordPlayingMessage(itemRecord.getRecordNameLocal());
            }
            PositionedSoundRecord positionedSoundRecord = PositionedSoundRecord.create(new ResourceLocation(string), blockPos.getX(), blockPos.getY(), blockPos.getZ());
            this.mapSoundPositions.put(blockPos, positionedSoundRecord);
            this.mc.getSoundHandler().playSound(positionedSoundRecord);
        }
    }

    @Override
    public void playSound(String string, double d2, double d3, double d4, float f2, float f3) {
    }

    @Override
    public void playSoundToNearExcept(EntityPlayer entityPlayer, String string, double d2, double d3, double d4, float f2, float f3) {
    }

    @Override
    public void spawnParticle(int n, boolean bl, final double d2, final double d3, final double d4, double d5, double d6, double d7, int ... nArray) {
        try {
            this.spawnEntityFX(n, bl, d2, d3, d4, d5, d6, d7, nArray);
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Exception while adding particle");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Particle being added");
            crashReportCategory.addCrashSection("ID", n);
            if (nArray != null) {
                crashReportCategory.addCrashSection("Parameters", nArray);
            }
            crashReportCategory.addCrashSectionCallable("Position", new Callable<String>(){

                @Override
                public String call() {
                    return CrashReportCategory.getCoordinateInfo(d2, d3, d4);
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw new ReportedException(crashReport);
        }
    }

    private void spawnParticle(EnumParticleTypes enumParticleTypes, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        this.spawnParticle(enumParticleTypes.getParticleID(), enumParticleTypes.getShouldIgnoreRange(), d2, d3, d4, d5, d6, d7, nArray);
    }

    private EntityFX spawnEntityFX(int n, boolean bl, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        if (this.mc != null && this.mc.getRenderViewEntity() != null && this.mc.effectRenderer != null) {
            int n2 = this.mc.gameSettings.particleSetting;
            if (n2 == 1 && this.theWorld.rand.nextInt(3) == 0) {
                n2 = 2;
            }
            double d8 = this.mc.getRenderViewEntity().posX - d2;
            double d9 = this.mc.getRenderViewEntity().posY - d3;
            double d10 = this.mc.getRenderViewEntity().posZ - d4;
            if (bl) {
                return this.mc.effectRenderer.spawnEffectParticle(n, d2, d3, d4, d5, d6, d7, nArray);
            }
            double d11 = 16.0;
            return d8 * d8 + d9 * d9 + d10 * d10 > 256.0 ? null : (n2 > 1 ? null : this.mc.effectRenderer.spawnEffectParticle(n, d2, d3, d4, d5, d6, d7, nArray));
        }
        return null;
    }

    @Override
    public void onEntityAdded(Entity entity) {
    }

    @Override
    public void onEntityRemoved(Entity entity) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getOofMod().axw().p(entity.getBadlionEntity());
    }

    public void deleteAllDisplayLists() {
    }

    @Override
    public void broadcastSound(int n, BlockPos blockPos, int n2) {
        switch (n) {
            case 1013: 
            case 1018: {
                if (this.mc.getRenderViewEntity() == null) break;
                double d2 = (double)blockPos.getX() - this.mc.getRenderViewEntity().posX;
                double d3 = (double)blockPos.getY() - this.mc.getRenderViewEntity().posY;
                double d4 = (double)blockPos.getZ() - this.mc.getRenderViewEntity().posZ;
                double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
                double d6 = this.mc.getRenderViewEntity().posX;
                double d7 = this.mc.getRenderViewEntity().posY;
                double d8 = this.mc.getRenderViewEntity().posZ;
                if (d5 > 0.0) {
                    d6 += d2 / d5 * 2.0;
                    d7 += d3 / d5 * 2.0;
                    d8 += d4 / d5 * 2.0;
                }
                if (n == 1013) {
                    this.theWorld.playSound(d6, d7, d8, "mob.wither.spawn", 1.0f, 1.0f, false);
                    break;
                }
                this.theWorld.playSound(d6, d7, d8, "mob.enderdragon.end", 5.0f, 1.0f, false);
            }
        }
    }

    @Override
    public void playAuxSFX(EntityPlayer entityPlayer, int n, BlockPos blockPos, int n2) {
        Random random = this.theWorld.rand;
        switch (n) {
            case 1000: {
                this.theWorld.playSoundAtPos(blockPos, "random.click", 1.0f, 1.0f, false);
                break;
            }
            case 1001: {
                this.theWorld.playSoundAtPos(blockPos, "random.click", 1.0f, 1.2f, false);
                break;
            }
            case 1002: {
                this.theWorld.playSoundAtPos(blockPos, "random.bow", 1.0f, 1.2f, false);
                break;
            }
            case 1003: {
                this.theWorld.playSoundAtPos(blockPos, "random.door_open", 1.0f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1004: {
                this.theWorld.playSoundAtPos(blockPos, "random.fizz", 0.5f, 2.6f + (random.nextFloat() - random.nextFloat()) * 0.8f, false);
                break;
            }
            case 1005: {
                if (Item.getItemById(n2) instanceof ItemRecord) {
                    this.theWorld.playRecord(blockPos, "records." + ((ItemRecord)Item.getItemById((int)n2)).recordName);
                    break;
                }
                this.theWorld.playRecord(blockPos, null);
                break;
            }
            case 1006: {
                this.theWorld.playSoundAtPos(blockPos, "random.door_close", 1.0f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1007: {
                this.theWorld.playSoundAtPos(blockPos, "mob.ghast.charge", 10.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1008: {
                this.theWorld.playSoundAtPos(blockPos, "mob.ghast.fireball", 10.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1009: {
                this.theWorld.playSoundAtPos(blockPos, "mob.ghast.fireball", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1010: {
                this.theWorld.playSoundAtPos(blockPos, "mob.zombie.wood", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1011: {
                this.theWorld.playSoundAtPos(blockPos, "mob.zombie.metal", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1012: {
                this.theWorld.playSoundAtPos(blockPos, "mob.zombie.woodbreak", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1014: {
                this.theWorld.playSoundAtPos(blockPos, "mob.wither.shoot", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1015: {
                this.theWorld.playSoundAtPos(blockPos, "mob.bat.takeoff", 0.05f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1016: {
                this.theWorld.playSoundAtPos(blockPos, "mob.zombie.infect", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1017: {
                this.theWorld.playSoundAtPos(blockPos, "mob.zombie.unfect", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1020: {
                this.theWorld.playSoundAtPos(blockPos, "random.anvil_break", 1.0f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1021: {
                this.theWorld.playSoundAtPos(blockPos, "random.anvil_use", 1.0f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1022: {
                this.theWorld.playSoundAtPos(blockPos, "random.anvil_land", 0.3f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 2000: {
                int n3 = n2 % 3 - 1;
                int n4 = n2 / 3 % 3 - 1;
                double d2 = (double)blockPos.getX() + (double)n3 * 0.6 + 0.5;
                double d3 = (double)blockPos.getY() + 0.5;
                double d4 = (double)blockPos.getZ() + (double)n4 * 0.6 + 0.5;
                for (int i = 0; i < 10; ++i) {
                    double d5 = random.nextDouble() * 0.2 + 0.01;
                    double d6 = d2 + (double)n3 * 0.01 + (random.nextDouble() - 0.5) * (double)n4 * 0.5;
                    double d7 = d3 + (random.nextDouble() - 0.5) * 0.5;
                    double d8 = d4 + (double)n4 * 0.01 + (random.nextDouble() - 0.5) * (double)n3 * 0.5;
                    double d9 = (double)n3 * d5 + random.nextGaussian() * 0.01;
                    double d10 = -0.03 + random.nextGaussian() * 0.01;
                    double d11 = (double)n4 * d5 + random.nextGaussian() * 0.01;
                    this.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d6, d7, d8, d9, d10, d11, new int[0]);
                }
                return;
            }
            case 2001: {
                Block block = Block.getBlockById(n2 & 0xFFF);
                if (block.getMaterial() != Material.air) {
                    this.mc.getSoundHandler().playSound(new PositionedSoundRecord(new ResourceLocation(block.stepSound.getBreakSound()), (block.stepSound.getVolume() + 1.0f) / 2.0f, block.stepSound.getFrequency() * 0.8f, (float)blockPos.getX() + 0.5f, (float)blockPos.getY() + 0.5f, (float)blockPos.getZ() + 0.5f));
                }
                this.mc.effectRenderer.addBlockDestroyEffects(blockPos, block.getStateFromMeta(n2 >> 12 & 0xFF));
                break;
            }
            case 2002: {
                int n5;
                double d12 = blockPos.getX();
                double d13 = blockPos.getY();
                double d14 = blockPos.getZ();
                for (n5 = 0; n5 < 8; ++n5) {
                    this.spawnParticle(EnumParticleTypes.ITEM_CRACK, d12, d13, d14, random.nextGaussian() * 0.15, random.nextDouble() * 0.2, random.nextGaussian() * 0.15, Item.getIdFromItem(Items.potionitem), n2);
                }
                n5 = Items.potionitem.getColorFromDamage(n2);
                float f2 = (float)(n5 >> 16 & 0xFF) / 255.0f;
                float f3 = (float)(n5 >> 8 & 0xFF) / 255.0f;
                float f4 = (float)(n5 >> 0 & 0xFF) / 255.0f;
                EnumParticleTypes enumParticleTypes = EnumParticleTypes.SPELL;
                if (Items.potionitem.isEffectInstant(n2)) {
                    enumParticleTypes = EnumParticleTypes.SPELL_INSTANT;
                }
                for (int i = 0; i < 100; ++i) {
                    double d15 = random.nextDouble() * 4.0;
                    double d16 = random.nextDouble() * Math.PI * 2.0;
                    double d17 = Math.cos(d16) * d15;
                    double d18 = 0.01 + random.nextDouble() * 0.5;
                    double d19 = Math.sin(d16) * d15;
                    EntityFX entityFX = this.spawnEntityFX(enumParticleTypes.getParticleID(), enumParticleTypes.getShouldIgnoreRange(), d12 + d17 * 0.1, d13 + 0.3, d14 + d19 * 0.1, d17, d18, d19, new int[0]);
                    if (entityFX == null) continue;
                    float f5 = 0.75f + random.nextFloat() * 0.25f;
                    entityFX.setRBGColorF(f2 * f5, f3 * f5, f4 * f5);
                    entityFX.multiplyVelocity((float)d15);
                }
                this.theWorld.playSoundAtPos(blockPos, "game.potion.smash", 1.0f, this.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 2003: {
                double d20 = (double)blockPos.getX() + 0.5;
                double d21 = blockPos.getY();
                double d22 = (double)blockPos.getZ() + 0.5;
                for (int i = 0; i < 8; ++i) {
                    this.spawnParticle(EnumParticleTypes.ITEM_CRACK, d20, d21, d22, random.nextGaussian() * 0.15, random.nextDouble() * 0.2, random.nextGaussian() * 0.15, Item.getIdFromItem(Items.ender_eye));
                }
                for (double d23 = 0.0; d23 < Math.PI * 2; d23 += 0.15707963267948966) {
                    this.spawnParticle(EnumParticleTypes.PORTAL, d20 + Math.cos(d23) * 5.0, d21 - 0.4, d22 + Math.sin(d23) * 5.0, Math.cos(d23) * -5.0, 0.0, Math.sin(d23) * -5.0, new int[0]);
                    this.spawnParticle(EnumParticleTypes.PORTAL, d20 + Math.cos(d23) * 5.0, d21 - 0.4, d22 + Math.sin(d23) * 5.0, Math.cos(d23) * -7.0, 0.0, Math.sin(d23) * -7.0, new int[0]);
                }
                return;
            }
            case 2004: {
                for (int i = 0; i < 20; ++i) {
                    double d24 = (double)blockPos.getX() + 0.5 + ((double)this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    double d25 = (double)blockPos.getY() + 0.5 + ((double)this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    double d26 = (double)blockPos.getZ() + 0.5 + ((double)this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    this.theWorld.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d24, d25, d26, 0.0, 0.0, 0.0, new int[0]);
                    this.theWorld.spawnParticle(EnumParticleTypes.FLAME, d24, d25, d26, 0.0, 0.0, 0.0, new int[0]);
                }
                return;
            }
            case 2005: {
                ItemDye.spawnBonemealParticles(this.theWorld, blockPos, n2);
            }
        }
    }

    @Override
    public void sendBlockBreakProgress(int n, BlockPos blockPos, int n2) {
        if (n2 >= 0 && n2 < 10) {
            DestroyBlockProgress destroyBlockProgress = this.damagedBlocks.get(n);
            if (destroyBlockProgress == null || destroyBlockProgress.getPosition().getX() != blockPos.getX() || destroyBlockProgress.getPosition().getY() != blockPos.getY() || destroyBlockProgress.getPosition().getZ() != blockPos.getZ()) {
                destroyBlockProgress = new DestroyBlockProgress(n, blockPos);
                this.damagedBlocks.put(n, destroyBlockProgress);
            }
            destroyBlockProgress.setPartialBlockDamage(n2);
            destroyBlockProgress.setCloudUpdateTick(this.cloudTickCounter);
        } else {
            this.damagedBlocks.remove(n);
        }
    }

    public void setDisplayListEntitiesDirty() {
        this.displayListEntitiesDirty = true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateTileEntities(Collection<TileEntity> collection, Collection<TileEntity> collection2) {
        Set<TileEntity> set = this.setTileEntities;
        synchronized (set) {
            this.setTileEntities.removeAll(collection);
            this.setTileEntities.addAll(collection2);
        }
    }

    public void startTileEntities() {
        if (this.tileEntityData == null) {
            return;
        }
        this.renderingTileEntities = true;
        GL15.glBindBuffer((int)34962, (int)this.tileEntityData.Mx());
        GL11.glVertexPointer((int)3, (int)5126, (int)24, (long)0L);
        GL11.glEnableClientState((int)32884);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)24, (long)12L);
        GL11.glEnableClientState((int)32888);
        GL11.glNormalPointer((int)5120, (int)24, (long)20L);
        GL11.glEnableClientState((int)32885);
    }

    public void finishTileEntities() {
        if (this.tileEntityData == null) {
            return;
        }
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32888);
        GL11.glDisableClientState((int)32885);
        GL15.glBindBuffer((int)34962, (int)0);
        this.renderingTileEntities = false;
    }

    class ContainerLocalRenderInformation {
        final RenderChunk renderChunk;
        final EnumFacing facing;
        final Set<EnumFacing> setFacing = EnumSet.noneOf(EnumFacing.class);
        final int counter;

        private ContainerLocalRenderInformation(RenderChunk renderChunk, EnumFacing enumFacing, int n) {
            this.renderChunk = renderChunk;
            this.facing = enumFacing;
            this.counter = n;
        }
    }
}

