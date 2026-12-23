/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C01810_Jj
implements Cloneable {
    private final C02797_aCO scrollbarColor;
    private final C02797_aCO scrollSliderColor;
    private final N02600_a renderer;
    private final transient boolean rounding;
    private transient C01798_JX margin;
    private transient boolean alwaysShowScroll = true;
    private transient boolean alwaysIncludeScrollbarSize = true;
    private transient Integer width = null;
    private final C01807_Jg outline;

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this(c02797_aCO, c02797_aCO2, N02600_a.DEFAULT, true);
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, N02600_a n02600_a) {
        this(c02797_aCO, c02797_aCO2, n02600_a, true);
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C01807_Jg c01807_Jg) {
        this(c02797_aCO, c02797_aCO2, N02600_a.DEFAULT, c01807_Jg, new C01798_JX().e(new C01869_Kp(8.0f)).c(new C01869_Kp(6.0f)).d(new C01869_Kp(6.0f)));
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C01807_Jg c01807_Jg, C01798_JX c01798_JX) {
        this(c02797_aCO, c02797_aCO2, N02600_a.DEFAULT, c01807_Jg, c01798_JX);
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, N02600_a n02600_a, C01807_Jg c01807_Jg) {
        this(c02797_aCO, c02797_aCO2, n02600_a, c01807_Jg, new C01798_JX());
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, N02600_a n02600_a, boolean bl) {
        this.scrollbarColor = c02797_aCO;
        this.scrollSliderColor = c02797_aCO2;
        this.renderer = n02600_a;
        this.rounding = bl;
        this.outline = null;
        this.margin = new C01798_JX();
    }

    public C01810_Jj(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, N02600_a n02600_a, C01807_Jg c01807_Jg, C01798_JX c01798_JX) {
        this.scrollbarColor = c02797_aCO;
        this.scrollSliderColor = c02797_aCO2;
        this.renderer = n02600_a;
        this.rounding = false;
        this.outline = c01807_Jg;
        this.margin = c01798_JX;
    }

    public C02797_aCO HO() {
        return this.scrollbarColor;
    }

    public C02797_aCO IL() {
        return this.scrollSliderColor;
    }

    public boolean IM() {
        return this.rounding;
    }

    public N02600_a IN() {
        return this.renderer;
    }

    public C01807_Jg IO() {
        return this.outline;
    }

    public C01798_JX nm() {
        return this.margin;
    }

    public C01810_Jj b(C01798_JX c01798_JX) {
        this.margin = c01798_JX;
        return this;
    }

    public void cO(boolean bl) {
        this.alwaysShowScroll = bl;
    }

    public boolean IP() {
        return this.alwaysShowScroll;
    }

    public void cP(boolean bl) {
        this.alwaysIncludeScrollbarSize = bl;
    }

    public boolean IQ() {
        return this.alwaysIncludeScrollbarSize;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("Scrollbar BG Color: " + this.scrollbarColor.bri());
        arrayList.add("Scrollbar Color: " + this.scrollSliderColor.bri());
        if (this.outline != null) {
            arrayList.addAll(this.outline.cF("Scrollbar "));
        }
        if (this.margin != null) {
            arrayList.addAll(this.margin.cF("Scrollbar "));
        }
        arrayList.add("Scrollbar Always Show: " + this.alwaysShowScroll);
        arrayList.add("Always Include Scrollbar Size: " + this.alwaysIncludeScrollbarSize);
        return arrayList;
    }

    public C01810_Jj IR() {
        return new C01810_Jj(this.scrollbarColor.brl(), this.scrollSliderColor.brl(), this.renderer, this.outline != null ? this.outline.Iv() : null, this.margin.Km());
    }

    public void bx(int n) {
        this.width = n;
    }

    @Nullable
    public Integer IS() {
        return this.width;
    }

    public /* synthetic */ Object clone() {
        return this.IR();
    }

    public static enum N02600_a {
        DEFAULT,
        CLASSIC;

    }
}

