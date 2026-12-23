/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04850_axR;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04931_ayt;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C04936_ayy;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04852_axT {
    private static final Pattern cnl = Pattern.compile("(\\d+(?:\\.\\d+)?).*");
    private static final Pattern cnm = Pattern.compile(".*?(\\d+(?:\\.\\d+)?)");
    @C02746_aBQ
    private String name = "Unnamed group";
    @C02746_aBQ
    private final MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    private final List<C04851_axS> waypoints = new ArrayList<C04851_axS>();
    @C02746_aBQ
    protected C04849_axQ renderConditions = new C04849_axQ();
    @C02746_aBQ
    private C04850_axR visualOptions = null;
    @C02746_aBQ
    private C04936_ayy renderMode = C04936_ayy.NORMAL;
    private final transient MutableBoolean cnn = new MutableBoolean(false);
    public transient int cno = -1;

    public C04852_axT() {
    }

    public C04852_axT(C04852_axT c04852_axT) {
        this.name = c04852_axT.name;
        this.enabled.setValue(c04852_axT.enabled.getValue());
        this.waypoints.addAll(c04852_axT.waypoints);
        this.renderConditions = c04852_axT.renderConditions;
        this.visualOptions = c04852_axT.visualOptions;
        this.renderMode = c04852_axT.renderMode;
    }

    public void a(C04927_ayp c04927_ayp) {
        C04931_ayt.push("Group");
        C04931_ayt.comment("name");
        c04927_ayp.writeString(this.name);
        C04931_ayt.comment("enabled");
        c04927_ayp.gL(this.enabled.isTrue());
        C04931_ayt.push("Waypoints");
        C04931_ayt.comment("count");
        c04927_ayp.ar(this.waypoints.size());
        for (C04851_axS c04851_axS : this.waypoints) {
            c04851_axS.a(c04927_ayp);
        }
        C04931_ayt.pop();
        C04931_ayt.push("RenderConditions");
        this.renderConditions.a(c04927_ayp);
        C04931_ayt.pop();
        C04931_ayt.push("VisualOptions");
        C04931_ayt.comment("visual options overriding");
        c04927_ayp.gL(this.visualOptions != null);
        if (this.visualOptions != null) {
            this.visualOptions.a(c04927_ayp, true);
        }
        C04931_ayt.pop();
        C04931_ayt.comment("Rendermode enum ordinal");
        c04927_ayp.writeUnsignedByte(this.renderMode.ordinal());
        C04931_ayt.pop();
    }

    public static C04852_axT c(C04854_axV c04854_axV, int n) {
        C04852_axT c04852_axT = new C04852_axT();
        c04852_axT.lc(c04854_axV.readString());
        c04852_axT.getEnabled().setValue(c04854_axV.bmC());
        long l = c04854_axV.bmF();
        for (long i = 0L; i < l; ++i) {
            c04852_axT.a(C04851_axS.b(c04854_axV, n));
        }
        c04852_axT.renderConditions = C04849_axQ.a(c04854_axV, n);
        if (c04854_axV.bmC()) {
            c04852_axT.a(C04850_axR.a(c04854_axV, true, n));
        }
        c04852_axT.a(C04936_ayy.values()[c04854_axV.readUnsignedByte()]);
        return c04852_axT;
    }

    public void bmt() {
        for (C04934_ayw c04934_ayw : C04934_ayw.values()) {
            c04934_ayw.shouldShowSetting(this.renderConditions);
        }
    }

    public MutableBoolean bmu() {
        return this.cnn;
    }

    public String getName() {
        return this.name;
    }

    public C04852_axT lc(String string) {
        if (string == null) {
            throw new IllegalArgumentException();
        }
        this.name = string;
        return this;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean bl) {
        this.enabled.setValue(bl);
    }

    public List<C04851_axS> bmv() {
        return this.waypoints;
    }

    public void a(int n, C04851_axS c04851_axS) {
        this.waypoints.add(n, c04851_axS);
    }

    public void a(C04851_axS c04851_axS) {
        this.waypoints.add(c04851_axS);
    }

    public void b(C04851_axS c04851_axS) {
        this.waypoints.remove(c04851_axS);
    }

    public C04850_axR bmn() {
        return this.visualOptions;
    }

    public C04850_axR bmw() {
        if (this.visualOptions == null) {
            return C05125_db.getInstance().getActiveModProfile().getWaypoints().blH();
        }
        return this.visualOptions;
    }

    public C04936_ayy bmx() {
        return this.renderMode;
    }

    public void a(C04936_ayy c04936_ayy) {
        this.renderMode = c04936_ayy;
    }

    public boolean isEnabled() {
        return this.enabled.isTrue();
    }

    public C04849_axQ bmy() {
        return this.renderConditions;
    }

    public void a(C04850_axR c04850_axR) {
        this.visualOptions = c04850_axR;
    }

    public int bmz() {
        if (this.cno == -1) {
            return this.bmv().size() - 1;
        }
        return this.cno;
    }

    public void sort() {
        this.waypoints.sort(Comparator.comparingDouble(c04851_axS -> {
            Matcher matcher = cnl.matcher(c04851_axS.getName());
            if (!matcher.matches() && !(matcher = cnm.matcher(c04851_axS.getName())).matches()) {
                return Double.MAX_VALUE;
            }
            try {
                return Double.parseDouble(matcher.group(1));
            }
            catch (NumberFormatException numberFormatException) {
                return Double.MAX_VALUE;
            }
        }));
    }

    public void bms() {
    }
}

