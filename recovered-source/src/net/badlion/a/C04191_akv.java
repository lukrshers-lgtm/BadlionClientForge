/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.clientcommon.util.C07034_ci;

public class C04191_akv
extends C04184_ako {
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private C02554_Xl brC = null;

    public C04191_akv() {
        super(C04186_akq.SWIFTNESS);
    }

    @Override
    public void aIp() {
    }

    @Override
    public void aIq() {
        this.brC = null;
    }

    @Override
    public void KO() {
    }

    @Override
    public void cM(float f2) {
        if (this.brC == null) {
            return;
        }
        C07034_ci.a(this.brC, brq, 3.0f, false, false, f2);
    }

    @Override
    public void a(C05162_eL c05162_eL) {
        C02554_Xl c02554_Xl = c05162_eL.kx();
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        if (c02541_XY.amh() == 5) {
            this.brC = c02554_Xl;
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.dojoSwiftnessHelper.isTrue();
    }
}

