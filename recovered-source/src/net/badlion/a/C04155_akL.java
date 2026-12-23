/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07034_ci;

public class C04155_akL
extends C02615_Yt {
    private static final N05297_b[] bto = new N05297_b[]{new N05297_b(2, 122, 55, N05296_b_a.DEVICE, 1), new N05297_b(111, 113, 73, N05296_b_a.TERMINAL, 1), new N05297_b(111, 119, 79, N05296_b_a.TERMINAL, 1), new N05297_b(89, 112, 92, N05296_b_a.TERMINAL, 1), new N05297_b(89, 122, 101, N05296_b_a.TERMINAL, 1), new N05297_b(106, 124, 113, N05296_b_a.LEVER, 1), new N05297_b(94, 124, 113, N05296_b_a.LEVER, 1), new N05297_b(68, 109, 121, N05296_b_a.TERMINAL, 2), new N05297_b(59, 120, 122, N05296_b_a.TERMINAL, 2), new N05297_b(60, 131, 142, N05296_b_a.DEVICE, 2), new N05297_b(47, 109, 121, N05296_b_a.TERMINAL, 2), new N05297_b(27, 124, 127, N05296_b_a.LEVER, 2), new N05297_b(40, 124, 122, N05296_b_a.TERMINAL, 2), new N05297_b(39, 108, 143, N05296_b_a.TERMINAL, 2), new N05297_b(23, 132, 138, N05296_b_a.LEVER, 2), new N05297_b(-3, 109, 112, N05296_b_a.TERMINAL, 3), new N05297_b(19, 123, 93, N05296_b_a.TERMINAL, 3), new N05297_b(-3, 119, 93, N05296_b_a.TERMINAL, 3), new N05297_b(-3, 109, 77, N05296_b_a.TERMINAL, 3), new N05297_b(-1, 119, 74, N05296_b_a.DEVICE, 3), new N05297_b(14, 122, 55, N05296_b_a.LEVER, 3), new N05297_b(110, 121, 91, N05296_b_a.LEVER, 3), new N05297_b(44, 121, 29, N05296_b_a.TERMINAL, 4), new N05297_b(63, 126, 35, N05296_b_a.DEVICE, 4), new N05297_b(72, 115, 48, N05296_b_a.TERMINAL, 4), new N05297_b(86, 128, 46, N05296_b_a.LEVER, 4), new N05297_b(84, 121, 34, N05296_b_a.LEVER, 4), new N05297_b(41, 109, 29, N05296_b_a.TERMINAL, 4), new N05297_b(67, 109, 29, N05296_b_a.TERMINAL, 4)};
    private static final Pattern btp = Pattern.compile("^(?<name>\\w+) (?:activated|completed) a (?<type>terminal|lever|device)! \\((?<completed>\\d+)/(?<total>\\d+)\\)$");
    private transient int btq = 0;
    private final transient HashMap<String, N05295_a> btr = new HashMap();

    public C04155_akL() {
        super("Terminal Waypoints", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public void onEvent(Event event) {
        C05244_fo c05244_fo;
        if (event instanceof C05228_fY) {
            float f2 = C05125_db.minecraft.US().akf();
            this.cZ(f2);
        }
        if (event instanceof C05165_eO) {
            C05165_eO c05165_eO = (C05165_eO)event;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
            this.hB(string);
        }
        if (event instanceof C05244_fo && (c05244_fo = (C05244_fo)event).kw().lb()) {
            this.aJY();
        }
    }

    public void cZ(float f2) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.showTerminalWaypoints.isFalse() || !C04617_asx.isInDungeon()) {
            return;
        }
        for (N05297_b n05297_b : bto) {
            if (n05297_b.aKd() != this.btq) continue;
            n05297_b.a(c04083_ait.terminalWaypointsColor, f2);
        }
    }

    private void hB(String string) {
        if (string.equals("[BOSS] Goldor: Who dares trespass into my domain?")) {
            this.btq = 1;
        } else if (string.startsWith("[BOSS] Goldor: You have done it, you destroyed the factory")) {
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.showTerminalCompletionCounts.isTrue()) {
                for (N05295_a n05295_a : this.btr.values()) {
                    C02555_Xm c02555_Xm = C06942_ab.a(n05295_a.aKc(), C02489_WZ.GRAY);
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
            }
            this.aJY();
        } else {
            Matcher matcher = btp.matcher(string);
            if (matcher.matches()) {
                String string2 = matcher.group("name");
                N05296_b_a n05296_b_a = N05296_b_a.valueOf(matcher.group("type").toUpperCase());
                int n = Integer.parseInt(matcher.group("completed"));
                int n2 = Integer.parseInt(matcher.group("total"));
                N05295_a n05295_a = this.btr.get(string2);
                if (n05295_a == null) {
                    n05295_a = new N05295_a(string2);
                    this.btr.put(string2, n05295_a);
                }
                switch (n05296_b_a) {
                    case TERMINAL: {
                        n05295_a.aJZ();
                        break;
                    }
                    case DEVICE: {
                        n05295_a.aKb();
                        break;
                    }
                    case LEVER: {
                        n05295_a.aKa();
                    }
                }
                C02374_UQ c02374_UQ = C05125_db.minecraft.kA().eU(string2);
                if (c02374_UQ != null) {
                    this.a(n05296_b_a, c02374_UQ);
                }
                if (n == 0 || n == n2) {
                    ++this.btq;
                }
            }
        }
    }

    private void a(N05296_b_a n05296_b_a, C02374_UQ c02374_UQ) {
        N05297_b n05297_b = null;
        double d2 = Double.POSITIVE_INFINITY;
        for (N05297_b n05297_b2 : bto) {
            double d3;
            if (n05297_b2.aKd() != this.btq || n05297_b2.isCompleted() || n05297_b2.aKe() != n05296_b_a || !((d3 = n05297_b2.A(c02374_UQ)) < d2)) continue;
            n05297_b = n05297_b2;
            d2 = d3;
        }
        if (n05297_b != null) {
            n05297_b.fq(true);
        }
    }

    private void aJY() {
        this.btq = 0;
        for (N05297_b n05297_b : bto) {
            n05297_b.fq(false);
        }
        this.btr.clear();
    }

    private static class N05295_a {
        private int btt = 0;
        private int btu = 0;
        private int btv = 0;
        private String name;

        public N05295_a(String string) {
            this.name = string;
        }

        public void aJZ() {
            ++this.btt;
        }

        public void aKa() {
            ++this.btu;
        }

        public void aKb() {
            ++this.btv;
        }

        public String aKc() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)((Object)C02489_WZ.AQUA) + "[BLC] ");
            stringBuilder.append((Object)((Object)C02489_WZ.WHITE) + this.name);
            stringBuilder.append((Object)C02489_WZ.GRAY);
            stringBuilder.append(" completed ");
            stringBuilder.append((Object)C02489_WZ.WHITE);
            stringBuilder.append(this.btt);
            stringBuilder.append((Object)C02489_WZ.GRAY);
            if (this.btt == 1) {
                stringBuilder.append(" term, ");
            } else {
                stringBuilder.append(" terms, ");
            }
            stringBuilder.append((Object)C02489_WZ.WHITE);
            stringBuilder.append(this.btv);
            stringBuilder.append((Object)C02489_WZ.GRAY);
            if (this.btv == 1) {
                stringBuilder.append(" device, and ");
            } else {
                stringBuilder.append(" devices, and ");
            }
            stringBuilder.append((Object)C02489_WZ.WHITE);
            stringBuilder.append(this.btu);
            stringBuilder.append((Object)C02489_WZ.GRAY);
            if (this.btu == 1) {
                stringBuilder.append(" lever!");
            } else {
                stringBuilder.append(" levers!");
            }
            return stringBuilder.toString();
        }
    }

    private static class N05297_b {
        private final transient int x;
        private final transient int y;
        private final transient int z;
        private final transient N05296_b_a btw;
        private final transient int btx;
        private boolean bty = false;

        public N05297_b(int n, int n2, int n3, N05296_b_a n05296_b_a, int n4) {
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.btw = n05296_b_a;
            this.btx = n4;
        }

        public double A(C02367_UJ c02367_UJ) {
            return C02524_XH.lengthSquared(c02367_UJ.lO() - (double)this.x, c02367_UJ.lP() - (double)this.y, c02367_UJ.lQ() - (double)this.z);
        }

        public void a(C02797_aCO c02797_aCO, float f2) {
            if (this.isCompleted()) {
                return;
            }
            C07034_ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, c02797_aCO, false, false, f2);
        }

        public void fq(boolean bl) {
            this.bty = bl;
        }

        public int aKd() {
            return this.btx;
        }

        public N05296_b_a aKe() {
            return this.btw;
        }

        public boolean isCompleted() {
            return this.bty;
        }
    }

    public static enum N05296_b_a {
        TERMINAL,
        LEVER,
        DEVICE;

    }
}

