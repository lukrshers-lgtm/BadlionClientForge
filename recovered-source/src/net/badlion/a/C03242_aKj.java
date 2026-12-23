/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C03242_aKj
extends Exception {
    public static C03242_aKj a(String string, int n, int n2, String string2) {
        int n3;
        if (n == n2) {
            ++n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string).append("\n");
        for (n3 = 0; n3 < n; ++n3) {
            stringBuilder.append(" ");
        }
        for (n3 = 0; n3 < n2 - n; ++n3) {
            stringBuilder.append("^");
        }
        stringBuilder.append("\n");
        for (n3 = 0; n3 < n; ++n3) {
            stringBuilder.append(" ");
        }
        stringBuilder.append(string2);
        return new C03242_aKj(stringBuilder.toString());
    }

    public static C03242_aKj b(String string, int n, String string2) {
        return C03242_aKj.a(string, n, n + 1, string2);
    }

    private C03242_aKj(String string) {
        super("\n" + string);
    }
}

