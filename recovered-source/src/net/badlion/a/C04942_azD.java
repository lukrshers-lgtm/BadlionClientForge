/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Objects;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C04942_azD {
    private final String roomId;
    private final UUID leader;
    private final boolean passwordProtected;
    private final int userCount;
    private final int userLimit;
    @Nullable
    private final String leaderStatus;

    public C04942_azD(String string, UUID uUID, boolean bl, int n, int n2, @Nullable String string2) {
        this.roomId = string;
        this.leader = uUID;
        this.passwordProtected = bl;
        this.userCount = n;
        this.userLimit = n2;
        this.leaderStatus = string2;
    }

    public String aLM() {
        return this.roomId;
    }

    public UUID boC() {
        return this.leader;
    }

    public boolean boD() {
        return this.passwordProtected;
    }

    public int boE() {
        return this.userCount;
    }

    public int boF() {
        return this.userLimit;
    }

    public boolean boG() {
        return "insider".equals(this.leaderStatus);
    }

    public boolean boH() {
        return "premiumplus".equals(this.leaderStatus);
    }

    public boolean bnK() {
        return Objects.equals(this.leader, C05125_db.minecraft.lT().getPlayerUUID());
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04942_azD c04942_azD = (C04942_azD)object;
        return Objects.equals(this.roomId, c04942_azD.roomId) && Objects.equals(this.leader, c04942_azD.leader);
    }

    public int hashCode() {
        return Objects.hash(this.roomId, this.leader);
    }
}

