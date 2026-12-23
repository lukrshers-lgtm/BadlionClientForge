/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringEscapeUtils
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03313_aMA;
import net.badlion.a.C03314_aMB;
import net.badlion.a.C03315_aMC;
import net.badlion.a.C03316_aMD;
import net.badlion.a.C03351_aMm;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03364_aMz;
import org.apache.commons.lang3.StringEscapeUtils;

public class C03363_aMy {
    private final List<C03364_aMz> cQI = new ArrayList<C03364_aMz>();

    public C03363_aMy(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.cQI.add(this.al(entry.getKey(), entry.getValue()));
        }
    }

    public boolean y(C02425_VO c02425_VO) {
        for (C03364_aMz c03364_aMz : this.cQI) {
            if (c03364_aMz.y(c02425_VO)) continue;
            return false;
        }
        return true;
    }

    public boolean az(C02444_Vh c02444_Vh) {
        return this.y(c02444_Vh.aaO());
    }

    private C03364_aMz al(String string, String string2) {
        C03364_aMz c03364_aMz;
        String string3;
        boolean bl = (string2 = StringEscapeUtils.unescapeJava((String)string2)).startsWith("!");
        String string4 = string3 = bl ? string2.substring(1) : string2;
        if (string3.startsWith("exists:")) {
            string3 = string3.substring(string3.indexOf(":") + 1);
            c03364_aMz = new C03313_aMA(string, Boolean.parseBoolean(string3));
        } else if (string3.startsWith("range:")) {
            string3 = string3.substring(string3.indexOf(":") + 1);
            c03364_aMz = new C03315_aMC(string, C03355_aMq.cQv.parse(string3, null));
        } else if (string3.startsWith("raw:")) {
            string3 = string3.substring(string3.indexOf(":") + 1);
            c03364_aMz = new C03316_aMD(string, string3);
        } else {
            c03364_aMz = new C03314_aMB(string, new C03351_aMm(string3));
        }
        if (bl) {
            c03364_aMz.invert();
        }
        return c03364_aMz;
    }
}

