/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2ic
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04817_awl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05615_mo;
import net.badlion.a.C05616_mp;
import net.badlion.clientcommon.util.C06943_ac;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2ic;

class C05617_mq
implements C06943_ac<Vector2ic> {
    final /* synthetic */ C04817_awl FE;
    final /* synthetic */ C05616_mp FF;

    C05617_mq(C05616_mp c05616_mp, C04817_awl c04817_awl) {
        this.FF = c05616_mp;
        this.FE = c04817_awl;
    }

    public void a(Vector2ic vector2ic) {
        C05615_mo c05615_mo = C05616_mp.a(this.FF);
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        Vector2f vector2f = this.FE.b((Vector2fc)new Vector2f((float)vector2ic.x(), (float)vector2ic.y()), (int)c05615_mo.width, (int)c05615_mo.height);
        String string = C01883_LC.b("X: {0}, Z: {1}", (int)vector2f.x(), (int)vector2f.y());
        if (c02599_Yd.anj() == this.FE.bkb()) {
            String string2 = c02599_Yd.R((int)vector2f.x(), 100, (int)vector2f.y());
            string = string + " " + C01883_LC.b("(Biome: {0})", string2);
        }
        C05616_mp.b(this.FF).ca(string);
        C05616_mp.c(this.FF).bm(true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((Vector2ic)object);
    }
}

