/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.clientcommon.type.chat.message.attachments.C06846_a;

@C02744_aBO
public class C02830_aCv {
    private final String message;
    private final boolean base64;
    private final String channel;
    private final List<C06846_a> attachments;

    public C02830_aCv(String string, boolean bl, String string2, List<C06846_a> list) {
        this.message = string;
        this.base64 = bl;
        this.channel = string2;
        this.attachments = list;
    }
}

