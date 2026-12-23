/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02040_OA;
import net.badlion.a.C02043_OD;
import net.badlion.a.C02045_OF;
import net.badlion.a.C02047_OH;
import net.badlion.a.C02048_OI;
import net.badlion.a.C02755_aBZ;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C03127_aIa;
import net.badlion.a.C03128_aIb;
import net.badlion.a.C03129_aIc;
import net.badlion.a.C03130_aId;
import net.badlion.a.C03131_aIe;
import net.badlion.a.C03132_aIf;
import net.badlion.a.C03133_aIg;
import net.badlion.a.C03134_aIh;
import net.badlion.a.C03135_aIi;
import net.badlion.a.C03143_aIq;
import net.badlion.a.C03144_aIr;
import net.badlion.a.C03145_aIs;
import net.badlion.a.C03146_aIt;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C03683_abQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05745_pL;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02046_OG {
    private static final Logger LOGGER = LogManager.getLogger(C02046_OG.class);
    private final C02040_OA aDR;
    private final C02043_OD aDS;
    private final C02045_OF aDT;
    private final List<C03069_aHV> aDU = new ArrayList<C03069_aHV>();
    private C03068_aHU aDV = null;
    private String aDW = null;
    private boolean loadedSettings = false;
    private long aDX = 0L;

    public C02046_OG() {
        this.aDR = new C02040_OA(this);
        this.aDS = new C02043_OD(this);
        this.aDT = new C02045_OF(this);
    }

    public void a(C03181_aJb c03181_aJb) {
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        switch (c03184_aJe.getType()) {
            case "INVITE_RESPONSE": {
                this.aDR.a((C03143_aIq)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03143_aIq.class));
                break;
            }
            case "INVITE_RECEIVE": {
                this.aDR.a((C03130_aId)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03130_aId.class));
                break;
            }
            case "INVITE_EXPIRE": {
                this.aDR.a((C03129_aIc)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03129_aIc.class));
                break;
            }
            case "INVITE_RESPONSE_SENDER": {
                this.aDR.a((C03132_aIf)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03132_aIf.class));
                break;
            }
            case "INVITE_RESPONSE_SUCCESS": {
                this.aDR.a((C03144_aIr)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03144_aIr.class));
                break;
            }
            case "DISCONNECT": {
                this.aDR.a((C03128_aIb)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03128_aIb.class));
                break;
            }
            case "PLAYER_KICK_RESPONSE": {
                this.aDR.a((C03146_aIt)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03146_aIt.class));
                break;
            }
            case "PARTY_LEAVE_RESPONSE": {
                this.aDR.c((C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class));
                break;
            }
            case "PARTY_DISBAND_RESPONSE": {
                this.aDR.d((C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class));
                break;
            }
            case "SYNC": {
                this.aDR.a((C03134_aIh)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03134_aIh.class));
                break;
            }
            case "ROLE_CHANGE": {
                this.aDR.a((C03133_aIg)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03133_aIg.class));
                break;
            }
            case "JOIN": {
                this.aDR.a((C03131_aIe)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03131_aIe.class));
                break;
            }
            case "PARTY_DISBAND": {
                this.aDR.a((C03127_aIa)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03127_aIa.class));
                break;
            }
            case "ROLE_CHANGE_RESPONSE": {
                this.aDR.b((C03146_aIt)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03146_aIt.class));
                break;
            }
            case "TEAM_CHANGE_RESPONSE": {
                this.aDR.e((C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class));
                break;
            }
            case "DATA_SYNC_RESPONSE": {
                this.aDR.f((C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class));
                break;
            }
            case "DATA_SYNC": {
                this.aDR.a((C03135_aIi)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03135_aIi.class));
                break;
            }
            case "OPTIONS_LOAD_RESPONSE": {
                this.aDR.a((C03145_aIs)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03145_aIs.class));
                break;
            }
            case "OPTIONS_UPDATE_RESPONSE": {
                this.aDR.g((C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class));
                break;
            }
            default: {
                LOGGER.warn("Invalid party message type \"" + c03184_aJe.getType() + "\" received from service.");
            }
        }
    }

    public void load() {
        C05125_db.jp.l(new C02047_OH(this));
    }

    public void tick() {
        if (this.aDV != null && this.aDX + 3000L < System.currentTimeMillis()) {
            C03683_abQ.ase();
            this.aDX = System.currentTimeMillis();
        }
    }

    public void dq(boolean bl) {
        this.loadedSettings = bl;
    }

    public boolean Rt() {
        return this.loadedSettings;
    }

    public C03069_aHV n(UUID uUID) {
        C03069_aHV c03069_aHV = null;
        for (C03069_aHV c03069_aHV2 : this.aDU) {
            if (!c03069_aHV2.bzd().equals(uUID)) continue;
            c03069_aHV = c03069_aHV2;
            break;
        }
        return c03069_aHV;
    }

    public List<C03069_aHV> Ru() {
        return this.aDU;
    }

    public C03068_aHU Rv() {
        return this.aDV;
    }

    public void a(C03068_aHU c03068_aHU) {
        this.aDV = c03068_aHU;
        if (this.aDV != null && this.aDW != null) {
            this.Ry().dm(this.aDW);
        }
    }

    public String Rw() {
        return this.aDW;
    }

    public void dm(String string) {
        this.aDW = string;
    }

    public C02040_OA Rx() {
        return this.aDR;
    }

    public C02043_OD Ry() {
        return this.aDS;
    }

    public C02045_OF Rz() {
        return this.aDT;
    }

    public void RA() {
        if (!C05125_db.minecraft.isMainThread()) {
            C05125_db.minecraft.q(new C02048_OI(this));
            return;
        }
        if (C05125_db.getInstance().fI().r(C05745_pL.class) != null) {
            C05125_db.getInstance().fI().j(C05745_pL.class);
        }
    }

    static /* synthetic */ boolean a(C02046_OG c02046_OG) {
        return c02046_OG.loadedSettings;
    }

    static /* synthetic */ C02043_OD b(C02046_OG c02046_OG) {
        return c02046_OG.aDS;
    }
}

