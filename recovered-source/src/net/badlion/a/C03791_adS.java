/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03768_acw;
import net.badlion.a.C03790_adR;

@C02744_aBO
public class C03791_adS {
    private C03790_adR version;
    private N04892_a severity;
    private List<String> changelog;

    public C03791_adS(C03790_adR c03790_adR, N04892_a n04892_a, String ... stringArray) {
        this(c03790_adR, n04892_a, Arrays.asList(stringArray));
    }

    public C03791_adS(C03790_adR c03790_adR, N04892_a n04892_a, List<String> list) {
        this.version = c03790_adR;
        this.severity = n04892_a;
        this.changelog = list;
    }

    public C03790_adR auv() {
        return this.version;
    }

    public N04892_a auw() {
        return this.severity;
    }

    public List<String> aux() {
        return this.changelog;
    }

    @C02744_aBO
    public static enum N04892_a {
        OPTIONAL,
        ADVISED,
        CRITICAL;


        public String toColoredString() {
            C03768_acw c03768_acw;
            switch (this) {
                default: {
                    c03768_acw = C03768_acw.GREEN;
                    break;
                }
                case ADVISED: {
                    c03768_acw = C03768_acw.YELLOW;
                    break;
                }
                case CRITICAL: {
                    c03768_acw = C03768_acw.RED;
                }
            }
            return (Object)((Object)c03768_acw) + this.toString();
        }
    }
}

