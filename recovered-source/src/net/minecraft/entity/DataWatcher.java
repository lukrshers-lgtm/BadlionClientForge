/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.ObjectUtils
 */
package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C05081_ck;
import net.badlion.clientcommon.util.C06981_bN;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Rotations;
import org.apache.commons.lang3.ObjectUtils;

public class DataWatcher {
    private final Entity owner;
    private boolean isBlank = true;
    private static final Map<Class<?>, Integer> dataTypes = Maps.newIdentityHashMap();
    private final WatchableObject[] watchedObjects = new WatchableObject[32];
    private boolean objectChanged;
    private int maxId;

    public DataWatcher(Entity entity) {
        this.owner = entity;
    }

    public <T> void addObject(int n, T t) {
        WatchableObject watchableObject;
        Integer n2 = dataTypes.get(t.getClass());
        if (n2 == null) {
            throw new IllegalArgumentException("Unknown data type: " + t.getClass());
        }
        if (n > 31) {
            throw new IllegalArgumentException("Data value id is too big with " + n + "! (Max is " + 31 + ")");
        }
        if (this.watchedObjects[n] != null) {
            throw new IllegalArgumentException("Duplicate id value for " + n + "!");
        }
        this.watchedObjects[n] = watchableObject = new WatchableObject(n2, n, t);
        this.maxId = Math.max(this.maxId, n);
        this.isBlank = false;
    }

    public void addObjectByDataType(int n, int n2) {
        WatchableObject watchableObject;
        this.watchedObjects[n] = watchableObject = new WatchableObject(n2, n, null);
        this.maxId = Math.max(this.maxId, n);
        this.isBlank = false;
    }

    public byte getWatchableObjectByte(int n) {
        return (Byte)this.getWatchedObject(n).getObject();
    }

    public short getWatchableObjectShort(int n) {
        return (Short)this.getWatchedObject(n).getObject();
    }

    public int getWatchableObjectInt(int n) {
        return (Integer)this.getWatchedObject(n).getObject();
    }

    public float getWatchableObjectFloat(int n) {
        return ((Float)this.getWatchedObject(n).getObject()).floatValue();
    }

    public String getWatchableObjectString(int n) {
        return (String)this.getWatchedObject(n).getObject();
    }

    public ItemStack getWatchableObjectItemStack(int n) {
        return (ItemStack)this.getWatchedObject(n).getObject();
    }

    public WatchableObject getWatchedObject(int n) {
        WatchableObject watchableObject;
        try {
            watchableObject = this.watchedObjects[n];
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Getting synched entity data");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Synched entity data");
            crashReportCategory.addCrashSection("Data ID", n);
            throw new ReportedException(crashReport);
        }
        return watchableObject;
    }

    public Rotations getWatchableObjectRotations(int n) {
        return (Rotations)this.getWatchedObject(n).getObject();
    }

    public <T> void updateObject(int n, T t) {
        WatchableObject watchableObject = this.getWatchedObject(n);
        if (ObjectUtils.notEqual(t, (Object)watchableObject.getObject())) {
            watchableObject.setObject(t);
            this.owner.onDataWatcherUpdate(n);
            watchableObject.setWatched(true);
            this.objectChanged = true;
        }
    }

    public void setObjectWatched(int n) {
        this.getWatchedObject((int)n).watched = true;
        this.objectChanged = true;
    }

    public boolean hasObjectChanged() {
        return this.objectChanged;
    }

    public static void writeWatchedListToPacketBuffer(List<WatchableObject> list, PacketBuffer packetBuffer) {
        if (list != null) {
            for (WatchableObject watchableObject : list) {
                DataWatcher.writeWatchableObjectToPacketBuffer(packetBuffer, watchableObject);
            }
        }
        packetBuffer.writeByte(127);
    }

    public List<WatchableObject> getChanged() {
        ArrayList arrayList = null;
        if (this.objectChanged) {
            for (WatchableObject watchableObject : this.watchedObjects) {
                if (watchableObject == null || !watchableObject.isWatched()) continue;
                watchableObject.setWatched(false);
                if (arrayList == null) {
                    arrayList = Lists.newArrayList();
                }
                arrayList.add(watchableObject);
            }
        }
        this.objectChanged = false;
        return arrayList;
    }

    public void writeTo(PacketBuffer packetBuffer) {
        for (WatchableObject watchableObject : this.watchedObjects) {
            if (watchableObject == null) continue;
            DataWatcher.writeWatchableObjectToPacketBuffer(packetBuffer, watchableObject);
        }
        packetBuffer.writeByte(127);
    }

    public List<WatchableObject> getAllWatched() {
        ArrayList<WatchableObject> arrayList = null;
        WatchableObject[] watchableObjectArray = this.watchedObjects;
        int n = this.maxId;
        for (int i = 0; i <= n; ++i) {
            WatchableObject watchableObject = watchableObjectArray[i];
            if (watchableObject == null) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<WatchableObject>();
            }
            arrayList.add(watchableObject);
        }
        return arrayList;
    }

    private static void writeWatchableObjectToPacketBuffer(PacketBuffer packetBuffer, WatchableObject watchableObject) {
        int n = (watchableObject.getObjectType() << 5 | watchableObject.getDataValueId() & 0x1F) & 0xFF;
        packetBuffer.writeByte(n);
        switch (watchableObject.getObjectType()) {
            case 0: {
                packetBuffer.writeByte(((Byte)watchableObject.getObject()).byteValue());
                break;
            }
            case 1: {
                packetBuffer.writeShort(((Short)watchableObject.getObject()).shortValue());
                break;
            }
            case 2: {
                packetBuffer.writeInt((Integer)watchableObject.getObject());
                break;
            }
            case 3: {
                packetBuffer.writeFloat(((Float)watchableObject.getObject()).floatValue());
                break;
            }
            case 4: {
                packetBuffer.writeString((String)watchableObject.getObject());
                break;
            }
            case 5: {
                ItemStack itemStack = (ItemStack)watchableObject.getObject();
                packetBuffer.writeItemStackToBuffer(itemStack);
                break;
            }
            case 6: {
                BlockPos blockPos = (BlockPos)watchableObject.getObject();
                packetBuffer.writeInt(blockPos.getX());
                packetBuffer.writeInt(blockPos.getY());
                packetBuffer.writeInt(blockPos.getZ());
                break;
            }
            case 7: {
                Rotations rotations = (Rotations)watchableObject.getObject();
                packetBuffer.writeFloat(rotations.getX());
                packetBuffer.writeFloat(rotations.getY());
                packetBuffer.writeFloat(rotations.getZ());
            }
        }
    }

    public static List<WatchableObject> readWatchedListFromPacketBuffer(PacketBuffer packetBuffer) {
        ArrayList arrayList = null;
        byte by = packetBuffer.readByte();
        while (by != 127) {
            if (arrayList == null) {
                arrayList = Lists.newArrayList();
            }
            int n = (by & 0xE0) >> 5;
            int n2 = by & 0x1F;
            C05081_ck c05081_ck = null;
            switch (n) {
                case 0: {
                    c05081_ck = C05081_ck.a(n, n2, packetBuffer.readByte());
                    break;
                }
                case 1: {
                    c05081_ck = C05081_ck.a(n, n2, packetBuffer.readShort());
                    break;
                }
                case 2: {
                    c05081_ck = C05081_ck.a(n, n2, packetBuffer.readInt());
                    break;
                }
                case 3: {
                    c05081_ck = C05081_ck.a(n, n2, Float.valueOf(packetBuffer.readFloat()));
                    break;
                }
                case 4: {
                    c05081_ck = C05081_ck.a(n, n2, packetBuffer.readStringFromBuffer(Short.MAX_VALUE));
                    break;
                }
                case 5: {
                    c05081_ck = C05081_ck.a(n, n2, packetBuffer.readItemStackFromBuffer());
                    break;
                }
                case 6: {
                    int n3 = packetBuffer.readInt();
                    int n4 = packetBuffer.readInt();
                    int n5 = packetBuffer.readInt();
                    c05081_ck = C05081_ck.a(n, n2, new BlockPos(n3, n4, n5));
                    break;
                }
                case 7: {
                    float f2 = packetBuffer.readFloat();
                    float f3 = packetBuffer.readFloat();
                    float f4 = packetBuffer.readFloat();
                    c05081_ck = C05081_ck.a(n, n2, new Rotations(f2, f3, f4));
                }
            }
            arrayList.add(c05081_ck);
            by = packetBuffer.readByte();
        }
        return arrayList;
    }

    public void updateWatchedObjectsFromList(List<WatchableObject> list) {
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            WatchableObject watchableObject = list.get(i);
            WatchableObject watchableObject2 = this.watchedObjects[watchableObject.getDataValueId()];
            if (watchableObject2 != null) {
                Object object = watchableObject.getObject();
                if (Objects.equals(object, watchableObject2.getObject())) {
                    C06981_bN.recycle(watchableObject);
                    this.owner.onDataWatcherUpdate(watchableObject.getDataValueId());
                    continue;
                }
                watchableObject2.setObject(object);
                this.owner.onDataWatcherUpdate(watchableObject.getDataValueId());
            }
            C06981_bN.recycle(watchableObject);
        }
        this.objectChanged = true;
    }

    public boolean getIsBlank() {
        return this.isBlank;
    }

    public void func_111144_e() {
        this.objectChanged = false;
    }

    static {
        dataTypes.put(Byte.class, 0);
        dataTypes.put(Short.class, 1);
        dataTypes.put(Integer.class, 2);
        dataTypes.put(Float.class, 3);
        dataTypes.put(String.class, 4);
        dataTypes.put(ItemStack.class, 5);
        dataTypes.put(BlockPos.class, 6);
        dataTypes.put(Rotations.class, 7);
    }

    public static class WatchableObject {
        protected int objectType;
        protected int dataValueId;
        protected Object watchedObject;
        protected boolean watched;

        public WatchableObject(int n, int n2, Object object) {
            this.dataValueId = n2;
            this.watchedObject = object;
            this.objectType = n;
            this.watched = true;
        }

        public int getDataValueId() {
            return this.dataValueId;
        }

        public void setObject(Object object) {
            this.watchedObject = object;
        }

        public Object getObject() {
            return this.watchedObject;
        }

        public int getObjectType() {
            return this.objectType;
        }

        public boolean isWatched() {
            return this.watched;
        }

        public void setWatched(boolean bl) {
            this.watched = bl;
        }
    }
}

