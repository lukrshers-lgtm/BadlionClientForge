/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C01962_Mc;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04783_awD;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04996_bE;
import net.badlion.a.C04998_bG;
import net.badlion.a.C04999_bH;
import net.badlion.a.C05001_bJ;
import net.badlion.a.C05003_bL;
import net.badlion.a.C05005_bN;
import net.badlion.a.C05006_bO;
import net.badlion.a.C05007_bP;
import net.badlion.a.C05009_bR;
import net.badlion.a.C05010_bS;
import net.badlion.a.C05014_bW;
import net.badlion.a.C05075_ce;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07070_v;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.profiler.Profiler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector3f;

public class C04997_bF
extends RenderGlobal
implements C04783_awD {
    @C02746_aBQ
    public static final C04997_bF INSTANCE = new C04997_bF(Minecraft.getMinecraft());
    public static final int fU = 32;
    public static final int fV = 66;
    public static final int fW = 16;
    public static final int fX = 69696;
    public static final int fY = 2;
    private static final C05014_bW fZ = new C05014_bW("minecraft", null, "shaders/alpha.frag");
    private static final Vector3d ga = new Vector3d();
    private final Minecraft h;
    private final Profiler gb;
    private final BlockPos.MutableBlockPos gc = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos gd = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos ge = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos gf = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos gg = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos gh = new BlockPos.MutableBlockPos();
    private C05075_ce gi;
    private Set<RenderChunk> l = Sets.newLinkedHashSet();
    private Set<C05010_bS> gj = Sets.newLinkedHashSet();
    private List<N06323_a> m = Lists.newArrayListWithCapacity((int)69696);
    private C05001_bJ gk;
    private double C = Double.MIN_VALUE;
    private double D = Double.MIN_VALUE;
    private double E = Double.MIN_VALUE;
    private int F = Integer.MIN_VALUE;
    private int G = Integer.MIN_VALUE;
    private int H = Integer.MIN_VALUE;
    private double I = Double.MIN_VALUE;
    private double J = Double.MIN_VALUE;
    private double K = Double.MIN_VALUE;
    private double L = Double.MIN_VALUE;
    private double M = Double.MIN_VALUE;
    private final ChunkRenderDispatcher N = new ChunkRenderDispatcher();
    private final C05003_bL gm = new C05003_bL();
    private C05005_bN gn;
    private int P = -1;
    private int R;
    private int S;
    private int go;
    private int gp;
    private boolean Y;
    private C05009_bR gq;
    private double Z;
    private double aa;
    private double ab;
    private boolean ac = true;
    private int gr = 0;

    private C04997_bF(Minecraft minecraft) {
        super(minecraft);
        this.h = minecraft;
        this.gb = minecraft.mcProfiler;
        GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        GlStateManager.bindTexture(0);
        this.Y = OpenGlHelper.useVbo();
        if (this.Y) {
            this.ea();
        } else {
            this.eb();
        }
    }

    private void ea() {
        this.gn = new C05007_bP();
        this.gq = new C04998_bG(this);
    }

    private void eb() {
        this.gn = new C05006_bO();
        this.gq = new C04999_bH(this);
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
    }

    @Override
    public void makeEntityOutlineShader() {
    }

    @Override
    public void renderEntityOutlineFramebuffer() {
    }

    @Override
    protected boolean isRenderEntityOutlines() {
        return false;
    }

    @Override
    public void setWorldAndLoadRenderers(WorldClient worldClient) {
        C07070_v.a(C07070_v.N08670_b.cDp);
        if (worldClient instanceof C05075_ce) {
            this.a((C05075_ce)worldClient);
        } else {
            this.a((C05075_ce)null);
        }
    }

    public void a(C05075_ce c05075_ce) {
        if (this.gi != null) {
            this.gi.removeWorldAccess(this);
        }
        this.C = Double.MIN_VALUE;
        this.D = Double.MIN_VALUE;
        this.E = Double.MIN_VALUE;
        this.F = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.gi = c05075_ce;
        if (c05075_ce != null) {
            c05075_ce.addWorldAccess(this);
            this.loadRenderers();
        }
    }

    @Override
    public void ec() {
        this.a((C05075_ce)null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @C02746_aBQ
    public void onRenderWorldLast(float f2) {
        EntityPlayerSP entityPlayerSP = this.h.thePlayer;
        if (entityPlayerSP != null) {
            this.gb.startSection("schematica");
            C04785_awF.b(entityPlayerSP.getBadlionEntity(), f2);
            C05075_ce c05075_ce = (C05075_ce)C04785_awF.ckX;
            boolean bl = c05075_ce != null && c05075_ce.ei();
            C04785_awF c04785_awF = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica();
            this.gb.startSection("schematic");
            if (bl) {
                C04785_awF.gI(true);
                try {
                    GlStateManager.pushMatrix();
                    this.a(c04785_awF, c05075_ce, f2);
                }
                finally {
                    C04785_awF.gI(false);
                    GlStateManager.popMatrix();
                }
            }
            this.gb.endStartSection("guide");
            if (C04785_awF.ckV || bl) {
                GlStateManager.pushMatrix();
                this.a(c04785_awF, c05075_ce, bl);
                GlStateManager.popMatrix();
            }
            this.gb.endSection();
            this.gb.endSection();
        }
    }

    private void a(C04785_awF c04785_awF, C05075_ce c05075_ce, float f2) {
        if (this.gi != c05075_ce) {
            this.gi = c05075_ce;
            this.loadRenderers();
        }
        ga.set((Vector3dc)C04785_awF.ckW).sub((double)this.gi.em().getX(), (double)this.gi.em().getY(), (double)this.gi.em().getZ());
        if (OpenGlHelper.shadersSupported && c04785_awF.enableAlpha.isTrue()) {
            GL20.glUseProgram((int)fZ.getProgram());
            GL20.glUniform1f((int)GL20.glGetUniformLocation((int)fZ.getProgram(), (CharSequence)"alpha_multiplier"), (float)c04785_awF.alpha.floatValue());
        }
        int n = Math.max(Minecraft.getDebugFPS(), 30);
        this.c(f2, System.nanoTime() + (long)(1000000000 / n));
        if (OpenGlHelper.shadersSupported && c04785_awF.enableAlpha.isTrue()) {
            GL20.glUseProgram((int)0);
        }
    }

    private void a(C04785_awF c04785_awF, C05075_ce c05075_ce, boolean bl) {
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GL11.glEnable((int)2848);
        C04996_bE c04996_bE = C04996_bE.dX();
        c04996_bE.o(-C04785_awF.ckW.x, -C04785_awF.ckW.y, -C04785_awF.ckW.z);
        c04996_bE.c(c04785_awF.blockDelta.doubleValue());
        if (C04785_awF.ckV) {
            c04996_bE.dY();
            this.gc.set(C04785_awF.ckY.getX(), C04785_awF.ckY.getY(), C04785_awF.ckY.getZ());
            this.gd.set(C04785_awF.ckZ.getX(), C04785_awF.ckZ.getY(), C04785_awF.ckZ.getZ());
            this.ge.set(C04785_awF.cla.getX(), C04785_awF.cla.getY(), C04785_awF.cla.getZ());
            this.gf.set(C04785_awF.clb.getX(), C04785_awF.clb.getY(), C04785_awF.clb.getZ());
            c04996_bE.a(this.gc, 63, 1069481984);
            c04996_bE.a(this.gd, 63, 1056964799);
            c04996_bE.draw();
        }
        c04996_bE.dZ();
        if (C04785_awF.ckV) {
            c04996_bE.a(this.gc, 63, 1069481984);
            c04996_bE.a(this.gd, 63, 1056964799);
            c04996_bE.a(this.ge, this.gf, 63, 2130755328);
        }
        if (bl) {
            C04786_awG c04786_awG = c05075_ce.eh();
            this.gg.set(c05075_ce.em().getX() + c04786_awG.getWidth() - 1, c05075_ce.em().getY() + c04786_awG.getHeight() - 1, c05075_ce.em().getZ() + c04786_awG.getLength() - 1);
            this.gh.set(c05075_ce.em().getX(), c05075_ce.em().getY(), c05075_ce.em().getZ());
            c04996_bE.a(this.gh, this.gg, 63, 2143223999);
        }
        c04996_bE.draw();
        GlStateManager.depthMask(false);
        this.gn.ee();
        GlStateManager.depthMask(true);
        GL11.glDisable((int)2848);
        GlStateManager.disableBlend();
        GlStateManager.enableTexture2D();
    }

    private void c(float f2, long l) {
        GlStateManager.enableCull();
        this.gb.endStartSection("culling");
        Frustum frustum = new Frustum();
        Entity entity = this.h.getRenderViewEntity();
        double d2 = C04997_bF.ga.x;
        double d3 = C04997_bF.ga.y;
        double d4 = C04997_bF.ga.z;
        frustum.setPosition(d2, d3, d4);
        GlStateManager.shadeModel(7425);
        this.gb.endStartSection("prepareterrain");
        this.h.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        RenderHelper.disableStandardItemLighting();
        this.gb.endStartSection("terrain_setup");
        this.setupTerrain(entity, f2, frustum, this.gr++, this.p(d2, d3, d4));
        this.gb.endStartSection("updatechunks");
        this.updateChunks(l / 2L);
        this.gb.endStartSection("terrain");
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.renderBlockLayer(EnumWorldBlockLayer.SOLID, f2, 2, entity);
        this.renderBlockLayer(EnumWorldBlockLayer.CUTOUT_MIPPED, f2, 2, entity);
        this.h.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        this.renderBlockLayer(EnumWorldBlockLayer.CUTOUT, f2, 2, entity);
        this.h.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
        GlStateManager.disableBlend();
        GlStateManager.shadeModel(7424);
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.matrixMode(5888);
        GlStateManager.popMatrix();
        GlStateManager.pushMatrix();
        this.gb.endStartSection("entities");
        RenderHelper.enableStandardItemLighting();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.renderEntities(entity, frustum, f2);
        GlStateManager.disableBlend();
        RenderHelper.disableStandardItemLighting();
        this.ed();
        GlStateManager.matrixMode(5888);
        GlStateManager.popMatrix();
        GlStateManager.enableCull();
        GlStateManager.alphaFunc(516, 0.1f);
        this.h.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        GlStateManager.shadeModel(7425);
        GlStateManager.depthMask(false);
        GlStateManager.pushMatrix();
        this.gb.endStartSection("translucent");
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.renderBlockLayer(EnumWorldBlockLayer.TRANSLUCENT, f2, 2, entity);
        GlStateManager.disableBlend();
        GlStateManager.popMatrix();
        GlStateManager.depthMask(true);
        GlStateManager.shadeModel(7424);
        GlStateManager.enableCull();
    }

    private boolean p(double d2, double d3, double d4) {
        return d2 >= -1.0 && d3 >= -1.0 && d4 >= -1.0 && d2 <= (double)this.gi.eh().getWidth() && d3 <= (double)this.gi.getHeight() && d4 <= (double)this.gi.eh().getLength();
    }

    private void ed() {
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    @Override
    public void refresh() {
        this.loadRenderers();
    }

    @Override
    public void b(C04796_awQ c04796_awQ) {
        this.a((C05075_ce)c04796_awQ);
    }

    @Override
    public void loadRenderers() {
        C01962_Mc.enabled = false;
        if (this.gi != null) {
            this.ac = true;
            this.P = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica().renderDistance.intValue();
            boolean bl = this.Y;
            this.Y = OpenGlHelper.useVbo();
            if (bl && !this.Y) {
                this.eb();
            } else if (!bl && this.Y) {
                this.ea();
            }
            if (this.gk != null) {
                this.gk.deleteGlResources();
            }
            this.stopChunkUpdates();
            this.gk = new C05001_bJ((World)this.gi, this.P, (RenderGlobal)this, this.gq);
            double d2 = C04997_bF.ga.x;
            double d3 = C04997_bF.ga.z;
            this.gk.updateChunkPositions(d2, d3);
        }
        C01962_Mc.enabled = true;
    }

    @Override
    protected void stopChunkUpdates() {
        this.l.clear();
        this.gj.clear();
        this.N.stopChunkUpdates();
        this.gm.stopChunkUpdates();
    }

    @Override
    public void createBindEntityOutlineFbs(int n, int n2) {
    }

    @Override
    public void renderEntities(Entity entity, ICamera iCamera, float f2) {
        this.gb.startSection("prepare");
        TileEntityRendererDispatcher.instance.cacheActiveRenderInfo(this.gi, this.h.getTextureManager(), this.h.fontRendererObj, entity, f2);
        this.R = 0;
        this.S = 0;
        this.go = 0;
        this.gp = 0;
        double d2 = C04997_bF.ga.x;
        double d3 = C04997_bF.ga.y;
        double d4 = C04997_bF.ga.z;
        TileEntityRendererDispatcher.staticPlayerX = d2;
        TileEntityRendererDispatcher.staticPlayerY = d3;
        TileEntityRendererDispatcher.staticPlayerZ = d4;
        TileEntityRendererDispatcher.instance.entityX = d2;
        TileEntityRendererDispatcher.instance.entityY = d3;
        TileEntityRendererDispatcher.instance.entityZ = d4;
        this.h.entityRenderer.enableLightmap();
        this.gb.endStartSection("blockentities");
        RenderHelper.enableStandardItemLighting();
        for (N06323_a n06323_a : this.m) {
            for (TileEntity tileEntity : n06323_a.gt.getCompiledChunk().getTileEntities()) {
                AxisAlignedBB axisAlignedBB = tileEntity.getRenderBoundingBox();
                ++this.go;
                if (!iCamera.isBoundingBoxInFrustum(axisAlignedBB)) continue;
                C02525_XI c02525_XI = this.gi.em();
                if (!this.h.theWorld.isAirBlock(tileEntity.getPos().add(c02525_XI.getX(), c02525_XI.getY(), c02525_XI.getZ()))) continue;
                TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, f2, -1);
                ++this.gp;
            }
        }
        this.h.entityRenderer.disableLightmap();
        this.gb.endSection();
    }

    @Override
    public String getDebugInfoRenders() {
        int n = this.gk.renderChunks.length;
        int n2 = 0;
        for (N06323_a n06323_a : this.m) {
            CompiledChunk compiledChunk = n06323_a.gt.compiledChunk;
            if (compiledChunk == CompiledChunk.DUMMY || compiledChunk.isEmpty()) continue;
            ++n2;
        }
        return String.format(Locale.ROOT, "C: %d/%d %sD: %d, %s", n2, n, this.h.renderChunksMany ? "(s) " : "", this.P, this.N.getDebugInfo());
    }

    @Override
    public String getDebugInfoEntities() {
        return String.format(Locale.ROOT, "E: %d/%d", this.S, this.R);
    }

    @Override
    public void setupTerrain(Entity entity, double d2, ICamera iCamera, int n, boolean bl) {
        Object object;
        Collection<Object> collection;
        C04785_awF c04785_awF = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica();
        if (c04785_awF.renderDistance.intValue() != this.P || this.Y != OpenGlHelper.useVbo()) {
            this.loadRenderers();
        }
        this.gb.startSection("camera");
        double d3 = C04997_bF.ga.x;
        double d4 = C04997_bF.ga.y;
        double d5 = C04997_bF.ga.z;
        double d6 = d3 - this.C;
        double d7 = d4 - this.D;
        double d8 = d5 - this.E;
        int n2 = MathHelper.floor_double(d3) >> 4;
        int n3 = MathHelper.floor_double(d4) >> 4;
        int n4 = MathHelper.floor_double(d5) >> 4;
        if (this.F != n2 || this.G != n3 || this.H != n4 || d6 * d6 + d7 * d7 + d8 * d8 > 16.0) {
            this.C = d3;
            this.D = d4;
            this.E = d5;
            this.F = n2;
            this.G = n3;
            this.H = n4;
            this.gk.updateChunkPositions(d3, d5);
        }
        this.gb.endStartSection("renderlistcamera");
        this.gn.initialize(d3, d4, d5);
        this.gb.endStartSection("culling");
        BlockPos blockPos = new BlockPos(d3, d4 + (double)entity.getEyeHeight(), d5);
        RenderChunk renderChunk = this.gk.getRenderChunk(blockPos);
        C05010_bS c05010_bS = this.gk.H(blockPos);
        this.ac = this.ac || !this.l.isEmpty() || d3 != this.I || d4 != this.J || d5 != this.K || (double)entity.rotationPitch != this.L || (double)entity.rotationYaw != this.M;
        this.I = d3;
        this.J = d4;
        this.K = d5;
        this.L = entity.rotationPitch;
        this.M = entity.rotationYaw;
        if (this.ac) {
            Object object2;
            this.ac = false;
            this.m = Lists.newArrayListWithCapacity((int)69696);
            collection = Lists.newLinkedList();
            boolean bl2 = this.h.renderChunksMany;
            if (renderChunk == null) {
                int n5 = blockPos.getY() > 0 ? 248 : 8;
                for (int i = -this.P; i <= this.P; ++i) {
                    for (int j = -this.P; j <= this.P; ++j) {
                        object = new BlockPos((i << 4) + 8, n5, (j << 4) + 8);
                        object2 = this.gk.getRenderChunk((BlockPos)object);
                        C05010_bS c05010_bS2 = this.gk.H((BlockPos)object);
                        if (object2 == null || !iCamera.isBoundingBoxInFrustum(((RenderChunk)object2).boundingBox)) continue;
                        ((RenderChunk)object2).setFrameIndex(n);
                        c05010_bS2.setFrameIndex(n);
                        ((LinkedList)collection).add(new N06323_a((RenderChunk)object2, c05010_bS2, null, 0));
                    }
                }
            } else {
                boolean bl3 = false;
                N06323_a n06323_a = new N06323_a(renderChunk, c05010_bS, null, 0);
                Set<EnumFacing> set = this.G(blockPos);
                if (!set.isEmpty() && set.size() == 1) {
                    object = this.getViewVector(entity, d2);
                    object2 = EnumFacing.getFacingFromVector(((Vector3f)object).x, ((Vector3f)object).y, ((Vector3f)object).z).getOpposite();
                    set.remove(object2);
                }
                if (set.isEmpty()) {
                    bl3 = true;
                }
                if (bl3 && !bl) {
                    this.m.add(n06323_a);
                } else {
                    if (bl && this.gi.getBlockState(blockPos).getBlock().isOpaqueCube()) {
                        bl2 = false;
                    }
                    renderChunk.setFrameIndex(n);
                    c05010_bS.setFrameIndex(n);
                    ((LinkedList)collection).add(n06323_a);
                }
            }
            while (!((AbstractCollection)collection).isEmpty()) {
                N06323_a n06323_a = (N06323_a)((LinkedList)collection).poll();
                RenderChunk renderChunk2 = n06323_a.gt;
                EnumFacing enumFacing = n06323_a.gv;
                object = renderChunk2.getPosition();
                this.m.add(n06323_a);
                for (EnumFacing enumFacing2 : EnumFacing.VALUES) {
                    RenderChunk renderChunk3 = this.a(blockPos, (BlockPos)object, enumFacing2);
                    C05010_bS c05010_bS3 = this.b(blockPos, (BlockPos)object, enumFacing2);
                    if (bl2 && n06323_a.gw.contains(enumFacing2.getOpposite()) || bl2 && enumFacing != null && !renderChunk2.getCompiledChunk().isVisible(enumFacing.getOpposite(), enumFacing2) || renderChunk3 == null || !renderChunk3.setFrameIndex(n) || !iCamera.isBoundingBoxInFrustum(renderChunk3.boundingBox)) continue;
                    N06323_a n06323_a2 = new N06323_a(renderChunk3, c05010_bS3, enumFacing2, n06323_a.counter + 1);
                    n06323_a2.gw.addAll(n06323_a.gw);
                    n06323_a2.gw.add(enumFacing2);
                    ((LinkedList)collection).add(n06323_a2);
                }
            }
        }
        this.N.clearChunkUpdates();
        this.gm.clearChunkUpdates();
        collection = this.l;
        Set<C05010_bS> set = this.gj;
        this.l = Sets.newLinkedHashSet();
        this.gj = Sets.newLinkedHashSet();
        for (N06323_a n06323_a : this.m) {
            RenderChunk renderChunk4 = n06323_a.gt;
            object = n06323_a.gu;
            if (renderChunk4.isNeedsUpdate() || collection.contains(renderChunk4)) {
                this.ac = true;
                this.l.add(renderChunk4);
            }
            if (object == null || !((RenderChunk)object).isNeedsUpdate() && !set.contains(object)) continue;
            this.ac = true;
            this.gj.add((C05010_bS)object);
        }
        this.l.addAll((Collection<RenderChunk>)collection);
        this.gj.addAll(set);
        this.gb.endSection();
    }

    private Set<EnumFacing> G(BlockPos blockPos) {
        VisGraph visGraph = new VisGraph();
        BlockPos blockPos2 = new BlockPos(blockPos.getX() & 0xFFFFFFF0, blockPos.getY() & 0xFFFFFFF0, blockPos.getZ() & 0xFFFFFFF0);
        for (BlockPos.MutableBlockPos mutableBlockPos : BlockPos.getAllInBoxMutable(blockPos2, blockPos2.add(15, 15, 15))) {
            if (!this.gi.getBlockState(mutableBlockPos).getBlock().isOpaqueCube()) continue;
            visGraph.func_178606_a(mutableBlockPos);
        }
        return visGraph.func_178609_b(blockPos);
    }

    private RenderChunk a(BlockPos blockPos, BlockPos blockPos2, EnumFacing enumFacing) {
        BlockPos blockPos3 = blockPos2.offset(enumFacing, 16);
        if (MathHelper.abs_int(blockPos.getX() - blockPos3.getX()) > this.P * 16) {
            return null;
        }
        if (blockPos3.getY() < 0 || blockPos3.getY() >= 256) {
            return null;
        }
        if (MathHelper.abs_int(blockPos.getZ() - blockPos3.getZ()) > this.P * 16) {
            return null;
        }
        return this.gk.getRenderChunk(blockPos3);
    }

    private C05010_bS b(BlockPos blockPos, BlockPos blockPos2, EnumFacing enumFacing) {
        BlockPos blockPos3 = blockPos2.offset(enumFacing, 16);
        if (MathHelper.abs_int(blockPos.getX() - blockPos3.getX()) > this.P * 16) {
            return null;
        }
        if (blockPos3.getY() < 0 || blockPos3.getY() >= 256) {
            return null;
        }
        if (MathHelper.abs_int(blockPos.getZ() - blockPos3.getZ()) > this.P * 16) {
            return null;
        }
        return this.gk.H(blockPos3);
    }

    @Override
    public int renderBlockLayer(EnumWorldBlockLayer enumWorldBlockLayer, double d2, int n, Entity entity) {
        RenderHelper.disableStandardItemLighting();
        if (enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
            this.gb.startSection("translucent_sort");
            double d3 = C04997_bF.ga.x;
            double d4 = C04997_bF.ga.y;
            double d5 = C04997_bF.ga.z;
            double d6 = d3 - this.Z;
            double d7 = d4 - this.aa;
            double d8 = d5 - this.ab;
            if (d6 * d6 + d7 * d7 + d8 * d8 > 1.0) {
                this.Z = d3;
                this.aa = d4;
                this.ab = d5;
                int n2 = 0;
                for (N06323_a n06323_a : this.m) {
                    if (!n06323_a.gt.compiledChunk.isLayerStarted(enumWorldBlockLayer) || n2++ >= 15) continue;
                    this.N.updateTransparencyLater(n06323_a.gt);
                    this.gm.updateTransparencyLater(n06323_a.gu);
                }
            }
            this.gb.endSection();
        }
        this.gb.startSection("filterempty");
        int n3 = 0;
        boolean bl = enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT;
        int n4 = bl ? this.m.size() - 1 : 0;
        int n5 = bl ? -1 : this.m.size();
        int n6 = bl ? -1 : 1;
        for (int i = n4; i != n5; i += n6) {
            N06323_a n06323_a = this.m.get(i);
            RenderChunk renderChunk = n06323_a.gt;
            C05010_bS c05010_bS = n06323_a.gu;
            if (!renderChunk.getCompiledChunk().isLayerEmpty(enumWorldBlockLayer)) {
                ++n3;
                this.gn.addRenderChunk(renderChunk, enumWorldBlockLayer);
            }
            if (!bl || c05010_bS == null || c05010_bS.getCompiledChunk().isLayerEmpty(enumWorldBlockLayer)) continue;
            ++n3;
            this.gn.a(c05010_bS);
        }
        this.gb.endStartSection("render_" + (Object)((Object)enumWorldBlockLayer));
        this.a(enumWorldBlockLayer);
        this.gb.endSection();
        return n3;
    }

    private void a(EnumWorldBlockLayer enumWorldBlockLayer) {
        this.h.entityRenderer.enableLightmap();
        this.gn.renderChunkLayer(enumWorldBlockLayer);
        this.h.entityRenderer.disableLightmap();
    }

    @Override
    public void updateClouds() {
    }

    @Override
    public void renderSky(float f2, int n) {
    }

    @Override
    public void renderClouds(float f2, int n) {
    }

    @Override
    public boolean hasCloudFog(double d2, double d3, double d4, float f2) {
        return false;
    }

    @Override
    public void updateChunks(long l) {
        C05010_bS c05010_bS;
        Object object;
        this.ac |= this.N.runChunkUploads(l);
        Iterator<RenderChunk> iterator = this.l.iterator();
        while (iterator.hasNext() && this.N.updateChunkLater((RenderChunk)(object = iterator.next()))) {
            ((RenderChunk)object).clearNeedsUpdate();
            iterator.remove();
        }
        this.ac |= this.gm.runChunkUploads(l);
        object = this.gj.iterator();
        while (object.hasNext() && this.gm.updateChunkLater(c05010_bS = (C05010_bS)object.next())) {
            c05010_bS.clearNeedsUpdate();
            object.remove();
        }
    }

    @Override
    public void renderWorldBorder(Entity entity, float f2) {
    }

    @Override
    public void drawBlockDamageTexture(Tessellator tessellator, WorldRenderer worldRenderer, Entity entity, float f2) {
    }

    @Override
    public void drawSelectionBox(EntityPlayer entityPlayer, MovingObjectPosition movingObjectPosition, int n, float f2) {
    }

    @Override
    public void markBlockForUpdate(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.b(n - 1, n2 - 1, n3 - 1, n + 1, n2 + 1, n3 + 1);
    }

    @Override
    public void notifyLightSet(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.b(n - 1, n2 - 1, n3 - 1, n + 1, n2 + 1, n3 + 1);
    }

    @Override
    public void markBlockRangeForRenderUpdate(int n, int n2, int n3, int n4, int n5, int n6) {
        this.b(n - 1, n2 - 1, n3 - 1, n4 + 1, n5 + 1, n6 + 1);
    }

    private void b(int n, int n2, int n3, int n4, int n5, int n6) {
        if (this.gi == null) {
            return;
        }
        C02525_XI c02525_XI = this.gi.em();
        this.gk.markBlocksForUpdate(n - c02525_XI.getX(), n2 - c02525_XI.getY(), n3 - c02525_XI.getZ(), n4 - c02525_XI.getX(), n5 - c02525_XI.getY(), n6 - c02525_XI.getZ());
    }

    @Override
    public void playRecord(String string, BlockPos blockPos) {
    }

    @Override
    public void playSound(String string, double d2, double d3, double d4, float f2, float f3) {
    }

    @Override
    public void playSoundToNearExcept(EntityPlayer entityPlayer, String string, double d2, double d3, double d4, float f2, float f3) {
    }

    @Override
    public void spawnParticle(int n, boolean bl, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
    }

    @Override
    public void onEntityAdded(Entity entity) {
    }

    @Override
    public void onEntityRemoved(Entity entity) {
    }

    @Override
    public void deleteAllDisplayLists() {
    }

    @Override
    public void broadcastSound(int n, BlockPos blockPos, int n2) {
    }

    @Override
    public void playAuxSFX(EntityPlayer entityPlayer, int n, BlockPos blockPos, int n2) {
    }

    @Override
    public void sendBlockBreakProgress(int n, BlockPos blockPos, int n2) {
    }

    @Override
    public void setDisplayListEntitiesDirty() {
        this.ac = true;
    }

    @C02746_aBQ
    public static void onLoad(WorldClient worldClient) {
        if (!(worldClient instanceof C05075_ce)) {
            INSTANCE.a((C05075_ce)C04785_awF.ckX);
            worldClient.addWorldAccess(INSTANCE);
        }
    }

    public static void d(WorldClient worldClient) {
        if (!(worldClient instanceof C05075_ce)) {
            worldClient.removeWorldAccess(INSTANCE);
        }
    }

    class N06323_a {
        RenderChunk gt;
        C05010_bS gu;
        EnumFacing gv;
        Set<EnumFacing> gw = EnumSet.noneOf(EnumFacing.class);
        int counter;

        N06323_a(RenderChunk renderChunk, C05010_bS c05010_bS, EnumFacing enumFacing, int n) {
            this.gt = renderChunk;
            this.gu = c05010_bS;
            this.gv = enumFacing;
            this.counter = n;
        }
    }
}

