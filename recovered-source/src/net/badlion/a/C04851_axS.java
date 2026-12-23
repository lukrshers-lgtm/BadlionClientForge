/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02537_XU;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04850_axR;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04931_ayt;
import net.badlion.a.C04934_ayw;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04851_axS {
    @C02746_aBQ
    private String name = "Waypoint";
    @C02746_aBQ
    private double x;
    @C02746_aBQ
    private double y;
    @C02746_aBQ
    private double z;
    @C02746_aBQ
    private final MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    private C04849_axQ renderConditions = null;
    @C02746_aBQ
    private C04850_axR visualOptions = null;
    @C02746_aBQ
    private long expiryTimeMS = -1L;
    public transient long boG;
    public transient float boF;

    public C04851_axS() {
    }

    public C04851_axS(C04851_axS c04851_axS) {
        this.setName(c04851_axS.getName());
        this.B(c04851_axS.getX());
        this.C(c04851_axS.getY());
        this.D(c04851_axS.lg());
        this.setEnabled(c04851_axS.isEnabled());
        this.a(c04851_axS.bmq());
        this.a(c04851_axS.bmn());
    }

    public void a(C04927_ayp c04927_ayp) {
        C04931_ayt.push("Waypoint");
        C04931_ayt.comment("name");
        c04927_ayp.writeString(this.name);
        boolean bl = this.x * 4.0 < 32767.0 && this.y * 4.0 < 32767.0 && this.z * 4.0 < 32767.0 && this.x * 4.0 > -32768.0 && this.y * 4.0 > -32768.0 && this.z * 4.0 > -32768.0;
        C04931_ayt.comment("whether xyz stored as short");
        c04927_ayp.gL(bl);
        if (bl) {
            C04931_ayt.comment("x");
            c04927_ayp.dE((float)this.x);
            C04931_ayt.comment("y");
            c04927_ayp.dE((float)this.y);
            C04931_ayt.comment("z");
            c04927_ayp.dE((float)this.z);
        } else {
            C04931_ayt.comment("x");
            c04927_ayp.writeFloat((float)this.x);
            C04931_ayt.comment("y");
            c04927_ayp.writeFloat((float)this.y);
            C04931_ayt.comment("z");
            c04927_ayp.writeFloat((float)this.z);
        }
        C04931_ayt.comment("enabled");
        c04927_ayp.gL(this.enabled.isTrue());
        C04931_ayt.push("RenderConditions");
        C04931_ayt.comment("render conditions overriding");
        c04927_ayp.gL(this.renderConditions != null);
        if (this.renderConditions != null) {
            this.renderConditions.a(c04927_ayp);
        }
        C04931_ayt.pop();
        C04931_ayt.push("VisualOptions");
        C04931_ayt.comment("visual options overriding");
        c04927_ayp.gL(this.visualOptions != null);
        if (this.visualOptions != null) {
            this.visualOptions.a(c04927_ayp, false);
        }
        C04931_ayt.pop();
        C04931_ayt.pop();
    }

    public static C04851_axS b(C04854_axV c04854_axV, int n) {
        C04851_axS c04851_axS = new C04851_axS();
        c04851_axS.setName(c04854_axV.readString());
        if (c04854_axV.bmC()) {
            c04851_axS.B(c04854_axV.bmE());
            c04851_axS.C(c04854_axV.bmE());
            c04851_axS.D(c04854_axV.bmE());
        } else {
            c04851_axS.B(c04854_axV.readFloat());
            c04851_axS.C(c04854_axV.readFloat());
            c04851_axS.D(c04854_axV.readFloat());
        }
        c04851_axS.setEnabled(c04854_axV.bmC());
        if (c04854_axV.bmC()) {
            c04851_axS.a(C04849_axQ.a(c04854_axV, n));
        }
        if (c04854_axV.bmC()) {
            c04851_axS.a(C04850_axR.a(c04854_axV, false, n));
        }
        return c04851_axS;
    }

    public C04851_axS(C04843_axK.N06150_d n06150_d) {
        this.name = n06150_d.getName();
        this.x = n06150_d.getX() - 0.5;
        this.y = n06150_d.getY() - 2.0;
        this.z = n06150_d.lg() - 0.5;
        this.enabled.setValue(n06150_d.getEnabled().getValue());
        this.visualOptions = new C04850_axR(n06150_d);
        this.renderConditions = new C04849_axQ();
        this.renderConditions.b(C04934_ayw.TYPE).setValue(n06150_d.blO().getValue());
        if (n06150_d.VL() != null) {
            this.renderConditions.a(C04934_ayw.TYPE, "Singleplayer");
            this.renderConditions.b(C04934_ayw.WORLD).setValue(true);
            this.renderConditions.a(C04934_ayw.WORLD, n06150_d.VL());
            if (n06150_d.blP().isTrue()) {
                this.renderConditions.b(C04934_ayw.WORLD_DIMENSION).setValue(true);
                this.renderConditions.a(C04934_ayw.WORLD_DIMENSION, (Object)C02537_XU.fromMinecraftId(n06150_d.getDimension()));
            } else {
                this.renderConditions.b(C04934_ayw.WORLD_DIMENSION).setValue(false);
            }
        }
        if (n06150_d.getServer() != null) {
            this.renderConditions.a(C04934_ayw.TYPE, "Multiplayer");
            this.renderConditions.b(C04934_ayw.SERVER).setValue(true);
            this.renderConditions.a(C04934_ayw.SERVER, n06150_d.getServer());
            if (n06150_d.blP().isTrue()) {
                this.renderConditions.b(C04934_ayw.SERVER_DIMENSION).setValue(true);
                this.renderConditions.a(C04934_ayw.SERVER_DIMENSION, (Object)C02537_XU.fromMinecraftId(n06150_d.getDimension()));
            } else {
                this.renderConditions.b(C04934_ayw.SERVER_DIMENSION).setValue(false);
            }
            this.renderConditions.b(C04934_ayw.HYPIXEL_MINIGAME).setValue(false);
        }
    }

    public String getName() {
        if (this.name == null) {
            this.name = "Waypoint";
        }
        return this.name;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean bl) {
        this.enabled.setValue(bl);
    }

    public void setName(String string) {
        this.name = string;
    }

    public double getX() {
        return this.x;
    }

    public void B(double d2) {
        this.x = d2;
    }

    public double getY() {
        return this.y;
    }

    public void C(double d2) {
        this.y = d2;
    }

    public double lg() {
        return this.z;
    }

    public void D(double d2) {
        this.z = d2;
    }

    public C04850_axR bmn() {
        return this.visualOptions;
    }

    public C04850_axR g(C04852_axT c04852_axT) {
        if (this.visualOptions == null) {
            return c04852_axT.bmw();
        }
        return this.visualOptions;
    }

    public void a(C04850_axR c04850_axR) {
        this.visualOptions = c04850_axR;
    }

    public void bmo() {
        this.visualOptions = new C04850_axR();
    }

    public void bmp() {
        this.renderConditions = new C04849_axQ();
        for (C04934_ayw c04934_ayw : C04934_ayw.values()) {
            c04934_ayw.shouldShowSetting(this.renderConditions);
        }
    }

    public boolean isEnabled() {
        return this.enabled.isTrue();
    }

    public boolean h(C04852_axT c04852_axT) {
        return this.enabled.isTrue() && this.i(c04852_axT).shouldRender();
    }

    public C04849_axQ bmq() {
        return this.renderConditions;
    }

    public C04849_axQ i(C04852_axT c04852_axT) {
        if (this.renderConditions == null) {
            return c04852_axT.bmy();
        }
        return this.renderConditions;
    }

    public void a(C04849_axQ c04849_axQ) {
        this.renderConditions = c04849_axQ;
    }

    public long bmr() {
        return this.expiryTimeMS;
    }

    public void aq(long l) {
        this.expiryTimeMS = l;
    }

    public void bms() {
    }
}

