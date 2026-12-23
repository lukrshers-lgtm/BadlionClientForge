/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04931_ayt;
import net.badlion.a.C04934_ayw;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04849_axQ {
    @C02746_aBQ
    private Map<C04934_ayw, Object> values = new EnumMap<C04934_ayw, Object>(C04934_ayw.class);
    @C02746_aBQ
    private Map<C04934_ayw, MutableBoolean> toggles = new EnumMap<C04934_ayw, MutableBoolean>(C04934_ayw.class);
    private final transient Map<C04934_ayw, Boolean> cni = new HashMap<C04934_ayw, Boolean>();
    private transient boolean cnj = false;
    private transient long cnk = 0L;

    public void a(C04927_ayp c04927_ayp) {
        int n = 0;
        for (C04934_ayw c04934_ayw : C04934_ayw.values()) {
            if (!c04934_ayw.shouldShowSetting(this)) continue;
            ++n;
        }
        C04931_ayt.comment("Render condition count");
        c04927_ayp.ar(n);
        for (C04934_ayw c04934_ayw : C04934_ayw.values()) {
            if (!c04934_ayw.shouldShowSetting(this)) continue;
            C04931_ayt.push("Condition(\"" + c04934_ayw.name() + "\")");
            C04931_ayt.comment("condition enum ordinal");
            c04927_ayp.ar(c04934_ayw.ordinal());
            C04931_ayt.comment("condition enabled");
            if (this.b(c04934_ayw).isFalse()) {
                c04927_ayp.gL(false);
                C04931_ayt.pop();
                continue;
            }
            c04927_ayp.gL(true);
            C04931_ayt.comment("condition value");
            c04934_ayw.writeVal(c04927_ayp, this.a(c04934_ayw));
            C04931_ayt.pop();
        }
    }

    public static C04849_axQ a(C04854_axV c04854_axV, int n) {
        C04849_axQ c04849_axQ = new C04849_axQ();
        long l = c04854_axV.bmF();
        for (long i = 0L; i < l; ++i) {
            C04934_ayw c04934_ayw = C04934_ayw.values()[(int)c04854_axV.bmF()];
            boolean bl = c04854_axV.bmC();
            c04849_axQ.b(c04934_ayw).setValue(bl);
            if (!bl) continue;
            c04849_axQ.a(c04934_ayw, c04934_ayw.readVal(c04854_axV, n));
        }
        return c04849_axQ;
    }

    public Object a(C04934_ayw c04934_ayw2) {
        Object object;
        Object object2 = this.values.computeIfAbsent(c04934_ayw2, c04934_ayw -> c04934_ayw.getDefault(this));
        if (object2 != (object = c04934_ayw2.ensureCorrectType(object2))) {
            this.a(c04934_ayw2, object);
        }
        return object2;
    }

    public MutableBoolean b(C04934_ayw c04934_ayw2) {
        MutableBoolean mutableBoolean = this.toggles.computeIfAbsent(c04934_ayw2, c04934_ayw -> new MutableBoolean(true));
        if (this.a(c04934_ayw2) == null) {
            mutableBoolean.setValue(false);
        }
        return mutableBoolean;
    }

    public C04849_axQ blZ() {
        C04849_axQ c04849_axQ = new C04849_axQ();
        c04849_axQ.values = new EnumMap<C04934_ayw, Object>(this.values);
        c04849_axQ.toggles = new EnumMap<C04934_ayw, MutableBoolean>(C04934_ayw.class);
        for (Map.Entry<C04934_ayw, MutableBoolean> entry : this.toggles.entrySet()) {
            c04849_axQ.toggles.put(entry.getKey(), new MutableBoolean(entry.getValue().booleanValue()));
        }
        return c04849_axQ;
    }

    public void a(C04934_ayw c04934_ayw, Object object) {
        this.values.put(c04934_ayw, object);
    }

    public boolean shouldRender() {
        if (System.currentTimeMillis() - this.cnk < 1000L) {
            return this.cnj;
        }
        this.cnj = true;
        for (C04934_ayw c04934_ayw : C04934_ayw.values()) {
            if (!c04934_ayw.shouldShowSetting(this) || !this.b(c04934_ayw).isTrue() || c04934_ayw.shouldShowWaypoint(this)) continue;
            this.cnj = false;
            break;
        }
        this.cnk = System.currentTimeMillis() + (long)(Math.random() * 200.0);
        return this.cnj;
    }

    public void a(C04934_ayw c04934_ayw, boolean bl) {
        this.cni.put(c04934_ayw, bl);
        this.cnk = 0L;
    }

    public void c(C04934_ayw c04934_ayw) {
        this.cni.remove((Object)c04934_ayw);
        this.cnk = 0L;
    }

    public Boolean d(C04934_ayw c04934_ayw) {
        return this.cni.get((Object)c04934_ayw);
    }

    public void a(C04617_asx.N05870_b n05870_b) {
        this.b(C04934_ayw.TYPE).setValue(true);
        this.b(C04934_ayw.SERVER).setValue(true);
        this.b(C04934_ayw.HYPIXEL_MINIGAME).setValue(true);
        this.b(C04934_ayw.SKYBLOCK_ISLAND).setValue(true);
        this.b(C04934_ayw.DUNGEON_FLOOR).setValue(false);
        this.b(C04934_ayw.KUUDRA_PHASE).setValue(false);
        this.a(C04934_ayw.TYPE, "Multiplayer");
        this.a(C04934_ayw.SERVER, "hypixel.net");
        this.a(C04934_ayw.HYPIXEL_MINIGAME, "SKYBLOCK");
        this.a(C04934_ayw.SKYBLOCK_ISLAND, (Object)n05870_b);
    }

    public /* synthetic */ Object clone() {
        return this.blZ();
    }
}

