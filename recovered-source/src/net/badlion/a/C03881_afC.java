/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import org.jetbrains.annotations.Nullable;

public enum C03881_afC {
    ARROW(C01883_LC.cW("Bow"), null),
    MELEE(C01883_LC.cW("Melee"), null),
    ROD(C01883_LC.cW("Rod"), null),
    THROWABLE(C01883_LC.cW("Projectile"), null),
    PLAYER_KILL(C01883_LC.cW("Player Kill"), C01883_LC.cW("Triggered by a generic kill message from chat \"{player} killed/slain by {your name}.\"\nOverrides the other kill sounds!")),
    BEDWARS_WIN(C01883_LC.cW("Bedwars Victory"), C01883_LC.cW("Triggered by a Hypixel Bedwars win"));

    private final String displayName;
    private final String description;

    private C03881_afC(String string2, String string3) {
        this.displayName = string2;
        this.description = string3;
    }

    public String getDisplayName() {
        return C01883_LC.translate(this.displayName, new Object[0]);
    }

    @Nullable
    public String getDescription() {
        if (this.description == null) {
            return null;
        }
        return C01883_LC.translate(this.description, new Object[0]);
    }
}

