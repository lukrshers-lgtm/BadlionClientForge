/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04184_ako;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C07034_ci;

public class C04190_aku
extends C04184_ako {
    private static final Pattern brx = Pattern.compile("\\d:\\d\\d\\d");
    private static final C02797_aCO brp = new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f);
    private static final C02797_aCO bry = new C02797_aCO(0.39215687f, 0.39215687f, 0.39215687f, 1.0f);
    private static final C02797_aCO brq = new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f);
    private List<N05338_a> boC = new ArrayList<N05338_a>();
    private C02554_Xl lastPos = null;
    private WeakHashMap<C02367_UJ, N05338_a> brz = new WeakHashMap();
    private boolean enabled = false;

    public C04190_aku() {
        super(C04186_akq.MASTERY);
    }

    @Override
    public void aIp() {
        this.enabled = true;
    }

    @Override
    public void aIq() {
        this.boC.clear();
        this.brz.clear();
        this.lastPos = null;
        this.enabled = false;
    }

    @Override
    public void KO() {
        C02554_Xl c02554_Xl;
        for (C02367_UJ object : C05125_db.minecraft.kA().getEntities()) {
            if (!object.WP() || this.brz.containsKey(object) || !brx.matcher(C02489_WZ.getTextWithoutFormattingCodes(object.getName()).trim()).matches()) continue;
            c02554_Xl = C05125_db.minecraft.Vs().T((int)object.lO(), (int)object.lP() + 3, (int)object.lQ());
            boolean bl = false;
            for (N05338_a n05338_a : this.boC) {
                if (!n05338_a.kB().equals(c02554_Xl)) continue;
                bl = true;
                n05338_a.y(object);
                this.brz.put(object, n05338_a);
            }
            if (bl) continue;
            N05338_a n05338_a = new N05338_a(c02554_Xl, object);
            this.boC.add(n05338_a);
            this.brz.put(object, n05338_a);
        }
        Iterator<Object> iterator = this.boC.iterator();
        while (iterator.hasNext()) {
            N05338_a n05338_a = (N05338_a)iterator.next();
            if (n05338_a.aIs()) continue;
            iterator.remove();
            c02554_Xl = n05338_a.aIt();
            if (c02554_Xl == null) continue;
            this.lastPos = c02554_Xl;
        }
    }

    @Override
    public void cM(float f2) {
        N05338_a object2 = null;
        long l = 10000L;
        N05338_a object3 = null;
        long l2 = 10000L;
        for (N05338_a object4 : this.boC) {
            long bl = object4.aIu();
            if (bl < l) {
                l2 = l;
                l = bl;
                object3 = object2;
                object2 = object4;
                continue;
            }
            if (bl >= l2) continue;
            l2 = bl;
            object3 = object4;
        }
        if (object2 == null) {
            return;
        }
        C02554_Xl c02554_Xl = object2.aIt();
        if (c02554_Xl == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl = c04083_ait.dojoMasteryHelperGreen.isTrue() && (long)(C06738_cJ.bgp() + 200) > l;
        C07034_ci.a(c02554_Xl, bl ? brq : brp, 2.0f, false, false, f2);
        C07034_ci.a((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() - 0.5, (double)c02554_Xl.getZ() + 0.5, (Object)((Object)(bl ? C02489_WZ.GREEN : C02489_WZ.RED)) + object2.aIv(), false, true, false, false, 3.0f, f2);
        if (this.lastPos != null) {
            C07034_ci.a((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY(), (double)c02554_Xl.getZ() + 0.5, (double)this.lastPos.getX() + 0.5, (double)this.lastPos.getY(), (double)this.lastPos.getZ() + 0.5, bry, 2.0f, false, f2);
        }
        if (object3 == null) {
            return;
        }
        C02554_Xl c02554_Xl2 = object3.aIt();
        if (c02554_Xl2 == null) {
            return;
        }
        C07034_ci.a((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY(), (double)c02554_Xl.getZ() + 0.5, (double)c02554_Xl2.getX() + 0.5, (double)c02554_Xl2.getY(), (double)c02554_Xl2.getZ() + 0.5, brp, 2.0f, false, f2);
        C07034_ci.a((double)c02554_Xl2.getX() + 0.5, (double)c02554_Xl2.getY() - 0.5, (double)c02554_Xl2.getZ() + 0.5, (Object)((Object)C02489_WZ.GRAY) + object3.aIv(), false, true, false, false, 3.0f, f2);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.dojoMasteryHelper.isTrue();
    }

    @Override
    public boolean x(C02367_UJ c02367_UJ) {
        return this.enabled && c02367_UJ.WP();
    }

    public class N05338_a {
        private C02554_Xl qx;
        private C02554_Xl brA;
        private C02367_UJ qw;

        public N05338_a(C02554_Xl c02554_Xl, C02367_UJ c02367_UJ) {
            this.qx = c02554_Xl;
            this.qw = c02367_UJ;
            for (int i = 0; i < 5; ++i) {
                for (int j = 0; j < 5; ++j) {
                    C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T(c02554_Xl.getX() - (i - 2), c02554_Xl.getY(), c02554_Xl.getZ() - (j - 2));
                    C02540_XX c02540_XX = C05125_db.minecraft.kA().k(c02554_Xl2).alX();
                    if (c02540_XX.akL() || c02540_XX.akq()) continue;
                    this.brA = c02554_Xl2;
                }
            }
        }

        public boolean aIs() {
            if (this.brA == null) {
                return false;
            }
            C02540_XX c02540_XX = C05125_db.minecraft.kA().k(this.brA).alX();
            return !c02540_XX.akL();
        }

        public C02554_Xl kB() {
            return this.qx;
        }

        public C02554_Xl aIt() {
            return this.brA;
        }

        public long aIu() {
            String string = this.qw.WR();
            long l = 0L;
            if (string.contains("a")) {
                l = 3000L;
            }
            if (string.contains("c")) {
                l = -500L;
            }
            String[] stringArray = C02489_WZ.getTextWithoutFormattingCodes(string).trim().split(":");
            long l2 = 10000L;
            try {
                l2 = Long.parseLong(stringArray[0]) * 1000L + (long)Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            return l + l2;
        }

        public String aIv() {
            long l = this.aIu();
            if (l < 0L) {
                return "0.00";
            }
            int n = (int)(l % 1000L) / 10;
            String string = n + "";
            if (n < 10) {
                string = "0" + string;
            }
            return (int)(l / 1000L) + "." + string;
        }

        public void y(C02367_UJ c02367_UJ) {
            this.qw = c02367_UJ;
        }
    }
}

