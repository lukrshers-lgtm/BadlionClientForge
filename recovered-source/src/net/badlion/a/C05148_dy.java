/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05099_dB;
import net.badlion.a.C05102_dE;
import net.badlion.clientcommon.cef.C06350_o;
import net.badlion.clientcommon.manager.survey.Tutorial;

@C02744_aBO
public class C05148_dy
implements C05099_dB {
    C02608_Ym profileData;
    C05102_dE badlionSettings;
    C02749_aBT version;
    List<Tutorial> tutorialsData;

    public C05148_dy(C02608_Ym c02608_Ym, C05102_dE c05102_dE, C02749_aBT c02749_aBT, List<Tutorial> list) {
        this.profileData = c02608_Ym;
        this.badlionSettings = c05102_dE;
        this.version = c02749_aBT;
        this.tutorialsData = list;
    }

    @Override
    public C06350_o gN() {
        return C06350_o.INITIALIZATION;
    }
}

