/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07040_co;

public class C02177_Qf
extends C02117_PY {
    private String text;
    private C07040_co<String> ajl;
    private int color;
    private boolean shadow;

    public C02177_Qf(String string, C02172_Qa c02172_Qa) {
        this(string, c02172_Qa, false);
    }

    public C02177_Qf(String string, C02172_Qa c02172_Qa, boolean bl) {
        this(string, 0xFFFFFF, c02172_Qa, bl);
    }

    public C02177_Qf(String string, int n, C02172_Qa c02172_Qa) {
        this(string, n, c02172_Qa, false);
    }

    public C02177_Qf(String string, int n, C02172_Qa c02172_Qa, boolean bl) {
        super(c02172_Qa, 0, 0);
        this.text = string;
        this.color = n;
        this.shadow = bl;
    }

    public C02177_Qf(C02172_Qa c02172_Qa, C07040_co<String> c07040_co, int n, boolean bl) {
        super(c02172_Qa, 0, 0);
        this.text = "";
        this.ajl = c07040_co;
        this.color = n;
        this.shadow = bl;
    }

    public void render(int n, int n2) {
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        this.setWidth(c02457_Vu.cq(this.getText()));
        this.setHeight(c02457_Vu.abV());
        C02172_Qa c02172_Qa = this.Tv();
        int n3 = c02172_Qa.aL(this.getWidth(), n);
        int n4 = c02172_Qa.aM(this.getHeight(), n2);
        c02457_Vu.c(this.getText(), n3, n4, this.getColor(), this.shadow);
    }

    public void tick() {
        if (this.ajl != null) {
            this.text = this.ajl.get();
        }
    }

    public String getText() {
        return this.text;
    }

    public void setText(String string) {
        this.text = string;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int n) {
        this.color = n;
    }
}

