/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03335_aMW;
import net.badlion.a.C03336_aMX;
import net.badlion.a.C03337_aMY;
import net.badlion.a.C03338_aMZ;
import net.badlion.a.C03393_aNb;
import net.badlion.a.C03394_aNc;
import net.badlion.a.C03395_aNd;
import net.badlion.a.C03396_aNe;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03392_aNa {
    private static final Logger LOGGER = LogManager.getLogger(C03392_aNa.class);
    public final Map<String, List<String>> cSc = new HashMap<String, List<String>>();

    public void a(C03336_aMX c03336_aMX) {
        c03336_aMX.cRP = this;
        this.b(c03336_aMX);
        this.c(c03336_aMX);
        C03338_aMZ c03338_aMZ = new C03338_aMZ();
        int n = -1;
        if (c03336_aMX.cRU) {
            c03336_aMX.cRY = true;
            n = new C03393_aNb(c03336_aMX.cRV).jf(0);
        }
        for (int i = 0; i < c03336_aMX.cRV.size(); ++i) {
            String string = c03336_aMX.cRV.get(i);
            if (string == null) continue;
            string = string.trim();
            if (!c03336_aMX.cRY && string.startsWith("#version")) {
                c03336_aMX.cRY = true;
                n = new C03393_aNb(c03336_aMX.cRV).jf(i + 1);
                continue;
            }
            if (c03336_aMX.cRT && (n == -1 || i >= n)) {
                try {
                    Pair<String, C03331_aMS> pair = c03338_aMZ.a(string, c03336_aMX.cRR);
                    if (pair != null) {
                        string = pair.getA();
                        c03336_aMX.cRV.k(i, string);
                        c03336_aMX.a(pair.getB());
                    }
                }
                catch (Exception exception) {
                    LOGGER.warn(String.format("Option parse failed in %s (file %s)", c03336_aMX.cQe, c03336_aMX.cRQ.getName()), (Throwable)exception);
                }
            }
            if (!string.startsWith("#")) continue;
            this.a(string, i, c03336_aMX);
        }
        c03336_aMX.cRV.bGT();
    }

    public void b(C03336_aMX c03336_aMX) {
        C03335_aMW c03335_aMW = c03336_aMX.cRV;
        boolean bl = false;
        String string = null;
        for (int i = 0; i < c03335_aMW.size(); ++i) {
            int n;
            int n2;
            int n3;
            String string2 = c03335_aMW.get(i);
            if (string2 == null) continue;
            if ((string2 = string2.trim()).startsWith("/*")) {
                int n4 = string2.indexOf("DRAWBUFFERS:");
                if (n4 == -1) {
                    n4 = string2.indexOf("RENDERTARGETS:");
                }
                if (n4 != -1 && string2.indexOf("*/") > n4) continue;
            }
            if (!bl) {
                String string3 = string2;
                if (string3.startsWith("//")) continue;
                n3 = string3.indexOf("//");
                if (n3 != -1) {
                    string3 = string3.substring(0, n3);
                }
                while ((n2 = string3.indexOf("*/")) != -1) {
                    int n5 = string3.indexOf("/*");
                    if (n5 == -1 || n5 > n2) {
                        throw new C03337_aMY(c03336_aMX, String.format("Invalid comment line '%s'", c03335_aMW.get(i)));
                    }
                    if (n2 + 2 >= string3.length()) break;
                    string3 = string3.substring(n2 + 2);
                }
            }
            if (bl) {
                int n6 = string2.indexOf("*/");
                if (n6 != -1) {
                    bl = false;
                    string2 = string2.substring(n6 + 2);
                    c03335_aMW.k(i, string2);
                    continue;
                }
                c03335_aMW.remove(i);
                continue;
            }
            if (string2.startsWith("//")) continue;
            while ((n = string2.indexOf("/*")) != -1 && ((n3 = string2.indexOf("//")) == -1 || n <= n3)) {
                n2 = string2.indexOf("*/");
                if (n2 == -1) {
                    bl = true;
                    string = c03335_aMW.get(i);
                    string2 = string2.substring(0, n);
                    break;
                }
                String string4 = string2.substring(0, n);
                String string5 = string2.substring(n2 + 2);
                string2 = string4 + string5;
            }
            c03335_aMW.k(i, string2);
        }
        if (bl) {
            throw new C03337_aMY(c03336_aMX, String.format("Unescaped comment line '%s'", string));
        }
    }

    public void c(C03336_aMX c03336_aMX) {
        for (int i = 0; i < c03336_aMX.cRV.size(); ++i) {
            String string = c03336_aMX.cRV.get(i);
            if (string == null || !(string = string.trim()).startsWith("#include ")) continue;
            this.a(string, i, c03336_aMX);
        }
    }

    private void a(String string, int n, C03336_aMX c03336_aMX) {
        String string2;
        c03336_aMX.cRP = this;
        string = string.substring(1);
        String[] stringArray = string.split("\\s+");
        c03336_aMX.cRW = string;
        c03336_aMX.cRX = stringArray;
        switch (string2 = stringArray[0]) {
            case "include": {
                if (stringArray.length > 1) {
                    new C03396_aNe().a(n, c03336_aMX);
                    c03336_aMX.cRV.remove(n);
                    break;
                }
                throw new C03337_aMY(c03336_aMX, "Invalid directive: " + string);
            }
            case "define": 
            case "undef": {
                if (stringArray.length > 1) {
                    new C03395_aNd().a(n, c03336_aMX);
                    break;
                }
                throw new C03337_aMY(c03336_aMX, "Invalid directive: " + string);
            }
            case "ifdef": 
            case "ifndef": 
            case "if": 
            case "elif": {
                if (stringArray.length > 1) {
                    new C03394_aNc().a(n, c03336_aMX);
                    break;
                }
                throw new C03337_aMY(c03336_aMX, "Invalid directive: " + string);
            }
            case "else": 
            case "endif": {
                new C03394_aNc().a(n, c03336_aMX);
            }
        }
    }
}

