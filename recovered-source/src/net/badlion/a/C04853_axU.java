/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Collection;
import java.util.Optional;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04858_axZ;
import net.badlion.a.C04912_aya;
import net.badlion.a.C04913_ayb;
import net.badlion.a.C04914_ayc;
import net.badlion.a.C04916_aye;
import net.badlion.a.C04917_ayf;
import net.badlion.a.C04921_ayj;
import net.badlion.a.C04923_ayl;
import net.badlion.a.C04924_aym;
import net.badlion.clientcommon.util.Pair;

public abstract class C04853_axU {
    private static final Pair<String, Class<C04853_axU>>[] cnp = new Pair[]{Pair.of("BLC", C04854_axV.class), Pair.of("CSV", C04858_axZ.class), Pair.of("Simplified CSV", C04912_aya.class), Pair.of("Old Skytils", C04914_ayc.class), Pair.of("Old Skytils 2", C04916_aye.class), Pair.of("Skytils V1", C04917_ayf.class), Pair.of("SBE", C04913_ayb.class), Pair.of("Soopy Old", C04924_aym.class), Pair.of("Coleweight (Based on Soopy Old)", C04921_ayj.class), Pair.of("Soopy New", C04923_ayl.class)};
    protected final String data;

    public C04853_axU(String string) {
        this.data = string;
    }

    public Collection<C04852_axT> bmA() {
        try {
            return this.bmB();
        }
        catch (Throwable throwable) {
            throw new N06162_a();
        }
    }

    protected abstract Collection<C04852_axT> bmB();

    public static Optional<Collection<C04852_axT>> ld(String string) {
        for (Pair<String, Class<C04853_axU>> pair : cnp) {
            try {
                C04853_axU pair2 = pair.getB().getConstructor(String.class).newInstance(string);
                return Optional.of(pair2.bmA());
            }
            catch (Exception c04853_axU) {
            }
        }
        String string2 = string.trim();
        for (Pair<String, Class<C04853_axU>> pair : cnp) {
            try {
                C04853_axU c04853_axU = pair.getB().getConstructor(String.class).newInstance(string2);
                return Optional.of(c04853_axU.bmA());
            }
            catch (Exception c04853_axU) {
            }
        }
        return Optional.empty();
    }

    public static class N06162_a
    extends IOException {
    }
}

