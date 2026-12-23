/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Rotations;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01880_L {
    private static final Logger LOGGER = LogManager.getLogger(C01880_L.class);
    private static final Map<Integer, Object> dw = new HashMap<Integer, Object>();
    private static final int BYTE = 0;
    private static final int SHORT = 1;
    private static final int INT = 2;
    private static final int FLOAT = 3;
    private static final int STRING = 4;
    private static final int dz = 5;
    private static final int dA = 6;
    private static final int dB = 7;

    public static void x(Entity entity) {
        List<DataWatcher.WatchableObject> list = entity.getDataWatcher().getAllWatched();
        if (list == null) {
            return;
        }
        for (DataWatcher.WatchableObject watchableObject : list) {
            Object object = watchableObject.getObject();
            int n = object instanceof Byte ? 0 : (object instanceof Short ? 1 : (object instanceof Integer ? 2 : (object instanceof Float ? 3 : (object instanceof String ? 4 : (object instanceof ItemStack ? 5 : (object instanceof BlockPos ? 6 : (object instanceof Rotations ? 7 : -1)))))));
            int n2 = watchableObject.getObjectType();
            if (n == -1 || n2 == n) continue;
            LOGGER.warn("Caught invalid entity data for " + entity.getClass().getSimpleName() + ": " + watchableObject.getDataValueId() + " -> " + n2 + " != " + n);
            entity.getDataWatcher().updateObject(watchableObject.getDataValueId(), dw.get(n2));
        }
    }

    static {
        dw.put(0, (byte)0);
        dw.put(1, (short)0);
        dw.put(2, 0);
        dw.put(3, Float.valueOf(0.0f));
        dw.put(4, "");
        dw.put(5, new ItemStack(Blocks.air));
        dw.put(6, new BlockPos(0, 0, 0));
        dw.put(7, new Rotations(0.0f, 0.0f, 0.0f));
    }
}

