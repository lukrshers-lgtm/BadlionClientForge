/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05099_dB;
import net.badlion.clientcommon.cef.C06350_o;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C05098_dA
implements C05099_dB {
    String path;
    @Nullable
    List<String> excludeSettings;
    @Nullable
    List<String> conflicts;

    public C05098_dA(N06429_b n06429_b, @Nullable List<String> list, @Nullable List<String> list2) {
        this.path = n06429_b.getName();
        this.excludeSettings = list;
        this.conflicts = list2;
    }

    @Override
    public C06350_o gN() {
        return C06350_o.OPEN_MENU;
    }

    public static enum N06429_b {
        EMOTES,
        MENUS,
        CONTROLS,
        COSMETICS,
        SOCIAL,
        MODS,
        PROFILES,
        PREMIUM,
        EDIT_GUI("editGui");

        String name;

        private N06429_b() {
        }

        private N06429_b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name != null ? this.name : this.name().toLowerCase(Locale.US);
        }
    }

    public static class N06428_a {
        String path;
        List<String> oC;

        public N06428_a(String string, List<String> list) {
            this.path = string;
            this.oC = list;
        }
    }
}

