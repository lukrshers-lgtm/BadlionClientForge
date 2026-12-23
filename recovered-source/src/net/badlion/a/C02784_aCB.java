/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02784_aCB {
    private UUID punishedUuid;
    private String punishmentType;
    private int punishmentLevel;
    private String reason;
    private boolean muted;
    private long mutedUntil;
    private int sopLevel;
    private N03710_a relatedMessage;

    public UUID bqz() {
        return this.punishedUuid;
    }

    public String bqA() {
        return this.punishmentType;
    }

    public int bqB() {
        return this.punishmentLevel;
    }

    public String getReason() {
        return this.reason;
    }

    public boolean bni() {
        return this.muted;
    }

    public long bqC() {
        return this.mutedUntil;
    }

    public int bqD() {
        return this.sopLevel;
    }

    public N03710_a bqE() {
        return this.relatedMessage;
    }

    @C02744_aBO
    public static class N03710_a {
        private String id;
        private String senderId;
        private String senderUsername;
        private String channel;
        private long date;

        public String getId() {
            return this.id;
        }

        public String bqF() {
            return this.senderId;
        }

        public String bqG() {
            return this.senderUsername;
        }

        public String getChannel() {
            return this.channel;
        }

        public long getDate() {
            return this.date;
        }
    }
}

