/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02323_TS;
import net.badlion.a.C02324_TT;
import net.badlion.a.C02327_TW;
import net.badlion.a.C02508_Ws;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02325_TU {
    private static final Logger LOGGER = LogManager.getLogger(C02325_TU.class);
    private final List<C02323_TS> aKz = new ArrayList<C02323_TS>();
    private final C02324_TT aKA;

    public C02325_TU(C02324_TT c02324_TT) {
        this.aKA = c02324_TT;
    }

    public void a(C02323_TS c02323_TS) {
        this.aKz.add(c02323_TS);
    }

    public void j(C02508_Ws c02508_Ws) {
        try {
            C02327_TW c02327_TW = this.aKA.i(c02508_Ws);
            for (C02323_TS c02323_TS : this.aKz) {
                c02323_TS.a(c02327_TW);
            }
            this.aKA.a(c02327_TW, c02508_Ws);
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
    }
}

