/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.List;
import net.badlion.a.C03335_aMW;
import net.badlion.a.C03336_aMX;
import net.badlion.a.C03337_aMY;
import net.badlion.a.C03392_aNa;
import net.badlion.a.C03397_aNf;

public class C03396_aNe
implements C03397_aNf {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void a(int n, C03336_aMX c03336_aMX) {
        int n2;
        List<String> list;
        Object object;
        String string = c03336_aMX.cRX[1];
        if (!string.startsWith("\"") || !string.endsWith("\"")) {
            throw new C03337_aMY(c03336_aMX, "Invalid include macro");
        }
        if ((string = string.replace("\"", "").trim()).startsWith("/")) {
            string = "shaders" + string;
        } else {
            object = c03336_aMX.cQe;
            object = ((String)object).substring(0, ((String)object).lastIndexOf("/"));
            string = (String)object + "/" + string;
        }
        object = c03336_aMX.cRP;
        if (((C03392_aNa)object).cSc.containsKey(string)) {
            c03336_aMX.cRV.a(n + 1, ((C03392_aNa)object).cSc.get(string));
            return;
        }
        if (!c03336_aMX.cRD.ne(string)) {
            throw new C03337_aMY(c03336_aMX, "Include file '" + string + "' doesn't exist.");
        }
        try {
            list = c03336_aMX.cRD.nf(string);
        }
        catch (IOException iOException) {
            throw new C03337_aMY(c03336_aMX, (Throwable)iOException);
        }
        if (list == null) {
            throw new C03337_aMY(c03336_aMX, String.format("Read lines null for '%s'", string));
        }
        C03335_aMW c03335_aMW = c03336_aMX.cRV;
        String string2 = c03336_aMX.cQe;
        if ((n2 = c03336_aMX.cRZ++) >= 10) {
            throw new C03337_aMY(c03336_aMX, "Include depth exceeded limit (10)");
        }
        try {
            c03336_aMX.cRV = new C03335_aMW(list);
            c03336_aMX.cQe = string;
            ((C03392_aNa)object).b(c03336_aMX);
            ((C03392_aNa)object).c(c03336_aMX);
            ((C03392_aNa)object).cSc.put(string, list);
        }
        finally {
            c03336_aMX.cRV = c03335_aMW;
            c03336_aMX.cQe = string2;
            c03336_aMX.cRZ = n2;
        }
        c03336_aMX.cRV.a(n + 1, list);
    }
}

