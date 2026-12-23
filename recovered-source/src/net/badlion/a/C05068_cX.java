/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.badlion.a.C05069_cY;
import net.badlion.a.C05070_cZ;
import net.badlion.a.C05124_da;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;

public class C05068_cX {
    public static BlockPos J(BlockPos blockPos) {
        if (blockPos instanceof BlockPos.MutableBlockPos) {
            return new BlockPos(blockPos);
        }
        return blockPos;
    }

    public static BlockPos.MutableBlockPos a(BlockPos.MutableBlockPos mutableBlockPos, int n, int n2, int n3) {
        return mutableBlockPos.set(mutableBlockPos.getX() + n, mutableBlockPos.getY() + n2, mutableBlockPos.getZ() + n3);
    }

    public static BlockPos.MutableBlockPos a(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX(), mutableBlockPos.getY() + 1, mutableBlockPos.getZ());
    }

    public static BlockPos.MutableBlockPos b(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX(), mutableBlockPos.getY() - 1, mutableBlockPos.getZ());
    }

    public static BlockPos.MutableBlockPos c(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX(), mutableBlockPos.getY(), mutableBlockPos.getZ() - 1);
    }

    public static BlockPos.MutableBlockPos d(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX(), mutableBlockPos.getY(), mutableBlockPos.getZ() + 1);
    }

    public static BlockPos.MutableBlockPos e(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX() - 1, mutableBlockPos.getY(), mutableBlockPos.getZ());
    }

    public static BlockPos.MutableBlockPos f(BlockPos.MutableBlockPos mutableBlockPos) {
        return mutableBlockPos.set(mutableBlockPos.getX() + 1, mutableBlockPos.getY(), mutableBlockPos.getZ());
    }

    public static Iterator<BlockPos.MutableBlockPos> e(int n, int n2, int n3, int n4, int n5, int n6) {
        int n7 = Math.min(n, n4);
        int n8 = Math.min(n2, n5);
        int n9 = Math.min(n3, n6);
        int n10 = Math.max(n, n4);
        int n11 = Math.max(n2, n5);
        int n12 = Math.max(n3, n6);
        return new C05069_cY(n7, n8, n9, n10, n11, n12);
    }

    public static Iterator<BlockPos.MutableBlockPos> c(BlockPos blockPos, BlockPos blockPos2) {
        return C05068_cX.e(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
    }

    public static void a(List<TileEntity> list, List<TileEntity> list2, List<TileEntity> list3) {
        int n;
        int n2;
        LinkedHashMap<BlockPos, Integer> linkedHashMap = new LinkedHashMap<BlockPos, Integer>(list.size());
        LinkedHashMap<BlockPos, Integer> linkedHashMap2 = new LinkedHashMap<BlockPos, Integer>(list2.size());
        LinkedHashMap<BlockPos, Integer> linkedHashMap3 = new LinkedHashMap<BlockPos, Integer>(list3.size());
        ArrayList arrayList = Lists.newArrayList();
        ArrayList arrayList2 = Lists.newArrayList();
        for (n2 = 0; n2 < list.size(); ++n2) {
            linkedHashMap.put(list.get(n2).getPos(), n2);
        }
        for (n2 = 0; n2 < list2.size(); ++n2) {
            linkedHashMap2.put(list2.get(n2).getPos(), n2);
        }
        for (n2 = 0; n2 < list3.size(); ++n2) {
            linkedHashMap3.put(list3.get(n2).getPos(), n2);
        }
        for (BlockPos blockPos : linkedHashMap.keySet()) {
            Integer n3;
            Integer n4 = (Integer)linkedHashMap2.remove(blockPos);
            if (n4 != null) {
                arrayList.add(n4);
            }
            if ((n3 = (Integer)linkedHashMap3.remove(blockPos)) == null) continue;
            arrayList2.add(n3);
        }
        Collections.sort(arrayList, new C05070_cZ());
        Collections.sort(arrayList2, new C05124_da());
        for (n = arrayList.size() - 1; n > -1; --n) {
            list2.remove((Integer)arrayList.get(n));
        }
        for (n = arrayList2.size() - 1; n > -1; --n) {
            list3.remove((Integer)arrayList2.get(n));
        }
        list.clear();
    }
}

