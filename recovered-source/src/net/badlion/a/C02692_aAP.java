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

public class C02692_aAP
extends C02726_aAx {
    public C02692_aAP() {
        super(C02491_Wb.N03367_a.PLAYER_RIGHT_ARMWEAR);
    }

    @Override
    public C02723_aAu a(C02680_aAD c02680_aAD) {
        Vector2i vector2i;
        Vector2i vector2i2;
        int n = 4;
        int n2 = 12;
        int n3 = 4;
        switch (c02680_aAD) {
            default: {
                vector2i2 = new Vector2i(44, 32);
                vector2i = new Vector2i(n, n3);
                break;
            }
            case DOWN: {
                vector2i2 = new Vector2i(48, 32);
                vector2i = new Vector2i(n, n3);
                break;
            }
            case WEST: {
                vector2i2 = new Vector2i(40, 36);
                vector2i = new Vector2i(n3, n2);
                break;
            }
            case NORTH: {
                vector2i2 = new Vector2i(44, 36);
                vector2i = new Vector2i(n, n2);
                break;
            }
            case EAST: {
                vector2i2 = new Vector2i(48, 36);
                vector2i = new Vector2i(n3, n2);
                break;
            }
            case SOUTH: {
                vector2i2 = new Vector2i(52, 36);
                vector2i = new Vector2i(n, n2);
            }
        }
        return new C02723_aAu(this, c02680_aAD, vector2i2, vector2i.x, vector2i.y);
    }

    @Override
    public boolean a(C02771_aBp c02771_aBp) {
        return c02771_aBp.getHeight() == 64;
    }

    @Override
    public float bpp() {
        return -3.25f;
    }

    @Override
    public float bpq() {
        return -2.25f;
    }

    @Override
    public float bpr() {
        return -2.25f;
    }
}

