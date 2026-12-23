/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.function.Consumer;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class C01961_Mb {
    private static C01961_Mb atW;
    private boolean atX = false;
    private boolean atY = false;
    public static Consumer<Integer> atZ;

    public void setup() {
        if (!this.atX) {
            this.atX = true;
            C02474_WK c02474_WK = C05125_db.jd.dY("minecraft:textures/atlas/blocks.png");
            C05125_db.iW.cw(C05125_db.minecraft.UN().b(c02474_WK, false));
            int n = this.Na();
            GL11.glTexParameteri((int)3553, (int)33082, (int)n);
        }
    }

    public void MY() {
        this.atX = false;
    }

    public void MZ() {
        MutableInt mutableInt = C05125_db.getInstance().fu().gP();
        if (mutableInt.getValue() == -1) {
            mutableInt.setValue(C05125_db.minecraft.getGameSettings().ahO());
        }
        int n = this.Na();
        if (C05125_db.minecraft.getGameSettings().ahO() < n) {
            this.atY = true;
            C05125_db.minecraft.getGameSettings().dE(n);
            this.atY = false;
            if (!C05125_db.getInstance().fr().is1_16AndUp()) {
                atZ.accept(Math.max(mutableInt.getValue(), n));
            } else {
                C05125_db.minecraft.Vi();
            }
        } else if (n < C05125_db.minecraft.getGameSettings().ahO() && mutableInt.getValue() < C05125_db.minecraft.getGameSettings().ahO()) {
            this.atY = true;
            C05125_db.minecraft.getGameSettings().dE(Math.max(mutableInt.getValue(), n));
            this.atY = false;
            if (!C05125_db.getInstance().fr().is1_16AndUp()) {
                atZ.accept(Math.max(mutableInt.getValue(), n));
            } else {
                C05125_db.minecraft.Vi();
            }
        }
        this.atX = false;
    }

    public void bG(int n) {
        if (this.atY) {
            return;
        }
        MutableInt mutableInt = C05125_db.getInstance().fu().gP();
        mutableInt.setValue(n);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null && mutableInt.getValue() < this.Na()) {
            c02608_Ym.getBetterframesConfig().getMinLod().setValue((Number)mutableInt.getValue());
        }
    }

    public int Na() {
        int n = 0;
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null) {
            double d2 = c02608_Ym.getBetterframesConfig().getMinLod().getValue();
            n = C02524_XH.O((int)d2, 0, 4);
        }
        return n;
    }

    public static C01961_Mb Nb() {
        if (atW == null) {
            atW = new C01961_Mb();
        }
        return atW;
    }
}

