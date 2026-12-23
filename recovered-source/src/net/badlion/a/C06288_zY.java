/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06288_zY<T extends C06288_zY<?>>
extends C01331_Ah<T> {
    private C02555_Xm qE;
    private final Map<String, C02555_Xm> Xr = new HashMap<String, C02555_Xm>();

    public C06288_zY(C02555_Xm c02555_Xm, float f2) {
        super(c02555_Xm.ajp(), f2);
        this.qE = c02555_Xm;
        if (this.qE == null) {
            this.qE = C06942_ab.bBb();
        }
    }

    public C06288_zY(C02555_Xm c02555_Xm) {
        super(c02555_Xm == null ? "" : c02555_Xm.ajp());
        this.qE = c02555_Xm;
        if (this.qE == null) {
            this.qE = C06942_ab.bBb();
        }
    }

    @Override
    protected void a(MutableInt mutableInt, MutableInt mutableInt2, String string, float f2, float f3, C01739_IR c01739_IR, C01813_Jm c01813_Jm) {
        if (string.isEmpty()) {
            return;
        }
        float f4 = c01813_Jm.Ji();
        C05125_db.iW.aen();
        if (c01813_Jm.Jg() && !c01813_Jm.Jl()) {
            C05125_db.customFontManager.a(mutableInt2, this.XK, f2 + 1.0f, f3 + 1.0f, f4, this.Xr.get(string), C01948_MO.ASCENT, C01948_MO.ASCENT, 0, 0, 0, 255, true);
        }
        C02797_aCO c02797_aCO = c01813_Jm.getTextColor();
        C06908_U c06908_U = c02797_aCO.Ay();
        if (c01813_Jm.Jl()) {
            float f5 = f4 / (float)C05125_db.minecraft.UP().abV();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(f5, f5, 1.0);
            switch (this.nv().oz()) {
                case HALF: {
                    f3 += 2.0f;
                    break;
                }
                case ONE: {
                    f3 += 4.0f;
                }
            }
            C05125_db.minecraft.UP().a(this.Xr.get(string), Math.round(f2 / f5), Math.round(f3 / f5), c02797_aCO, true);
            C06920_aF.glPopMatrix();
        } else {
            C05125_db.customFontManager.a(mutableInt, this.XK, f2, f3, f4, this.Xr.get(string), this.XR, this.XS, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha(), true);
        }
    }

    @Override
    protected void a(C01953_MT c01953_MT, float f2, float f3, C01813_Jm c01813_Jm) {
        boolean bl = this.XL;
        super.a(c01953_MT, f2, f3, c01813_Jm);
        if (bl) {
            this.Xr.clear();
            int n = 0;
            for (String string : this.XG) {
                this.Xr.put(string, this.qE.bd(n, n + string.length()).a('\n', '\u0000'));
                n += string.length();
            }
        }
    }

    public T bZ(String string) {
        C02564_Xv c02564_Xv = this.qE.ajx();
        this.qE = string == null ? C06942_ab.bBb() : C06942_ab.mr(string);
        this.text = this.qE.ajp();
        if (string == null) {
            string = "";
        }
        if (Objects.equals(this.text, string)) {
            return (T)this;
        }
        this.text = string;
        this.XL = true;
        return (T)this;
    }

    public T c(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            c02555_Xm = C06942_ab.bBb();
        }
        if (Objects.equals(this.qE, c02555_Xm)) {
            return (T)this;
        }
        this.qE = c02555_Xm;
        this.text = this.qE.ajp();
        this.XL = true;
        return (T)this;
    }

    @Override
    public /* synthetic */ C01331_Ah ca(String string) {
        return this.bZ(string);
    }
}

