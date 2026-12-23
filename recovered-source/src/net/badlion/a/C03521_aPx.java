/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.InputStream;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02424_VN;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03470_aOz;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C03523_aPz;
import net.badlion.a.C03532_aQH;
import net.badlion.clientcommon.util.C07038_cm;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.tileentity.TileEntity;

public class C03521_aPx
implements C02424_VN {
    @Override
    public C02425_VO f(InputStream inputStream) {
        return new C03522_aPy(CompressedStreamTools.readCompressed(inputStream));
    }

    @Override
    public C02425_VO l(File file) {
        return new C03522_aPy(CompressedStreamTools.read(file));
    }

    @Override
    public C02425_VO adx() {
        return new C03522_aPy(new NBTTagCompound());
    }

    @Override
    public C02426_VP ady() {
        return new C03523_aPz(new NBTTagList());
    }

    @Override
    public C02378_UU f(C02425_VO c02425_VO) {
        TileEntity tileEntity = TileEntity.createAndLoadEntity(((C03522_aPy)c02425_VO).bJq());
        return tileEntity == null ? null : new C03470_aOz(tileEntity);
    }

    @Override
    public C02425_VO b(C02378_UU c02378_UU) {
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        ((C03470_aOz)c02378_UU).bJh().writeToNBT(nBTTagCompound);
        return new C03522_aPy(nBTTagCompound);
    }

    @Override
    public C02367_UJ a(C02425_VO c02425_VO, C02599_Yd c02599_Yd) {
        Entity entity = EntityList.createEntityFromNBT(((C03522_aPy)c02425_VO).bJq(), ((C03532_aQH)c02599_Yd).bJO());
        return entity == null ? null : entity.getBadlionEntity();
    }

    @Override
    public C02425_VO j(C02367_UJ c02367_UJ) {
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        if (((C03462_aOr)c02367_UJ).bJf().writeToNBTOptional(nBTTagCompound)) {
            return new C03522_aPy(nBTTagCompound);
        }
        return null;
    }

    @Override
    public C02444_Vh[] a(C02426_VP c02426_VP, int n) {
        Preconditions.checkArgument((n > 0 ? 1 : 0) != 0, (Object)"Slot count must be at least 1.");
        throw new IllegalStateException("readInventoryFromCompound() is not yet implemented in 1.8.9.");
    }

    @Override
    public String x(Object object) {
        if (object == null) {
            return null;
        }
        if (object instanceof NBTTagString) {
            String string = ((NBTTagString)object).getString();
            String string2 = C07038_cm.mH(string);
            if (string2 != null) {
                return string2;
            }
            return string;
        }
        if (object instanceof NBTTagByte) {
            return Byte.toString(((NBTTagByte)object).getByte());
        }
        if (object instanceof NBTTagShort) {
            return Short.toString(((NBTTagShort)object).getShort());
        }
        if (object instanceof NBTTagInt) {
            return Integer.toString(((NBTTagInt)object).getInt());
        }
        if (object instanceof NBTTagLong) {
            return Long.toString(((NBTTagLong)object).getLong());
        }
        if (object instanceof NBTTagFloat) {
            return Float.toString(((NBTTagFloat)object).getFloat());
        }
        if (object instanceof NBTTagDouble) {
            return Double.toString(((NBTTagDouble)object).getDouble());
        }
        return object.toString();
    }
}

