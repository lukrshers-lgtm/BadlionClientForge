/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import java.util.ArrayList;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01602_Fn;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01601_Fm
extends C01325_Ab<C01601_Fm> {
    public C01601_Fm(C02613_Yr c02613_Yr) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (C02618_Yw c02618_Yw : c02613_Yr.getModFilters()) {
            arrayList.add(c02618_Yw.getName());
        }
        ((C01601_Fm)this.bT("lite-addmod-mod")).d(new C06310_zu[]{new C01328_Ae(c02613_Yr.getIconTextureKey()).bT("lite-addmod-mod-icon"), ((C06309_zt)new C06309_zt().bT("lite-addmod-mod-text-wrapper")).d(new C06310_zu[]{new C01331_Ah(c02613_Yr.getDisplayName()).bT("lite-addmod-mod-name"), new C01331_Ah(c02613_Yr.getDescription()).bT("lite-addmod-mod-description"), ((C06309_zt)new C06309_zt().bT("lite-addmod-mod-bottom")).d(new C06310_zu[]{new C01331_Ah(arrayList.size() > 0 ? C01883_LC.b("Tags: {0}", Joiner.on((String)", ").join(arrayList)) : "").bT("lite-addmod-mod-tags"), ((C01312_AO)new C01312_AO(C01883_LC.b("Add", new Object[0])).bT("lite-addmod-mod-add")).f(new C01602_Fn(this, c02613_Yr))})})});
    }

    static /* synthetic */ C06223_yM a(C01601_Fm c01601_Fm) {
        return c01601_Fm.Hv;
    }
}

