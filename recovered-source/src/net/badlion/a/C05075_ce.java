/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import net.badlion.a.C02378_UU;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03470_aOz;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04797_awR;
import net.badlion.a.C05076_cf;
import net.badlion.a.C05129_df;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.IChunkProvider;
import org.apache.logging.log4j.LogManager;

public class C05075_ce
extends WorldClient
implements C04796_awQ {
    private static final WorldSettings gN = new WorldSettings(0L, WorldSettings.GameType.CREATIVE, false, false, WorldType.FLAT);
    private C04786_awG gO;
    private final C02525_XI gP = new C02525_XI();
    private boolean gQ = false;
    private C04797_awR gR = C04797_awR.ALL;
    private int gS = 0;

    public C05075_ce(C04786_awG c04786_awG) {
        super(null, gN, 0, EnumDifficulty.PEACEFUL, Minecraft.getMinecraft().mcProfiler);
        this.gO = c04786_awG;
        for (C02378_UU c02378_UU : c04786_awG.bkO()) {
            this.a(c02378_UU);
        }
    }

    private static C02525_XI eg() {
        return C05129_df.gf().kZ;
    }

    @Override
    public IBlockState getBlockState(BlockPos blockPos) {
        if (!this.gR.shouldUseLayer(this, blockPos.getY())) {
            return Blocks.air.getDefaultState();
        }
        C02525_XI c02525_XI = C05075_ce.eg();
        c02525_XI.Q(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        return ((C03530_aQF)this.gO.k(c02525_XI)).bJM();
    }

    @Override
    public boolean setBlockState(BlockPos blockPos, IBlockState iBlockState, int n) {
        C02525_XI c02525_XI = C05075_ce.eg();
        c02525_XI.Q(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        return this.gO.a((C02554_Xl)c02525_XI, new C03530_aQF(iBlockState));
    }

    @Override
    public TileEntity getTileEntity(BlockPos blockPos) {
        if (!this.gR.shouldUseLayer(this, blockPos.getY())) {
            return null;
        }
        C02525_XI c02525_XI = C05075_ce.eg();
        c02525_XI.Q(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        C02378_UU c02378_UU = this.gO.l(c02525_XI);
        if (c02378_UU == null) {
            return null;
        }
        return ((C03470_aOz)c02378_UU).bJh();
    }

    @Override
    public void setTileEntity(BlockPos blockPos, TileEntity tileEntity) {
        C02525_XI c02525_XI = C05075_ce.eg();
        c02525_XI.Q(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        this.gO.a((C02554_Xl)c02525_XI, new C03470_aOz(tileEntity));
    }

    @Override
    public void removeTileEntity(BlockPos blockPos) {
        C02525_XI c02525_XI = C05075_ce.eg();
        c02525_XI.Q(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        this.gO.J(c02525_XI);
    }

    @Override
    public int getLightFromNeighborsFor(EnumSkyBlock enumSkyBlock, int n, int n2, int n3) {
        return 15;
    }

    @Override
    public int getLightFromNeighborsFor(EnumSkyBlock enumSkyBlock, BlockPos blockPos) {
        return 15;
    }

    @Override
    public float getLightBrightness(BlockPos blockPos) {
        return 1.0f;
    }

    @Override
    public boolean isBlockNormalCube(BlockPos blockPos, boolean bl) {
        return this.getBlockState(blockPos).getBlock().isBlockNormalCube();
    }

    @Override
    public void calculateInitialSkylight() {
    }

    @Override
    protected void calculateInitialWeather() {
    }

    @Override
    public void setSpawnPoint(BlockPos blockPos) {
    }

    @Override
    protected int getRenderDistanceChunks() {
        return 0;
    }

    @Override
    public boolean isAirBlock(BlockPos blockPos) {
        IBlockState iBlockState = this.getBlockState(blockPos);
        return iBlockState.getBlock().getMaterial() == Material.air;
    }

    @Override
    public BiomeGenBase getBiomeGenForCoords(BlockPos blockPos) {
        return BiomeGenBase.jungle;
    }

    @Override
    public int getHeight() {
        return this.gO.getHeight();
    }

    @Override
    protected IChunkProvider createChunkProvider() {
        this.chunkProvider = new C05076_cf(this);
        return this.chunkProvider;
    }

    @Override
    public Entity getEntityByID(int n) {
        return null;
    }

    @Override
    public void a(C04786_awG c04786_awG) {
        this.gO = c04786_awG;
    }

    @Override
    public C04786_awG eh() {
        return this.gO;
    }

    @Override
    public boolean ei() {
        return this.gQ;
    }

    @Override
    public C04797_awR ej() {
        return this.gR;
    }

    @Override
    public void a(C04797_awR c04797_awR) {
        this.gR = c04797_awR;
    }

    @Override
    public void a(C02378_UU c02378_UU) {
        TileEntity tileEntity = ((C03470_aOz)c02378_UU).bJh();
        tileEntity.setWorldObj(this);
        tileEntity.getBlockType();
        try {
            tileEntity.invalidate();
            tileEntity.validate();
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("TileEntity validation for " + tileEntity.getClass() + " failed!", (Throwable)exception);
        }
    }

    @Override
    public boolean ek() {
        this.gQ = !this.gQ;
        return this.gQ;
    }

    @Override
    public int el() {
        return this.gS;
    }

    @Override
    public void H(int n) {
        this.gS = n;
    }

    @Override
    public C02525_XI em() {
        return this.gP;
    }

    public boolean I(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        return n >= 0 && n2 >= 0 && n3 >= 0 && n < this.eh().getWidth() && n2 < this.getHeight() && n3 < this.eh().getLength();
    }
}

