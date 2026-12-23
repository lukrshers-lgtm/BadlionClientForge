/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02174_Qc;
import net.badlion.a.C02183_Ql;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.jetbrains.annotations.Nullable;

public class C02182_Qk
extends C02117_PY {
    private final C02107_PO aHy;
    private final C02174_Qc aHz;
    private final int aHA;
    private final int aHB;
    private final List<C02183_Ql> elements = new ArrayList<C02183_Ql>();
    private String aHC = null;
    private C02392_Ui<C02183_Ql> aHr;
    private C02183_Ql aHD = null;

    public C02182_Qk(C02107_PO c02107_PO, C02174_Qc c02174_Qc, int n, int n2) {
        super(new C02172_Qa(0, 0), 0, 0);
        this.aHy = c02107_PO;
        this.aHz = c02174_Qc;
        this.aHA = n;
        this.aHB = n2;
    }

    public void g(int n, int n2, int n3, int n4, int n5, int n6) {
        String string = this.TW();
        if (string != null) {
            C05125_db.iY.f(n, n2, n3, n4 - 1, Integer.MIN_VALUE);
            float f2 = 1.5f;
            float f3 = (float)C05125_db.minecraft.UP().cq(string) * f2;
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef((float)(n3 - n) / 2.0f - f3 / 2.0f, (float)this.aHy.getHeight() / 2.0f - 5.0f, 0.0f);
            C06920_aF.glScalef(f2, f2, 1.0f);
            C05125_db.minecraft.UP().c(string, 0.0f, 0.0f, -1, true);
            C06920_aF.glPopMatrix();
        }
    }

    public C02182_Qk a(C02183_Ql c02183_Ql) {
        this.elements.add(c02183_Ql);
        return this;
    }

    public C02182_Qk f(C02392_Ui<C02183_Ql> c02392_Ui) {
        this.aHr = c02392_Ui;
        return this;
    }

    public void b(C02183_Ql c02183_Ql) {
        this.aHr.onChange(c02183_Ql);
        this.aHD = c02183_Ql;
    }

    public void c(C02183_Ql c02183_Ql) {
        this.aHD = c02183_Ql;
    }

    public C02183_Ql TV() {
        return this.aHD;
    }

    public String TW() {
        return this.aHC;
    }

    public C02182_Qk dy(@Nullable String string) {
        this.aHC = string;
        this.setDisabled(string != null);
        return this;
    }

    @Override
    public int getWidth() {
        return this.aHz.a(this.aHy);
    }

    @Override
    public int getHeight() {
        return this.aHz.b(this.aHy);
    }

    public int TX() {
        return this.aHA;
    }

    public int TY() {
        return this.aHB;
    }

    public int TZ() {
        return 15;
    }

    public int Ua() {
        return this.aHz.a(this.aHy) - 15;
    }

    public List<C02183_Ql> getElements() {
        return this.elements;
    }
}

