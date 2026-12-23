/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02846_aDK;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02843_aDH
implements C02837_aDB,
C02846_aDK {
    private static final Logger LOGGER = LogManager.getLogger(C02843_aDH.class);
    private static final Set<C02806_aCX> cvN = new HashSet<C02806_aCX>();
    private final String cvO;
    protected final C02848_aDM cvP;
    protected final C02807_aCY kd;

    public C02843_aDH(String string, C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        this.cvO = string;
        this.cvP = c02848_aDM;
        this.kd = c02807_aCY;
    }

    @Override
    public String ak(C02804_aCV c02804_aCV) {
        return this.cvO;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        C02848_aDM.N03783_c n03783_c = this.cvP.al(c02804_aCV);
        if (n03783_c == null) {
            Map<String, C03445_aOa> map = this.kd.bsC().btT().get((Object)c02804_aCV.brw());
            if (map == null) {
                C02843_aDH.b(c02804_aCV, 0);
                return false;
            }
            C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
            if (c03379_aNN == null) {
                C02843_aDH.b(c02804_aCV, 1);
                return false;
            }
            C03445_aOa c03445_aOa = map.get(c03379_aNN.bHJ());
            if (c03445_aOa == null) {
                C02843_aDH.b(c02804_aCV, 2);
                return false;
            }
            if (c03445_aOa.bIC()) {
                this.cvP.a((C02846_aDK)this, c02804_aCV, c03445_aOa);
            } else {
                C02843_aDH.b(c02804_aCV, 3);
            }
            return false;
        }
        if (!n03783_c.loaded) {
            return false;
        }
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aep();
        C05125_db.iW.adX();
        boolean bl = this.a(c02862_aDa, c02491_Wb, c02804_aCV, n03783_c);
        C05125_db.iW.aeb();
        C05125_db.iW.adW();
        C05125_db.iW.aeq();
        return bl;
    }

    public void a(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        this.cvP.a((C02846_aDK)this, c02862_aDa, c02804_aCV);
    }

    public abstract boolean a(C02862_aDa var1, C02491_Wb var2, C02804_aCV var3, C02848_aDM.N03783_c var4);

    private static void b(C02804_aCV c02804_aCV, int n) {
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        if (cvN.add(c02806_aCX)) {
            LOGGER.debug("Missing model for {} at {}", (Object)c02806_aCX, (Object)n);
        }
    }
}

