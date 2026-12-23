/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03072_aHY;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C03071_aHX {
    private final UUID uuid;
    private final String username;
    private final int color;
    private C03072_aHY role;

    public C03071_aHX(UUID uUID, String string, C03072_aHY c03072_aHY, int n) {
        this.uuid = uUID;
        this.username = string;
        this.color = n;
        this.role = c03072_aHY;
        C05125_db.getInstance().fo().l(uUID, string);
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getUsername() {
        return this.username;
    }

    public int getColor() {
        return this.color;
    }

    public C03072_aHY bzi() {
        return this.role;
    }

    public void a(C03072_aHY c03072_aHY) {
        this.role = c03072_aHY;
    }
}

