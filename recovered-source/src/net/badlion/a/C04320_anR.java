/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04319_anQ;
import net.badlion.a.C04321_anS;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;

public class C04320_anR {
    private static final Pattern bCx = Pattern.compile("[^0-9]");
    private static final Pattern bCy = Pattern.compile("[A-Za-z ]* (?<seconds>[0-9]*)s");
    public static final N05491_a bCz = new N05491_a(C04319_anQ.RADIANT, 20, null);
    private Map<C04319_anQ, N05491_a> bCA = new HashMap<C04319_anQ, N05491_a>();

    private void a(C04319_anQ c04319_anQ, int n) {
        this.bCA.put(c04319_anQ, new N05491_a(c04319_anQ, n, null));
    }

    public N05491_a aQJ() {
        Map.Entry<C04319_anQ, N05491_a> entry = null;
        for (Map.Entry<C04319_anQ, N05491_a> entry2 : this.bCA.entrySet()) {
            if (entry2.getValue().timestamp + 100L <= System.currentTimeMillis()) continue;
            if (entry == null) {
                entry = entry2;
                continue;
            }
            if (entry.getKey().compareTo((Enum)entry2.getKey()) >= 0) continue;
            entry = entry2;
        }
        return entry == null ? null : (N05491_a)entry.getValue();
    }

    public void G(C02367_UJ c02367_UJ) {
        Matcher matcher;
        Object object;
        C04319_anQ c04319_anQ;
        if (c02367_UJ.WQ() && (c04319_anQ = C04319_anQ.getByDisplayname((String)(object = c02367_UJ.WR().replace("\u00a7r", "")))) != null && C05125_db.minecraft.UQ() != null && c04319_anQ.isInRadius(c02367_UJ.f(C05125_db.minecraft.UQ())) && (matcher = bCy.matcher((CharSequence)(object = C02489_WZ.getTextWithoutFormattingCodes((String)object)))).matches()) {
            String string2 = matcher.group("seconds");
            try {
                this.a(c04319_anQ, Integer.parseInt(string2));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (c02367_UJ.XF() != null && !c02367_UJ.XF().isEmpty()) {
            object = c02367_UJ.XF();
            C04569_asB.ah((C02444_Vh)object).ifPresent(string -> {
                C04319_anQ c04319_anQ;
                if (string.endsWith("/22e2bf6c1ec330247927ba63479e5872ac66b06903c86c82b52dac9f1c971458")) {
                    c04319_anQ = C04319_anQ.WARNING_FLARE;
                } else if (string.endsWith("/9d2bf9864720d87fd06b84efa80b795c48ed539b16523c3b1f1990b40c003f6b")) {
                    c04319_anQ = C04319_anQ.ALERT_FLARE;
                } else if (string.endsWith("/c0062cc98ebda72a6a4b89783adcef2815b483a01d73ea87b3df76072a89d13b")) {
                    c04319_anQ = C04319_anQ.SOS_FLARE;
                } else {
                    return;
                }
                if (c04319_anQ.isInRadius(c02367_UJ.f(C05125_db.minecraft.UQ()))) {
                    this.a(c04319_anQ, 1);
                }
            });
        }
    }

    public static String il(String string) {
        return bCx.matcher(string).replaceAll("");
    }

    public static class N05491_a {
        private final C04319_anQ bCB;
        private final int bCC;
        private final long timestamp;

        private N05491_a(C04319_anQ c04319_anQ, int n) {
            this.bCB = c04319_anQ;
            this.bCC = n;
            this.timestamp = System.currentTimeMillis();
        }

        public C04319_anQ aQK() {
            return this.bCB;
        }

        public int getSeconds() {
            return this.bCC;
        }

        /* synthetic */ N05491_a(C04319_anQ c04319_anQ, int n, C04321_anS c04321_anS) {
            this(c04319_anQ, n);
        }
    }
}

