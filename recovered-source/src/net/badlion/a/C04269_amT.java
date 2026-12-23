/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public class C04269_amT {
    @NotNull
    private final C02444_Vh itemStack;
    private String bzf = null;

    public C04269_amT(@NotNull C02444_Vh c02444_Vh) {
        this.itemStack = C05125_db.minecraft.UX().b(c02444_Vh.kC());
        this.aOC();
    }

    public C04269_amT(@NotNull C02444_Vh c02444_Vh, String string) {
        this.itemStack = c02444_Vh.aaM();
        this.bzf = string;
        this.itemStack.aaV();
    }

    @NotNull
    public C02444_Vh BB() {
        return this.itemStack;
    }

    public String aOB() {
        if (this.bzf == null) {
            C02489_WZ c02489_WZ = C02489_WZ.AQUA;
            return (Object)((Object)c02489_WZ) + "55% (\u00a7a40\u2748" + (Object)((Object)c02489_WZ) + ")";
        }
        return this.bzf;
    }

    public void hS(String string) {
        this.bzf = string;
    }

    private void aOC() {
        this.itemStack.cR(0);
    }
}

