/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C02008_NV;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02009_NW
extends C02008_NV {
    public C02009_NW(C02366_UI c02366_UI, C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        super(c02366_UI, c02804_aCV, c02797_aCO);
        this.aCl = 30;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.size *= 0.5f;
    }

    @Override
    public void c(Vector3f vector3f) {
        this.b((Vector3fc)this.getPosition().add((Vector3fc)vector3f));
    }

    @Override
    public void a(Quaternionf quaternionf) {
    }
}

