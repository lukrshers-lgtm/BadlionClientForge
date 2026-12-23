/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;

public class C04612_ass {
    private static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    private static boolean bWU;
    private static double bWV;

    public static void update() {
        for (N05863_a n05863_a : C04612_ass.aSz()) {
            String string;
            if (n05863_a.baO().startsWith("Purse: ")) {
                bWU = false;
                string = n05863_a.baP().replace("Purse: ", "").split(" ")[0];
                try {
                    bWV = Double.parseDouble(string);
                }
                catch (NumberFormatException numberFormatException) {}
                continue;
            }
            if (!n05863_a.baO().startsWith("Piggy: ")) continue;
            bWU = true;
            string = n05863_a.baP().replace("Piggy: ", "").split(" ")[0];
            try {
                bWV = Long.parseLong(string);
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    public static double baL() {
        return bWV;
    }

    public static boolean baM() {
        return bWU;
    }

    public static List<N05863_a> aSz() {
        C02515_Wz c02515_Wz;
        C02514_Wy c02514_Wy;
        ArrayList<N05863_a> arrayList = new ArrayList<N05863_a>();
        boolean bl = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && (c02514_Wy = (c02515_Wz = c02374_UQ.Zc()).dr(1)) != null) {
            List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
            for (C02513_Wx c02513_Wx : list) {
                String string = c02513_Wx.getPlayerName();
                if (string == null || string.startsWith("#")) continue;
                C02464_WA c02464_WA = c02515_Wz.eq(string);
                arrayList.add(new N05863_a(c02464_WA == null ? string : c02464_WA.bd(bl ? "" : c02513_Wx.agi()), c02513_Wx.getValue()));
            }
        }
        return arrayList;
    }

    public static class N05863_a {
        private final String bWW;
        private final String bWX;
        private final String bWY;
        private final int number;

        public N05863_a(String string, int n) {
            this.bWW = string;
            this.bWX = C02489_WZ.getTextWithoutFormattingCodes(string);
            this.bWY = ALPHA_NUMERIC_PATTERN.matcher(this.bWX).replaceAll("");
            this.number = n;
        }

        public String baN() {
            return this.bWW;
        }

        public String baO() {
            return this.bWX;
        }

        public String baP() {
            return this.bWY;
        }

        public int getNumber() {
            return this.number;
        }
    }
}

