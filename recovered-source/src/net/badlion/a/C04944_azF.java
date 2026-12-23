/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03185_aJf;
import net.badlion.a.C04979_azo;

@C02744_aBO
@C03185_aJf(value="CANCEL_INVITE_REQUEST")
public class C04944_azF
extends C04979_azo {
    private UUID targetedUserId;
    private String roomId;

    public C04944_azF(UUID uUID, String string) {
        this.targetedUserId = uUID;
        this.roomId = string;
    }
}

