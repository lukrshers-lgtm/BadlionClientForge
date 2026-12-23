/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03282_aLW;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;

final class C03283_aLX
implements C03354_aMp<C03282_aLW.N04322_a> {
    C03283_aLX() {
    }

    public C03282_aLW.N04322_a i(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        String[] stringArray = string.split(":");
        String string2 = stringArray.length == 2 ? stringArray[0] : stringArray[1];
        String string3 = stringArray.length == 2 ? "minecraft" : stringArray[0];
        int n = Integer.parseInt(stringArray.length == 2 ? stringArray[1] : stringArray[2]);
        return new C03282_aLW.N04322_a(string3, string2, Math.min(15, Math.max(0, n)));
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.i(string, c03341_aMc$N04384_a);
    }
}

