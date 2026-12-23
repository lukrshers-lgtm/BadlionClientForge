/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04900_ayO;

public class C04899_ayN
extends C04851_axS {
    private final transient UUID uuid;
    private final transient Map<UUID, Runnable> com = new HashMap<UUID, Runnable>();
    private final transient C04900_ayO con;

    public C04899_ayN(C04851_axS c04851_axS, C04900_ayO c04900_ayO) {
        this(UUID.randomUUID(), c04851_axS, c04900_ayO);
    }

    public C04899_ayN(UUID uUID, C04851_axS c04851_axS, C04900_ayO c04900_ayO) {
        super(c04851_axS);
        this.uuid = uUID;
        this.con = c04900_ayO;
    }

    public UUID aLy() {
        return this.uuid;
    }

    public void bmZ() {
        for (Runnable runnable : this.com.values().toArray(new Runnable[0])) {
            runnable.run();
        }
    }

    public UUID M(Runnable runnable) {
        UUID uUID = UUID.randomUUID();
        this.com.put(uUID, runnable);
        return uUID;
    }

    public void F(UUID uUID) {
        this.com.remove(uUID);
    }

    public void bna() {
        this.com.clear();
    }

    @Override
    public void bms() {
        this.con.a(this);
    }
}

