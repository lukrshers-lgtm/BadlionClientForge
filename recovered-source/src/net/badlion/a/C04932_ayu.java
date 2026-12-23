/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04926_ayo;

public class C04932_ayu
extends C04926_ayo {
    public C04932_ayu(Collection<C04852_axT> collection) {
        super(collection);
    }

    @Override
    public String bmN() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("groupName,waypointName,x,y,z\n");
        for (C04852_axT c04852_axT : this.cnA) {
            String string = Base64.getEncoder().encodeToString(c04852_axT.getName().getBytes(StandardCharsets.UTF_8));
            for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                String string2 = Base64.getEncoder().encodeToString(c04851_axS.getName().getBytes(StandardCharsets.UTF_8));
                stringBuilder.append(string).append(',').append(string2).append(',').append(c04851_axS.getX()).append(',').append(c04851_axS.getY()).append(',').append(c04851_axS.lg()).append('\n');
            }
        }
        return stringBuilder.toString();
    }
}

