/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04177_akh;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.Pair;

public class C04176_akg
extends C04054_aiQ {
    private static final C02797_aCO bqL = new C02797_aCO(-16711936);
    private static final int bqM = 45;
    private static final int bqN = 42;
    private static final int bqO = 39;
    private boolean bqP = false;
    private float bqQ = 1.0f;
    private float bqR = 0.0f;
    private int bqS = -1;
    private transient Map<String, Boolean> bqT = new C04177_akh(this);

    public void a(float f2, float f3, int n) {
        if (!this.bqP || C04176_akg.aIi()) {
            return;
        }
        if (n != this.bqS) {
            return;
        }
        C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bqL);
    }

    @C04045_aiH
    private void g(C05223_fT c05223_fT) {
        if (C04176_akg.aIi()) {
            this.bqP = false;
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            this.bqP = false;
            return;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            this.bqP = false;
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        boolean bl = this.bqP = string != null && string.startsWith("Chocolate Factory");
        if (!this.bqP) {
            return;
        }
        if (c02437_Va.ZS() > 45) {
            this.a(c02437_Va);
            this.b(c02437_Va);
        }
    }

    private void a(C02438_Vb c02438_Vb) {
        C02444_Vh c02444_Vh = c02438_Vb.cJ(45);
        if (!c02444_Vh.isEmpty() && !c02444_Vh.getDisplayName().equals(" ")) {
            float f2;
            float f3 = this.a(c02444_Vh, " Chocolate per second", false).orElse(Float.valueOf(0.0f)).floatValue();
            this.bqQ = f2 = this.a(c02444_Vh, "Total Multiplier: ", true).orElse(Float.valueOf(1.0f)).floatValue();
            this.bqR = f3 / f2;
        }
    }

    private void b(C02438_Vb c02438_Vb) {
        float f3;
        int n = -1;
        float f4 = 0.0f;
        Pair<Float, Integer> pair = this.a(c02438_Vb, f4, n);
        f4 = pair.getA().floatValue();
        n = pair.getB();
        float f5 = this.a(c02438_Vb, 42, 0.01f);
        if (f5 > f4) {
            f4 = f5;
            n = 42;
        }
        if ((f3 = this.a(c02438_Vb, f2 -> {
            Boolean bl = this.bqT.computeIfAbsent(C04617_asx.getProfileName(), string -> false);
            return Float.valueOf(f2.floatValue() / (bl != false ? 7.0f : 8.0f));
        }, 39, 0.1f)) > f4) {
            n = 39;
        }
        this.bqS = n;
    }

    private Pair<Float, Integer> a(C02438_Vb c02438_Vb, float f2, int n) {
        for (int i = 28; i < 35; ++i) {
            float f3;
            float f4;
            float f5;
            Optional<Float> optional;
            C02444_Vh c02444_Vh = c02438_Vb.cJ(i);
            if (c02444_Vh.isEmpty() || !(optional = this.a(c02444_Vh, " Chocolate", false)).isPresent() || !((f5 = (f4 = (float)(i - 27) * this.bqQ) / (f3 = optional.get().floatValue())) > f2)) continue;
            f2 = f5;
            n = i;
        }
        return Pair.of(Float.valueOf(f2), n);
    }

    private float a(C02438_Vb c02438_Vb, int n, float f2) {
        return this.a(c02438_Vb, null, n, f2);
    }

    private float a(C02438_Vb c02438_Vb, Function<Float, Float> function, int n, float f2) {
        C02444_Vh c02444_Vh = c02438_Vb.cJ(n);
        if (c02444_Vh.isEmpty() || c02444_Vh.aaY()) {
            return 0.0f;
        }
        Optional<Float> optional = this.a(c02444_Vh, " Chocolate", false);
        if (!optional.isPresent()) {
            return 0.0f;
        }
        float f3 = optional.get().floatValue();
        float f4 = this.bqR * f2;
        if (function != null) {
            f4 = function.apply(Float.valueOf(f4)).floatValue();
        }
        return f4 / f3;
    }

    private Optional<Float> a(C02444_Vh c02444_Vh, String string, boolean bl) {
        Optional<String> optional = c02444_Vh.dB(false).stream().filter(Objects::nonNull).map(C02489_WZ::getTextWithoutFormattingCodes).filter(string2 -> bl ? string2.startsWith(string) : string2.endsWith(string)).findFirst();
        if (!optional.isPresent()) {
            return Optional.empty();
        }
        String string3 = optional.get().replace(string, "").replace(",", "").replace("x", "").trim();
        try {
            Float f2 = Float.valueOf(string3);
            return Optional.of(f2);
        }
        catch (Exception exception) {
            return Optional.empty();
        }
    }

    private static boolean aIi() {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        return c04083_ait.showChocolateUpgradeHighlight.isFalse();
    }
}

