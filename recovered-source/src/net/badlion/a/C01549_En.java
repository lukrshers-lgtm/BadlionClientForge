/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01544_Ei;
import net.badlion.a.C01550_Eo;
import net.badlion.a.C05125_db;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;

public class C01549_En
extends C01544_Ei<C01549_En> {
    public C01549_En(C06110_wF c06110_wF, String string) {
        super(C05125_db.eX() ? c06110_wF.getLiteTexture() : c06110_wF.getTexture(), string == null ? c06110_wF.getName() : string);
        Class<? extends C06154_wx> clazz = C06154_wx.rb();
        this.f(new C01550_Eo(this, clazz, c06110_wF));
        this.adx = (C01331_Ah)((C01331_Ah)new C01331_Ah(c06110_wF.getName()).bT("gsm-result-more-info")).N(true);
    }
}

