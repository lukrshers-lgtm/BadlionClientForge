/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public enum C02811_aCc {
    ENGLISH("English", "LC:ENGLISH", "united-states.png", new String[0]),
    GERMAN("Deutsch", "LC:GERMAN", "germany.png", "de_DE"),
    SPANISH("Espa\u00f1ol", "LC:SPANISH", "spain.png", "es_AR", "es_ES", "es_MX", "es_UY", "es_VE"),
    FRENCH("Fran\u00e7ais", "LC:FRENCH", "france.png", "fr_CA", "fr_FR"),
    ITALIAN("Italiano", "LC:ITALIAN", "italy.png", "it_IT"),
    PORTUGUESE("Portugu\u00eas", "LC:PORTUGUESE", "portugal.png", "pt_BR", "pt_PT"),
    TURKISH("T\u00fcrk\u00e7e", "LC:TURKISH", "turkey.png", "tr_TR"),
    RUSSIAN("\u0420\u0443\u0441\u0441\u043a\u0438\u0439 \u044f\u0437\u044b\u043a", "LC:RUSSIAN", "russia.png", "ru_RU");

    private final String name;
    private final String channel;
    private final String icon;
    private final Set<String> locales;

    private C02811_aCc(String string2, String string3, String string4, String ... stringArray) {
        this.name = string2;
        this.channel = string3;
        this.icon = string4;
        this.locales = new HashSet<String>(Arrays.asList(stringArray));
    }

    public String getName() {
        return this.name;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getIcon() {
        return this.icon;
    }

    public Set<String> getLocales() {
        return this.locales;
    }
}

