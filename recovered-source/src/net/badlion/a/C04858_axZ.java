/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04934_ayw;

public class C04858_axZ
extends C04853_axU {
    public C04858_axZ(String string) {
        super(string);
    }

    @Override
    public Collection<C04852_axT> bmB() {
        HashMap<String, C04852_axT> hashMap = new HashMap<String, C04852_axT>();
        String[] stringArray = this.data.split("\n");
        if (stringArray.length <= 1) {
            throw new IOException();
        }
        if (!stringArray[0].equals("groupName,waypointName,x,y,z")) {
            throw new IOException();
        }
        boolean bl = true;
        for (String string2 : stringArray) {
            if (bl) {
                bl = false;
                continue;
            }
            String[] stringArray2 = string2.split("[, ]");
            String string3 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(stringArray2[0]))).toString();
            String string4 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(stringArray2[1]))).toString();
            double d2 = Double.parseDouble(stringArray2[2]);
            double d3 = Double.parseDouble(stringArray2[3]);
            double d4 = Double.parseDouble(stringArray2[4]);
            C04852_axT c04852_axT = hashMap.computeIfAbsent(string3, string -> {
                C04852_axT c04852_axT = new C04852_axT();
                c04852_axT.lc((String)string);
                c04852_axT.bmy().b(C04934_ayw.TYPE).setValue(false);
                return c04852_axT;
            });
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.setName(string4);
            c04851_axS.B(d2);
            c04851_axS.C(d3);
            c04851_axS.D(d4);
            c04852_axT.a(c04851_axS);
        }
        return hashMap.values();
    }
}

