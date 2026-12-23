/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01343_At;
import net.badlion.a.C01349_Az;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02583_YN;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.tuple.Pair;

public class C02587_YR
implements C02583_YN {
    private final String type;
    private final float agb;
    private final List<C02583_YN> elements = new ArrayList<C02583_YN>();
    private final C02615_Yt agJ;
    private final String icon;
    private boolean agP;
    private boolean collapsed;
    private boolean aSf;

    C02587_YR(C02615_Yt c02615_Yt, String string, String string2, float f2) {
        this.agJ = c02615_Yt;
        this.type = string;
        this.icon = string2;
        this.agb = f2;
    }

    public C02587_YR a(C02584_YO<?, ?> c02584_YO) {
        if (c02584_YO != null) {
            this.elements.add(c02584_YO);
        }
        return this;
    }

    public C02587_YR fh(String string) {
        this.elements.add(new N03482_c(string));
        return this;
    }

    public C02587_YR a(boolean bl, String string, C01343_At.N02094_a n02094_a) {
        if (bl) {
            return this.a(string, n02094_a);
        }
        return this;
    }

    public C02587_YR a(String string, C01343_At.N02094_a n02094_a) {
        this.elements.add(new N03480_a(string, n02094_a));
        return this;
    }

    public C02587_YR b(String string, C01343_At.N02094_a n02094_a) {
        this.elements.add(new N03481_b(string, n02094_a));
        return this;
    }

    public C02587_YR a(boolean bl, String string, String string2, C01343_At.N02094_a n02094_a) {
        if (bl) {
            return this.b(string, string2, n02094_a);
        }
        return this;
    }

    public C02587_YR b(String string, String string2, C01343_At.N02094_a n02094_a) {
        this.elements.add(new N03480_a(string, string2, n02094_a));
        return this;
    }

    public C02587_YR a(boolean bl, String string, String string2, C01343_At.N02094_a n02094_a, boolean bl2) {
        if (bl) {
            return this.a(string, string2, n02094_a, bl2);
        }
        return this;
    }

    public C02587_YR a(String string, String string2, C01343_At.N02094_a n02094_a, boolean bl) {
        this.elements.add(new N03480_a(string, string2, n02094_a, bl));
        return this;
    }

    public C02587_YR fi(String string) {
        return this.v(string, null);
    }

    public C02587_YR b(String string, C05270_gN c05270_gN) {
        return this.v(string, c05270_gN.nz());
    }

    public C02587_YR v(String string, String string2) {
        C02587_YR c02587_YR = new C02587_YR(this.agJ, string, string2, this.agb);
        this.elements.add(c02587_YR);
        return c02587_YR;
    }

    public C02587_YR a(boolean bl, C02584_YO<?, ?> ... c02584_YOArray) {
        if (bl) {
            return this.a(c02584_YOArray);
        }
        return this;
    }

    public C02587_YR a(C02584_YO<?, ?> ... c02584_YOArray) {
        for (C02584_YO<?, ?> c02584_YO : c02584_YOArray) {
            if (c02584_YO == null) continue;
            this.a(c02584_YO);
        }
        return this;
    }

    @Deprecated
    public C02587_YR b(String string, C06310_zu<?> c06310_zu) {
        this.elements.add(new N03483_d(string, c06310_zu));
        return this;
    }

    @Deprecated
    public C02587_YR K(C06310_zu<?> c06310_zu) {
        this.b("", c06310_zu);
        return this;
    }

    public C02587_YR a(C02583_YN c02583_YN) {
        this.elements.add(c02583_YN);
        return this;
    }

    public void ey(boolean bl) {
        this.agP = bl;
    }

    public void ez(boolean bl) {
        this.collapsed = bl;
    }

    public C02587_YR aoy() {
        this.aSf = true;
        return this;
    }

    public boolean aoz() {
        return this.aSf;
    }

    public String getName() {
        return this.type;
    }

    public boolean isEmpty() {
        return this.elements.isEmpty();
    }

    public List<C02583_YN> getElements() {
        return this.elements;
    }

    public Map<C06310_zu<?>, String> r(C02613_Yr c02613_Yr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C02583_YN c02583_YN : this.elements) {
            Pair<String, C06310_zu<?>> pair = c02583_YN.a(c02613_Yr, this.agb);
            linkedHashMap.put((C06310_zu<?>)pair.getRight(), (String)pair.getLeft());
        }
        return linkedHashMap;
    }

    @Override
    public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        C01576_FN c01576_FN = new C01576_FN(this.agJ, c05656_nc, this.type, this.agb, this.icon, this.agP, this.collapsed);
        for (C02583_YN c02583_YN : this.elements) {
            Pair<String, C06310_zu<?>> pair = c02583_YN.a(c02613_Yr, f2);
            c01576_FN.a((String)pair.getLeft(), (C06310_zu)pair.getRight());
        }
        return Pair.of((Object)this.type, (Object)c01576_FN);
    }

    public static class N03481_b
    implements C02583_YN {
        private final String name;
        private final String description;
        private final C01343_At.N02094_a Yw;

        public N03481_b(String string, C01343_At.N02094_a n02094_a) {
            this(string, null, n02094_a);
        }

        public N03481_b(String string, String string2, C01343_At.N02094_a n02094_a) {
            this.name = string;
            this.description = string2;
            this.Yw = n02094_a;
        }

        @Override
        public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
            C01349_Az c01349_Az = ((C01349_Az)new C01349_Az("mod-list-options-option-header-buttons", C05272_gP.vk).f(this.Yw)).cd(C01883_LC.b("Click again to delete", new Object[0]));
            C01570_FH c01570_FH = new C01570_FH(f2, this.name, this.description, c01349_Az);
            c01570_FH.bU("mod-option-button");
            c01349_Az.bU("mod-option-button");
            return Pair.of((Object)this.name, (Object)c01570_FH);
        }
    }

    public static class N03480_a
    implements C02583_YN {
        private final String name;
        private final String description;
        private final C01343_At.N02094_a Yw;
        private final boolean aSg;

        public N03480_a(String string, C01343_At.N02094_a n02094_a) {
            this(string, null, n02094_a);
        }

        public N03480_a(String string, String string2, C01343_At.N02094_a n02094_a) {
            this(string, string2, n02094_a, false);
        }

        public N03480_a(String string, String string2, C01343_At.N02094_a n02094_a, boolean bl) {
            this.name = string;
            this.description = string2;
            this.Yw = n02094_a;
            this.aSg = bl;
        }

        @Override
        public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
            C01570_FH c01570_FH = new C01570_FH(f2, "", this.aSg ? null : this.description, (C06310_zu<?>)((C01312_AO)new C01312_AO(this.name).bT("mod-option-button")).f(this.Yw));
            if (this.aSg) {
                c01570_FH.y((C06310_zu<?>)new C01730_II(this.description, new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM));
            }
            return Pair.of((Object)this.name, (Object)c01570_FH);
        }
    }

    public static class N03482_c
    implements C02583_YN {
        private final String name;

        public N03482_c(String string) {
            this.name = string;
        }

        @Override
        public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
            C01570_FH c01570_FH = new C01570_FH(f2, this.name, null, null, null, null, "", new C06309_zt(), true);
            if (!C05125_db.eX()) {
                c01570_FH.EH().bT("mod-options-category-label");
            }
            return Pair.of((Object)this.name, (Object)c01570_FH);
        }
    }

    public static class N03483_d
    implements C02583_YN {
        private final String name;
        private final C06310_zu<?> VI;

        public N03483_d(String string, C06310_zu<?> c06310_zu) {
            this.name = string;
            this.VI = c06310_zu;
        }

        @Override
        public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
            return Pair.of((Object)this.name, this.VI);
        }
    }
}

