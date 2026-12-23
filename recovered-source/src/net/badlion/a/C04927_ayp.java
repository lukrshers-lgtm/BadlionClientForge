/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Base64;
import java.util.Collection;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04926_ayo;
import net.badlion.a.C04929_ayr;
import net.badlion.a.C04930_ays;
import net.badlion.a.C04931_ayt;

public class C04927_ayp
extends C04926_ayo {
    public static final int cnB = 0;
    private final ByteArrayOutputStream cnC = new ByteArrayOutputStream();
    private final DataOutputStream cnD = new DataOutputStream(this.cnC);
    private final C04930_ays cnE = new C04930_ays();
    private final C04929_ayr cnF = new C04929_ayr();

    public C04927_ayp(Collection<C04852_axT> collection) {
        super(collection);
    }

    @Override
    public String bmN() {
        Object object2;
        C04931_ayt.push("Encoding");
        C04931_ayt.comment("Data version");
        C04931_ayt.log("Byte(0)");
        C04931_ayt.hx(8);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(-128);
        C04931_ayt.push("Groups");
        C04931_ayt.comment("Group Count");
        this.ar(this.cnA.size());
        for (Object object2 : this.cnA) {
            ((C04852_axT)object2).a(this);
        }
        C04931_ayt.pop();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        object2 = new DataOutputStream(byteArrayOutputStream2);
        this.cnE.a((DataOutputStream)object2, this.cnF);
        this.cnF.b(dataOutputStream);
        dataOutputStream.write(byteArrayOutputStream2.toByteArray());
        dataOutputStream.write(this.cnC.toByteArray());
        C04931_ayt.pop();
        return this.f(byteArrayOutputStream.toByteArray());
    }

    private String f(byte[] byArray) {
        return "BLCWP:" + Base64.getEncoder().encodeToString(byArray) + ";";
    }

    public void writeString(String string) {
        C04931_ayt.push("String(\"" + string + "\")");
        this.cnE.a(string, this);
        C04931_ayt.pop();
    }

    public void gL(boolean bl) {
        this.cnF.gM(bl);
    }

    public void hw(int n) {
        C04931_ayt.push("IntMaybeByte(" + n + ")");
        C04931_ayt.comment("whether value is bigger than a byte");
        if (n > 127 || n < -128) {
            this.gL(true);
            C04931_ayt.comment("whether value is an int");
            if (n > Short.MAX_VALUE || n < Short.MIN_VALUE) {
                this.gL(true);
                this.writeInt(n);
            } else {
                this.gL(false);
                this.writeShort(n);
            }
        } else {
            this.gL(false);
            this.writeByte(n);
        }
        C04931_ayt.pop();
    }

    private void writeShort(int n) {
        C04931_ayt.log("Short(" + n + ")");
        C04931_ayt.hx(16);
        this.cnD.writeShort(n);
    }

    public void writeInt(int n) {
        C04931_ayt.log("Int(" + n + ")");
        C04931_ayt.hx(32);
        this.cnD.writeInt(n);
    }

    public void writeFloat(float f2) {
        C04931_ayt.log("Float(" + f2 + ")");
        C04931_ayt.hx(32);
        this.cnD.writeFloat(f2);
    }

    public void dE(float f2) {
        short s = (short)Math.round(f2 * 4.0f);
        C04931_ayt.log("FixedNumber(" + (double)s / 4.0 + ")");
        C04931_ayt.hx(16);
        this.cnD.writeShort(s);
    }

    public void writeByte(int n) {
        C04931_ayt.log("Byte(" + n + ")");
        C04931_ayt.hx(8);
        this.cnD.writeByte(n);
    }

    public void ar(long l) {
        C04931_ayt.push("UnsignedIntMaybeByte(" + l + ")");
        C04931_ayt.comment("whether value is bigger than a byte");
        if (l > 255L) {
            this.gL(true);
            C04931_ayt.comment("whether value is an int");
            if (l > 65535L) {
                this.gL(true);
                this.writeUnsignedInt(l);
            } else {
                this.gL(false);
                this.writeUnsignedShort((int)l);
            }
        } else {
            this.gL(false);
            this.writeUnsignedByte((int)l);
        }
        C04931_ayt.pop();
    }

    private void writeUnsignedShort(int n) {
        C04931_ayt.log("UnsignedShort(" + n + ")");
        int n2 = n + Short.MIN_VALUE;
        C04931_ayt.hx(32);
        this.cnD.writeShort(n2);
    }

    public void writeUnsignedInt(long l) {
        C04931_ayt.log("UnsignedInt(" + l + ")");
        int n = (int)(l + Integer.MIN_VALUE);
        C04931_ayt.hx(32);
        this.cnD.writeInt(n);
    }

    public void writeUnsignedByte(int n) {
        C04931_ayt.log("UnsignedByte(" + n + ")");
        int n2 = n + -128;
        C04931_ayt.hx(8);
        this.cnD.writeByte(n2);
    }

    public void J(C02797_aCO c02797_aCO) {
        C04931_ayt.push("Color");
        this.gL(c02797_aCO.isEnabled());
        if (!c02797_aCO.isEnabled()) {
            C04931_ayt.pop();
            return;
        }
        C04931_ayt.push("Enum(DynamicColorMode." + c02797_aCO.bqV().name() + ")");
        this.ar(c02797_aCO.bqV().ordinal());
        C04931_ayt.pop();
        switch (c02797_aCO.bqV()) {
            case BREATHING: {
                this.writeByte(c02797_aCO.Ay().getRedByte());
                this.writeByte(c02797_aCO.Ay().getGreenByte());
                this.writeByte(c02797_aCO.Ay().getBlueByte());
                this.dF(c02797_aCO.bre());
                C04931_ayt.pop();
                return;
            }
            case RAINBOW: 
            case CHROMA: {
                this.writeByte(c02797_aCO.Ay().getAlphaByte());
                this.dF(c02797_aCO.bre());
                C04931_ayt.pop();
                return;
            }
            case STATIC: {
                this.writeByte(c02797_aCO.Ay().getRedByte());
                this.writeByte(c02797_aCO.Ay().getGreenByte());
                this.writeByte(c02797_aCO.Ay().getBlueByte());
                this.writeByte(c02797_aCO.Ay().getAlphaByte());
                C04931_ayt.pop();
                return;
            }
            case GRADIENT: {
                this.writeByte(c02797_aCO.Ay().getRedByte());
                this.writeByte(c02797_aCO.Ay().getGreenByte());
                this.writeByte(c02797_aCO.Ay().getBlueByte());
                this.writeByte(c02797_aCO.Ay().getAlphaByte());
                this.dF(c02797_aCO.bre());
                this.writeByte(c02797_aCO.bqX().getRedByte());
                this.writeByte(c02797_aCO.bqX().getGreenByte());
                this.writeByte(c02797_aCO.bqX().getBlueByte());
                this.ar(c02797_aCO.bqY().ordinal());
                this.gL(c02797_aCO.bqZ().isTrue());
                C04931_ayt.pop();
                return;
            }
        }
        C04931_ayt.pop();
        throw new IllegalStateException("Missing color mode encoding!");
    }

    public void dF(float f2) {
        C04931_ayt.push("TinyFraction(" + f2 + ")");
        int n = (int)(f2 * 255.0f);
        this.writeUnsignedByte(n);
        C04931_ayt.pop();
    }
}

