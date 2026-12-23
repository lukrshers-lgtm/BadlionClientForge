/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02044_OE;
import net.badlion.a.C02046_OG;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C03072_aHY;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03136_aIj;
import net.badlion.a.C03137_aIk;
import net.badlion.a.C03138_aIl;
import net.badlion.a.C03139_aIm;
import net.badlion.a.C03140_aIn;
import net.badlion.a.C03141_aIo;
import net.badlion.a.C03142_aIp;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02043_OD {
    private static final Logger LOGGER = LogManager.getLogger(C02043_OD.class);
    private static final String aDA = "PLAYER_INVITE";
    private static final String aDB = "PLAYER_KICK";
    private static final String aDC = "PARTY_LEAVE";
    private static final String aDD = "PARTY_DISBAND";
    private static final String aDE = "ROLE_CHANGE";
    private static final String aDF = "INVITE_RESPONSE";
    private static final String aDG = "TEAM_CHANGE";
    private static final String aDH = "DATA_SYNC";
    private static final String aDI = "OPTIONS_LOAD";
    private static final String aDJ = "OPTIONS_UPDATE";
    private static final String aDK = "REQUEST_PARTY";
    private static final String aDL = "SERVER_CONNECT";
    private static final String aDM = "SERVER_DISCONNECT";
    private final C02046_OG kq;
    private final Map<String, Long> aDN = new HashMap<String, Long>();

    public C02043_OD(C02046_OG c02046_OG) {
        this.kq = c02046_OG;
    }

    private void a(C03184_aJe c03184_aJe) {
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "partyservice", C05125_db.iR.toJsonTree((Object)c03184_aJe).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        LOGGER.debug("Sending request to party: " + string);
        C05125_db.jp.l(new C02044_OE(this, string));
    }

    public void l(UUID uUID) {
        if (this.g(aDA, 5)) {
            return;
        }
        for (C03069_aHV c03069_aHV : this.kq.Ru()) {
            if (c03069_aHV.bzg() == null || !c03069_aHV.bzg().equals(uUID)) continue;
            return;
        }
        C03136_aIj c03136_aIj = new C03136_aIj(uUID);
        this.a(new C03184_aJe(aDA, C05125_db.iR.toJsonTree((Object)c03136_aIj).getAsJsonObject()));
    }

    public void i(String string, boolean bl) {
        if (this.g(aDA, 5)) {
            return;
        }
        if (bl) {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_PARTY_MENU_ADD_PLAYER_CLICK, new C02028_Np().Qr());
        }
        for (C03069_aHV c03069_aHV : this.kq.Ru()) {
            if (c03069_aHV.bzg() == null || !c03069_aHV.bzh().equalsIgnoreCase(string)) continue;
            return;
        }
        C03136_aIj c03136_aIj = new C03136_aIj(string);
        this.a(new C03184_aJe(aDA, C05125_db.iR.toJsonTree((Object)c03136_aIj).getAsJsonObject()));
    }

    public void m(UUID uUID) {
        if (this.g(aDB, 5)) {
            return;
        }
        C03137_aIk c03137_aIk = new C03137_aIk(uUID);
        this.a(new C03184_aJe(aDB, C05125_db.iR.toJsonTree((Object)c03137_aIk).getAsJsonObject()));
    }

    public void Rj() {
        if (this.g(aDC, 10)) {
            return;
        }
        this.a(new C03184_aJe(aDC, new JsonObject()));
    }

    public void Rk() {
        if (this.g(aDD, 10)) {
            return;
        }
        this.a(new C03184_aJe(aDD, new JsonObject()));
    }

    public void a(UUID uUID, C03072_aHY c03072_aHY) {
        C03139_aIm c03139_aIm = new C03139_aIm(uUID, c03072_aHY);
        this.a(new C03184_aJe(aDE, C05125_db.iR.toJsonTree((Object)c03139_aIm).getAsJsonObject()));
    }

    public void a(C03069_aHV c03069_aHV, boolean bl) {
        if (this.g(aDF, 5)) {
            return;
        }
        C03138_aIl c03138_aIl = new C03138_aIl(c03069_aHV.bzd(), bl);
        this.a(new C03184_aJe(aDF, C05125_db.iR.toJsonTree((Object)c03138_aIl).getAsJsonObject()));
    }

    public void dm(String string) {
        if (C05125_db.getInstance().fl().Rv() != null) {
            C03141_aIo c03141_aIo = new C03141_aIo(string);
            this.a(new C03184_aJe(aDG, C05125_db.iR.toJsonTree((Object)c03141_aIo).getAsJsonObject()));
        }
        this.kq.dm(string);
    }

    public void Rl() {
        if (C05125_db.getInstance().fl().Rv() != null) {
            C03141_aIo c03141_aIo = new C03141_aIo("");
            this.a(new C03184_aJe(aDG, C05125_db.iR.toJsonTree((Object)c03141_aIo).getAsJsonObject()));
        }
        this.kq.dm(null);
    }

    public void a(String string, C03073_aHZ c03073_aHZ) {
        C03142_aIp c03142_aIp = new C03142_aIp(string, c03073_aHZ);
        this.a(new C03184_aJe(aDH, C05125_db.iR.toJsonTree((Object)c03142_aIp).getAsJsonObject()));
    }

    public void Rm() {
        this.a(new C03184_aJe(aDI, new JsonObject()));
    }

    public boolean Rn() {
        if (this.g(aDJ, 2)) {
            return false;
        }
        C03140_aIn c03140_aIn = new C03140_aIn(C05125_db.getInstance().getWrapper().getActiveModProfile().getRemotePartySettings());
        this.a(new C03184_aJe(aDJ, C05125_db.iR.toJsonTree((Object)c03140_aIn).getAsJsonObject()));
        return true;
    }

    public void Ro() {
        this.a(new C03184_aJe(aDK, new JsonObject()));
    }

    public void Rp() {
        this.a(new C03184_aJe(aDL, new JsonObject()));
    }

    public void Rq() {
        this.a(new C03184_aJe(aDM, new JsonObject()));
    }

    private boolean g(String string, int n) {
        Long l = this.aDN.get(string);
        if (l != null) {
            if (l + (long)n * 1000L > System.currentTimeMillis()) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("Please wait a bit before sending this request again...", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                return true;
            }
            this.aDN.remove(string);
        }
        this.aDN.put(string, System.currentTimeMillis());
        return false;
    }
}

