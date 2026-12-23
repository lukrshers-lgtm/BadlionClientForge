/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C05075_ce;
import net.badlion.a.C05077_cg;
import net.badlion.a.C05078_ch;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;

public class C05076_cf
extends ChunkProviderClient
implements IChunkProvider {
    private final C05075_ce gi;
    private final Chunk gT;
    private final Map<Long, C05078_ch> gU = new ConcurrentHashMap<Long, C05078_ch>();

    public C05076_cf(C05075_ce c05075_ce) {
        super(c05075_ce);
        this.gi = c05075_ce;
        this.gT = new C05077_cg(this, c05075_ce, 0, 0);
    }

    @Override
    public boolean chunkExists(int n, int n2) {
        return n >= 0 && n2 >= 0 && n < this.gi.eh().getWidth() && n2 < this.gi.eh().getLength();
    }

    @Override
    public Chunk provideChunk(int n, int n2) {
        if (!this.chunkExists(n, n2)) {
            return this.gT;
        }
        long l = ChunkCoordIntPair.chunkXZ2Int(n, n2);
        C05078_ch c05078_ch = this.gU.get(l);
        if (c05078_ch == null) {
            c05078_ch = new C05078_ch(this.gi, n, n2);
            this.gU.put(l, c05078_ch);
        }
        return c05078_ch;
    }

    @Override
    public Chunk provideChunk(BlockPos blockPos) {
        return this.provideChunk(blockPos.getX() >> 4, blockPos.getZ() >> 4);
    }

    @Override
    public void populate(IChunkProvider iChunkProvider, int n, int n2) {
    }

    @Override
    public boolean populateChunk(IChunkProvider iChunkProvider, Chunk chunk, int n, int n2) {
        return false;
    }

    @Override
    public boolean saveChunks(boolean bl, IProgressUpdate iProgressUpdate) {
        return true;
    }

    @Override
    public boolean unloadQueuedChunks() {
        return false;
    }

    @Override
    public boolean canSave() {
        return false;
    }

    @Override
    public String makeString() {
        return "SchematicChunkCache";
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType enumCreatureType, BlockPos blockPos) {
        return null;
    }

    @Override
    public BlockPos getStrongholdGen(World world, String string, BlockPos blockPos) {
        return null;
    }

    @Override
    public int getLoadedChunkCount() {
        return this.gi.eh().getWidth() * this.gi.eh().getLength();
    }

    @Override
    public void recreateStructures(Chunk chunk, int n, int n2) {
    }

    @Override
    public void saveExtraData() {
    }
}

