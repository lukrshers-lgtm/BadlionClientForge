/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03947_agP;
import net.badlion.a.C06028_ud;
import net.badlion.a.C06029_ue;
import net.badlion.a.C06030_uf;
import net.badlion.a.C06031_ug;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06027_uc
extends C06031_ug<C03947_agP> {
    private static final Logger LOGGER = LogManager.getLogger(C06027_uc.class);
    private C01518_EI<?> OB;
    private C01518_EI<?> OC;
    private C01518_EI<?> OD;
    private C01518_EI<?> OE;
    private C01518_EI<?> OF;
    private C01518_EI<?> OG;
    private C01518_EI<?> OH;
    private C01518_EI<?> OI;

    public C06027_uc(C03947_agP c03947_agP) {
        super(C01883_LC.b("Edit Marker", new Object[0]), c03947_agP);
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        C06310_zu[] c06310_zuArray = new C06310_zu[8];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OB = (C01518_EI)new C01518_EI("", ((C03947_agP)this.value).getName()).bT("replay-edit-popup-entry-partial");
        c06310_zuArray2[1] = this.OB;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Time Index", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OC = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).getTime())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray3[1] = this.OC;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OD = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).getX())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray4[1] = this.OD;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OE = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).getY())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray5[1] = this.OE;
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OF = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).lg())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray6[1] = this.OF;
        c06310_zuArray[4] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        c06310_zuArray7[0] = new C01331_Ah(C01883_LC.b("Camera Yaw", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OG = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).getYaw())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray7[1] = this.OG;
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[2];
        c06310_zuArray8[0] = new C01331_Ah(C01883_LC.b("Camera Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OH = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).getPitch())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray8[1] = this.OH;
        c06310_zuArray[6] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray8);
        C06310_zu[] c06310_zuArray9 = new C06310_zu[2];
        c06310_zuArray9[0] = new C01331_Ah(C01883_LC.b("Camera Roll", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OI = (C01518_EI)new C01518_EI("", String.valueOf(((C03947_agP)this.value).aAA())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray9[1] = this.OI;
        c06310_zuArray[7] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray9);
        return Arrays.asList(c06310_zuArray);
    }

    @Override
    public Collection<C06310_zu<?>> wJ() {
        return Arrays.asList(((C01312_AO)new C01312_AO(C01883_LC.b("Remove", new Object[0])).f(new C06028_ud(this))).bT("replay-edit-popup-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Go To", new Object[0])).f(new C06029_ue(this))).bT("replay-edit-popup-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Save", new Object[0])).f(new C06030_uf(this))).bT("replay-edit-popup-button"));
    }

    @Override
    public void save() {
        try {
            ((C03947_agP)this.value).setName(this.OB.Eg().DU());
            ((C03947_agP)this.value).eW(Integer.parseInt(this.OC.Eg().DU()));
            ((C03947_agP)this.value).B(Double.parseDouble(this.OD.Eg().DU()));
            ((C03947_agP)this.value).C(Double.parseDouble(this.OE.Eg().DU()));
            ((C03947_agP)this.value).D(Double.parseDouble(this.OF.Eg().DU()));
            ((C03947_agP)this.value).cQ(Float.parseFloat(this.OG.Eg().DU()));
            ((C03947_agP)this.value).setPitch(Float.parseFloat(this.OH.Eg().DU()));
            ((C03947_agP)this.value).cR(Float.parseFloat(this.OI.Eg().DU()));
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to save an event marker!", (Throwable)exception);
        }
    }
}

