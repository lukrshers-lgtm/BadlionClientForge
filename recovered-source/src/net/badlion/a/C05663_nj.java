/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05592_mR;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05665_nl;
import net.badlion.a.C05672_ns;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C05663_nj
extends C05672_ns {
    private final C02613_Yr GR;
    private final C07008_bo GS;
    private final boolean GT;

    public C05663_nj(C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        this(c02613_Yr, c07008_bo, false);
    }

    public C05663_nj(C02613_Yr c02613_Yr, C07008_bo c07008_bo, boolean bl) {
        this.GR = c02613_Yr;
        this.GS = c07008_bo;
        this.GT = bl;
    }

    @Override
    public String getDisplayName() {
        return this.GR.getDisplayName();
    }

    @Override
    public Collection<C02618_Yw> sx() {
        return this.GR.getModFilters();
    }

    @Override
    public String getDescription() {
        return this.GR.getDescription();
    }

    @Override
    public boolean isFavorite() {
        return this.GR.isFavorite();
    }

    @Override
    public boolean isEnabled() {
        return this.GR.isEnabled();
    }

    public C05665_nl a(C05656_nc c05656_nc) {
        return new C05665_nl(this.GT, c05656_nc, this.GR, this.GS);
    }

    @Override
    public C06310_zu<?> b(C05592_mR c05592_mR) {
        return null;
    }

    public C02613_Yr sy() {
        return this.GR;
    }

    public C07008_bo getCategory() {
        return this.GS;
    }

    public boolean sz() {
        return this.GT;
    }

    public /* synthetic */ C06310_zu b(C05656_nc c05656_nc) {
        return this.a(c05656_nc);
    }
}

