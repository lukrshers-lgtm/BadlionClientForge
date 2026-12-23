/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.List;
import net.badlion.a.C04922_ayk;
import net.badlion.a.C04924_aym;
import net.badlion.a.C05125_db;

public class C04921_ayj
extends C04924_aym {
    public C04921_ayj(String string) {
        super(string);
    }

    @Override
    protected Collection<C04924_aym.N06238_a> bmL() {
        List list = (List)C05125_db.iR.fromJson(this.data, new C04922_ayk(this).getType());
        return list;
    }
}

