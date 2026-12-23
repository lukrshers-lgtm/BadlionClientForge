/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02537_XU;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03985_ahA;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C04031_ahu;
import net.badlion.a.C04033_ahw;
import net.badlion.a.C04034_ahx;
import net.badlion.a.C04036_ahz;
import net.badlion.a.C06032_uh;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class C06033_ui
extends C06032_uh {
    private static final Logger LOGGER = LogManager.getLogger(C06033_ui.class);
    private C01518_EI<?> OD;
    private C01518_EI<?> OE;
    private C01518_EI<?> OF;
    private C01518_EI<?> OG;
    private C01518_EI<?> OH;
    private C01518_EI<?> OI;
    private C01508_Dz<C02537_XU> OO;
    public C01508_Dz<String> OP;

    public C06033_ui(float f2, C03935_agD c03935_agD, C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        super(C01883_LC.b("Edit Position Keyframe", new Object[0]), f2, c03935_agD, c03990_ahF, c03989_ahE);
        C03992_ahH c03992_ahH = this.OL.a(this.OM, c03989_ahE);
        if (c03992_ahH != null) {
            C04036_ahz c04036_ahz = c03992_ahH.aBe();
            this.OP.i(this.a(c04036_ahz));
        }
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        Collection<C06310_zu<?>> collection = super.wI();
        Vector3d vector3d = new Vector3d((Vector3dc)((C03989_ahE)this.value).d(C03936_agE.bdW).get());
        C03979_agv c03979_agv = new C03979_agv((Vector3fc)((C03989_ahE)this.value).d(C03936_agE.bdX).get());
        Integer n = ((C03989_ahE)this.value).d(C03936_agE.bea).orElse(0);
        C06309_zt[] c06309_ztArray = new C06309_zt[8];
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OD = (C01518_EI)new C01518_EI("", String.valueOf(vector3d.x)).bT("replay-edit-popup-entry-partial");
        c06310_zuArray[1] = this.OD;
        c06309_ztArray[0] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray);
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OE = (C01518_EI)new C01518_EI("", String.valueOf(vector3d.y)).bT("replay-edit-popup-entry-partial");
        c06310_zuArray2[1] = this.OE;
        c06309_ztArray[1] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OF = (C01518_EI)new C01518_EI("", String.valueOf(vector3d.z)).bT("replay-edit-popup-entry-partial");
        c06310_zuArray3[1] = this.OF;
        c06309_ztArray[2] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Camera Yaw", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OG = (C01518_EI)new C01518_EI("", String.valueOf(c03979_agv.aAd())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray4[1] = this.OG;
        c06309_ztArray[3] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Camera Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OH = (C01518_EI)new C01518_EI("", String.valueOf(c03979_agv.aAe())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray5[1] = this.OH;
        c06309_ztArray[4] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("Camera Roll", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OI = (C01518_EI)new C01518_EI("", String.valueOf(c03979_agv.aAf())).bT("replay-edit-popup-entry-partial");
        c06310_zuArray6[1] = this.OI;
        c06309_ztArray[5] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        c06310_zuArray7[0] = new C01331_Ah(C01883_LC.b("Dimension", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OO = (C01508_Dz)new C01508_Dz<C02537_XU>(C02537_XU.fromMinecraftId(n), C02537_XU.values()).bT("replay-edit-popup-entry-partial");
        c06310_zuArray7[1] = this.OO;
        c06309_ztArray[6] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[2];
        c06310_zuArray8[0] = new C01331_Ah(C01883_LC.b("Interpolation", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OP = (C01508_Dz)new C01508_Dz<String>("Linear", new String[]{"Linear", "Cubic Spline", "Catmull-Rom Spline"}).bT("replay-edit-popup-entry-partial");
        c06310_zuArray8[1] = this.OP;
        c06309_ztArray[7] = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray8);
        collection.addAll(Arrays.asList(c06309_ztArray));
        return collection;
    }

    @Override
    public void save() {
        Vector3d vector3d = new Vector3d((Vector3dc)((C03989_ahE)this.value).d(C03936_agE.bdW).get());
        C03979_agv c03979_agv = new C03979_agv((Vector3fc)((C03989_ahE)this.value).d(C03936_agE.bdX).get());
        Integer n = ((C03989_ahE)this.value).d(C03936_agE.bea).orElse(0);
        try {
            vector3d.x = Double.parseDouble(this.OD.Eg().getText());
            vector3d.y = Double.parseDouble(this.OE.Eg().getText());
            vector3d.z = Double.parseDouble(this.OF.Eg().getText());
            c03979_agv.cQ(Float.parseFloat(this.OG.Eg().getText()));
            c03979_agv.setPitch(Float.parseFloat(this.OH.Eg().getText()));
            c03979_agv.cR(Float.parseFloat(this.OI.Eg().getText()));
            n = ((C02537_XU)((Object)this.OO.getSelectedValue())).getId();
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to save a position keyframe!", (Throwable)exception);
        }
        ((C03989_ahE)this.value).b(C03936_agE.bdW, vector3d);
        ((C03989_ahE)this.value).b(C03936_agE.bdX, c03979_agv);
        ((C03989_ahE)this.value).b(C03936_agE.bea, n);
        C04031_ahu c04031_ahu = ((String)this.OP.getSelectedValue()).equalsIgnoreCase("Cubic Spline") ? new C04034_ahx() : (((String)this.OP.getSelectedValue()).equalsIgnoreCase("Catmull-Rom Spline") ? new C04033_ahw(0.5) : new C03985_ahA());
        c04031_ahu.f(C03936_agE.bdW);
        c04031_ahu.f(C03936_agE.bdX);
        C03992_ahH c03992_ahH = this.OL.a(this.OM, (C03989_ahE)this.value);
        if (c03992_ahH != null) {
            this.OL.a(c03992_ahH, c04031_ahu);
        }
        super.save();
        this.OL.a(this.OM);
        this.OM.aBa();
    }

    private String a(C04036_ahz c04036_ahz) {
        if (c04036_ahz instanceof C04034_ahx) {
            return "Cubic Spline";
        }
        if (c04036_ahz instanceof C04033_ahw) {
            return "Catmull-Rom Spline";
        }
        return "Linear";
    }
}

