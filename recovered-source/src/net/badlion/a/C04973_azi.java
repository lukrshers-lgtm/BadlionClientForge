/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C05125_db;

public class C04973_azi {
    private final UUID uuid;
    private String username = "Loading...";

    public C04973_azi(UUID uUID2) {
        this.uuid = uUID2;
        C05125_db.getInstance().fH().LU().a(uUID2, false, (uUID, string) -> {
            this.username = string;
        });
    }

    public C04973_azi(UUID uUID, String string) {
        this.uuid = uUID;
        this.username = string;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04973_azi c04973_azi = (C04973_azi)object;
        return this.uuid.equals(c04973_azi.uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }
}

