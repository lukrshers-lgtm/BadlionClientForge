/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02746_aBQ;

public class C04360_aoE {
    @C02746_aBQ
    private Map<String, Double> skillExpByName = new HashMap<String, Double>();

    public double it(String string) {
        return this.skillExpByName.get(string.toLowerCase(Locale.ROOT));
    }

    public void b(String string, double d2) {
        this.skillExpByName.put(string, d2);
    }

    public double aRF() {
        return this.skillExpByName.get("runecrafting") == null ? 0.0 : this.skillExpByName.get("runecrafting");
    }

    public void T(double d2) {
        this.skillExpByName.put("runecrafting", d2);
    }

    public double aRG() {
        return this.skillExpByName.get("combat") == null ? 0.0 : this.skillExpByName.get("combat");
    }

    public void U(double d2) {
        this.skillExpByName.put("combat", d2);
    }

    public double aRH() {
        return this.skillExpByName.get("mining") == null ? 0.0 : this.skillExpByName.get("mining");
    }

    public void V(double d2) {
        this.skillExpByName.put("mining", d2);
    }

    public double aRI() {
        return this.skillExpByName.get("alchemy") == null ? 0.0 : this.skillExpByName.get("alchemy");
    }

    public void W(double d2) {
        this.skillExpByName.put("alchemy", d2);
    }

    public double aRJ() {
        return this.skillExpByName.get("farming") == null ? 0.0 : this.skillExpByName.get("farming");
    }

    public void X(double d2) {
        this.skillExpByName.put("farming", d2);
    }

    public double aRK() {
        return this.skillExpByName.get("taming") == null ? 0.0 : this.skillExpByName.get("taming");
    }

    public void Y(double d2) {
        this.skillExpByName.put("taming", d2);
    }

    public double aRL() {
        return this.skillExpByName.get("enchanting") == null ? 0.0 : this.skillExpByName.get("enchanting");
    }

    public void Z(double d2) {
        this.skillExpByName.put("enchanting", d2);
    }

    public double aRM() {
        return this.skillExpByName.get("fishing") == null ? 0.0 : this.skillExpByName.get("fishing");
    }

    public void aa(double d2) {
        this.skillExpByName.put("fishing", d2);
    }

    public double aRN() {
        return this.skillExpByName.get("foraging") == null ? 0.0 : this.skillExpByName.get("foraging");
    }

    public void ab(double d2) {
        this.skillExpByName.put("foraging", d2);
    }

    public double aRO() {
        return this.skillExpByName.get("carpentry") == null ? 0.0 : this.skillExpByName.get("carpentry");
    }

    public void ac(double d2) {
        this.skillExpByName.put("carpentry", d2);
    }
}

