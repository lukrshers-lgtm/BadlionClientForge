/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.Set;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02542_XZ;
import net.badlion.a.C03346_aMh;
import net.badlion.a.C03354_aMp;

public class C03345_aMg {
    public static final C03354_aMp<C03345_aMg> cNy = new C03346_aMh();
    public final String cQk;
    private final Map<String, Set<String>> properties;

    public C03345_aMg(String string, Map<String, Set<String>> map) {
        this.cQk = string;
        this.properties = map;
    }

    public boolean k(C02541_XY c02541_XY) {
        C02540_XX c02540_XX = c02541_XY.alX();
        if (!this.cQk.equals(c02540_XX.akZ())) {
            return false;
        }
        return this.l(c02541_XY);
    }

    public boolean a(C02542_XZ c02542_XZ) {
        if (!this.cQk.equals(c02542_XZ.akZ())) {
            return false;
        }
        return this.b(c02542_XZ);
    }

    public boolean l(C02541_XY c02541_XY) {
        if (this.properties == null) {
            return true;
        }
        for (String string : this.properties.keySet()) {
            String string2 = c02541_XY.getPropertyValue(string);
            Set<String> set = this.properties.get(string);
            if (set.contains(string2)) continue;
            return false;
        }
        return true;
    }

    public boolean b(C02542_XZ c02542_XZ) {
        if (this.properties == null) {
            return true;
        }
        for (String string : this.properties.keySet()) {
            String string2 = c02542_XZ.getPropertyValue(string);
            Set<String> set = this.properties.get(string);
            if (set.contains(string2)) continue;
            return false;
        }
        return true;
    }
}

