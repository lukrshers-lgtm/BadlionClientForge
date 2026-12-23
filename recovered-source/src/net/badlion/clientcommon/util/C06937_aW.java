/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.util;

import java.util.Locale;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public final class C06937_aW {
    @NotNull
    public static C02444_Vh H(String string, int n) {
        Enum enum_;
        C02444_Vh c02444_Vh = C02450_Vn.aLm;
        try {
            enum_ = C02449_Vm.valueOf(string.toUpperCase(Locale.ROOT));
            c02444_Vh = C05125_db.minecraft.UX().a((C02449_Vm)enum_, 1, n);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (c02444_Vh.isEmpty()) {
            try {
                enum_ = C02382_UY.valueOf(string.toUpperCase(Locale.ROOT));
                c02444_Vh = C05125_db.minecraft.UX().a((C02382_UY)enum_, 1, n);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return c02444_Vh;
    }

    public static boolean mv(String string) {
        try {
            C02382_UY c02382_UY = C02382_UY.valueOf(string.toUpperCase(Locale.ROOT));
            C05125_db.minecraft.UX().a(c02382_UY, 0);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }
}

