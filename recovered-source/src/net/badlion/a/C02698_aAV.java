/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02723_aAu;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02771_aBp;
import org.joml.Vector2i;

public class C02698_aAV
extends C02726_aAx {
    public C02698_aAV() {
        super(C02491_Wb.N03367_a.BIPED_HEADWEAR);
    }

    @Override
    public C02723_aAu a(C02680_aAD c02680_aAD) {
        Vector2i vector2i;
        int n = 8;
        switch (c02680_aAD) {
            default: {
                vector2i = new Vector2i(40, 0);
                break;
            }
            case DOWN: {
                vector2i = new Vector2i(48, 0);
                break;
            }
            case NORTH: {
                vector2i = new Vector2i(40, 8);
                break;
            }
            case SOUTH: {
                vector2i = new Vector2i(56, 8);
                break;
            }
            case WEST: {
                vector2i = new Vector2i(32, 8);
                break;
            }
            case EAST: {
                vector2i = new Vector2i(48, 8);
            }
        }
        return new C02723_aAu(this, c02680_aAD, vector2i, n, n);
    }

    @Override
    public boolean a(C02771_aBp c02771_aBp) {
        return true;
    }

    @Override
    public float bpp() {
        return -4.5f;
    }

    @Override
    public float bpq() {
        return -8.5f;
    }

    @Override
    public float bpr() {
        return -4.5f;
    }

    @Override
    protected float bpu() {
        return 1.0f;
    }
}

