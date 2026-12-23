/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.C02430_VT;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05680_o;
import org.joml.Matrix4f;

public class C05733_p
implements C02430_VT {
    public C05680_o controller;

    public C05733_p(C05680_o c05680_o) {
        this.controller = c05680_o;
    }

    @Override
    public void b(String string, int n, int n2) {
    }

    @Override
    public void a(C02491_Wb.N03367_a n03367_a, float f2) {
        switch (n03367_a) {
            case BIPED_BODY: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_body"));
                C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
                C05125_db.iW.s(0.0f, -0.375f, 0.0f);
                break;
            }
            case BIPED_HEAD: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("head"));
                C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
                C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case BIPED_LEFT_ARM: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_left_arm.end"));
                C05125_db.iW.s(-0.0625f, -0.5f, 0.0f);
                break;
            }
            case BIPED_RIGHT_ARM: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_right_arm.end"));
                C05125_db.iW.s(0.0625f, -0.5f, 0.0f);
                break;
            }
            case BIPED_LEFT_LEG: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_left_leg"));
                C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                C05125_db.iW.s(0.0f, -0.375f, 0.0f);
                break;
            }
            case BIPED_RIGHT_LEG: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_leg_right"));
                C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                C05125_db.iW.s(0.0f, -0.375f, 0.0f);
            }
        }
    }

    @Override
    public void b(C02491_Wb.N03367_a n03367_a, float f2) {
    }

    @Override
    public void a(C02492_Wc c02492_Wc) {
    }

    @Override
    public C02492_Wc a(C02491_Wb.N03367_a n03367_a) {
        return null;
    }

    @Override
    public Matrix4f p(String string) {
        return this.controller.cm.oZ.get((int)0).pc.pF.get((Object)string).pM;
    }

    @Override
    public void b(String string, float f2) {
        this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get(string));
    }
}

