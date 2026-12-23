/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04172_akc;
import net.badlion.a.C04175_akf;
import org.jetbrains.annotations.Nullable;

public class C04170_aka {
    private final String string;
    private final C04175_akf bqr;
    private final Pattern pattern;
    private final List<Supplier<Boolean>> bqs;
    private final boolean bqt;
    private final boolean bqu;
    private final BiFunction<C04171_akb, Matcher, C02555_Xm> bqv;
    private final BiConsumer<C04171_akb, Matcher> bqw;
    private final int type;
    private final List<String> bqx;
    private final boolean bqy;
    private final boolean trim;
    private Matcher matcher;
    private String bqz;

    public C04170_aka(String string, List<String> list, C04175_akf c04175_akf, Pattern pattern, List<Supplier<Boolean>> list2, boolean bl, boolean bl2, BiFunction<C04171_akb, Matcher, C02555_Xm> biFunction, BiConsumer<C04171_akb, Matcher> biConsumer, int n, boolean bl3, boolean bl4) {
        this.string = string;
        this.bqx = list;
        this.bqr = c04175_akf;
        this.pattern = pattern;
        this.bqs = list2;
        this.bqt = bl;
        this.bqu = bl2;
        this.bqv = biFunction;
        this.bqw = biConsumer;
        this.type = n;
        this.bqy = bl3;
        this.trim = bl4;
    }

    protected String getString() {
        return this.string;
    }

    protected List<String> aHK() {
        return this.bqx;
    }

    protected C04175_akf aHL() {
        return this.bqr;
    }

    protected Pattern getPattern() {
        return this.pattern;
    }

    protected List<Supplier<Boolean>> aHM() {
        return this.bqs;
    }

    protected boolean aHN() {
        return this.bqt;
    }

    protected BiFunction<C04171_akb, Matcher, C02555_Xm> aHO() {
        return this.bqv;
    }

    protected BiConsumer<C04171_akb, Matcher> aHP() {
        return this.bqw;
    }

    protected void a(Matcher matcher) {
        this.matcher = matcher;
    }

    @Nullable
    protected Matcher aHQ() {
        return this.matcher;
    }

    protected int getType() {
        return this.type;
    }

    protected boolean aHR() {
        return this.bqu;
    }

    protected String aHS() {
        return this.bqz;
    }

    protected void hp(String string) {
        this.bqz = string;
    }

    protected boolean aHT() {
        return this.bqy;
    }

    protected boolean aHU() {
        return this.trim;
    }

    public static class N05315_a {
        private String string;
        private C04175_akf bqr = C04175_akf.EQUALS;
        private Pattern pattern;
        private final List<Supplier<Boolean>> bqs = new ArrayList<Supplier<Boolean>>();
        private boolean bqt = false;
        private BiFunction<C04171_akb, Matcher, C02555_Xm> bqv;
        private BiConsumer<C04171_akb, Matcher> bqw;
        private int type = 0;
        private List<String> bqx;
        private boolean bqu = false;
        private boolean bqy;
        private boolean trim;

        public N05315_a a(C04175_akf c04175_akf, String string) {
            this.bqr = c04175_akf;
            this.string = string;
            return this;
        }

        public N05315_a hq(String string) {
            this.string = string;
            return this;
        }

        public N05315_a b(Pattern pattern) {
            this.pattern = pattern;
            return this;
        }

        @SafeVarargs
        public final N05315_a a(Supplier<Boolean> ... supplierArray) {
            this.bqs.addAll(Arrays.asList(supplierArray));
            return this;
        }

        public N05315_a aHV() {
            this.bqs.addAll(Arrays.asList(C04172_akc.bqB, C04172_akc.bqC));
            return this;
        }

        public N05315_a aHW() {
            this.bqt = true;
            return this;
        }

        public N05315_a a(BiFunction<C04171_akb, Matcher, C02555_Xm> biFunction) {
            this.bqv = biFunction;
            return this;
        }

        public N05315_a a(BiConsumer<C04171_akb, Matcher> biConsumer) {
            this.bqw = biConsumer;
            return this;
        }

        public N05315_a fr(int n) {
            this.type = n;
            return this;
        }

        public N05315_a ab(List<String> list) {
            this.bqx = list;
            return this;
        }

        public N05315_a a(C04175_akf c04175_akf) {
            this.bqr = c04175_akf;
            return this;
        }

        public N05315_a aHX() {
            this.bqu = true;
            return this;
        }

        public N05315_a aHY() {
            this.type = 2;
            return this;
        }

        public N05315_a aHZ() {
            this.bqy = true;
            return this;
        }

        public N05315_a aIa() {
            this.trim = true;
            return this;
        }

        public C04170_aka aIb() {
            return new C04170_aka(this.string, this.bqx, this.bqr, this.pattern, this.bqs, this.bqt, this.bqu, this.bqv, this.bqw, this.type, this.bqy, this.trim);
        }
    }
}

