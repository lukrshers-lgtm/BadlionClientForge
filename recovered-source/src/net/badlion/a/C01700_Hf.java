/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01461_DE;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01701_Hg;
import net.badlion.a.C01702_Hh;
import net.badlion.a.C01703_Hi;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01700_Hf
extends C01484_Db<String, C01700_Hf> {
    private final boolean aiT;

    public C01700_Hf(String string, boolean bl, C07049_cx<String> c07049_cx) {
        super(string, string.isEmpty() ? C01883_LC.b("Default", new Object[0]) : string, c07049_cx, new C01701_Hg());
        this.aiT = bl;
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        int n = C05125_db.getInstance().fC().ayk().azk().size();
        int n2 = 0;
        for (String string : C05125_db.getInstance().fC().ayk().azk().keySet()) {
            C01461_DE c01461_DE = (C01461_DE)new C01461_DE<String>(string, new C01702_Hh(this)).s(this.nk().Ky(), this.nl().Ky());
            c01461_DE.y((C06310_zu<?>)((C01331_Ah)((C01331_Ah)new C01331_Ah((String)this.YJ.apply((Object)string)).bT("dropdown-segment-text")).b(this.nl())).aH(6));
            if (n2 == 1) {
                c01461_DE.bT("dropdown-segment-top");
            } else if (n2 == n) {
                c01461_DE.bT("dropdown-segment-bottom");
            }
            this.a(c01461_DE);
            ++n2;
        }
        if (this.aiT) {
            C01461_DE c01461_DE = (C01461_DE)new C01461_DE<String>("", new C01703_Hi(this)).s(this.nk().Ky(), this.nl().Ky());
            c01461_DE.d(new C06310_zu[]{((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Manage layers", new Object[0])).bT("dropdown-segment-text-highlight")).b(this.nl())).aH(6)});
            this.a(c01461_DE);
        }
        super.init();
    }

    @Override
    public void bX(boolean bl) {
        if (bl) {
            this.Bl();
        }
        super.bX(bl);
    }
}

