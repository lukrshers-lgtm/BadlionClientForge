/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01348_Ay;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C06307_zr;
import net.badlion.a.C06309_zt;
import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06802_dq;

public class C06306_zq
extends C06309_zt {
    private final C01348_Ay<?>[] VO;
    private C06647_aY horizontalAlignment;
    private C06802_dq verticalAlignment;
    private N07708_a VP;

    public C06306_zq(C06647_aY c06647_aY, C06802_dq c06802_dq) {
        this.horizontalAlignment = c06647_aY;
        this.verticalAlignment = c06802_dq;
        this.bT("editing-align-element");
        this.VO = new C01348_Ay[9];
        for (int i = 0; i < 9; ++i) {
            int n = i;
            this.VO[i] = ((C01348_Ay)new C01348_Ay().bT(this.AN())).f(new C06307_zr(this, n));
            this.y(this.VO[i]);
        }
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE, C01856_Kc.MOUSE_HOVER, C01856_Kc.RENDER);
    }

    public C06306_zq a(N07708_a n07708_a) {
        this.VP = n07708_a;
        return this;
    }

    public C06306_zq b(C06647_aY c06647_aY, C06802_dq c06802_dq) {
        this.horizontalAlignment = c06647_aY;
        this.verticalAlignment = c06802_dq;
        int n = -1;
        if (c06647_aY != null && c06802_dq != null) {
            switch (c06647_aY) {
                case LEFT: {
                    n = 0;
                    break;
                }
                case CENTER: {
                    n = 1;
                    break;
                }
                case RIGHT: {
                    n = 2;
                }
            }
            switch (c06802_dq) {
                case TOP: {
                    n += 0;
                    break;
                }
                case MIDDLE: {
                    n += 3;
                    break;
                }
                case BOTTOM: {
                    n += 6;
                }
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (i == n) {
                this.VO[i].bT("tab-active");
                continue;
            }
            this.VO[i].bU("tab-active");
        }
        return this;
    }

    private void aG(int n) {
        C06802_dq c06802_dq;
        C06647_aY c06647_aY;
        switch (n % 3) {
            default: {
                c06647_aY = C06647_aY.LEFT;
                break;
            }
            case 1: {
                c06647_aY = C06647_aY.CENTER;
                break;
            }
            case 2: {
                c06647_aY = C06647_aY.RIGHT;
            }
        }
        switch ((int)Math.floor((float)n / 3.0f)) {
            default: {
                c06802_dq = C06802_dq.TOP;
                break;
            }
            case 1: {
                c06802_dq = C06802_dq.MIDDLE;
                break;
            }
            case 2: {
                c06802_dq = C06802_dq.BOTTOM;
            }
        }
        if (c06647_aY == this.horizontalAlignment && c06802_dq == this.verticalAlignment) {
            this.VO[n].bU("tab-active");
            this.horizontalAlignment = null;
            this.verticalAlignment = null;
        } else {
            for (int i = 0; i < 9; ++i) {
                this.VO[i].bU("tab-active");
            }
            this.VO[n].bT("tab-active");
            this.horizontalAlignment = c06647_aY;
            this.verticalAlignment = c06802_dq;
        }
        if (this.VP != null) {
            this.VP.a(this.horizontalAlignment, this.verticalAlignment);
        }
    }

    protected String AN() {
        return "editing-align-button";
    }

    static /* synthetic */ void a(C06306_zq c06306_zq, int n) {
        c06306_zq.aG(n);
    }

    public static interface N07708_a {
        public void a(C06647_aY var1, C06802_dq var2);
    }
}

