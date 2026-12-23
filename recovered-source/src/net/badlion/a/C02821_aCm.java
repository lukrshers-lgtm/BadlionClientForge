/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URI;
import java.util.UUID;
import net.badlion.a.C02510_Wu;
import net.badlion.a.C02812_aCd;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

public class C02821_aCm
implements C02510_Wu {
    protected C02813_aCe YO;
    private final String uuid;
    protected String username;
    private String message;
    private String messageId;
    private final long date;
    private URI uri;
    private URI csn;
    private int color = -1;
    private C02812_aCd userRank = C02812_aCd.NONE;
    private MessageAttachment[] cso = null;
    public boolean csp = false;

    public C02821_aCm(C02813_aCe c02813_aCe, String string, String string2, String string3, long l, int n, C02812_aCd c02812_aCd, MessageAttachment[] messageAttachmentArray) {
        this.YO = c02813_aCe;
        this.uuid = string;
        this.username = string2;
        this.message = string3;
        this.date = l;
        this.color = n;
        this.userRank = c02812_aCd;
        this.a(messageAttachmentArray);
        this.init();
    }

    public C02821_aCm(C02813_aCe c02813_aCe, String string, String string2, String string3, long l, int n, C02812_aCd c02812_aCd) {
        this.YO = c02813_aCe;
        this.uuid = string;
        this.username = string2;
        this.message = string3;
        this.date = l;
        this.color = n;
        this.userRank = c02812_aCd;
        this.init();
    }

    public C02821_aCm(C02813_aCe c02813_aCe, String string, String string2, String string3, long l, int n) {
        this.YO = c02813_aCe;
        this.uuid = string;
        this.username = string2;
        this.message = string3;
        this.date = l;
        this.color = n;
        this.init();
    }

    public C02821_aCm(C02813_aCe c02813_aCe, String string, String string2, String string3, long l, MessageAttachment[] messageAttachmentArray) {
        this.YO = c02813_aCe;
        this.uuid = string;
        this.username = string2;
        this.message = string3;
        this.date = l;
        this.a(messageAttachmentArray);
        this.init();
    }

    public C02821_aCm(C02813_aCe c02813_aCe, String string, String string2, String string3, long l) {
        this.YO = c02813_aCe;
        this.uuid = string;
        this.username = string2;
        this.message = string3;
        this.date = l;
        this.init();
    }

    private void init() {
        UUID uUID = UUID.fromString(this.uuid);
        C05125_db.getInstance().fo().l(uUID, this.username);
    }

    public long getDate() {
        return this.date;
    }

    public C02813_aCe bqk() {
        return this.YO;
    }

    public String getUuid() {
        return this.uuid;
    }

    public UUID bql() {
        return UUID.fromString(this.uuid);
    }

    public String getUsername() {
        return this.username;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public void setMessageId(String string) {
        this.messageId = string;
    }

    public void c(URI uRI) {
        this.csn = uRI;
    }

    public URI bqm() {
        return this.csn;
    }

    public String getMessage() {
        return this.message;
    }

    public C02812_aCd bqn() {
        return this.userRank;
    }

    public int getColor() {
        return this.color;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    @Override
    public void e(boolean bl, int n) {
        if (n == 15) {
            if (bl) {
                C05125_db.minecraft.b(this.uri);
            }
            this.uri = null;
            C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
            C05125_db.getInstance().fI().k(C05367_iE.class);
        }
    }

    public MessageAttachment[] bqo() {
        return this.cso;
    }

    public void a(MessageAttachment[] messageAttachmentArray) {
        this.cso = messageAttachmentArray.length > 0 ? messageAttachmentArray : null;
    }
}

