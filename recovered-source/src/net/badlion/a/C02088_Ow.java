/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C01997_NK;
import net.badlion.a.C02105_PM;
import org.joml.Vector3fc;

public class C02088_Ow
extends C01997_NK {
    private static final List<C02105_PM> aDt = new ArrayList<C02105_PM>();
    private static final int aDu = 16;

    public C02088_Ow() {
        super(1);
        this.aCF.addAll(aDt);
        this.aCl = 16;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        this.b(vector3fc);
        this.size *= 1.5f;
    }

    static {
        for (int i = 0; i < 16; ++i) {
            C02105_PM c02105_PM = C01996_NJ.dk("sonic_boom_" + i);
            aDt.add(c02105_PM);
        }
    }
}

