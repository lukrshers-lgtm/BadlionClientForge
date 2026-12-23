/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import net.badlion.clientcommon.type.chat.message.attachments.C06849_d;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment$Types;

final class C06848_c
extends MessageAttachment$Types {
    C06848_c(String string2) {
    }

    @Override
    public MessageAttachment createMessageAttachment() {
        return new C06849_d();
    }
}

