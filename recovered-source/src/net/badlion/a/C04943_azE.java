/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03185_aJf;
import net.badlion.a.C04977_azm;
import net.badlion.a.C04979_azo;

@C02744_aBO
@C03185_aJf(value="BLOCK_USER_REQUEST")
public class C04943_azE
extends C04979_azo {
    private final UUID userId;
    private final C04977_azm reason;

    public C04943_azE(UUID uUID, C04977_azm c04977_azm) {
        this.userId = uUID;
        this.reason = c04977_azm;
    }
}

