/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01348_Ay;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01948_MO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01666_Gy
extends C01348_Ay<C01666_Gy> {
    private final MutableInt renderStringId = new MutableInt(-1);
    private int number;
    private C07049_cx<Integer> Ln;

    public C01666_Gy(int n) {
        this(n, null);
    }

    public C01666_Gy(int n, C07049_cx<Integer> c07049_cx) {
        this.bT("page-button-element");
        this.number = n;
        this.Ln = c07049_cx;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C05269_gM<?> c05269_gM = this.nv();
        C01813_Jm c01813_Jm = c05269_gM.om();
        C02797_aCO c02797_aCO = c01813_Jm.getTextColor();
        String string = this.number > 0 ? "" + this.number : "..";
        float f2 = C05125_db.customFontManager.a(c01813_Jm.Jj(), c01813_Jm.Ji(), string);
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.renderStringId, c01813_Jm.Jj(), this.x + this.width / 2.0f - f2 / 2.0f, this.y + this.height / 2.0f - c01813_Jm.Ji() / 2.0f - 1.0f, c01813_Jm.Ji(), string, C01948_MO.ASCENT, C01948_MO.ASCENT, c02797_aCO.Ay().getRed(), c02797_aCO.Ay().getGreen(), c02797_aCO.Ay().getBlue(), c02797_aCO.Ay().getAlpha());
        super.a(c01739_IR);
    }

    @Override
    public void onClick() {
        if (this.number > 0 && this.Ln != null) {
            this.Ln.update(this.number);
        }
    }

    public C01666_Gy G(C07049_cx<Integer> c07049_cx) {
        this.Ln = c07049_cx;
        return this;
    }

    public C01666_Gy bo(int n) {
        this.number = n;
        return this;
    }

    public C01666_Gy cq(boolean bl) {
        if (bl) {
            this.bT("page-button-element-selected");
        } else {
            this.bU("page-button-element-selected");
        }
        return this;
    }

    public C01666_Gy cr(boolean bl) {
        if (bl) {
            this.bT("page-button-element-blocked");
        } else {
            this.bU("page-button-element-blocked");
        }
        return this;
    }
}

