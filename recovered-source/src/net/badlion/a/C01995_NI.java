/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C01917_Lk;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02105_PM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06785_d;
import org.joml.Vector4f;

public class C01995_NI
extends C01917_Lk {
    public static final C02105_PM aCx = C01996_NJ.dk("blur");
    public static final Vector4f aCy = new Vector4f(1.0f, 1.0f, 1.0f, 0.5f);
    public static final float aCz = 1.5f;
    private static C01995_NI aCA;

    public static C01995_NI QX() {
        if (aCA == null) {
            aCA = new C01995_NI();
        }
        return aCA;
    }

    private C01995_NI() {
        super(4.0f);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && this.isEnabled() && C05125_db.jt.QS();
    }

    private boolean isEnabled() {
        C06785_d c06785_d = C05125_db.getInstance().getWrapper().getActiveModProfile().getParticles();
        return super.isSupported() && c06785_d.hasParticleGlow() && c06785_d.getGlowCloakParticles().booleanValue();
    }
}

