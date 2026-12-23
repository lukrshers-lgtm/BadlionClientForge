/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03782_adJ;
import net.badlion.clientcommon.util.C07038_cm;

public class C03769_acx {
    private static final String PREFIX = "&6A&eT &8> &7";
    private String text;
    private String aVZ;
    private String url;

    private C03769_acx(boolean bl, String string, Object ... objectArray) {
        this.text = C07038_cm.q((bl ? PREFIX : "") + string, objectArray);
    }

    public static C03769_acx h(String string, Object ... objectArray) {
        return new C03769_acx(true, string, objectArray);
    }

    public static C03769_acx a(boolean bl, String string, Object ... objectArray) {
        return new C03769_acx(bl, string, objectArray);
    }

    public C03769_acx i(String string, Object ... objectArray) {
        this.url = C07038_cm.b(string, false, objectArray);
        return this;
    }

    public C03769_acx j(String string, Object ... objectArray) {
        this.aVZ = C07038_cm.q(string, objectArray);
        return this;
    }

    public void send() {
        C03782_adJ.f(this.text, this.url, this.aVZ);
    }
}

