/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02944_aFC;
import net.badlion.a.C02945_aFD;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.load.C06853_c;
import net.badlion.clientcommon.type.cosmetics.load.C06855_e;
import net.badlion.clientcommon.util.C07058_j;

public final class C06856_f
extends C06853_c {
    private final C02807_aCY kd;

    public C06856_f(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
    }

    @Override
    public boolean a(C02804_aCV c02804_aCV, C03379_aNN c03379_aNN, int n) {
        C07058_j.N08650_a n08650_a;
        C02944_aFC c02944_aFC;
        float f2;
        int n2;
        if (c03379_aNN == null) {
            return false;
        }
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        int n3 = c02806_aCX.brv();
        C03374_aNI c03374_aNI = c02806_aCX.brw();
        this.a(c03379_aNN, c02804_aCV);
        if (c03379_aNN.buJ() != C03374_aNI.WINGS || c03379_aNN.brv() != 1) {
            if (c03379_aNN.bHI() != null) {
                boolean bl = true;
                n2 = c03379_aNN.bHI().btP();
                for (int i = 0; i < n2; ++i) {
                    String string = this.b(c03379_aNN, i).getAsString();
                    if (C05125_db.jl.md(string)) continue;
                    bl = false;
                    break;
                }
                if (!bl) {
                    return false;
                }
            } else {
                String string = this.b(c03379_aNN).getAsString();
                if (!C05125_db.jl.md(string)) {
                    return false;
                }
                if (c02804_aCV.brw() == C03374_aNI.WINGS) {
                    C03445_aOa c03445_aOa = null;
                    Map<String, C03445_aOa> map = this.kd.bsC().btT().get((Object)c02804_aCV.brw());
                    if (map != null) {
                        c03445_aOa = map.get(c03379_aNN.bHJ());
                    }
                    if (c03445_aOa != null && c03445_aOa.bur() != null && c03445_aOa.bur().size() > 0 && !C05125_db.jl.md(string + "-overlay")) {
                        return false;
                    }
                }
            }
        }
        if (c02804_aCV.brr() && c02804_aCV.brx() != null && c02804_aCV.brx().has("color") && (c02804_aCV.brw() != C03374_aNI.HAT || n3 != 159)) {
            this.kd.V(c02804_aCV);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        String string = "";
        if (c03379_aNN.bHI() != null) {
            if (n == -1) {
                n = this.kd.a(c03379_aNN, c03374_aNI, n3);
            }
            if (n != -1) {
                string = this.b(c03379_aNN, n).getAsString();
            }
        } else {
            if (c03374_aNI.equals((Object)C03374_aNI.WINGS) && n3 == 1) {
                C05125_db.minecraft.UN().q(C02807_aCY.csD);
                return true;
            }
            string = this.b(c03379_aNN).getAsString();
        }
        n2 = C05125_db.jl.mc(string);
        C02945_aFD c02945_aFD = this.kd.bss();
        if (c02804_aCV.brs() && (f2 = c02804_aCV.Cv()) != 1.0f && (c02944_aFC = c02945_aFD.b(n2, (n08650_a = C05125_db.jl.mh(string)).getWidth(), n08650_a.getHeight(), f2)).isComplete()) {
            n2 = c02944_aFC.Da();
        }
        if (n2 == -1) {
            return false;
        }
        C05125_db.iW.cw(n2);
        return true;
    }

    @Override
    public void a(C03379_aNN c03379_aNN, C02804_aCV c02804_aCV) {
        Set<String> set;
        if (!this.cuU.add(c02804_aCV.brL())) {
            return;
        }
        C03374_aNI c03374_aNI = c02804_aCV.brw();
        String string = c03374_aNI.getDirName();
        int n = c03379_aNN.brv();
        boolean bl = c03379_aNN.bHF() == C03386_aNU.LINEAR;
        C03445_aOa c03445_aOa = null;
        Map<String, C03445_aOa> map = this.kd.bsC().btT().get((Object)c03374_aNI);
        if (map != null) {
            c03445_aOa = map.get(c03379_aNN.bHJ());
        }
        if ((set = this.kd.bsa().get(c02804_aCV.brL())) == null) {
            set = new HashSet<String>();
        }
        if (string != null && !string.isEmpty() && c03374_aNI != C03374_aNI.INSIDER_NAMETAG_ICON) {
            if (c03379_aNN.bHI() != null) {
                for (int i = 0; i < c03379_aNN.bHI().btP(); ++i) {
                    String string2;
                    C06855_e c06855_e = this.b(c03379_aNN, i);
                    String string3 = c06855_e.getAsString();
                    if (!C05125_db.jl.isRegistered(string3)) {
                        String string4 = "blc/textures/cosmetics/" + string + "/" + n + "/" + string + "_" + n + "-" + i;
                        String c03445_aOa2 = (String)string4 + ".png";
                        set.add(C05125_db.jl.a(string3, c03445_aOa2, bl, bl, false));
                        if (c03379_aNN.bHP()) {
                            string2 = (String)string4 + "-1";
                            String string5 = string2 + ".png";
                            set.add(C05125_db.jl.a(string3 + "-1", string5, bl, bl, false));
                        }
                    }
                    if (c03445_aOa == null || !c03445_aOa.bID()) continue;
                    for (C03445_aOa c03445_aOa2 : c03445_aOa.bur()) {
                        c06855_e = this.a(c03379_aNN, i, c03445_aOa2.bHJ());
                        string3 = c06855_e.getAsString();
                        if (C05125_db.jl.isRegistered(string3)) continue;
                        string2 = "blc/textures/cosmetics/" + string + "/" + n + "/" + string + "_" + n + "_" + c03445_aOa2.bHJ() + "-" + i;
                        String string6 = string2 + ".png";
                        set.add(C05125_db.jl.a(string3, string6, bl, bl, false));
                        if (!c03379_aNN.bHP()) continue;
                        String string7 = string2 + "-1";
                        string6 = string7 + ".png";
                        set.add(C05125_db.jl.a(string3 + "-1", string6, bl, bl, false));
                    }
                }
                this.kd.a(c02804_aCV.brL(), set);
                return;
            }
            C06855_e c06855_e = this.b(c03379_aNN);
            String string7 = c06855_e.getAsString();
            if (!C05125_db.jl.isRegistered(string7)) {
                String string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + ".png";
                set.add(C05125_db.jl.a(string7, string8, bl, bl, false));
                if (c02804_aCV.brt() && !C05125_db.jl.isRegistered(string7 + "-1")) {
                    string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "-1.png";
                    set.add(C05125_db.jl.a(string7 + "-1", string8, bl, bl, false));
                }
                if (c03445_aOa != null && c03445_aOa.bur() != null) {
                    for (C03445_aOa c03445_aOa3 : c03445_aOa.bur()) {
                        if (!c03445_aOa3.bID() || C05125_db.jl.isRegistered(string7 = (c06855_e = this.b(c03379_aNN, c03445_aOa3.bHJ())).getAsString())) continue;
                        string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "_" + c03445_aOa3.bHJ() + ".png";
                        set.add(C05125_db.jl.a(string7, string8, bl, bl, false));
                    }
                }
                if (c02804_aCV.brw() == C03374_aNI.WINGS && c03445_aOa != null && c03445_aOa.bur() != null && c03445_aOa.bur().size() > 0) {
                    string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "_2.png";
                    set.add(C05125_db.jl.a(string7 + "-overlay", string8, bl, bl, false));
                }
            }
        } else {
            Object object;
            String string9 = null;
            boolean bl2 = false;
            switch (c03374_aNI) {
                case BOW: {
                    string9 = "blc/textures/cosmetics/cupidbow/cupidbow_" + n + ".png";
                    break;
                }
                case INSIDER_NAMETAG_ICON: {
                    string9 = "blc/textures/cosmetics/insider_nametag/" + (c03379_aNN.bHI() != null ? n + "/" : "") + n + ".avif";
                    bl2 = true;
                    bl = c03379_aNN.bHF() == C03386_aNU.LINEAR;
                    break;
                }
                case BLC_NAMETAG_ICON: {
                    if (n == 1) {
                        string9 = "blc/textures/cosmetics/insider_nametag/badlion_logo.png";
                    }
                    bl2 = true;
                    bl = false;
                    break;
                }
                case SUPPORTER_PASS_ICON: {
                    object = "pass_icons";
                    string9 = "blc/textures/cosmetics/" + (String)object + "/" + n + "/" + (String)object + "_" + n + "-" + c02804_aCV.brG().buI() + ".png";
                    bl2 = true;
                    bl = false;
                    break;
                }
                case WINGS: {
                    if (n != 1) break;
                    return;
                }
            }
            object = this.b(c03379_aNN);
            String string10 = ((C06855_e)object).getAsString();
            if (string9 != null && !C05125_db.jl.isRegistered(string10)) {
                set.add(C05125_db.jl.a(string10, string9, bl, bl, bl2));
                switch (c02804_aCV.brw()) {
                    case INSIDER_NAMETAG_ICON: 
                    case BLC_NAMETAG_ICON: {
                        if (C05125_db.jl.isRegistered(string10)) break;
                        set.add(C05125_db.jl.a(string10, string9, bl, bl, false));
                    }
                }
            }
        }
        this.kd.a(c02804_aCV.brL(), set);
    }

    @Override
    public boolean b(C02804_aCV c02804_aCV, C03379_aNN c03379_aNN, int n) {
        int n2 = c02804_aCV.brv();
        String string = "blc/textures/cosmetics/elytra/elytra_" + n2 + ".png";
        String string2 = "elytra_" + n2;
        if (!this.cuV.contains(string2)) {
            this.cuV.add(string2);
            boolean bl = c03379_aNN.bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(string2, string, bl, bl, false);
            return false;
        }
        int n3 = C05125_db.jl.mc(string2);
        if (n3 == -1) {
            return false;
        }
        return C05125_db.jl.lZ(string2);
    }
}

