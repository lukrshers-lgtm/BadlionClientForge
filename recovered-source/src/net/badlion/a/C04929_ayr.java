/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutputStream;
import java.util.BitSet;
import net.badlion.a.C04931_ayt;

public class C04929_ayr {
    private final BitSet cnu = new BitSet();
    private int index = 0;

    public void b(DataOutputStream dataOutputStream) {
        C04931_ayt.push("RawBoolData");
        byte[] byArray = this.cnu.toByteArray();
        StringBuilder stringBuilder = new StringBuilder();
        for (byte by : byArray) {
            stringBuilder.append(String.format("%02X", by)).append(" ");
        }
        C04931_ayt.log("//Writing bools: " + byArray.length + " len");
        C04931_ayt.log("//Values: " + this.cnu);
        C04931_ayt.hx(32);
        C04931_ayt.comment("data length");
        C04931_ayt.log("Int(" + byArray.length + ")");
        dataOutputStream.writeInt(byArray.length);
        C04931_ayt.hx(8 - this.index % 8);
        C04931_ayt.comment("raw data");
        C04931_ayt.log("Bytes(" + stringBuilder.toString().trim() + ")");
        dataOutputStream.write(byArray);
        C04931_ayt.pop();
    }

    public void gM(boolean bl) {
        C04931_ayt.log("Boolean(" + bl + ")");
        C04931_ayt.hx(1);
        this.cnu.set(this.index++, bl);
    }

    public void gN(boolean bl) {
        boolean bl2 = bl;
        ++this.index;
        for (int i = 0; i < this.index - 1; ++i) {
            boolean bl3 = this.cnu.get(i);
            this.cnu.set(i, bl2);
            bl2 = bl3;
        }
    }
}

