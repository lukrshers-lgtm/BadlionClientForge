/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06236_yZ;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06293_zd;
import net.badlion.clientcommon.util.C06956_ap;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector2i;

public class C01731_IJ<T extends C01731_IJ<?>>
extends C01325_Ab<C01731_IJ<T>>
implements C06293_zd {
    private static final int all = 5;
    private static final int alm = 10;
    protected N02504_a aln = N02504_a.LEFT;
    protected boolean alo = false;
    protected boolean alp = true;
    protected boolean alq = false;
    protected boolean alr = false;
    protected boolean als = false;
    protected int padding = 14;
    private final Vector2i alt = new Vector2i(-1, -1);
    private final MutableInt alu = new MutableInt(0);
    private float opacity = 1.0f;

    public C01731_IJ() {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER, C01856_Kc.TICK, C01856_Kc.MOUSE_MOVE);
        this.bT("hover-tooltip");
        this.aH(6);
        this.Wg = false;
    }

    @Override
    public void init() {
        super.init();
        if (this.alp) {
            this.GD();
        }
        if (!this.alq) {
            this.bj(true);
        }
    }

    @Override
    public void no() {
        super.no();
        if (this.alp) {
            this.GD();
        }
    }

    @Override
    public boolean a(C01856_Kc c01856_Kc) {
        if (c01856_Kc == C01856_Kc.TICK) {
            return true;
        }
        return super.a(c01856_Kc);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.aln.withMouse || this.alq) {
            this.GD();
        }
        super.a(c01739_IR);
    }

    @Override
    public void tick() {
        super.tick();
        int n = this.Bm();
        int n2 = this.Bn();
        boolean bl = false;
        if (!this.alt.equals(-1, -1) && !this.als) {
            int n3 = 100;
            boolean bl2 = bl = this.alt.distanceSquared(n, n2) > (long)n3;
        }
        if (!bl && this.aj(n, n2)) {
            this.alu.increment();
            if ((this.alu.getValue() > 5 || this.als) && this.cE(true)) {
                this.alt.set(n, n2);
            }
        } else {
            this.alt.set(-1, -1);
            this.alu.setValue(0);
            this.cE(false);
        }
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        if (this.Wj) {
            super.f(f2, f3, f4, f5);
        }
    }

    @Override
    public void x(float f2, float f3) {
    }

    @Override
    public void moveTo(float f2, float f3) {
    }

    @Override
    public void w(float f2, float f3) {
    }

    private boolean aj(int n, int n2) {
        boolean bl;
        boolean bl2 = bl = !this.Bd().isHidden() && this.Bd().H(n, n2);
        if (!bl && this.alo && this.alr) {
            float f2 = this.x;
            float f3 = this.y;
            float f4 = this.width;
            float f5 = this.height;
            switch (this.aln) {
                case UP: {
                    f3 -= 15.0f;
                    break;
                }
                case DOWN: {
                    f5 += 15.0f;
                    break;
                }
                case LEFT: {
                    f2 -= 15.0f;
                    break;
                }
                case RIGHT: {
                    f4 += 15.0f;
                }
            }
            bl = C06956_ap.b(n, n2, (double)f2, f3, (double)f4, f5);
        }
        return bl;
    }

    private boolean cE(boolean bl) {
        if (this.alq) {
            return false;
        }
        if (this.alo != bl) {
            this.alo = bl;
            this.bj(!bl);
            if (bl) {
                if (this.alp) {
                    this.GD();
                }
                this.c(new C06236_yZ(300L, 100L));
                this.c(new C06234_yX(C06292_zc.CENTER, 150L, 8));
                this.AY();
            }
            return true;
        }
        return false;
    }

    private void GD() {
        float f2 = 0.0f;
        float f3 = 0.0f;
        int n = this.Bm();
        int n2 = this.Bn();
        int n3 = 10;
        int n4 = 22;
        float f4 = C05125_db.minecraft.UI();
        float f5 = C05125_db.minecraft.UJ();
        switch (this.aln) {
            case UP: {
                f2 = this.Bd().x + this.Bd().width / 2.0f - this.width / 2.0f;
                f3 = this.Bd().y + this.Bd().height + (float)this.padding;
                break;
            }
            case DOWN: {
                f2 = this.Bd().x + this.Bd().width / 2.0f - this.width / 2.0f;
                f3 = this.Bd().y - this.height - (float)this.padding;
                break;
            }
            case LEFT: {
                f2 = this.Bd().x + this.Bd().width + (float)this.padding;
                f3 = this.Bd().y + this.Bd().height / 2.0f - this.height / 2.0f;
                break;
            }
            case RIGHT: {
                f2 = this.Bd().x - this.width - (float)this.padding;
                f3 = this.Bd().y + this.Bd().height / 2.0f - this.height / 2.0f;
                break;
            }
            case MOUSE_TOP: {
                f2 = n + n3;
                f3 = (float)n2 - this.height - (float)n3;
                break;
            }
            case MOUSE_BOTTOM: {
                f2 = n + n3;
                f3 = n2 + n4;
                break;
            }
            case MOUSE_LEFT: {
                f2 = (float)n - this.width - (float)(n3 * 2);
                f3 = (float)n2 - this.height / 2.0f;
                break;
            }
            case MOUSE_RIGHT: {
                f2 = n + n3 * 2;
                f3 = (float)n2 - this.height / 2.0f;
            }
        }
        if (f2 + this.width > f4) {
            f2 = this.Bd().x - this.width / 2.0f;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f3 + this.height > f5) {
            f3 = this.VV.y - this.height / 2.0f;
        } else if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        super.moveTo(f2, f3);
    }

    public T a(N02504_a n02504_a) {
        this.aln = n02504_a;
        return (T)this;
    }

    public T cF(boolean bl) {
        this.alp = bl;
        return (T)this;
    }

    public T cG(boolean bl) {
        this.alq = bl;
        return (T)this;
    }

    public T cH(boolean bl) {
        this.alr = bl;
        return (T)this;
    }

    public T cI(boolean bl) {
        this.als = bl;
        return (T)this;
    }

    public T bu(int n) {
        this.padding = n;
        return (T)this;
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        C02797_aCO c02797_aCO = c05269_gM.getColor();
        return new C02797_aCO().K(c02797_aCO).dL(c02797_aCO.getAlpha() * this.opacity);
    }

    @Override
    public void a(C01807_Jg c01807_Jg, C01809_Ji c01809_Ji) {
        C01807_Jg c01807_Jg2 = c01807_Jg.Iv();
        C02797_aCO c02797_aCO = c01807_Jg2.Il();
        c01807_Jg2.o(new C02797_aCO().K(c02797_aCO).dL(c02797_aCO.getAlpha() * this.opacity));
        super.a(c01807_Jg2, c01809_Ji);
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }

    public static enum N02504_a {
        UP(false),
        DOWN(false),
        LEFT(false),
        RIGHT(false),
        MOUSE_TOP(true),
        MOUSE_BOTTOM(true),
        MOUSE_LEFT(true),
        MOUSE_RIGHT(true);

        private final boolean withMouse;

        private N02504_a(boolean bl) {
            this.withMouse = bl;
        }
    }
}

