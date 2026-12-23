/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03168_aJO;
import net.badlion.a.C03169_aJP;
import net.badlion.a.C03176_aJW;
import net.badlion.a.C03177_aJX;
import net.badlion.a.C03179_aJZ;
import net.badlion.a.C03235_aKc;
import net.badlion.a.C03238_aKf;
import net.badlion.a.C03239_aKg;
import net.badlion.a.C03242_aKj;
import net.badlion.a.C03327_aMO;
import net.badlion.a.C03336_aMX;
import net.badlion.a.C03337_aMY;
import net.badlion.a.C03397_aNf;

public class C03394_aNc
implements C03397_aNf {
    private static final C03168_aJO cSd = new C03168_aJO();

    @Override
    public void a(int n, C03336_aMX c03336_aMX) {
        boolean bl;
        String string = c03336_aMX.cRX[0];
        if ("ifdef".equals(string) || "ifndef".equals(string)) {
            String string2 = c03336_aMX.cRX[1];
            bl = c03336_aMX.cSa.containsKey(string2) ^ "ifndef".equals(string);
        } else if ("if".equals(string)) {
            bl = this.a(c03336_aMX.cRW, c03336_aMX);
        } else {
            return;
        }
        this.a(c03336_aMX, n, bl);
    }

    private void a(C03336_aMX c03336_aMX, int n, boolean bl) {
        int n2 = this.a(n, c03336_aMX, false);
        String string = c03336_aMX.cRV.get(n2).trim();
        if (string.startsWith("#endif")) {
            if (!bl) {
                for (int i = n; i <= n2; ++i) {
                    c03336_aMX.cRV.k(i, null);
                }
            } else {
                c03336_aMX.cRV.k(n, null);
                c03336_aMX.cRV.k(n2, null);
            }
            return;
        }
        boolean bl2 = string.startsWith("#elif");
        if (bl2 || string.startsWith("#else")) {
            int n3 = n2;
            n2 = this.a(n2, c03336_aMX, !bl2);
            String string2 = c03336_aMX.cRV.get(n2).trim();
            if (bl) {
                for (int i = n3; i <= n2; ++i) {
                    c03336_aMX.cRV.k(i, null);
                }
                c03336_aMX.cRV.k(n, null);
            } else {
                for (int i = n; i <= n3; ++i) {
                    c03336_aMX.cRV.k(i, null);
                }
                c03336_aMX.cRV.k(n2, null);
            }
            if (bl2 && !string2.startsWith("#endif")) {
                bl = !bl ? this.a(string, c03336_aMX) : false;
                this.a(c03336_aMX, n2, bl);
            }
        }
    }

    private int a(int n, C03336_aMX c03336_aMX, boolean bl) {
        int n2 = 1;
        for (int i = n + 1; i < c03336_aMX.cRV.size(); ++i) {
            String string = c03336_aMX.cRV.get(i);
            if (string == null) continue;
            int n3 = (string = string.trim()).indexOf(" ");
            if (n3 != -1) {
                string = string.substring(0, n3);
            }
            if (string.startsWith("#if")) {
                ++n2;
                continue;
            }
            if (!"#endif".equals(string) && (bl || !"#else".equals(string) && !"#elif".equals(string))) continue;
            if (--n2 == -1) {
                String string2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\n");
                stringBuilder.append("Invalid #endif directive:");
                stringBuilder.append("\n");
                if (i != 0) {
                    string2 = c03336_aMX.cRV.get(i - 1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    stringBuilder.append("Line ").append(i).append(": ").append(string2).append("\n");
                }
                stringBuilder.append("Line ").append(i + 1).append(": ").append(c03336_aMX.cRV.get(i)).append(" <-- Here").append("\n");
                if (i != c03336_aMX.cRV.size() - 1) {
                    string2 = c03336_aMX.cRV.get(i + 1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    stringBuilder.append("Line ").append(i + 2).append(": ").append(string2).append("\n");
                }
                throw new C03337_aMY(c03336_aMX, stringBuilder.toString());
            }
            if (n2 != 0) continue;
            return i;
        }
        throw new C03337_aMY(c03336_aMX, "No valid matching #endif found");
    }

    private boolean a(String string, C03336_aMX c03336_aMX) {
        String string2 = string.replaceAll("\\s+", " ").trim();
        int n = (string2 = string2.substring(string2.indexOf(" ")).trim()).indexOf("//");
        if (n != -1) {
            string2 = string2.substring(0, n);
        }
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        for (String string3 : string2.split("\\s+")) {
            if (bl) {
                bl = false;
                string3 = string3 + ")";
            } else if (string3.contains("defined")) {
                string3 = string3 + "(";
                bl = true;
                stringBuilder.append(string3);
                continue;
            }
            stringBuilder.append(string3).append(" ");
        }
        string2 = stringBuilder.toString().trim();
        try {
            C03177_aJX exception = cSd.mK(string2);
            Boolean bl2 = ((C03169_aJP.N04186_a)new C03169_aJP((C03176_aJW)new C03327_aMO((C03336_aMX)c03336_aMX)).a(exception)).cKb;
            if (bl2 == null) {
                throw new C03337_aMY(c03336_aMX, "Expression did not resolve to a boolean '" + string2 + "'");
            }
            return bl2;
        }
        catch (C03179_aJZ | C03235_aKc | C03238_aKf | C03239_aKg | C03242_aKj exception) {
            throw new C03337_aMY(c03336_aMX, exception, "Expression '" + string2 + "'");
        }
    }
}

