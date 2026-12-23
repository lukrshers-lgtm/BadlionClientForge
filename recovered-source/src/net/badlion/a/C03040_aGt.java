/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03029_aGi;

@C02744_aBO
public class C03040_aGt {
    private final C03029_aGi type;
    private final String friend;

    public C03040_aGt(C03029_aGi c03029_aGi, String string) {
        this.type = c03029_aGi;
        this.friend = string;
    }

    public C03040_aGt(C03029_aGi c03029_aGi, UUID uUID) {
        this.type = c03029_aGi;
        this.friend = uUID.toString();
    }
}

