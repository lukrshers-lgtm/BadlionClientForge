/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06908_U;

public enum C03026_aGf {
    ONLINE(new C06908_U(0, 203, 54), new C06908_U(0, 203, 54), C01883_LC.cW("Online")),
    IDLE(new C06908_U(255, 128, 0), new C06908_U(255, 128, 0), C01883_LC.cW("Away")),
    DO_NOT_DISTURB(new C06908_U(220, 64, 64), new C06908_U(220, 64, 64), C01883_LC.cW("Do Not Disturb")),
    INVISIBLE(new C06908_U(133, 133, 133, 255), new C06908_U(133, 133, 133, 255), C01883_LC.cW("Invisible")),
    OFFLINE(new C06908_U(133, 133, 133, 255), new C06908_U(133, 133, 133, 255), C01883_LC.cW("Offline"));

    private final transient C02797_aCO textColor;
    private final transient C02797_aCO iconColor;
    private final transient String message;

    private C03026_aGf(C06908_U c06908_U, C06908_U c06908_U2, String string2) {
        this.textColor = new C02797_aCO(c06908_U);
        this.iconColor = new C02797_aCO(c06908_U2);
        this.message = string2;
    }

    public C02797_aCO getIconColor() {
        return this.iconColor;
    }

    public C02797_aCO getTextColor() {
        return this.textColor;
    }

    public String toString() {
        return C01883_LC.translate(this.message, new Object[0]);
    }
}

