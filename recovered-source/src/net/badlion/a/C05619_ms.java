/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04817_awl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05616_mp;
import org.joml.Vector2i;

class C05619_ms
implements C01343_At.N02094_a {
    final /* synthetic */ C04817_awl FE;
    final /* synthetic */ C05616_mp FF;

    C05619_ms(C05616_mp c05616_mp, C04817_awl c04817_awl) {
        this.FF = c05616_mp;
        this.FE = c04817_awl;
    }

    @Override
    public void onClick() {
        this.FE.a(new Vector2i((int)C05125_db.minecraft.UQ().lO(), (int)C05125_db.minecraft.UQ().lQ()));
    }
}

