/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import net.badlion.a.C02744_aBO;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

@C02744_aBO
public class C06846_a {
    private MessageAttachment.Types type;
    private String data;

    public C06846_a(MessageAttachment.Types types, String string) {
        this.type = types;
        this.data = string;
    }

    public MessageAttachment.Types bqp() {
        return this.type;
    }

    public String getData() {
        return this.data;
    }
}

