/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Collections;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06203_xt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07028_cc;

public class C01400_Bx
extends C06310_zu<C01400_Bx> {
    private final C02991_aFx ZQ = new C02991_aFx();
    private C02804_aCV Cf;
    private C02991_aFx.N03944_a ZR;
    private C02474_WK ZS;
    private boolean ZT;
    private boolean ZU;
    private boolean ZV;

    public C01400_Bx(C02804_aCV c02804_aCV) {
        this.Cf = c02804_aCV;
        this.ZQ.ho(true);
        this.a(C01856_Kc.RENDER, C01856_Kc.TICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (!this.isRegistered()) {
            return;
        }
        C05125_db.iW.color(0.0f, 0.0f, 0.0f, 0.0f);
        C03374_aNI c03374_aNI = this.Cf.brw();
        float f2 = 0.0f;
        if (c03374_aNI.isHatType()) {
            f2 = 1.0f;
        } else if (c03374_aNI.equals((Object)C03374_aNI.CAPE)) {
            f2 = 0.65f;
        } else if (c03374_aNI.equals((Object)C03374_aNI.BOW)) {
            f2 = 0.35f;
        } else if (c03374_aNI.equals((Object)C03374_aNI.SHIELD) || c03374_aNI == C03374_aNI.BACK) {
            f2 = 0.35f;
        }
        C02991_aFx.N03944_a n03944_a = this.ZR != null ? this.ZR : (c03374_aNI == C03374_aNI.BANDANA ? C02991_aFx.N03944_a.HEAD : C02991_aFx.N03944_a.NONE);
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 1.0f;
        int n = this.Cf.brv();
        switch (c03374_aNI) {
            case HAT: {
                f5 = this.aM(n);
                if (n != 186) break;
                f2 = 0.6f;
                break;
            }
            case PLAYER_PET: 
            case PET: {
                f4 = 0.75f;
                f5 = 1.2f;
                f2 = 2.0f;
                f3 = 10.0f;
                if (n != 60) break;
                f4 += 0.35f;
                f5 += 0.15f;
                break;
            }
            case NOSE: 
            case BANDANA: 
            case MASK: 
            case EYES: {
                f5 = 0.7f;
                break;
            }
            case EARS: {
                f4 = 0.1f;
                f5 = 0.84f;
                f6 = 0.8f;
                break;
            }
            case NECK: {
                f5 = 0.35f;
                break;
            }
            case MOUTH: {
                f5 = 0.49f;
                break;
            }
            case WINGS: {
                f4 = 0.1f;
                f5 = 0.2f;
                f6 = 0.8f;
                if (!C06203_xt.Sb) break;
                f3 = -30.0f;
                break;
            }
            case BACK: {
                f5 = 0.0f;
                f3 = 220.0f;
                break;
            }
            case SHIELD: {
                f5 = 0.0f;
                break;
            }
            case BOW: {
                f3 = -180.0f;
                break;
            }
            case TAIL: {
                f4 = 0.2f;
                f5 = 0.1f;
                f3 = 220.0f;
                break;
            }
            case ARM_BAND: {
                f4 = 0.52f;
                f2 = 2.0f;
            }
        }
        JsonObject jsonObject = null;
        JsonObject jsonObject2 = null;
        C03374_aNI c03374_aNI2 = this.Cf.brw();
        if (c03374_aNI2 == C03374_aNI.BOW || c03374_aNI2 == C03374_aNI.SHIELD) {
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("location", "BACK");
            jsonObject = this.Cf.brz();
            this.Cf.q(jsonObject2);
        }
        if (this.ZU) {
            C07028_cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        }
        if (this.Cf.brw() == C03374_aNI.SPRAY || this.Cf.brw() == C03374_aNI.EMOTE || this.Cf.brw() == C03374_aNI.INSIDER_NAMETAG_ICON || this.Cf.brw() == C03374_aNI.BLC_NAMETAG_ICON || this.Cf.brw() == C03374_aNI.SUPPORTER_PASS_ICON) {
            if (C05125_db.getInstance().eY().Q(this.Cf)) {
                C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.Cf.brv(), this.Cf.brw());
                C05125_db.iW.aea();
                C02797_aCO c02797_aCO = this.Cf.getModColor();
                if (c03379_aNN.bHN() && c02797_aCO != null && c02797_aCO.brk()) {
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.dg(7425);
                    C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.width, c02797_aCO);
                    C05125_db.iW.dg(7424);
                } else {
                    C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.width);
                }
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        } else {
            C05125_db.iW.aew();
            this.ZQ.a(Collections.singletonList(this.Cf), n03944_a, this.ZS, false, false, true, false, this.x + this.width * f4, this.y + this.height * f5, this.width * f6, this.height * f6, f2, f3, false);
            C05125_db.iW.aex();
            if (this.Cf.isLocked() && !this.ZT) {
                C01787_JM.anp.r(this.x, this.y, this.width, this.height);
            }
        }
        if (this.ZU) {
            C07028_cc.bCZ();
        }
        if (jsonObject2 != null && this.Cf.brz() == jsonObject2) {
            this.Cf.q(jsonObject);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.ZQ.tick();
    }

    @Override
    protected void nR() {
        super.nR();
        if (!this.ZV) {
            this.ZV = true;
            C05125_db.jp.b(() -> {
                this.ZV = false;
                if (this.tO) {
                    this.CG();
                }
            }, 50L);
        }
    }

    @Override
    public void nQ() {
        super.nQ();
        this.CG();
    }

    private void CG() {
        if (!this.Cf.isActive()) {
            C05125_db.getInstance().eY().T(this.Cf);
        }
    }

    public void C(C02804_aCV c02804_aCV) {
        this.Cf = c02804_aCV;
    }

    public C02804_aCV CH() {
        return this.Cf;
    }

    public void a(C02991_aFx.N03944_a n03944_a) {
        this.ZR = n03944_a;
    }

    public void g(C02474_WK c02474_WK) {
        this.ZS = c02474_WK;
    }

    private float aM(int n) {
        switch (n) {
            case 9: 
            case 12: 
            case 17: 
            case 21: 
            case 24: 
            case 25: 
            case 36: 
            case 43: 
            case 45: 
            case 52: 
            case 68: 
            case 76: 
            case 77: 
            case 85: 
            case 86: 
            case 93: 
            case 96: 
            case 110: 
            case 114: 
            case 119: 
            case 121: 
            case 122: 
            case 130: 
            case 147: 
            case 159: 
            case 167: 
            case 170: 
            case 172: 
            case 174: 
            case 175: 
            case 188: 
            case 189: 
            case 190: 
            case 196: 
            case 197: 
            case 202: 
            case 210: 
            case 213: {
                return 1.25f;
            }
            case 55: 
            case 168: 
            case 171: {
                return 1.35f;
            }
            case 116: 
            case 211: {
                return 0.85f;
            }
        }
        return 0.98f;
    }

    public C02991_aFx CI() {
        return this.ZQ;
    }

    public C01400_Bx bM(boolean bl) {
        this.ZT = bl;
        return this;
    }

    public C01400_Bx bN(boolean bl) {
        this.ZU = bl;
        return this;
    }
}

