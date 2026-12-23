/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04172_akc;
import net.badlion.a.C04261_amL;
import net.badlion.a.C04263_amN;
import net.badlion.a.C04466_aqE;
import net.badlion.a.C04469_aqH;
import net.badlion.a.C04490_aqc;
import net.badlion.a.C04493_aqf;
import net.badlion.a.C04494_aqg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;

public class C04491_aqd
extends C04054_aiQ {
    public static final C04469_aqH bNk = new C04469_aqH();
    public static final C04466_aqE bNl = new C04466_aqE();
    private final List<C04490_aqc> bNm = new ArrayList<C04490_aqc>();
    private C04490_aqc bNn = null;
    private C04263_amN bNo = null;
    private C04261_amL bNp = null;
    @C04045_aiH
    private final C04170_aka.N05315_a bNq = new C04170_aka.N05315_a().aHV().a(C04172_akc.bqD).b(Pattern.compile("(\\w+) opened a (?:WITHER|BLOOD) door!")).a((c04171_akb, matcher) -> bNl.js(matcher.group(1)));

    public C04491_aqd() {
        this.bNm.add(bNk);
        this.bNm.add(new C04493_aqf());
        this.bNm.add(bNl);
        this.bNm.add(new C04494_aqg());
    }

    private void aVU() {
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (this.bNn != null) {
            if (c02508_Ws == null) {
                this.bNn.uY();
                this.bNn = null;
            } else {
                boolean bl = this.bNn.p(c02508_Ws);
                if (!bl) {
                    this.bNn.uY();
                    this.bNn = null;
                }
            }
        } else {
            if (c02508_Ws == null) {
                return;
            }
            for (C04490_aqc c04490_aqc : this.bNm) {
                if (!c04490_aqc.p(c02508_Ws)) continue;
                this.bNn = c04490_aqc;
                this.bNn.aVP();
                C05125_db.minecraft.VR();
                return;
            }
        }
    }

    public boolean aVV() {
        return this.bNn != null && C05125_db.minecraft.UT() != null;
    }

    public boolean C(Class<?> clazz) {
        if (!this.aVV()) {
            return true;
        }
        return this.bNn.C(clazz);
    }

    public boolean aVQ() {
        if (!this.aVV()) {
            return true;
        }
        return this.bNn.aVQ();
    }

    public C04490_aqc aVW() {
        return this.bNn;
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        this.aVX();
        this.aVU();
        for (C04490_aqc c04490_aqc : this.bNm) {
            c04490_aqc.aVO();
        }
        if (!this.aVV()) {
            return;
        }
        this.aVW().KO();
    }

    @C04045_aiH
    private void b(C05231_fb c05231_fb) {
        if (this.bNp != null) {
            this.bNp.close();
            this.bNp = null;
        }
    }

    private void aVX() {
        boolean bl;
        if (this.bNo == null) {
            return;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        boolean bl2 = bl = C04083_ait.bib.C(C04263_amN.class) && c02508_Ws != null && c02508_Ws.afK() == C02501_Wl.EDIT_SIGN;
        if (!bl) {
            this.bNo.close();
            this.bNo = null;
        }
    }

    public C04263_amN aVY() {
        if (this.bNo == null) {
            this.bNo = new C04263_amN();
            C05125_db.getInstance().fI().d(this.bNo);
        }
        return this.bNo;
    }

    public C04261_amL aVZ() {
        if (this.bNp == null) {
            this.bNp = new C04261_amL();
            C05125_db.getInstance().fI().d(this.bNp);
        }
        return this.bNp;
    }
}

