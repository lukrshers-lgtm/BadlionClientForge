/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;

public class C02952_aFK {
    private final int cosmeticId;
    private final String cyL;
    private double cyM;
    private double cyN;

    public C02952_aFK(int n, String string, double d2, double d3) {
        this.cosmeticId = n;
        this.cyL = string;
        this.cyM = d2;
        this.cyN = d3;
    }

    public int brv() {
        return this.cosmeticId;
    }

    public String bwk() {
        return this.cyL;
    }

    public double bwl() {
        return this.cyM;
    }

    public double bwm() {
        return this.cyN;
    }

    public double bwn() {
        return this.cyM / this.cyN;
    }

    public String getKey() {
        return this.hs(true);
    }

    public String hs(boolean bl) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C03379_aNN c03379_aNN = c02807_aCY.bsE().get(new C02806_aCX(this.cosmeticId, C03374_aNI.SPRAY));
        String string = c02807_aCY.a(c03379_aNN);
        if (bl) {
            this.register(string);
        }
        return string;
    }

    public void register(String string) {
        if (!C05125_db.jl.isRegistered(string)) {
            String string2 = C03374_aNI.SPRAY.getDirName();
            C05125_db.jl.ad(string, "blc/textures/cosmetics/" + string2 + "/" + string2 + "_" + this.cosmeticId + C02807_aCY.getExtension());
        }
    }
}

