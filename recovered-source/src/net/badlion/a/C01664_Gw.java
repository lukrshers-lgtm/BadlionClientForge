/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C07028_cc;

public class C01664_Gw<T extends C01664_Gw<?>>
extends C01325_Ab<T> {
    private final List<String> images = new ArrayList<String>();
    private final C03370_aNE ahU = new C03370_aNE(0.0f, 10.0f);
    private int index;
    private C01343_At.N02094_a Yw;
    private boolean ZU = false;

    public C01664_Gw() {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.ahU.update();
        if (this.ZU) {
            C07028_cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        }
        if (!this.images.isEmpty()) {
            int n = this.ZU ? 0 : 20;
            float f2 = this.width + (float)n;
            float f3 = -f2 * this.ahU.bHp().floatValue();
            for (int i = 0; i < this.images.size(); ++i) {
                float f4 = (float)i * f2;
                float f5 = this.x + f4 + f3;
                float f6 = this.B(f5, this.width);
                if (!(f6 > 0.0f) || !this.p(f5, this.y, this.width, this.height)) continue;
                String string = this.images.get(i);
                C02797_aCO c02797_aCO = new C02797_aCO().dL(f6);
                if (!C05125_db.jl.md(string)) continue;
                C05265_gI.a(f5, this.y, this.width, this.height, c02797_aCO, string);
            }
        }
        if (this.ZU) {
            C07028_cc.bCZ();
        }
        super.a(c01739_IR);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            if (this.Yw != null) {
                this.Yw.onClick();
            }
            return true;
        }
        return false;
    }

    private float B(float f2, float f3) {
        if (this.ZU) {
            return 1.0f;
        }
        float f4 = this.x + this.width / 2.0f;
        float f5 = f2 + f3 / 2.0f;
        float f6 = C02524_XH.v(Math.abs(f4 - f5) / this.width, 0.0f, 1.0f);
        return 0.1f + (1.0f - f6) * 0.9f;
    }

    private boolean p(float f2, float f3, float f4, float f5) {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        return !(f2 >= (float)n || f2 + f4 <= 0.0f || f3 >= (float)n2 || f3 + f5 <= 0.0f);
    }

    public void cx(String string) {
        this.images.add(string);
    }

    public String bn(int n) {
        return this.images.get(n);
    }

    public int Ff() {
        return this.images.size();
    }

    public int getIndex() {
        return this.index;
    }

    public void a(N02436_a n02436_a) {
        switch (n02436_a) {
            default: {
                this.index = this.index == this.images.size() - 1 ? 0 : this.index + 1;
                break;
            }
            case BACKWARD: {
                this.index = this.index == 0 ? this.images.size() - 1 : this.index - 1;
            }
        }
        this.ahU.g(Float.valueOf(this.index));
    }

    public void setIndex(int n) {
        this.index = n;
        this.ahU.g(Float.valueOf(n));
    }

    public T j(C01343_At.N02094_a n02094_a) {
        this.Yw = n02094_a;
        return (T)this;
    }

    public T cp(boolean bl) {
        this.ZU = bl;
        return (T)this;
    }

    public static enum N02436_a {
        FORWARD,
        BACKWARD;

    }
}

