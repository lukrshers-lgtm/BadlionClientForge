/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01604_Fp;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.jetbrains.annotations.NotNull;

public class C01603_Fo
extends C01325_Ab<C01603_Fo> {
    private final List<String> tags = new ArrayList<String>();
    private Collection<C02613_Yr> afY;
    @NotNull
    private final C04905_ayT section;

    public C01603_Fo(C04905_ayT c04905_ayT) {
        this.afY = c04905_ayT.bnd();
        this.section = c04905_ayT;
        for (C02618_Yw c02618_Yw : c04905_ayT.getFilters()) {
            this.tags.add(c02618_Yw.getName());
        }
        ((C01603_Fo)this.bT("lite-addmod-mod")).d(new C06310_zu[]{new C01328_Ae(c04905_ayT.getIconTextureKey()).bT("lite-addmod-mod-icon"), ((C06309_zt)new C06309_zt().bT("lite-addmod-mod-text-wrapper")).d(new C06310_zu[]{new C01331_Ah(c04905_ayT.getName()).bT("lite-addmod-mod-name"), new C01331_Ah(c04905_ayT.getDescription()).bT("lite-addmod-mod-description"), ((C06309_zt)new C06309_zt().bT("lite-addmod-mod-bottom")).d(new C06310_zu[]{new C01331_Ah(this.tags.size() > 0 ? C01883_LC.b("Tags: {0}", Joiner.on((String)", ").join(this.tags)) : "").bT("lite-addmod-mod-tags"), ((C01312_AO)new C01312_AO(C01883_LC.b("Add", new Object[0])).bT("lite-addmod-mod-add")).f(new C01604_Fp(this, c04905_ayT))})})});
    }

    public boolean co(String string) {
        for (String object : this.tags) {
            if (!object.toLowerCase(Locale.ROOT).contains(string)) continue;
            return true;
        }
        for (C02613_Yr c02613_Yr : this.afY) {
            if (!c02613_Yr.getName().toLowerCase(Locale.ROOT).contains(string)) continue;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "AddSectionElement(section=" + this.section + ", classes=" + this.getClasses() + ")";
    }

    static /* synthetic */ C06223_yM a(C01603_Fo c01603_Fo) {
        return c01603_Fo.Hv;
    }
}

