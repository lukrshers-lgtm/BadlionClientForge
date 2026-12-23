/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import java.util.Objects;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

public class C06849_d
implements MessageAttachment {
    private String csq;

    @Override
    public void setData(String string) {
        this.csq = string;
    }

    @Override
    public String toJson() {
        return Objects.requireNonNull(this.csq);
    }

    @Override
    public void bqq() {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Attachment", new Object[0])).lN(C01883_LC.b("Downloading Mod Profile", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
    }

    @Override
    public MessageAttachment.Types bqp() {
        return MessageAttachment.Types.MOD_PROFILE;
    }
}

