/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C02368_UK;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06785_d;

public class C01929_Lw
extends C01917_Lk {
    private boolean arI = false;

    public C01929_Lw() {
        super(4.0f);
    }

    @Override
    public void LK() {
        if (this.isEnabled()) {
            this.r(C05125_db.minecraft.VH());
        } else {
            this.arI = false;
        }
        super.LK();
    }

    @Override
    public boolean isSupported() {
        return this.isEnabled() && this.arI;
    }

    public boolean a(C02368_UK c02368_UK) {
        if (!this.isEnabled()) {
            return false;
        }
        C06785_d c06785_d = C05125_db.getInstance().getWrapper().getActiveModProfile().getParticles();
        if (c06785_d.getGlowPotionParticles().isTrue() && c02368_UK.XX()) {
            return true;
        }
        return c06785_d.getGlowSharpnessParticles().isTrue() && c02368_UK.XY();
    }

    private boolean isEnabled() {
        C06785_d c06785_d = C05125_db.getInstance().getWrapper().getActiveModProfile().getParticles();
        return super.isSupported() && c06785_d.hasParticleGlow();
    }

    private void r(Collection<C02368_UK> collection) {
        if (this.isEnabled()) {
            for (C02368_UK c02368_UK : collection) {
                if (!this.a(c02368_UK)) continue;
                this.arI = true;
                return;
            }
        }
        this.arI = false;
    }
}

