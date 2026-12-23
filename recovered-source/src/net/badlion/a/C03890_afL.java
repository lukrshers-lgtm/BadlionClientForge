/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03891_afM;
import net.badlion.a.C03893_afO;

@C02744_aBO
public class C03890_afL {
    private String name;
    private Map<String, C03891_afM> gameModesByName;
    private String gameIcon;
    private String imageUrl;

    public C03890_afL() {
    }

    public C03890_afL(String string, Map<String, C03891_afM> map, String string2, String string3) {
        this.name = string;
        this.gameModesByName = map;
        this.gameIcon = string2;
        this.imageUrl = string3;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, C03891_afM> axZ() {
        return this.gameModesByName;
    }

    public String aya() {
        return C03893_afO.b(this);
    }

    public String ayb() {
        return this.gameIcon;
    }

    public String yQ() {
        return this.imageUrl;
    }

    public void fY(String string) {
        this.imageUrl = string;
    }
}

