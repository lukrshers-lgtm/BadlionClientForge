/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04934_ayw;

public class C04923_ayl
extends C04853_axU {
    public C04923_ayl(String string) {
        super(string);
    }

    @Override
    public Collection<C04852_axT> bmB() {
        byte[] byArray = Base64.getDecoder().decode(this.data);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        byte by = dataInputStream.readByte();
        if (by != 1) {
            throw new IOException();
        }
        HashMap<String, C04852_axT> hashMap = new HashMap<String, C04852_axT>();
        int n = dataInputStream.readInt();
        for (int i = 0; i < n; ++i) {
            dataInputStream.readUTF();
            float f2 = dataInputStream.readFloat();
            float f3 = dataInputStream.readFloat();
            float f4 = dataInputStream.readFloat();
            dataInputStream.readByte();
            dataInputStream.readByte();
            dataInputStream.readByte();
            String string2 = dataInputStream.readUTF();
            String string3 = dataInputStream.readUTF();
            String string4 = string2.isEmpty() ? "Imported Waypoints" : string2;
            C04852_axT c04852_axT = hashMap.computeIfAbsent(string4, string -> {
                C04852_axT c04852_axT = new C04852_axT();
                c04852_axT.lc((String)string);
                C04849_axQ c04849_axQ = c04852_axT.bmy();
                C04617_asx.N05870_b n05870_b = null;
                for (C04617_asx.N05870_b n05870_b2 : C04617_asx.N05870_b.values()) {
                    if (!n05870_b2.matches((String)string)) continue;
                    n05870_b = n05870_b2;
                    break;
                }
                if (n05870_b != null) {
                    c04849_axQ.a(n05870_b);
                } else {
                    c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
                }
                return c04852_axT;
            });
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.B(f2);
            c04851_axS.C(f3);
            c04851_axS.D(f4);
            c04851_axS.setName(string3);
            c04852_axT.a(c04851_axS);
        }
        return hashMap.values();
    }
}

