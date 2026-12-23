/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;

public class C01883_LC {
    public static String b(String string, Object ... objectArray) {
        if (C05125_db.jM == null) {
            throw new NullPointerException("Cannot translate as translations manager is null!, If this is generated at startup use Translate.scan and Translate.translate instead");
        }
        return C05125_db.jM.c(string, objectArray);
    }

    public static String cW(String string) {
        return string;
    }

    @C02746_aBQ
    public static String translate(String string, Object ... objectArray) {
        return C05125_db.jM.c(string, objectArray);
    }

    public static List<String> u(List<String> list) {
        LinkedList<String> linkedList = new LinkedList<String>();
        for (String string : list) {
            linkedList.add(C05125_db.jM.c(string, new Object[0]));
        }
        return linkedList;
    }
}

