/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01603_Fo;
import net.badlion.a.C01614_Fz;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05592_mR;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05672_ns;
import net.badlion.a.C06310_zu;

public class C05677_nx
extends C05672_ns {
    private final C04905_ayT section;
    private final boolean GY;

    public C05677_nx(C04905_ayT c04905_ayT) {
        this(c04905_ayT, true);
    }

    public C05677_nx(C04905_ayT c04905_ayT, boolean bl) {
        this.section = c04905_ayT;
        this.GY = bl;
    }

    @Override
    public String getDisplayName() {
        return this.section.getName();
    }

    @Override
    public Collection<C02618_Yw> sx() {
        return this.section.getFilters();
    }

    @Override
    public String getDescription() {
        return this.section.getDescription();
    }

    @Override
    public boolean isFavorite() {
        return this.section.isFavorite();
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    public C01614_Fz f(C05656_nc c05656_nc) {
        return new C01614_Fz(c05656_nc, this.section, "side-lite", this.GY);
    }

    public C01603_Fo c(C05592_mR c05592_mR) {
        return new C01603_Fo(this.section);
    }

    public /* synthetic */ C06310_zu b(C05592_mR c05592_mR) {
        return this.c(c05592_mR);
    }

    public /* synthetic */ C06310_zu b(C05656_nc c05656_nc) {
        return this.f(c05656_nc);
    }
}

