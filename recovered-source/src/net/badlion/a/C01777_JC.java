/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01344_Au;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01596_Fh;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;

public class C01777_JC {
    public static void b(C06310_zu<?> c06310_zu, float f2) {
        c06310_zu.Bc();
        if (c06310_zu instanceof C01322_AY) {
            c06310_zu.bT("mod-option-colorpicker");
        } else if (c06310_zu instanceof C01508_Dz) {
            c06310_zu.bT("mod-option-dropdown");
        } else if (c06310_zu instanceof C01489_Dg) {
            c06310_zu.bT("mod-option-lite-dropdown");
        } else if (c06310_zu instanceof C01770_Iw) {
            c06310_zu.bT("mod-option-slider");
        } else if (c06310_zu instanceof C01765_Ir) {
            c06310_zu.bT("mod-option-lite-slider");
        } else if (c06310_zu instanceof C01346_Aw) {
            c06310_zu.bT("mod-option-switch");
        } else if (c06310_zu instanceof C01344_Au) {
            c06310_zu.bT("mod-option-lite-toggle");
        } else if (c06310_zu instanceof C01593_Fe || c06310_zu instanceof C01596_Fh) {
            if (C05125_db.eX()) {
                c06310_zu.bT("mod-option-lite-keybind");
            } else {
                c06310_zu.bT("mod-option-keybind");
            }
        } else if (c06310_zu instanceof C01341_Ar) {
            c06310_zu.bT("mod-option-checkbox");
        } else if (c06310_zu instanceof C01348_Ay) {
            c06310_zu.bT("mod-option-button");
        } else if (c06310_zu instanceof C01325_Ab && c06310_zu.getChildren().get(0) instanceof C01512_EC) {
            c06310_zu.bT("input-container mod-option-input-container");
            c06310_zu.Bj().getChildren().get(0).bT("input-field");
        }
    }

    public static float a(float f2, C06310_zu<?> c06310_zu) {
        if (c06310_zu instanceof C01322_AY || c06310_zu instanceof C01346_Aw) {
            return f2 - 70.0f;
        }
        if (c06310_zu instanceof C01508_Dz) {
            return f2 - 170.0f;
        }
        if (c06310_zu instanceof C01489_Dg) {
            return f2 - 200.0f;
        }
        if (c06310_zu instanceof C01723_IB) {
            return f2 - 250.0f;
        }
        if (c06310_zu instanceof C01770_Iw) {
            return f2 - 20.0f;
        }
        if (c06310_zu instanceof C01765_Ir) {
            return f2 - 20.0f;
        }
        if (c06310_zu instanceof C01344_Au) {
            return f2 - 40.0f;
        }
        if (c06310_zu instanceof C01593_Fe || c06310_zu instanceof C01596_Fh) {
            return f2 - 140.0f;
        }
        if (c06310_zu instanceof C01341_Ar) {
            return f2 - 40.0f;
        }
        if (c06310_zu instanceof C01348_Ay) {
            return f2 - 60.0f;
        }
        if (c06310_zu instanceof C01325_Ab) {
            return f2 - 190.0f;
        }
        return f2 - 100.0f;
    }
}

