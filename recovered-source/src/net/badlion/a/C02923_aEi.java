/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02924_aEj;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;

public class C02923_aEi {
    private HashMap<UUID, N03865_a> cxp = new HashMap();
    private HashSet<UUID> cxq = new HashSet();
    public static C02923_aEi cxr = new C02923_aEi();

    public double a(C02804_aCV c02804_aCV, String string, C02862_aDa c02862_aDa) {
        JsonObject jsonObject;
        double d2 = 0.0;
        int n = c02804_aCV.brv();
        if (c02804_aCV.brw() == C03374_aNI.BACK) {
            C05125_db.iW.z(0.0, -0.33, c02862_aDa.bta() ? -0.22 : -0.16);
            return 0.0625;
        }
        if ((c02804_aCV.brw() == C03374_aNI.EYES || c02804_aCV.brw() == C03374_aNI.MASK || c02804_aCV.brw() == C03374_aNI.NOSE) && (jsonObject = c02804_aCV.brz()) != null && jsonObject.has("location")) {
            C05125_db.iW.z(0.0, jsonObject.get("location").getAsDouble() * 0.08, 0.0);
        }
        if (c02804_aCV.brw() == C03374_aNI.BANDANA && (jsonObject = c02804_aCV.brz()) != null && jsonObject.has("location")) {
            C05125_db.iW.z(0.0, jsonObject.get("location").getAsDouble() * 0.06, 0.0);
        }
        if (c02862_aDa.bta() && c02804_aCV.brw() == C03374_aNI.NECK) {
            C05125_db.iW.s(0.0f, 0.065f, 0.065f);
        }
        boolean bl = string.equals("facemask");
        if (c02862_aDa.btb() && !bl) {
            if (c02804_aCV.brw() == C03374_aNI.HAT) {
                switch (n) {
                    case 1: 
                    case 14: {
                        C05125_db.iW.s(0.0f, 0.16f, 0.03f);
                        break;
                    }
                    case 2: 
                    case 13: {
                        C05125_db.iW.s(0.0f, 0.15f, 0.0f);
                        break;
                    }
                    case 3: {
                        C05125_db.iW.s(0.0f, 0.15f, 0.0f);
                        break;
                    }
                    case 9: 
                    case 12: 
                    case 25: 
                    case 85: 
                    case 86: {
                        C05125_db.iW.s(0.0f, 0.09f, 0.0f);
                        break;
                    }
                    case 24: {
                        C05125_db.iW.s(0.0f, 0.05f, 0.0f);
                        break;
                    }
                    case 51: {
                        d2 = 0.012;
                        break;
                    }
                    case 115: {
                        d2 = 0.018;
                        C05125_db.iW.s(0.0f, -0.5f, 0.0f);
                        break;
                    }
                    case 116: {
                        d2 = 0.014;
                        C05125_db.iW.s(0.0f, -0.4f, 0.0f);
                        break;
                    }
                    case 119: 
                    case 121: 
                    case 122: 
                    case 144: {
                        C05125_db.iW.s(0.0f, 0.065f, 0.0f);
                    }
                }
            }
            switch (string) {
                case "cowboy": {
                    C05125_db.iW.s(0.0f, 0.18f, 0.0f);
                    break;
                }
                case "dogears": 
                case "catears": 
                case "spring_hat": {
                    C05125_db.iW.s(0.0f, 0.065f, 0.0f);
                    break;
                }
                case "santa_hat_v3": {
                    C05125_db.iW.s(0.0f, 0.1f, 0.0f);
                    break;
                }
                case "mistletoe_hat": {
                    C05125_db.iW.s(0.0f, 0.13f, 0.0f);
                    break;
                }
                case "panda": 
                case "bee": 
                case "fox": 
                case "turkey": 
                case "firefighter": 
                case "koala": 
                case "dragon": 
                case "piglin": 
                case "ghast": 
                case "zombiepiglin": 
                case "beaver": 
                case "ocelothat": 
                case "wolfhat": 
                case "starcrown": 
                case "frankenstein_bolt": 
                case "chicken_hat": 
                case "oktoberfest": 
                case "leaf_crown": 
                case "penguin_hat": 
                case "polar_hat": 
                case "ice_crown_v2": 
                case "frosted_crown": 
                case "nutcracker_hat": 
                case "christmas_tree_hat": 
                case "elf_v2_hat": 
                case "heart_crown": 
                case "walli_hat": 
                case "spring_flower_crown": 
                case "frog_hat": 
                case "dino_hat": 
                case "deer_hat": 
                case "bear_hat": 
                case "redpanda_hat": 
                case "unicorn_hat": 
                case "turtle_hat": 
                case "samurai_hat": 
                case "birthday_hat": 
                case "square_mask": 
                case "pumpkin_hat": 
                case "clown_mask": {
                    d2 = 0.018;
                    C05125_db.iW.s(0.0f, -0.1f, 0.0f);
                    break;
                }
                case "maleficient_hat": {
                    d2 = 0.018;
                    break;
                }
                case "flowers": {
                    d2 = 0.0025;
                    C05125_db.iW.s(0.0f, -0.2f, 0.0f);
                    break;
                }
                case "flowersnew": {
                    d2 = 0.015;
                }
            }
            switch (c02804_aCV.brw()) {
                case BANDANA: {
                    d2 = 0.012;
                    break;
                }
                case EYES: {
                    d2 = 0.0015;
                    C05125_db.iW.s(0.0f, 0.0f, 0.02f);
                }
            }
        } else {
            N03865_a n03865_a = this.cxp.get(c02862_aDa.bsW());
            if (n03865_a == null) {
                this.k(c02862_aDa.bsW(), c02862_aDa.bsX());
                return d2;
            }
            if (!n03865_a.bvA()) {
                return d2;
            }
            int n2 = n03865_a.cxv;
            int n3 = n03865_a.cxw;
            if (c02804_aCV.brw() == C03374_aNI.HAT) {
                switch (n) {
                    case 1: 
                    case 14: {
                        if (n2 <= 6) break;
                        C05125_db.iW.s(0.0f, 0.03f, 0.04f);
                        break;
                    }
                    case 2: 
                    case 13: {
                        if (n2 <= 6) break;
                        C05125_db.iW.s(0.0f, 0.1f, 0.0f);
                        break;
                    }
                    case 3: {
                        C05125_db.iW.s(0.0f, 0.01f * (float)n2, 0.0f);
                        break;
                    }
                    case 5: {
                        C05125_db.iW.s(0.0f, 0.0f, 0.03f);
                        break;
                    }
                    case 64: {
                        if (n2 <= 0) break;
                        d2 = 0.0015;
                        C05125_db.iW.s(0.0f, 0.0f, 0.02f);
                        break;
                    }
                    case 68: {
                        if (n2 <= 6) break;
                        C05125_db.iW.s(0.0f, 0.08f, 0.0f);
                        break;
                    }
                    case 115: {
                        if (n2 <= 5) break;
                        d2 = 0.008;
                        C05125_db.iW.s(0.0f, -0.15f, 0.0f);
                        break;
                    }
                    case 116: {
                        d2 = 0.008;
                        C05125_db.iW.s(0.0f, -0.24f, 0.0f);
                        break;
                    }
                    case 119: 
                    case 121: 
                    case 122: {
                        C05125_db.iW.s(0.0f, 0.04f, 0.0f);
                    }
                }
            }
            switch (string) {
                case "facemask": {
                    if (n3 >= 5) break;
                    C05125_db.iW.s(0.0f, 0.0f, 0.03f);
                    break;
                }
                case "dognose": {
                    if (n3 >= 5) break;
                    d2 = 0.002;
                    break;
                }
                case "dogears": 
                case "spring_hat": {
                    if (n2 <= 7) break;
                    C05125_db.iW.s(0.0f, 0.04f, 0.0f);
                    break;
                }
                case "catears": {
                    if (n2 <= 7) break;
                    d2 = 0.004;
                    break;
                }
                case "santa_hat_v3": 
                case "mistletoe_hat": {
                    C05125_db.iW.s(0.0f, 0.07f, 0.0f);
                    break;
                }
                case "panda": 
                case "bee": 
                case "fox": 
                case "turkey": 
                case "firefighter": 
                case "koala": 
                case "dragon": 
                case "piglin": 
                case "ghast": 
                case "zombiepiglin": 
                case "beaver": 
                case "ocelothat": 
                case "wolfhat": 
                case "starcrown": 
                case "maleficient_hat": 
                case "chicken_hat": 
                case "penguin_hat": 
                case "polar_hat": 
                case "ice_crown_v2": 
                case "frosted_crown": 
                case "christmas_tree_hat": 
                case "elf_v2_hat": 
                case "heart_crown": 
                case "walli_hat": 
                case "spring_flower_crown": 
                case "cow_hat": 
                case "frog_hat": 
                case "dino_hat": 
                case "deer_hat": 
                case "redpanda_hat": 
                case "unicorn_hat": 
                case "turtle_hat": 
                case "samurai_hat": 
                case "birthday_hat": 
                case "square_mask": 
                case "pumpkin_hat": 
                case "clown_mask": {
                    if (n2 <= 5) break;
                    d2 = 0.008;
                    C05125_db.iW.s(0.0f, -0.05f, 0.0f);
                    break;
                }
                case "frankenstein_bolt": {
                    if (n2 <= 5) break;
                    d2 = 0.012;
                    C05125_db.iW.s(0.0f, -0.05f, 0.0f);
                    break;
                }
                case "flowers": {
                    if (n2 <= 4) break;
                    d2 = 8.0E-4;
                    C05125_db.iW.s(0.0f, -0.05f, 0.0f);
                    break;
                }
                case "flowersnew": {
                    if (n2 <= 4) break;
                    d2 = 0.006;
                    C05125_db.iW.s(0.0f, -0.05f, 0.0f);
                    break;
                }
                case "bear_hat": {
                    if (n2 <= 5) break;
                    d2 = 0.015;
                    C05125_db.iW.s(0.0f, -0.05f, 0.0f);
                }
            }
            switch (c02804_aCV.brw()) {
                case BANDANA: {
                    if (n2 <= 4) break;
                    d2 = 0.001;
                    break;
                }
                case EYES: {
                    if (n2 <= 4 || c02804_aCV.brv() == 64 || bl) break;
                    d2 = 8.0E-4;
                }
            }
        }
        return d2;
    }

    private void k(UUID uUID, String string) {
        if (this.cxq.contains(uUID)) {
            return;
        }
        this.cxq.add(uUID);
        C05125_db.jp.l(new C02924_aEj(this, string, uUID));
    }

    private int q(BufferedImage bufferedImage) {
        int n = 8;
        int n2 = 8;
        while (n < 16) {
            for (int i = 32; i < 64; ++i) {
                int n3 = bufferedImage.getRGB(i, n);
                if (n3 >> 24 == 0) continue;
                return n2;
            }
            ++n;
            --n2;
        }
        return 0;
    }

    private int r(BufferedImage bufferedImage) {
        int n = 15;
        int n2 = 0;
        while (n >= 8) {
            for (int i = 32; i < 64; ++i) {
                int n3 = bufferedImage.getRGB(i, n);
                if (n3 >> 24 == 0) continue;
                return n2;
            }
            --n;
            ++n2;
        }
        return 0;
    }

    static /* synthetic */ int a(C02923_aEi c02923_aEi, BufferedImage bufferedImage) {
        return c02923_aEi.q(bufferedImage);
    }

    static /* synthetic */ int b(C02923_aEi c02923_aEi, BufferedImage bufferedImage) {
        return c02923_aEi.r(bufferedImage);
    }

    static /* synthetic */ HashMap a(C02923_aEi c02923_aEi) {
        return c02923_aEi.cxp;
    }

    static /* synthetic */ HashSet b(C02923_aEi c02923_aEi) {
        return c02923_aEi.cxq;
    }

    public static class N03865_a {
        int cxv = 0;
        int cxw = 0;

        boolean bvA() {
            return this.cxv != 0 || this.cxw != 0;
        }
    }
}

