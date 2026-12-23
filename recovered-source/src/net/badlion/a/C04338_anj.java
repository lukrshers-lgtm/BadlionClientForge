/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.C04336_anh;
import net.badlion.a.C04337_ani;
import net.badlion.a.C04340_anl;
import net.badlion.a.C04341_anm;
import org.joml.Vector2i;

public class C04338_anj {
    private final C04337_ani bAE;
    private final int offsetX;
    private final int offsetY;
    private final C04340_anl bAF;

    public C04338_anj(C04337_ani c04337_ani, int n, int n2, C04340_anl c04340_anl) {
        this.bAE = c04337_ani;
        this.offsetX = n;
        this.offsetY = n2;
        this.bAF = c04340_anl;
    }

    public int getWidth() {
        return this.bAF.isSwapXY() ? this.bAE.getHeight() : this.bAE.getWidth();
    }

    public int getHeight() {
        return this.bAF.isSwapXY() ? this.bAE.getWidth() : this.bAE.getHeight();
    }

    public Vector2i bu(int n, int n2) {
        return this.bAF.transform(n - this.offsetX, n2 - this.offsetY, this.bAE.getWidth(), this.bAE.getHeight());
    }

    public boolean matches(int n, int n2) {
        Vector2i vector2i = this.bu(n, n2);
        if (vector2i.x < 0 || vector2i.x >= this.bAE.getWidth() || vector2i.y < 0 || vector2i.y >= this.bAE.getHeight()) {
            return false;
        }
        return this.bAE.matches(vector2i.x, vector2i.y);
    }

    public boolean a(C04336_anh c04336_anh) {
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 6; ++j) {
                boolean bl;
                C04341_anm c04341_anm = c04336_anh.bt(i, j);
                if (c04341_anm == C04341_anm.UNKNOWN || (!(bl = this.matches(i, j)) || c04341_anm != C04341_anm.EMPTY) && (bl || c04341_anm != C04341_anm.FOSSIL)) continue;
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04338_anj c04338_anj = (C04338_anj)object;
        if (this.offsetX != c04338_anj.offsetX || this.offsetY != c04338_anj.offsetY || this.bAE != c04338_anj.bAE) {
            return false;
        }
        if (this.bAF == c04338_anj.bAF) {
            return true;
        }
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                if (this.matches(i, j) == c04338_anj.matches(i, j)) continue;
                return false;
            }
        }
        return true;
    }
}

