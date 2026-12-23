/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import net.badlion.a.C02399_Up;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07040_co;

final class C02400_Uq
extends C02399_Up {
    String aLa;
    String[] aLb;
    final /* synthetic */ C07040_co aLc;

    C02400_Uq(boolean bl, C07040_co c07040_co) {
        this.aLc = c07040_co;
        super(bl);
        this.aLa = null;
        this.aLb = null;
    }

    @Override
    public String[] Ty() {
        String string = (String)this.aLc.get();
        if (!Objects.equals(string, this.aLa)) {
            this.aLa = string;
            if (string != null) {
                List<String> list = C05125_db.minecraft.UP().l(string, 170);
                this.aLb = list.toArray(new String[0]);
            } else {
                this.aLb = null;
            }
        }
        return this.aLb;
    }
}

