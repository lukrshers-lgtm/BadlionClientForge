/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.zip.DataFormatException;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04856_axX;
import net.badlion.a.C04857_axY;

public class C04854_axV
extends C04853_axU {
    private DataInputStream cnq;
    private C04856_axX cnr;
    private C04857_axY cns;

    public C04854_axV(String string) {
        super(string);
    }

    @Override
    public Collection<C04852_axT> bmB() {
        if (!this.data.startsWith("BLCWP:") || !this.data.endsWith(";")) {
            throw new IOException();
        }
        byte[] byArray = Base64.getDecoder().decode(this.data.substring(6, this.data.length() - 1));
        this.cnq = new DataInputStream(new ByteArrayInputStream(byArray));
        int n = this.readUnsignedByte();
        if (n > 0) {
            throw new IOException();
        }
        this.cnr = new C04856_axX(this);
        try {
            this.cns = new C04857_axY(this);
        }
        catch (DataFormatException dataFormatException) {
            throw new IOException();
        }
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>();
        long l = this.bmF();
        for (long i = 0L; i < l; ++i) {
            arrayList.add(C04852_axT.c(this, n));
        }
        return arrayList;
    }

    public String readString() {
        return this.cns.readString();
    }

    public boolean bmC() {
        return this.cnr.read();
    }

    public int bmD() {
        boolean bl = this.bmC();
        if (!bl) {
            return this.readByte();
        }
        boolean bl2 = this.bmC();
        if (!bl2) {
            return this.readShort();
        }
        return this.readInt();
    }

    private short readShort() {
        return this.cnq.readShort();
    }

    public int readInt() {
        return this.cnq.readInt();
    }

    public float readFloat() {
        return this.cnq.readFloat();
    }

    public float bmE() {
        return (float)this.cnq.readShort() / 4.0f;
    }

    public byte readByte() {
        return this.cnq.readByte();
    }

    public long bmF() {
        boolean bl = this.bmC();
        if (!bl) {
            return this.readUnsignedByte();
        }
        boolean bl2 = this.bmC();
        if (!bl2) {
            return this.readUnsignedShort();
        }
        return this.readUnsignedInt();
    }

    private int readUnsignedShort() {
        return this.cnq.readShort() - Short.MIN_VALUE;
    }

    public long readUnsignedInt() {
        return this.cnq.readInt() - Integer.MIN_VALUE;
    }

    public int readUnsignedByte() {
        return this.cnq.readByte() - -128;
    }

    public C02797_aCO bmG() {
        C02797_aCO c02797_aCO = new C02797_aCO();
        boolean bl = this.bmC();
        c02797_aCO.setEnabled(bl);
        if (!bl) {
            return c02797_aCO;
        }
        C02797_aCO.N03726_a n03726_a = C02797_aCO.N03726_a.values()[(int)this.bmF()];
        c02797_aCO.d(n03726_a);
        switch (n03726_a) {
            case BREATHING: {
                c02797_aCO.Ay().setRed(this.readByte());
                c02797_aCO.Ay().setGreen(this.readByte());
                c02797_aCO.Ay().setBlue(this.readByte());
                c02797_aCO.dK(this.bmH());
                return c02797_aCO;
            }
            case RAINBOW: 
            case CHROMA: {
                c02797_aCO.Ay().setAlpha(this.readByte());
                c02797_aCO.dK(this.bmH());
                return c02797_aCO;
            }
            case STATIC: {
                c02797_aCO.Ay().setRed(this.readByte());
                c02797_aCO.Ay().setGreen(this.readByte());
                c02797_aCO.Ay().setBlue(this.readByte());
                c02797_aCO.Ay().setAlpha(this.readByte());
                return c02797_aCO;
            }
            case GRADIENT: {
                c02797_aCO.Ay().setRed(this.readByte());
                c02797_aCO.Ay().setGreen(this.readByte());
                c02797_aCO.Ay().setBlue(this.readByte());
                c02797_aCO.Ay().setAlpha(this.readByte());
                c02797_aCO.dK(this.bmH());
                c02797_aCO.bqX().setRed(this.readByte());
                c02797_aCO.bqX().setGreen(this.readByte());
                c02797_aCO.bqX().setBlue(this.readByte());
                c02797_aCO.a(C02797_aCO.N03728_c.values()[(int)this.bmF()]);
                c02797_aCO.bqZ().setValue(this.bmC());
                return c02797_aCO;
            }
        }
        throw new IllegalStateException("Missing color mode decoding!");
    }

    public float bmH() {
        return (float)this.readUnsignedByte() / 255.0f;
    }

    public byte[] hv(int n) {
        byte[] byArray = new byte[n];
        this.cnq.read(byArray);
        return byArray;
    }
}

