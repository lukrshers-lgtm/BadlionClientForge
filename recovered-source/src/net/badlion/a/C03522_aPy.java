/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutput;
import java.util.Set;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03523_aPz;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class C03522_aPy
implements C02425_VO {
    private final NBTTagCompound cVE;

    public C03522_aPy(NBTTagCompound nBTTagCompound) {
        this.cVE = nBTTagCompound;
    }

    @Override
    public boolean ej(String string) {
        return this.cVE.hasKey(string);
    }

    @Override
    public byte getByte(String string) {
        return this.cVE.getByte(string);
    }

    @Override
    public double getDouble(String string) {
        return this.cVE.getDouble(string);
    }

    @Override
    public String getString(String string) {
        return this.cVE.getString(string);
    }

    @Override
    public byte[] getByteArray(String string) {
        return this.cVE.getByteArray(string);
    }

    @Override
    public short getShort(String string) {
        return this.cVE.getShort(string);
    }

    @Override
    public int ek(String string) {
        return this.cVE.getInteger(string);
    }

    @Override
    public long getLong(String string) {
        return this.cVE.getLong(string);
    }

    @Override
    public int[] el(String string) {
        return new int[0];
    }

    @Override
    public C02426_VP n(String string, int n) {
        return new C03523_aPz(this.cVE.getTagList(string, n));
    }

    @Override
    public C02426_VP em(String string) {
        if (this.cVE.getTagId(string) != 9) {
            return null;
        }
        return new C03523_aPz((NBTTagList)this.cVE.getTag(string));
    }

    @Override
    public Object get(String string) {
        return this.cVE.getTag(string);
    }

    @Override
    public C02425_VO en(String string) {
        return new C03522_aPy(this.cVE.getCompoundTag(string));
    }

    @Override
    public void setString(String string, String string2) {
        this.cVE.setString(string, string2);
    }

    @Override
    public void setByteArray(String string, byte[] byArray) {
        this.cVE.setByteArray(string, byArray);
    }

    @Override
    public void setShort(String string, short s) {
        this.cVE.setShort(string, s);
    }

    @Override
    public void o(String string, int n) {
        this.cVE.setInteger(string, n);
    }

    @Override
    public void b(String string, int[] nArray) {
    }

    @Override
    public void a(String string, C02425_VO c02425_VO) {
        this.cVE.setTag(string, ((C03522_aPy)c02425_VO).cVE);
    }

    @Override
    public void a(String string, C02426_VP c02426_VP) {
        this.cVE.setTag(string, ((C03523_aPz)c02426_VP).bJr());
    }

    @Override
    public void eo(String string) {
        this.cVE.removeTag(string);
    }

    @Override
    public Set<String> adz() {
        return this.cVE.getKeySet();
    }

    @Override
    public void a(String string, DataOutput dataOutput) {
        NBTTagCompound.writeEntry(string, this.cVE, dataOutput);
    }

    public NBTTagCompound bJq() {
        return this.cVE;
    }

    @Override
    public boolean m(String string, int n) {
        return this.cVE.hasKey(string, n);
    }

    @Override
    public String toString() {
        return this.cVE.toString();
    }

    public boolean equals(Object object) {
        return object instanceof C03522_aPy && ((C03522_aPy)object).cVE.equals(this.cVE);
    }

    public int hashCode() {
        return this.cVE.hashCode();
    }

    @Override
    public C02425_VO adA() {
        return new C03522_aPy((NBTTagCompound)this.cVE.copy());
    }
}

