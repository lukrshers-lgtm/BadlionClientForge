/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02812_aCd;
import net.badlion.clientcommon.type.chat.message.attachments.C06846_a;

@C02744_aBO
public class C02822_aCn {
    private String senderUuid;
    private int senderColor;
    private String userName;
    private String message;
    private boolean base64;
    private String channel;
    private N03754_a type;
    private String messageId;
    private long date;
    private String receiverUsername;
    private C02812_aCd userRank;
    private String iconURL;
    private List<C06846_a> attachments;

    public String bqr() {
        return this.senderUuid;
    }

    public int bqs() {
        return this.senderColor;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean bqt() {
        return this.base64;
    }

    public String getChannel() {
        return this.channel;
    }

    public N03754_a bqu() {
        return this.type;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public long getDate() {
        return this.date;
    }

    public String bqv() {
        return this.receiverUsername;
    }

    public C02812_aCd bqw() {
        return this.userRank;
    }

    public String bqx() {
        return this.iconURL;
    }

    public List<C06846_a> getAttachments() {
        return this.attachments;
    }

    public static enum N03754_a {
        CHAT,
        EDIT,
        DEL;

    }
}

