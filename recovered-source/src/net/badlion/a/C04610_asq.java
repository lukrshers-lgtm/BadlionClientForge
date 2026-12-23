/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C04570_asC;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public class C04610_asq {
    @NotNull
    public static C02444_Vh a(C02449_Vm c02449_Vm, int n, String string, boolean bl) {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(c02449_Vm, 1, n);
        if (string != null) {
            c02444_Vh.dR(string);
        }
        if (bl) {
            c02444_Vh.k("protection", 1);
        }
        return c02444_Vh;
    }

    @NotNull
    public static C02444_Vh a(C02382_UY c02382_UY, int n, String string, boolean bl) {
        if (c02382_UY == C02382_UY.TRAPDOOR && C05125_db.getInstance().fr().is1_14AndUp()) {
            c02382_UY = C02382_UY.OAK_TRAPDOOR;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(c02382_UY, 1, n);
        if (string != null) {
            c02444_Vh.dR(string);
        }
        if (bl) {
            c02444_Vh.k("protection", 1);
        }
        return c02444_Vh;
    }

    @NotNull
    public static C02444_Vh i(String string, String string2, String string3) {
        C02444_Vh c02444_Vh = C05125_db.getInstance().fr().is1_14AndUp() ? C05125_db.minecraft.UX().b(C02382_UY.PLAYER_HEAD) : C05125_db.minecraft.UX().a(C02449_Vm.SKULL, 1, 3);
        C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().adx();
        C02426_VP c02426_VP = C05125_db.minecraft.Vq().ady();
        C02425_VO c02425_VO4 = C05125_db.minecraft.Vq().adx();
        if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
            c02444_Vh.l(string2, C04570_asC.ke(string3));
        } else {
            c02425_VO4.setString("Value", C04570_asC.ke(string3));
            c02426_VP.g(c02425_VO4);
            c02425_VO3.a("textures", c02426_VP);
            c02425_VO2.a("Properties", c02425_VO3);
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                c02425_VO2.b("Id", C04610_asq.ka(string2));
            } else {
                c02425_VO2.setString("Id", string2);
            }
            c02425_VO.a("SkullOwner", c02425_VO2);
            c02444_Vh.e(c02425_VO);
        }
        if (string != null) {
            c02444_Vh.dR(string);
        }
        return c02444_Vh;
    }

    public static String X(C02367_UJ c02367_UJ) {
        C02444_Vh c02444_Vh = c02367_UJ.XF();
        if (c02444_Vh == null || !c02444_Vh.kC().aae()) {
            return null;
        }
        C02425_VO c02425_VO = c02444_Vh.aaO();
        if (c02425_VO == null) {
            return null;
        }
        C02425_VO c02425_VO2 = c02425_VO.en("SkullOwner");
        if (c02425_VO2 == null) {
            return null;
        }
        C02425_VO c02425_VO3 = c02425_VO2.en("Properties");
        if (c02425_VO3 == null) {
            return null;
        }
        C02426_VP c02426_VP = c02425_VO3.n("textures", 10);
        if (c02426_VP == null) {
            return null;
        }
        return c02426_VP.cY(0).getString("Value");
    }

    public static int[] ka(String string) {
        String string2 = string.replace("-", "");
        int[] nArray = new int[4];
        for (int i = 0; i < 4; ++i) {
            int n;
            String string3 = string2.substring(i * 8, i * 8 + 8);
            nArray[i] = n = (int)Long.parseLong(string3, 16);
        }
        return nArray;
    }

    @NotNull
    public static C02444_Vh c(String string, String string2, int n) {
        C02444_Vh c02444_Vh = C04610_asq.a(C02449_Vm.ENCHANTED_BOOK, 0, string, false);
        C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
        C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().adx();
        c02425_VO3.setString(string2, Integer.toString(n));
        c02425_VO2.a("enchantments", c02425_VO3);
        c02444_Vh.e(c02425_VO);
        return c02444_Vh;
    }

    @NotNull
    public static C02444_Vh a(String string, int n, String string2) {
        C02444_Vh c02444_Vh;
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            c02444_Vh = C04610_asq.a(C02449_Vm.SPLASH_POTION, 0, string, false);
            C02425_VO c02425_VO = null;
            if (c02444_Vh.aaN()) {
                c02425_VO = c02444_Vh.aaO();
            }
            if (c02425_VO == null) {
                c02425_VO = C05125_db.jd.abP();
            }
            c02425_VO.setString("Potion", string2);
            c02444_Vh.e(c02425_VO);
        } else {
            c02444_Vh = C04610_asq.a(C02449_Vm.POTION, n, string, false);
        }
        return c02444_Vh;
    }

    public static String ad(@NotNull C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional;
        if (c02444_Vh.isEmpty()) {
            return null;
        }
        if (c02444_Vh.aaN() && (optional = c02444_Vh.aaP()).isPresent()) {
            return optional.get().getString("id");
        }
        return null;
    }

    public static boolean ae(C02444_Vh c02444_Vh) {
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null) {
            return false;
        }
        return string.equals("POWER_TALISMAN") || string.equals("POWER_RING") || string.equals("POWER_ARTIFACT");
    }
}

