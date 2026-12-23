/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03651_aal;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C06994_ba;

public class C03837_aeL
implements C03080_aHg {
    @C02746_aBQ
    private boolean enabled;
    @C02746_aBQ
    private String itemName;
    @C02746_aBQ
    private C02797_aCO itemGlintColor;
    @C02746_aBQ
    private String variant;
    @C02746_aBQ
    private int meta;
    private transient C02442_Vf baw;
    private transient String bax = "";
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;
    private transient boolean bay = false;

    public C03837_aeL() {
    }

    public C03837_aeL(C02444_Vh c02444_Vh) {
        this.enabled = true;
        this.itemGlintColor = new C02797_aCO(this.getEnchantGlint().getGlintColor().brd());
        this.w(c02444_Vh);
    }

    public C02442_Vf avS() {
        if (this.baw == null && !this.bay) {
            C02444_Vh c02444_Vh;
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                if (this.itemName == null) {
                    c02444_Vh = C02450_Vn.aLm;
                    this.bax = (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Failed to load item data", new Object[0]);
                } else {
                    c02444_Vh = C06937_aW.H(this.itemName.replace(" ", "_"), 0);
                    if (!c02444_Vh.isEmpty()) {
                        this.bax = c02444_Vh.aaG().replace("_", " ");
                    } else {
                        this.bay = true;
                    }
                }
            } else {
                c02444_Vh = C06937_aW.H(this.variant, this.meta);
                this.bax = c02444_Vh.aaG().replace("_", " ");
            }
            if (!c02444_Vh.isEmpty()) {
                this.baw = c02444_Vh.kC();
            } else {
                this.bay = true;
            }
        }
        return this.baw;
    }

    public void w(C02444_Vh c02444_Vh) {
        this.itemName = c02444_Vh.aaG().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        this.baw = c02444_Vh.kC();
        this.bax = this.itemName.replace("_", " ");
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            this.variant = C06994_ba.getOldName(this.itemName.toUpperCase(Locale.ROOT));
            if (this.variant == null) {
                this.variant = c02444_Vh.aaG();
            }
            this.meta = C06994_ba.getMetaNumber(this.itemName.toUpperCase(Locale.ROOT));
        } else {
            this.variant = c02444_Vh.aaG();
            this.meta = c02444_Vh.aaJ();
            this.itemName = C06994_ba.oldNameToNewName(this.variant, this.meta);
        }
    }

    public String aaG() {
        return this.itemName;
    }

    public C02797_aCO avT() {
        return this.itemGlintColor;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @Override
    public String apw() {
        return this.bax == null || this.bax.isEmpty() ? this.variant.replace("_", " ") : this.bax;
    }

    @Override
    public String aqJ() {
        return this.apw();
    }

    @Override
    public String getName() {
        return this.itemName;
    }

    @Override
    public void setName(String string) {
        this.itemName = string;
    }

    @Override
    public boolean aqK() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl) {
        this.subMenuOpen = bl;
    }

    @Override
    public boolean aqL() {
        return this.confirmingDeletion;
    }

    @Override
    public void eI(boolean bl) {
        this.confirmingDeletion = bl;
    }

    private C03651_aal getEnchantGlint() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint();
    }
}

