/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class C04447_apm {
    private final Map<String, String> values = new HashMap<String, String>();
    private final Map<String, String> bFr = new HashMap<String, String>();
    private final List<String> dH = new ArrayList<String>();
    private final List<String> bFs = new ArrayList<String>();
    private String name = "";
    private String value = "";
    private String bFt;

    public void iE(String string) {
        if (this.bFt == null) {
            this.bFt = string;
            this.aSK();
            return;
        }
        this.bFt = this.bFt + " " + string;
        this.aSK();
    }

    private void aSK() {
        String[] stringArray = this.bFt.split(":", 2);
        if (stringArray.length == 2) {
            this.name = stringArray[0].trim();
            this.value = stringArray[1].trim();
        }
    }

    public void M(String string, String string2) {
        this.dH.add(string);
        this.bFs.add(string2);
        if (string.contains(":")) {
            String[] stringArray = string.split(":");
            this.values.put(stringArray[0].trim(), stringArray[1].trim());
            this.bFr.put(stringArray[0].trim(), string2);
        }
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Optional<String> iF(String string) {
        return Optional.ofNullable(this.values.get(string));
    }

    public Optional<String> iG(String string) {
        return Optional.ofNullable(this.bFr.get(string));
    }

    public Set<Map.Entry<String, String>> entrySet() {
        return this.values.entrySet();
    }

    public Set<String> keySet() {
        return this.values.keySet();
    }

    public List<String> aSL() {
        return this.dH;
    }

    public List<String> aSM() {
        return this.bFs;
    }
}

