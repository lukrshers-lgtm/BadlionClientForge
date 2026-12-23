/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06930_aP;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C05295_gm {
    private C02565_Xw.N03455_a keyCode = C02565_Xw.N03455_a.KEY_UNKNOWN;
    private final MutableBoolean ctrlDown = new MutableBoolean(false);
    private final MutableBoolean altDown = new MutableBoolean(false);
    private final MutableBoolean shiftDown = new MutableBoolean(false);
    private C02749_aBT createdVersion;
    private String createdName;
    private transient C02565_Xw.N03455_a defaultKeycode = C02565_Xw.N03455_a.KEY_UNKNOWN;
    private transient boolean defaultCtrl = false;
    private transient boolean defaultAlt = false;
    private transient boolean defaultShift = false;
    private transient boolean isEditing = false;
    private transient boolean allowExtra = true;
    private transient boolean ignoreOtherCategories = false;

    public C05295_gm() {
    }

    public C05295_gm(C02565_Xw.N03455_a n03455_a, boolean bl, boolean bl2, boolean bl3) {
        this.keyCode = n03455_a;
        this.ctrlDown.setValue(bl);
        this.altDown.setValue(bl2);
        this.shiftDown.setValue(bl3);
    }

    public void F(boolean bl) {
        this.allowExtra = bl;
        if (!this.allowExtra) {
            this.ctrlDown.setValue(false);
            this.altDown.setValue(false);
            this.shiftDown.setValue(false);
        }
    }

    public void b(C02565_Xw.N03455_a n03455_a) {
        this.keyCode = n03455_a;
        this.validate();
        this.createdVersion = C05125_db.getInstance().fr();
        this.createdName = C05125_db.minecraft.getKeyName(C05125_db.jG.j(this.keyCode));
        C05125_db.jI.mb();
    }

    public C02565_Xw.N03455_a mh() {
        this.validate();
        return this.keyCode;
    }

    public MutableBoolean mi() {
        return this.ctrlDown;
    }

    public MutableBoolean mj() {
        return this.altDown;
    }

    public MutableBoolean mk() {
        return this.shiftDown;
    }

    public boolean isEditing() {
        return this.isEditing;
    }

    public void G(boolean bl) {
        this.isEditing = bl;
    }

    public boolean ml() {
        return this.allowExtra;
    }

    public C02749_aBT mm() {
        return this.createdVersion;
    }

    public boolean matches() {
        if (C05125_db.jG.k(this.mh())) {
            return this.aa(C05125_db.jG.j(this.mh()));
        }
        return false;
    }

    public boolean aa(int n) {
        return this.a(n, C06930_aP.bBF(), C06930_aP.bBI(), C06930_aP.bBG());
    }

    public boolean a(int n, boolean bl, boolean bl2, boolean bl3) {
        this.validate();
        return !(C05125_db.jG.j(this.keyCode) != n || this.ctrlDown.booleanValue() && !bl || this.altDown.booleanValue() && !bl2 || this.shiftDown.booleanValue() && !bl3 || this.isEditing);
    }

    public void reset() {
        this.b(this.defaultKeycode);
        this.ctrlDown.setValue(this.defaultCtrl);
        this.altDown.setValue(this.defaultAlt);
        this.shiftDown.setValue(this.defaultShift);
        this.G(false);
    }

    public void c(C02565_Xw.N03455_a n03455_a) {
        this.defaultKeycode = n03455_a;
    }

    public void a(C02565_Xw.N03455_a n03455_a, boolean bl, boolean bl2, boolean bl3) {
        this.defaultKeycode = n03455_a;
        this.defaultCtrl = bl;
        this.defaultAlt = bl2;
        this.defaultShift = bl3;
    }

    public boolean mn() {
        this.validate();
        return this.defaultKeycode != this.keyCode || this.defaultCtrl != this.ctrlDown.booleanValue() || this.defaultAlt != this.altDown.booleanValue() || this.defaultShift != this.shiftDown.booleanValue();
    }

    public void H(boolean bl) {
        this.ignoreOtherCategories = bl;
    }

    public boolean mo() {
        return this.ignoreOtherCategories;
    }

    public String getName() {
        this.validate();
        String string = "";
        if (this.ml()) {
            if (this.mi().booleanValue()) {
                string = string + "CTRL + ";
            } else if (this.mj().booleanValue()) {
                string = string + "ALT + ";
            } else if (this.mk().booleanValue()) {
                string = string + "SHIFT + ";
            }
        }
        string = this.createdName == null ? string + C05125_db.minecraft.getKeyName(C05125_db.jG.j(this.keyCode)) : string + this.createdName;
        return string;
    }

    private void validate() {
        if (this.keyCode == null) {
            this.keyCode = C02565_Xw.N03455_a.KEY_UNKNOWN;
        }
        if (C05125_db.jG.l(this.keyCode) || C05125_db.jG.m(this.keyCode) || C05125_db.jG.n(this.keyCode)) {
            this.ctrlDown.setValue(false);
            this.altDown.setValue(false);
            this.shiftDown.setValue(false);
        }
    }

    public C05295_gm mp() {
        C05295_gm c05295_gm = new C05295_gm(this.keyCode, this.ctrlDown.booleanValue(), this.altDown.booleanValue(), this.shiftDown.booleanValue());
        c05295_gm.defaultKeycode = this.defaultKeycode;
        c05295_gm.defaultCtrl = this.defaultCtrl;
        c05295_gm.defaultAlt = this.defaultAlt;
        c05295_gm.defaultShift = this.defaultShift;
        c05295_gm.allowExtra = this.allowExtra;
        c05295_gm.ignoreOtherCategories = this.ignoreOtherCategories;
        return c05295_gm;
    }

    public /* synthetic */ Object clone() {
        return this.mp();
    }

    public static enum N06661_a {
        HOLD(C01883_LC.cW("Hold")),
        TOGGLE(C01883_LC.cW("Toggle"));

        private final String niceName;

        private N06661_a(String string2) {
            this.niceName = string2;
        }

        public String getNiceName() {
            return this.niceName;
        }
    }
}

