/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03810_adl;
import net.badlion.a.C03813_ado;

@C02744_aBO
public class C03812_adn
extends C03810_adl {
    private final C03813_ado statsType;

    public C03812_adn(Pattern pattern, String string, C03813_ado c03813_ado) {
        super(pattern, string);
        this.statsType = c03813_ado;
    }

    public void c(C03779_adG c03779_adG) {
        this.statsType.getConsumer().accept(c03779_adG, this);
    }
}

