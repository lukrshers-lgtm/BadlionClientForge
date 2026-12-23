/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03522_aPy;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;

public class C03523_aPz
implements C02426_VP {
    private final NBTTagList cVF;

    public C03523_aPz(NBTTagList nBTTagList) {
        this.cVF = nBTTagList;
    }

    @Override
    public int adB() {
        return this.cVF.tagCount();
    }

    @Override
    public C02425_VO cY(int n) {
        return new C03522_aPy(this.cVF.getCompoundTagAt(n));
    }

    @Override
    public String cZ(int n) {
        return this.cVF.getStringTagAt(n);
    }

    @Override
    public Object da(int n) {
        NBTBase nBTBase = this.cVF.get(n);
        if (nBTBase.getId() == 10) {
            return new C03522_aPy((NBTTagCompound)nBTBase);
        }
        if (nBTBase.getId() == 9) {
            return new C03523_aPz((NBTTagList)nBTBase);
        }
        return null;
    }

    @Override
    public Object get(int n) {
        return this.cVF.get(n);
    }

    @Override
    public void g(C02425_VO c02425_VO) {
        this.cVF.appendTag(((C03522_aPy)c02425_VO).bJq());
    }

    @Override
    public void a(int n, C02425_VO c02425_VO) {
        if (n >= this.cVF.tagCount()) {
            this.cVF.appendTag(((C03522_aPy)c02425_VO).bJq());
        } else {
            this.cVF.set(n, ((C03522_aPy)c02425_VO).bJq());
        }
    }

    @Override
    public void f(int n, String string) {
        if (n >= this.cVF.tagCount()) {
            this.cVF.appendTag(new NBTTagString(string));
        } else {
            this.cVF.set(n, new NBTTagString(string));
        }
    }

    public NBTTagList bJr() {
        return this.cVF;
    }
}

