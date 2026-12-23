/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import net.badlion.a.C04743_avQ;
import net.badlion.a.C04744_avR;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLilyPad;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.EmptyChunk;

public class C02039_O {
    public static void a(Chunk chunk) {
        int n;
        int n2;
        if (chunk instanceof EmptyChunk || C02039_O.a(chunk.getWorld(), chunk.xPosition + 1, chunk.zPosition) || C02039_O.a(chunk.getWorld(), chunk.xPosition - 1, chunk.zPosition) || C02039_O.a(chunk.getWorld(), chunk.xPosition, chunk.zPosition + 1) || C02039_O.a(chunk.getWorld(), chunk.xPosition, chunk.zPosition - 1) || C02039_O.a(chunk.getWorld(), chunk.xPosition - 1, chunk.zPosition + 1) || C02039_O.a(chunk.getWorld(), chunk.xPosition + 1, chunk.zPosition + 1) || C02039_O.a(chunk.getWorld(), chunk.xPosition + 1, chunk.zPosition - 1) || C02039_O.a(chunk.getWorld(), chunk.xPosition - 1, chunk.zPosition - 1)) {
            return;
        }
        int n3 = chunk.getTopFilledSegment();
        int[] nArray = new int[2304];
        float[] fArray = new float[256];
        Arrays.fill(fArray, 0.0f);
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        C04744_avR c04744_avR = C05125_db.getInstance().getWrapper().getActiveModProfile().getNewMiniMap();
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        if (entityPlayerSP != null && c04744_avR.r(entityPlayerSP.getBadlionEntity())) {
            n3 = (int)entityPlayerSP.posY;
        }
        for (n2 = 0; n2 < 16; ++n2) {
            n = 0;
            int n4 = 2;
            for (int i = 0; i < 16; ++i) {
                boolean bl = false;
                for (int j = n3 + 16; j > 0; --j) {
                    int n5;
                    Object object;
                    int n6;
                    int n7;
                    int n8;
                    int n9;
                    boolean bl2;
                    int n10;
                    boolean bl3;
                    boolean bl4;
                    Block block = chunk.getBlockState(n2, j - 1, i).getBlock();
                    if (bl || block == Blocks.air || block == Blocks.barrier || block == Blocks.torch) continue;
                    mutableBlockPos.set(n2, j - 1, i);
                    IBlockState iBlockState = chunk.getBlockState(mutableBlockPos);
                    float f2 = 0.7f;
                    int n11 = 0;
                    ArrayList<Integer> arrayList = new ArrayList<Integer>();
                    int n12 = 0;
                    int n13 = 0;
                    MapColor mapColor = block.getMapColor(iBlockState);
                    if (mapColor.colorValue == 0) continue;
                    boolean bl5 = bl4 = !c04744_avR.bjD().isTrue();
                    if (bl4 && block instanceof BlockLilyPad) {
                        mutableBlockPos.set(n2, j - 2, i);
                        IBlockState iBlockState2 = chunk.getBlockState(mutableBlockPos);
                        if (iBlockState2.getBlock() instanceof BlockLiquid) {
                            n13 = block.getMapColor(iBlockState).getMapColor(2);
                            --j;
                            iBlockState = iBlockState2;
                            block = iBlockState2.getBlock();
                        }
                    }
                    boolean bl6 = block instanceof BlockTallGrass || block instanceof BlockDoublePlant || block instanceof BlockFlower;
                    boolean bl7 = bl6 || block instanceof BlockGrass;
                    boolean bl8 = bl3 = block instanceof BlockLeaves || block instanceof BlockVine;
                    if (!bl4) {
                        if (n < j) {
                            if (n4 < 2) {
                                ++n4;
                            }
                        } else if (n > j) {
                            if (n4 > 0) {
                                --n4;
                            }
                        } else {
                            n4 = 1;
                        }
                        n10 = n4 == 2 ? 235 : (n4 == 1 ? 220 : 205);
                        bl2 = false;
                    } else {
                        mapColor = bl6 ? MapColor.grassColor : mapColor;
                        boolean bl9 = bl2 = mapColor == MapColor.waterColor;
                        if (!bl2) {
                            if (n < j) {
                                if (n4 < 2) {
                                    ++n4;
                                }
                            } else if (n > j) {
                                if (n4 > 0) {
                                    --n4;
                                }
                            } else {
                                n4 = 1;
                            }
                            n10 = n4 == 2 ? 235 : (n4 == 1 ? 220 : 205);
                            n9 = j - 1;
                            if (bl6) {
                                Block block2;
                                while (n9 > 0 && ((block2 = chunk.getBlock0(n2, --n9, i)) instanceof BlockTallGrass || block2 instanceof BlockDoublePlant || block2 instanceof BlockFlower)) {
                                }
                            }
                            int n14 = -1;
                            n8 = -1;
                            n7 = -1;
                            n6 = -1;
                            for (int k = n9 - 6; k < n9 + 6; ++k) {
                                object = C02039_O.a(chunk, n2, k, i - 1);
                                Block block3 = C02039_O.a(chunk, n2 + 1, k, i);
                                Block block4 = C02039_O.a(chunk, n2, k, i + 1);
                                Block block5 = C02039_O.a(chunk, n2 - 1, k, i);
                                if (!(object == Blocks.air || object == Blocks.barrier || object == Blocks.torch || object instanceof BlockTallGrass || object instanceof BlockDoublePlant || object instanceof BlockFlower)) {
                                    n14 = k;
                                }
                                if (!(block3 == Blocks.air || block3 == Blocks.barrier || block3 == Blocks.torch || block3 instanceof BlockTallGrass || block3 instanceof BlockDoublePlant || block3 instanceof BlockFlower)) {
                                    n8 = k;
                                }
                                if (!(block4 == Blocks.air || block4 == Blocks.barrier || block4 == Blocks.torch || block4 instanceof BlockTallGrass || block4 instanceof BlockDoublePlant || block4 instanceof BlockFlower)) {
                                    n7 = k;
                                }
                                if (block5 == Blocks.air || block5 == Blocks.barrier || block5 == Blocks.torch || block5 instanceof BlockTallGrass || block5 instanceof BlockDoublePlant || block5 instanceof BlockFlower) continue;
                                n6 = k;
                            }
                            if (n14 > n9) {
                                --n12;
                            }
                            if (n8 > n9) {
                                ++n12;
                            }
                            if (n7 > n9) {
                                ++n12;
                            }
                            if (n6 > n9) {
                                --n12;
                            }
                        } else {
                            double d2;
                            n9 = 0;
                            n4 = 1;
                            for (n5 = j - 2; n5 >= 0; --n5) {
                                mutableBlockPos.set(n2, n5, i);
                                IBlockState iBlockState3 = chunk.getBlockState(mutableBlockPos);
                                Block block6 = iBlockState3.getBlock();
                                if (!block6.getMaterial().isLiquid()) {
                                    n6 = block6.getMapColor(iBlockState3).getMapColor(2);
                                    arrayList.add(n6);
                                    break;
                                }
                                ++n9;
                            }
                            if ((d2 = (double)Math.min(c04744_avR.bjE().intValue(), n9) * 0.1 + 0.2) < 0.5) {
                                n4 = 2;
                            }
                            if (d2 > 0.9) {
                                n4 = 0;
                            }
                            n10 = Math.max(0, 255 - (int)(70.0 * d2));
                            f2 = c04744_avR.getWaterOpacity().floatValue();
                            n11 = 1;
                        }
                    }
                    n9 = (mapColor.colorValue >> 16 & 0xFF) * n10 / 255;
                    n5 = (mapColor.colorValue >> 8 & 0xFF) * n10 / 255;
                    n8 = (mapColor.colorValue & 0xFF) * n10 / 255;
                    n7 = n9 << 16 | n5 << 8 | n8;
                    if (bl4) {
                        if (block instanceof BlockLeaves || block instanceof BlockVine) {
                            arrayList.add(1260059);
                        } else {
                            arrayList.add(n7);
                        }
                        if (bl7) {
                            mutableBlockPos.set(chunk.xPosition * 16 + n2, j - 1, chunk.zPosition * 16 + i);
                            n6 = BiomeColorHelper.getGrassColorAtPos(chunk.getWorld(), mutableBlockPos);
                            arrayList.add(n6);
                        } else if (bl3) {
                            mutableBlockPos.set(chunk.xPosition * 16 + n2, j - 1, chunk.zPosition * 16 + i);
                            n6 = BiomeColorHelper.getFoliageColorAtPos(chunk.getWorld(), mutableBlockPos);
                            arrayList.add(n6);
                        } else if (bl2) {
                            mutableBlockPos.set(chunk.xPosition * 16 + n2, j - 1, chunk.zPosition * 16 + i);
                            n6 = BiomeColorHelper.getWaterColorAtPos(chunk.getWorld(), mutableBlockPos);
                            arrayList.add(n6);
                        }
                        if (block instanceof BlockFlower) {
                            BlockFlower blockFlower = (BlockFlower)block;
                            try {
                                C04743_avQ c04743_avQ = C04743_avQ.valueOf(iBlockState.getValue(blockFlower.getTypeProperty()).name().toUpperCase(Locale.ROOT));
                                n13 = c04743_avQ.getFlowerColor();
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                // empty catch block
                            }
                        }
                        if (block instanceof BlockDoublePlant) {
                            BlockDoublePlant blockDoublePlant = (BlockDoublePlant)block;
                            try {
                                mutableBlockPos.set(chunk.xPosition * 16 + n2, j - 1, chunk.zPosition * 16 + i);
                                BlockDoublePlant.EnumPlantType enumPlantType = blockDoublePlant.getVariant(chunk.getWorld(), mutableBlockPos);
                                object = C04743_avQ.valueOf(enumPlantType.name().toUpperCase(Locale.ROOT));
                                n13 = ((C04743_avQ)((Object)object)).getFlowerColor();
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                // empty catch block
                            }
                        }
                        if (bl7) {
                            n11 = 1;
                            f2 = 0.55f;
                        } else if (bl3) {
                            n11 = 1;
                            f2 = 0.75f;
                        } else if (bl2) {
                            n11 = 1;
                            f2 = c04744_avR.getWaterOpacity().floatValue();
                        }
                        n7 = C04744_avR.a(arrayList, f2, n11);
                    }
                    fArray[i * 16 + n2] = n12;
                    nArray[i * 3 * 48 + n2 * 3] = n7 |= 0xFF000000;
                    nArray[i * 3 * 48 + (n2 * 3 + 1)] = n7;
                    nArray[i * 3 * 48 + (n2 * 3 + 2)] = n7;
                    nArray[(i * 3 + 1) * 48 + n2 * 3] = n7;
                    nArray[(i * 3 + 1) * 48 + (n2 * 3 + 1)] = n13 == 0 ? n7 : n13;
                    nArray[(i * 3 + 1) * 48 + (n2 * 3 + 2)] = n7;
                    nArray[(i * 3 + 2) * 48 + n2 * 3] = n7;
                    nArray[(i * 3 + 2) * 48 + (n2 * 3 + 1)] = n7;
                    nArray[(i * 3 + 2) * 48 + (n2 * 3 + 2)] = n7;
                    bl = true;
                    n = j - 1;
                }
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            for (n = 0; n < 16; ++n) {
                float f3 = fArray[n * 16 + n2];
                if (f3 == 0.0f) {
                    float f4;
                    float f5 = 0.0f;
                    float f6 = 0.0f;
                    if (n2 > 0) {
                        f4 = fArray[n * 16 + n2 - 1] / 2.0f;
                        f5 = Math.max(f5, f4);
                        f6 = Math.min(f6, f4);
                    }
                    if (n > 0) {
                        f4 = fArray[(n - 1) * 16 + n2] / 2.0f;
                        f5 = Math.max(f5, f4);
                        f6 = Math.min(f6, f4);
                    }
                    if (n2 < 15) {
                        f4 = fArray[n * 16 + n2 + 1] / 2.0f;
                        f5 = Math.max(f5, f4);
                        f6 = Math.min(f6, f4);
                    }
                    if (n < 15) {
                        f4 = fArray[(n + 1) * 16 + n2] / 2.0f;
                        f5 = Math.max(f5, f4);
                        f6 = Math.min(f6, f4);
                    }
                    if (f6 == 0.0f && f5 != 0.0f || f6 != 0.0f && f5 == 0.0f) {
                        float f7 = f3 = f6 == 0.0f ? f5 : f6;
                    }
                }
                if (f3 == 0.0f) continue;
                for (int i = 0; i < 3; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        int n15 = (n * 3 + j) * 48 + n2 * 3 + i;
                        int n16 = nArray[n15];
                        n16 = f3 > 0.0f ? C04744_avR.m(n16, 1.0f - 0.05f * f3) : C04744_avR.n(n16, 1.0f - -0.05f * f3);
                        nArray[n15] = n16;
                    }
                }
            }
        }
        Wrapper.getInstance().getActiveModProfile().getNewMiniMap().e(nArray, chunk.xPosition, chunk.zPosition);
    }

    private static boolean a(World world, int n, int n2) {
        return world.getChunkProvider().provideChunk(n, n2) instanceof EmptyChunk;
    }

    private static Block a(Chunk chunk, int n, int n2, int n3) {
        if (n >= 0 && n3 >= 0 && n <= 15 && n3 <= 15) {
            return chunk.getBlock0(n, n2, n3);
        }
        World world = chunk.getWorld();
        n = chunk.xPosition * 16 + n;
        n3 = chunk.zPosition * 16 + n3;
        if (!world.getChunkProvider().chunkExists(n >> 16, n3 >> 16)) {
            return Blocks.air;
        }
        IBlockState iBlockState = world.getBlockState(n, n2, n3);
        return iBlockState.getBlock();
    }
}

