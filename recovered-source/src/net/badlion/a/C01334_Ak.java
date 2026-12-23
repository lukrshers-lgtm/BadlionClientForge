/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01335_Al;
import net.badlion.a.C01336_Am;
import net.badlion.a.C01337_An;
import net.badlion.a.C01338_Ao;
import net.badlion.a.C01339_Ap;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01461_DE;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01487_De;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02423_VM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06265_zB;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06967_b;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01334_Ak
extends C01484_Db<C02423_VM, C01334_Ak> {
    private static final Logger LOGGER = LogManager.getLogger(C01334_Ak.class);
    private final String XZ;
    private final C06265_zB Ya;

    public C01334_Ak(C02423_VM c02423_VM) {
        this("", c02423_VM);
    }

    public C01334_Ak(String string, C02423_VM c02423_VM) {
        super(c02423_VM, c02423_VM.getUsername(), null, new C01335_Al());
        this.XZ = string;
        this.getChildren().clear();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.Ya = (C06265_zB)new C06265_zB(C05125_db.minecraft.lT().getPlayerUUID(), true).bT("account-dropdown-head");
        c06310_zuArray2[0] = this.Ya;
        this.aco = ((C01331_Ah)((C01331_Ah)new C01331_Ah(c02423_VM.getUsername()).bT("account-dropdown-title")).bT(this.XZ + "-account-dropdown-title")).BX();
        c06310_zuArray2[1] = this.aco;
        this.acq = (C01345_Av)new C01345_Av(new C01336_Am(this)).bT("dropdown-icon");
        c06310_zuArray2[2] = this.acq;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("account-dropdown-anchor")).d(c06310_zuArray2);
        this.d(c06310_zuArray);
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        C06967_b c06967_b = C05125_db.getInstance().fo();
        c06967_b.bzU();
        boolean bl = true;
        for (C02423_VM c02423_VM : c06967_b.bzW().values()) {
            if (c02423_VM.getPlayerUUID().equals(C05125_db.minecraft.lT().getPlayerUUID())) continue;
            C01461_DE c01461_DE = (C01461_DE)((C01461_DE)new C01461_DE<C02423_VM>("account", c02423_VM, new C01337_An(this, c02423_VM)).s(this.nk().Ky(), this.nl().Ky())).d(new C06310_zu[]{((C06265_zB)new C06265_zB(c02423_VM.getPlayerUUID(), true).bT("account-dropdown-small-head")).aH(6), ((C01331_Ah)((C01331_Ah)((C01331_Ah)((C01331_Ah)new C01331_Ah(c02423_VM.getUsername()).bT("account-dropdown-segment-text")).bT(this.XZ + "-account-dropdown-segment-text")).b(this.nl())).aH(6)).BX(), ((C01300_AC)((C01300_AC)new C01300_AC("account-dropdown-delete", C05272_gP.vq).f(new C01338_Ao(this, c02423_VM))).bj(C05125_db.minecraft.lT().getPlayerUUID().equals(c02423_VM.getPlayerUUID()))).aH(6)});
            if (bl) {
                c01461_DE.bT("dropdown-segment-top");
                bl = false;
            }
            this.a(c01461_DE);
        }
        this.a((C01487_De)((C01461_DE)((C01461_DE)new C01461_DE<C02423_VM>("account", null, new C01339_Ap(this)).s(this.nk().Ky(), this.nl().Ky())).bT("dropdown-segment-bottom")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Add account", new Object[0])).bT("account-dropdown-add-text")).bT(this.XZ + "-account-dropdown-add-text")}));
        super.init();
    }

    private void a(C02423_VM c02423_VM) {
        C06967_b c06967_b = C05125_db.getInstance().fo();
        String string = "";
        boolean bl = false;
        try {
            JsonObject jsonObject;
            string = C05125_db.getInstance().getWrapper().deleteProfile(C05125_db.minecraft.UF().getAbsolutePath(), c02423_VM.getPlayerUUID().toString());
            if (string.equals("true")) {
                bl = true;
            } else if (!string.equals("false") && !(jsonObject = new JsonParser().parse(string).getAsJsonObject()).has("error") && jsonObject.has("success")) {
                bl = true;
            }
        }
        catch (Exception exception) {
            LOGGER.info("Alt deletion crashed: " + string);
        }
        if (bl) {
            c06967_b.bzU();
        } else {
            LOGGER.info("Alt deletion failed: " + string);
        }
    }

    public void b(C02423_VM c02423_VM) {
        this.Ya.c(c02423_VM.getPlayerUUID());
        this.i(c02423_VM);
        this.Bl();
    }

    @Override
    public void onClick() {
        super.onClick();
        if (this.isOpen()) {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_ALT_MANAGER_OPEN, new C02028_Np().Qr());
        }
    }

    static /* synthetic */ void a(C01334_Ak c01334_Ak, C02423_VM c02423_VM) {
        c01334_Ak.a(c02423_VM);
    }

    static /* synthetic */ C06265_zB a(C01334_Ak c01334_Ak) {
        return c01334_Ak.Ya;
    }
}

