/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.C03175_aJV;
import net.badlion.a.C03176_aJW;
import net.badlion.a.C03336_aMX;

public class C03327_aMO
implements C03176_aJW {
    private final C03336_aMX cRv;

    public C03327_aMO(C03336_aMX c03336_aMX) {
        this.cRv = c03336_aMX;
    }

    @Override
    public Object mJ(String string) {
        try {
            String string2 = this.cRv.cSa.get(string);
            if (string2 == null) {
                return Float.valueOf(0.0f);
            }
            return Float.valueOf(Float.parseFloat(string2));
        }
        catch (Exception exception) {
            throw new C03175_aJV("Cannot resolve '" + string + "', " + exception.getMessage());
        }
    }

    @Override
    public Object r(String string, Object[] objectArray) {
        if ("defined".equals(string)) {
            return this.cRv.cSa.containsKey(objectArray[0]);
        }
        throw new C03175_aJV("Unable to resolve function '" + string + "'" + (objectArray == null ? "" : " " + Arrays.toString(objectArray)));
    }
}

