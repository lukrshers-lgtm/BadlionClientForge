/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;

public class C03950_agS {
    private final UUID uuid;
    private final String bel;
    private String name;

    public C03950_agS(UUID uUID, String string) {
        this.uuid = uUID;
        this.bel = string;
    }

    public C03950_agS(UUID uUID, String string, String string2) {
        this.uuid = uUID;
        this.bel = string;
        this.name = string2;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getFileExtension() {
        return this.bel;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03950_agS c03950_agS = (C03950_agS)object;
        return this.uuid.equals(c03950_agS.uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }

    public String toString() {
        return "ReplayAssetEntry{uuid=" + this.uuid + ", fileExtension='" + this.bel + '\'' + ", name='" + this.name + '\'' + '}';
    }
}

