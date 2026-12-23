/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C05125_db;

public class C07030_ce
implements Runnable {
    public int cce;

    @Override
    public void run() {
        try {
            this.cce = C05125_db.minecraft.VA();
        }
        finally {
            if (C05125_db.minecraft.Vz().equals("Not Connected")) {
                this.cce = 0;
            }
        }
    }
}

