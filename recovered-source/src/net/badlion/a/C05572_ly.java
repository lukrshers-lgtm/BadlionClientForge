/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05571_lx;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07049_cx;

class C05572_ly
implements C07049_cx<Boolean> {
    final /* synthetic */ C05571_lx DO;

    C05572_ly(C05571_lx c05571_lx) {
        this.DO = c05571_lx;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            ArrayList<C02613_Yr> arrayList = new ArrayList<C02613_Yr>();
            for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
                if (c02613_Yr instanceof C06681_bF) {
                    c02613_Yr.reset();
                    continue;
                }
                if (!(c02613_Yr instanceof C06637_aO)) continue;
                arrayList.add(c02613_Yr);
            }
            for (C02613_Yr c02613_Yr : arrayList) {
                c02613_Yr.reset();
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

