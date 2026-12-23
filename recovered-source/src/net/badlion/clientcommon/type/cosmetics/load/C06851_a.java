/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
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
import net.badlion.a.C05147_dx;
import net.badlion.clientcommon.type.cosmetics.load.C06853_c;
import net.badlion.clientcommon.type.cosmetics.load.C06855_e;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C06851_a
extends C06853_c {
    private static final Logger LOGGER = LogManager.getLogger(C06851_a.class);
    private final C02807_aCY kd;

    public C06851_a(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
    }

    @Override
    public boolean a(C02804_aCV c02804_aCV, C03379_aNN c03379_aNN, int n) {
        if (c03379_aNN == null) {
            return false;
        }
        String string = this.b(c03379_aNN).getAsString();
        C05147_dx c05147_dx = C05125_db.jl.ma(string);
        if (c05147_dx == null) {
            this.a(c03379_aNN, c02804_aCV);
            return false;
        }
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        int n2 = c02806_aCX.brv();
        if (c02804_aCV.brr() && c02804_aCV.brx() != null && c02804_aCV.brx().has("color") && (c02804_aCV.brw() != C03374_aNI.HAT || n2 != 159)) {
            this.kd.V(c02804_aCV);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        return this.a(c05147_dx, n, c02804_aCV, c03379_aNN);
    }

    @Override
    public void a(C03379_aNN c03379_aNN, C02804_aCV c02804_aCV) {
        Set<String> set;
        if (!this.cuU.add(c02804_aCV.brL())) {
            return;
        }
        C03374_aNI c03374_aNI = c03379_aNN.buJ();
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
            String string2;
            if (c03379_aNN.bHI() != null) {
                String string3;
                C06855_e c06855_e = this.b(c03379_aNN);
                String string4 = c06855_e.getAsString();
                if (!C05125_db.jl.md(string4)) {
                    String string5 = "blc/textures/cosmetics/" + string + "/" + n + "/" + string + "_" + n;
                    String object = (String)string5 + ".avif";
                    set.add(C05125_db.jl.a(string4, object, bl, bl, false));
                    if (c03379_aNN.bHP()) {
                        string3 = (String)string5 + "-1";
                        String string6 = string3 + ".avif";
                        set.add(C05125_db.jl.a(string4 + "-1", string6, bl, bl, false));
                    }
                }
                if (c03445_aOa != null && c03445_aOa.bID()) {
                    for (C03445_aOa c03445_aOa2 : c03445_aOa.bur()) {
                        c06855_e = this.b(c03379_aNN, c03445_aOa2.bHJ());
                        string4 = c06855_e.getAsString();
                        if (C05125_db.jl.isRegistered(string4)) continue;
                        string3 = "blc/textures/cosmetics/" + string + "/" + n + "/" + string + "_" + n + "_" + c03445_aOa2.bHJ();
                        String string7 = string3 + ".avif";
                        set.add(C05125_db.jl.a(string4, string7, bl, bl, false));
                        if (!c03379_aNN.bHP()) continue;
                        String string8 = string3 + "-1";
                        string7 = string8 + ".avif";
                        set.add(C05125_db.jl.a(string4 + "-1", string7, bl, bl, false));
                    }
                }
                this.kd.a(c02804_aCV.brL(), set);
                return;
            }
            C06855_e c06855_e = this.b(c03379_aNN);
            String string8 = c06855_e.getAsString();
            if (c03374_aNI == C03374_aNI.WINGS && n == 1 && !C05125_db.jl.isRegistered(string8)) {
                string2 = "blc/textures/cosmetics/wing/dragon.avif";
                set.add(C05125_db.jl.a(string8, string2, false, false, false));
            }
            if (!C05125_db.jl.isRegistered(string8)) {
                string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + ".avif";
                set.add(C05125_db.jl.a(string8, string2, bl, bl, false));
                if ((c02804_aCV.brt() || c03379_aNN.bHP()) && !C05125_db.jl.isRegistered(string8 + "-1")) {
                    string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "-1.avif";
                    set.add(C05125_db.jl.a(string8 + "-1", string2, bl, bl, false));
                }
                if (c03445_aOa != null && c03445_aOa.bur() != null) {
                    for (C03445_aOa c03445_aOa3 : c03445_aOa.bur()) {
                        if (!c03445_aOa3.bID() || C05125_db.jl.isRegistered(string8 = (c06855_e = this.b(c03379_aNN, c03445_aOa3.bHJ())).getAsString())) continue;
                        string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "_" + c03445_aOa3.bHJ() + ".avif";
                        set.add(C05125_db.jl.a(string8, string2, bl, bl, false));
                    }
                }
                if (c03374_aNI == C03374_aNI.WINGS && c03445_aOa != null && c03445_aOa.bur() != null && c03445_aOa.bur().size() > 0) {
                    string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n + "_2.avif";
                    set.add(C05125_db.jl.a(string8 + "-overlay", string2, bl, bl, false));
                }
            }
        } else {
            Object object;
            String string9 = null;
            boolean bl2 = false;
            switch (c03374_aNI) {
                case BOW: {
                    string9 = "blc/textures/cosmetics/cupidbow/cupidbow_" + n + ".avif";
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
                        string9 = "blc/textures/cosmetics/insider_nametag/badlion_logo.avif";
                    }
                    bl2 = true;
                    bl = false;
                    break;
                }
                case SUPPORTER_PASS_ICON: {
                    object = "pass_icons";
                    string9 = "blc/textures/cosmetics/" + (String)object + "/" + n + "/" + (String)object + "_" + n + "-" + c02804_aCV.brG().buI() + ".avif";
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
            LOGGER.debug("Trying to load nametag texture {}/{} {}", (Object)c03374_aNI, (Object)n, (Object)string10);
            if (string9 != null && !C05125_db.jl.isRegistered(string10)) {
                LOGGER.debug("Load nametag texture {}/{} {}", (Object)c03374_aNI, (Object)n, (Object)string10);
                set.add(C05125_db.jl.a(string10, string9, bl, bl, bl2));
            }
        }
        this.kd.a(c02804_aCV.brL(), set);
    }

    @Override
    public boolean b(C02804_aCV c02804_aCV, C03379_aNN c03379_aNN, int n) {
        int n2 = c02804_aCV.brv();
        String string = "blc/textures/cosmetics/elytra/elytra_" + n2 + ".avif";
        String string2 = "elytra_" + n2;
        C05147_dx c05147_dx = C05125_db.jl.ma(string2);
        if (c05147_dx == null && !this.cuV.contains(string2)) {
            this.cuV.add(string2);
            boolean bl = c03379_aNN.bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(string2, string, bl, bl, false);
            return false;
        }
        return this.a(c05147_dx, n, c02804_aCV, c03379_aNN);
    }

    private boolean a(C05147_dx c05147_dx, int n, C02804_aCV c02804_aCV, C03379_aNN c03379_aNN) {
        int n2;
        if (c05147_dx == null) {
            return false;
        }
        if (n <= 0 && c02804_aCV != null && c03379_aNN != null && c03379_aNN.bHI() != null) {
            int n3 = this.kd.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
            n2 = c05147_dx.P(n3);
        } else {
            n2 = c05147_dx.P(n);
            if (n2 == -1) {
                n2 = c05147_dx.P(0);
            }
        }
        if (c02804_aCV != null) {
            C07058_j.N08650_a n08650_a;
            C02944_aFC c02944_aFC;
            float f2;
            C02945_aFD c02945_aFD = this.kd.bss();
            if (c02804_aCV.brs() && (f2 = c02804_aCV.Cv()) != 1.0f && (c02944_aFC = c02945_aFD.b(n2, (n08650_a = c05147_dx.eK()).getWidth(), n08650_a.getHeight(), f2)).isComplete()) {
                n2 = c02944_aFC.Da();
            }
        }
        if (n2 != -1) {
            C05125_db.iW.cw(n2);
            return true;
        }
        return false;
    }
}

