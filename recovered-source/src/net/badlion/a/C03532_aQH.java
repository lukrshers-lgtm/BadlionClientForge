/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02039_O;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03470_aOz;
import net.badlion.a.C03525_aQA;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03533_aQI;
import net.badlion.a.C03539_aQO;
import net.badlion.a.C04740_avN;
import net.badlion.a.C05129_df;
import net.badlion.a.C05998_u;
import net.badlion.a.C06051_v;
import net.badlion.a.C06157_x;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03532_aQH
implements C02599_Yd {
    private static final List<Material> cXD = Arrays.asList(Material.leaves, Material.carpet);
    private static final Function<Entity, C02367_UJ> cXE = new C03533_aQI();
    private final World fj;

    public C03532_aQH(World world) {
        this.fj = world;
    }

    public static BlockPos.MutableBlockPos av(int n, int n2, int n3) {
        C05129_df c05129_df = C05129_df.gf();
        BlockPos.MutableBlockPos mutableBlockPos = (BlockPos.MutableBlockPos)c05129_df.la;
        if (mutableBlockPos == null) {
            mutableBlockPos = new BlockPos.MutableBlockPos(n, n2, n3);
            c05129_df.la = mutableBlockPos;
        } else {
            mutableBlockPos.set(n, n2, n3);
        }
        return mutableBlockPos;
    }

    @Override
    public String R(int n, int n2, int n3) {
        return this.fj.getBiomeGenForCoords((BlockPos)C03532_aQH.av((int)n, (int)n2, (int)n3)).biomeName;
    }

    @Override
    public String S(int n, int n2, int n3) {
        return this.fj.getBiomeGenForCoords((BlockPos)C03532_aQH.av((int)n, (int)n2, (int)n3)).biomeName;
    }

    @Override
    public void r(long l) {
        this.fj.getWorldInfo().setWorldTime(l);
    }

    @Override
    public long and() {
        return this.fj.getWorldTime();
    }

    @Override
    public void be(int n, int n2) {
        Chunk chunk = this.fj.getChunkProvider().provideChunk(n, n2);
        C02039_O.a(chunk);
    }

    @Override
    public C02374_UQ q(UUID uUID) {
        EntityPlayer entityPlayer = this.fj.getPlayerEntityByUUID(uUID);
        return entityPlayer == null ? null : entityPlayer.getBadlionEntity();
    }

    @Override
    public C02541_XY k(C02554_Xl c02554_Xl) {
        return new C03530_aQF(this.fj.getBlockState(C03532_aQH.av(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ())));
    }

    @Override
    public C02378_UU l(C02554_Xl c02554_Xl) {
        return new C03470_aOz(this.fj.getTileEntity(C03532_aQH.av(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ())));
    }

    @Override
    public List<C02367_UJ> e(double d2, double d3, double d4, double d5, double d6, double d7) {
        List<Entity> list = this.fj.getEntitiesWithinAABB(Entity.class, AxisAlignedBB.fromBounds(d2, d3, d4, d5, d6, d7));
        return Lists.transform(list, cXE);
    }

    @Override
    public boolean isClient() {
        return !this.fj.isRemote;
    }

    @Override
    public double ane() {
        return this.fj.getWorldInfo().getSpawnX();
    }

    @Override
    public double anf() {
        return this.fj.getWorldInfo().getSpawnY();
    }

    @Override
    public double ang() {
        return this.fj.getWorldInfo().getSpawnZ();
    }

    @Override
    public List<C02374_UQ> anh() {
        return Lists.transform(this.fj.playerEntities, cXE);
    }

    @Override
    public List<C02367_UJ> getEntities() {
        return Lists.transform(this.fj.loadedEntityList, cXE);
    }

    @Override
    public C02367_UJ ea(int n) {
        Entity entity = this.fj.getEntityByID(n);
        return entity == null ? null : entity.getBadlionEntity();
    }

    public World bJO() {
        return this.fj;
    }

    @Override
    public C02603_Yh m(C02554_Xl c02554_Xl) {
        return new C03539_aQO(this.fj.getChunkFromBlockCoords(C03532_aQH.av(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ())));
    }

    @Override
    public void a(C03456_aOl c03456_aOl, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.a(c03456_aOl, d2, d3, d4, d5, d6, d7, false);
    }

    @Override
    public void a(C03456_aOl c03456_aOl, double d2, double d3, double d4, double d5, double d6, double d7, boolean bl) {
        if (c03456_aOl == C03456_aOl.POPCORN) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C06051_v(this.fj, d2, d3, d4, d6));
        } else if (c03456_aOl == C03456_aOl.SALT) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C06157_x(this.fj, d2, d3, d4, d5, d6, d7));
        } else if (c03456_aOl == C03456_aOl.END_ROD) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new C05998_u(this.fj, d2, d3, d4, d5, d6, d7));
        } else {
            EnumParticleTypes enumParticleTypes = EffectRenderer.getParticle(c03456_aOl);
            if (enumParticleTypes != null) {
                this.fj.spawnParticle(enumParticleTypes, bl, d2, d3, d4, d5, d6, d7, new int[0]);
            }
        }
    }

    @Override
    public C02367_UJ z(float f2, float f3, float f4) {
        EntityPig entityPig = new EntityPig(this.fj);
        entityPig.setPosition(f2, f3, f4);
        entityPig.setNoAI(true);
        this.fj.spawnEntityInWorld(entityPig);
        return new C03462_aOr(entityPig);
    }

    @Override
    public void m(C02367_UJ c02367_UJ) {
        Entity entity = ((C03462_aOr)c02367_UJ).bJf();
        this.fj.removeEntity(entity);
    }

    @Override
    public C02374_UQ eU(String string) {
        for (EntityPlayer entityPlayer : this.fj.playerEntities) {
            if (!entityPlayer.getName().equals(string)) continue;
            return entityPlayer.getBadlionEntity();
        }
        return null;
    }

    @Override
    public C02537_XU anj() {
        return C02537_XU.fromMinecraftId(this.fj.provider.getDimensionId());
    }

    @Override
    public C02566_Xx a(C02367_UJ c02367_UJ, Vector3dc vector3dc, Vector3dc vector3dc2, int n, boolean bl) {
        Vector3d vector3d = vector3dc.add(vector3dc2.x() * (double)n, vector3dc2.y() * (double)n, vector3dc2.z() * (double)n, new Vector3d());
        return new C03525_aQA(this.fj.rayTraceBlocks(new Vec3(vector3dc.x(), vector3dc.y(), vector3dc.z()), new Vec3(vector3d.x(), vector3d.y(), vector3d.z()), bl, false, true, n));
    }

    @Override
    public C02566_Xx a(Vector3dc vector3dc, Vector3dc vector3dc2) {
        return new C03525_aQA(this.fj.rayTraceBlocks(new Vec3(vector3dc.x(), vector3dc.y(), vector3dc.z()), new Vec3(vector3dc2.x(), vector3dc2.y(), vector3dc2.z())));
    }

    @Override
    public C04740_avN.N06029_a a(C02554_Xl c02554_Xl, boolean bl, boolean bl2, boolean bl3, int n) {
        BlockPos blockPos = new BlockPos(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        BlockPos blockPos2 = new BlockPos(c02554_Xl.getX(), c02554_Xl.getY() - 1, c02554_Xl.getZ());
        WorldClient worldClient = Minecraft.getMinecraft().theWorld;
        Chunk chunk = worldClient.getChunkFromBlockCoords(blockPos);
        IBlockState iBlockState = chunk.getBlockState(blockPos);
        IBlockState iBlockState2 = chunk.getBlockState(blockPos2);
        BiomeGenBase biomeGenBase = this.fj.getBiomeGenForCoords(blockPos);
        if (bl3 && (biomeGenBase.getSpawningChance() <= 0.0f || biomeGenBase.getSpawnableList(EnumCreatureType.MONSTER).isEmpty())) {
            return C04740_avN.N06029_a.NONE;
        }
        if (!bl && iBlockState.getBlock().getMaterial().isLiquid()) {
            return C04740_avN.N06029_a.NONE;
        }
        if (!iBlockState.getBlock().canPlaceBlockOnSide(worldClient, blockPos, EnumFacing.UP)) {
            return C04740_avN.N06029_a.NONE;
        }
        if (!iBlockState2.getBlock().isFullBlock()) {
            return C04740_avN.N06029_a.NONE;
        }
        if (cXD.contains(iBlockState2.getBlock().getMaterial())) {
            return C04740_avN.N06029_a.NONE;
        }
        if (chunk.getLightFor(EnumSkyBlock.BLOCK, blockPos) > n) {
            return C04740_avN.N06029_a.NONE;
        }
        if (chunk.getLightFor(EnumSkyBlock.SKY, blockPos) > n) {
            if (!bl2) {
                return C04740_avN.N06029_a.NONE;
            }
            return C04740_avN.N06029_a.SKY_LIGHT;
        }
        return C04740_avN.N06029_a.BLOCK_LIGHT;
    }

    @Override
    public C02540_XX c(C02442_Vf c02442_Vf) {
        return null;
    }

    @Override
    public int eo() {
        return 0;
    }

    @Override
    public int ank() {
        return 0;
    }

    @Override
    public C02553_Xk anl() {
        return null;
    }

    @Override
    public float cB(float f2) {
        return this.fj.getSunBrightness(f2);
    }

    @Override
    public int anm() {
        return this.fj.getLastLightningBolt();
    }

    @Override
    public float cC(float f2) {
        return this.fj.getRainStrength(f2);
    }

    @Override
    public float cD(float f2) {
        return this.fj.getThunderStrength(f2);
    }

    @Override
    public Path ann() {
        IntegratedServer integratedServer = Minecraft.getMinecraft().getIntegratedServer();
        if (integratedServer == null) {
            return Paths.get("", new String[0]).toAbsolutePath();
        }
        return new File(integratedServer.getFolderName()).toPath();
    }

    @Override
    public /* synthetic */ Object ani() {
        return this.bJO();
    }
}

