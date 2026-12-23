/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.text.DecimalFormat;
import net.badlion.a.C01710_Hp;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01948_MO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01712_Hr
extends C01710_Hp<C01712_Hr> {
    private String prefix;
    private DecimalFormat ajj = new DecimalFormat("0.0");
    private final MutableInt ajk = new MutableInt(-1);
    private C07040_co<String> ajl;

    public C01712_Hr(String string, C01764_Iq.N02551_a n02551_a) {
        super(n02551_a, false);
        this.prefix = string;
    }

    @Override
    public void f(C01739_IR c01739_IR) {
        Object object;
        float f2 = (this.value - this.aeQ) / (this.aeR - this.aeQ);
        if (!Double.isNaN(f2) && !Double.isInfinite(f2)) {
            object = this.nv().oe();
            C05265_gI.b(this.x, this.y, this.width * f2, this.height, ((C01809_Ji)object).IA() ? ((C01809_Ji)object).IB() : 0.0f, new C02797_aCO(0x60FFFFFF));
        }
        object = this.ajl == null ? this.prefix + ": " + this.ajj.format(this.value) : this.ajl.get();
        C01813_Jm c01813_Jm = this.nv().om();
        float f3 = C05125_db.customFontManager.a(c01813_Jm.Jj(), c01813_Jm.Ji(), (String)object);
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.ajk, c01813_Jm.Jj(), this.x + (this.width - f3) * 0.5f, this.y + this.height * 0.5f, c01813_Jm.Ji(), (String)object, C01948_MO.DESCENT, C01948_MO.ASCENT, 255, 255, 255, 255);
    }

    @Override
    public void C(float f2, float f3) {
    }

    public C01712_Hr cz(String string) {
        this.prefix = string;
        return this;
    }

    public C01712_Hr a(DecimalFormat decimalFormat) {
        this.ajj = decimalFormat;
        return this;
    }

    public C01712_Hr p(C07040_co<String> c07040_co) {
        this.ajl = c07040_co;
        return this;
    }
}

