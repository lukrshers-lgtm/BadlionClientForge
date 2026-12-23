/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01593_Fe;
import net.badlion.a.C01953_MT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07046_cu;

class C01594_Ff
implements C07046_cu<String> {
    final /* synthetic */ float afI;
    final /* synthetic */ C01593_Fe afJ;

    C01594_Ff(C01593_Fe c01593_Fe, float f) {
        this.afJ = c01593_Fe;
        this.afI = f;
    }

    public float cc(String string) {
        return C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, this.afI, string);
    }

    @Override
    public /* synthetic */ float f(Object object) {
        return this.cc((String)object);
    }
}

