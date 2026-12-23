/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03336_aMX;
import net.badlion.a.C03397_aNf;

public class C03395_aNd
implements C03397_aNf {
    @Override
    public void a(int n, C03336_aMX c03336_aMX) {
        String string = c03336_aMX.cRX[0];
        String string2 = c03336_aMX.cRX[1];
        if ("undef".equals(string)) {
            c03336_aMX.cSa.remove(string2);
        } else {
            String string3;
            String string4 = string3 = c03336_aMX.cRX.length == 2 ? null : c03336_aMX.cRX[2];
            if (string3 != null) {
                try {
                    Float.parseFloat(string3);
                }
                catch (Exception exception) {
                    string3 = null;
                }
            }
            if (string3 != null) {
                string3 = string3.replace("(", "").replace(")", "");
            }
            c03336_aMX.cSa.put(string2, string3);
        }
    }
}

