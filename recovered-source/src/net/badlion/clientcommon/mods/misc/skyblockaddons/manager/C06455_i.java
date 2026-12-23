/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04178_aki;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C06942_ab;
import org.jetbrains.annotations.NotNull;

public class C06455_i
extends C04054_aiQ {
    private static final Pattern bkk = Pattern.compile("(?:\u00a75\u00a7o)?\u00a78Cooldown: (?:\u00a7r)?\u00a7a(?<cooldown>[0-9]+)s(?:\u00a7r)?");
    private static final Pattern bkl = Pattern.compile("(?:\u00a75\u00a7o)?\u00a78([0-9]+) Second Cooldown(?:\u00a7r)?");
    public static final Pattern bkm = Pattern.compile("(?:\u00a75\u00a7o)?\u00a76Item Ability: ([A-Za-z ]+) \u00a7e\u00a7l[A-Z ]+(?:\u00a7r)?");
    private final Set<C04178_aki> bkn;
    private final Map<String, Long> bko;
    private final transient List<Long> bkp = new ArrayList<Long>();
    private final transient List<Long> bkq = new ArrayList<Long>();
    private transient long bkr = -1L;
    private transient long bks = -1L;
    @C04045_aiH
    private final C04170_aka.N05315_a bkt = new C04170_aka.N05315_a().aHX().a(() -> C04054_aiQ.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue()).b(Pattern.compile("Zapped \\d+ blocks! UNDO")).aHX().a((c04171_akb, matcher) -> {
        this.bkp.add(System.currentTimeMillis());
        this.aEI();
        if (this.bkp.size() == 20) {
            C04083_ait.bhb.a(C06479_u.N07949_b.ITEM_FATIGUE, System.currentTimeMillis());
            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Block zapper on cooldown! Go to hub and wait ~8s for it to be off cooldown.", new Object[0]), C02489_WZ.RED);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            this.bkr = this.bkp.get(0) + 480000L;
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bku = new C04170_aka.N05315_a().aHX().a(() -> C04054_aiQ.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue()).b(Pattern.compile("You removed \\d+ blocks?! UNDO")).aHX().a((c04171_akb, matcher) -> {
        this.bkq.add(System.currentTimeMillis());
        this.aEI();
        if (this.bkq.size() == 20) {
            C04083_ait.bhb.a(C06479_u.N07949_b.ITEM_FATIGUE, System.currentTimeMillis());
            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Builders ruler on cooldown! Go to hub and wait ~8s for it to be off cooldown.", new Object[0]), C02489_WZ.RED);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            this.bks = this.bkq.get(0) + 120000L;
        }
    });

    public C06455_i() {
        this.bkn = new HashSet<C04178_aki>();
        this.bko = new HashMap<String, Long>();
    }

    void B(@NotNull C02444_Vh c02444_Vh) {
        if (!c02444_Vh.isEmpty() && c02444_Vh.aaH()) {
            C02442_Vf c02442_Vf = c02444_Vh.kC();
            String string = c02444_Vh.getDisplayName();
            int n = this.D(c02444_Vh);
            if (n != -1) {
                String string2 = this.E(c02444_Vh);
                C04178_aki c04178_aki = this.a(c02442_Vf, string);
                if (!c02442_Vf.aao() && string2 == null) {
                    return;
                }
                if (c04178_aki != null) {
                    if (c04178_aki.aIm() == 1.0) {
                        c04178_aki.aIk();
                    }
                } else {
                    this.bkn.add(new C04178_aki(c02442_Vf, string, n));
                }
            }
        }
    }

    public void x(String string, int n) {
        if (!this.bko.containsKey(string)) {
            this.bko.put(string, System.currentTimeMillis() + (long)n * 1000L);
        }
    }

    public void y(String string, int n) {
        this.bko.put(string, System.currentTimeMillis() + (long)n * 1000L);
    }

    public long gF(String string) {
        Long l = this.bko.get(string);
        if (l == null) {
            return 0L;
        }
        long l2 = l - System.currentTimeMillis();
        if (l2 <= 0L) {
            this.bko.remove(string);
            return 0L;
        }
        return l2;
    }

    public double C(C02444_Vh c02444_Vh) {
        if (c02444_Vh != null) {
            Iterator<C04178_aki> iterator = this.bkn.iterator();
            while (iterator.hasNext()) {
                C04178_aki c04178_aki = iterator.next();
                double d2 = c04178_aki.aIm();
                if (d2 == 1.0) {
                    iterator.remove();
                    continue;
                }
                if (!c04178_aki.kC().a(c02444_Vh.kC()) || !c04178_aki.aaG().equals(c02444_Vh.getDisplayName())) continue;
                return d2;
            }
        }
        return -1.0;
    }

    C04178_aki gG(String string) {
        Iterator<C04178_aki> iterator = this.bkn.iterator();
        while (iterator.hasNext()) {
            C04178_aki c04178_aki = iterator.next();
            double d2 = c04178_aki.aIm();
            if (d2 == 1.0) {
                iterator.remove();
                continue;
            }
            if (!c04178_aki.aaG().equals(string)) continue;
            return c04178_aki;
        }
        return null;
    }

    private int D(C02444_Vh c02444_Vh) {
        for (String string : c02444_Vh.dB(false)) {
            Matcher matcher = bkk.matcher(string);
            if (matcher.find()) {
                try {
                    return Integer.parseInt(matcher.group("cooldown"));
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
            }
            matcher = bkl.matcher(string);
            if (!matcher.find()) continue;
            try {
                return Integer.parseInt(matcher.group(1));
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return -1;
    }

    private String E(C02444_Vh c02444_Vh) {
        for (String string : c02444_Vh.dB(false)) {
            Matcher matcher = bkm.matcher(string);
            if (!matcher.find()) continue;
            try {
                return matcher.group(1);
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return null;
    }

    private C04178_aki a(C02442_Vf c02442_Vf, String string) {
        for (C04178_aki c04178_aki : this.bkn) {
            if (!c04178_aki.kC().a(c02442_Vf) || !c04178_aki.aaG().equals(string)) continue;
            return c04178_aki;
        }
        return null;
    }

    private void aEI() {
        long l = System.currentTimeMillis();
        while (!this.bkp.isEmpty() && this.bkp.get(0) < l - 480000L) {
            this.bkp.remove(0);
        }
        while (!this.bkq.isEmpty() && this.bkq.get(0) < l - 120000L) {
            this.bkq.remove(0);
        }
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
            return;
        }
        if (this.bkp.size() == 20) {
            this.bkr = System.currentTimeMillis() + 8000L;
        }
        if (this.bkq.size() == 20) {
            this.bks = System.currentTimeMillis() + 8000L;
        }
        this.bkp.clear();
        this.bkq.clear();
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C02555_Xm c02555_Xm;
        C02374_UQ c02374_UQ;
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
            return;
        }
        if (this.bkr != -1L && System.currentTimeMillis() > this.bkr) {
            this.bkr = -1L;
            c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                C04083_ait.bhb.a(C06479_u.N07949_b.ITEM_NO_FATIGUE, System.currentTimeMillis());
                c02555_Xm = C06942_ab.a(C01883_LC.b("Block zapper no longer on cooldown!", new Object[0]), C02489_WZ.RED);
                c02374_UQ.f(c02555_Xm);
            }
        }
        if (this.bks != -1L && System.currentTimeMillis() > this.bks) {
            this.bks = -1L;
            c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                C04083_ait.bhb.a(C06479_u.N07949_b.ITEM_NO_FATIGUE, System.currentTimeMillis());
                c02555_Xm = C06942_ab.a(C01883_LC.b("Builders ruler no longer on cooldown!", new Object[0]), C02489_WZ.RED);
                c02374_UQ.f(c02555_Xm);
            }
        }
    }
}

