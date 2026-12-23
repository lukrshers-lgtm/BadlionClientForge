/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04681_auH;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C07023_cC;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C04696_auW
extends C06681_bF
implements C03080_aHg {
    @C02746_aBQ
    private final MutableBoolean overrideGraphicsSettings = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean hideWhenNoItems = new MutableBoolean(false);
    @C02746_aBQ
    private String itemName;
    @C02746_aBQ
    private boolean block;
    @C02746_aBQ
    private String itemDisplayName;
    @C02746_aBQ
    private int meta = 0;
    @C02746_aBQ
    private int id;
    @C02746_aBQ
    private String nbt;
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient C05203_f cfx = new C04991_b(C05521_l.BOTTOM_CENTER, 0.5f, 0.5f, 18.0f, 28.0f, 1920, 1080);
    private transient C02444_Vh item;

    public C04696_auW() {
        super(C01883_LC.cW("ShowItem"), C01883_LC.cW("Display number of items in your inventory"), true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.cdc = true;
    }

    C04696_auW(C02444_Vh c02444_Vh) {
        super(C01883_LC.cW("ShowItem"), C01883_LC.cW("Display number of items in your inventory"), true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.cdc = true;
        this.itemName = c02444_Vh.aaG().replace("minecraft:", "");
        this.block = C06937_aW.mv(this.itemName);
        this.itemDisplayName = c02444_Vh.getDisplayName();
        this.meta = c02444_Vh.aaJ();
        this.nbt = c02444_Vh.aaQ().toString();
        this.id = ((C04681_auH)this.getParentMod()).childCounter++;
    }

    @Override
    protected void eF(boolean bl) {
        int n;
        this.graphicModeSettings.ji().awr();
        this.graphicModeSettings.jg().awr();
        C05112_dO c05112_dO = this.overrideGraphicsSettings.booleanValue() ? this.graphicModeSettings : ((C04681_auH)this.getParentMod()).getGraphicModeSettings();
        int n2 = n = C05125_db.getInstance().fD().isOpen() ? 64 : this.getRemaining();
        if (this.mz() != null && (this.hideWhenNoItems.isFalse() || n > 0)) {
            this.aDZ();
            this.aUG.c(0.0f, 0.0f, this.bfy(), this.bfz(), c05112_dO.jg());
            this.a(0, 8, c05112_dO.iG().booleanValue(), c05112_dO.jp().booleanValue(), new C07042_cq(this.renderStringId, String.valueOf(n), 0.5f, (C02797_aCO)c05112_dO.ji()));
            this.e(this.BB(), 1, 1);
            this.aEa();
        }
    }

    private int getRemaining() {
        List<C02444_Vh> list = C05125_db.minecraft.UQ().YN().getContents();
        int n = 0;
        for (C02444_Vh c02444_Vh : list) {
            if (c02444_Vh.isEmpty() || !this.BB().l(c02444_Vh)) continue;
            n += c02444_Vh.getStackSize();
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().abm();
        if (!c02444_Vh.isEmpty() && this.BB().l(c02444_Vh)) {
            n += c02444_Vh.getStackSize();
        }
        return n;
    }

    @NotNull
    public C02444_Vh BB() {
        C02444_Vh c02444_Vh;
        if (this.item != null) {
            return this.item;
        }
        if (this.nbt != null) {
            String string = this.kR(this.nbt);
            c02444_Vh = C05125_db.minecraft.UX().dQ(string);
        } else {
            c02444_Vh = C06937_aW.H(this.itemName, this.meta);
        }
        if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null || c02444_Vh.kC().getItem() == null) {
            C02444_Vh c02444_Vh2 = c02444_Vh = this.block ? C05125_db.minecraft.UX().b(C02382_UY.STONE) : C05125_db.minecraft.UX().b(C02449_Vm.STICK);
        }
        if (C05125_db.getInstance().fr().is1_12AndUp() && this.itemName.equals("potion")) {
            c02444_Vh.cP(0);
        }
        this.item = c02444_Vh;
        return c02444_Vh;
    }

    public void x(@NotNull C02444_Vh c02444_Vh) {
        this.itemName = c02444_Vh.aaG().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        this.nbt = c02444_Vh.aaQ().toString();
        this.item = null;
        this.bfE();
    }

    private String kR(String string) {
        String string2;
        int n;
        C07023_cC c07023_cC;
        String[] stringArray;
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (!c02749_aBT.is1_14AndUp()) {
            String[] stringArray2;
            String string3;
            C07023_cC c07023_cC2;
            if (string.contains("wool") && !string.contains("minecraft:wool") && (c07023_cC2 = C07023_cC.getColorByPost114Name(string3 = (stringArray2 = string.split("\""))[1].replace("minecraft:", ""))) != null) {
                int n2 = c07023_cC2.getPre114Damage();
                string = string.replace(string3, "wool");
                string = string.replace("}", ",Damage:" + n2 + "s}");
            }
        } else if (string.contains("minecraft:wool") && (stringArray = string.split(",")).length == 3 && (c07023_cC = C07023_cC.getColorByDamageInt(n = Integer.parseInt(string2 = stringArray[2].replace("Damage:", "").replace("s}", "")))) != null) {
            string = string.replace("wool", c07023_cC.getPost114Name());
        }
        return string;
    }

    public String aaG() {
        return this.itemName;
    }

    public int biL() {
        return this.meta;
    }

    public void hl(int n) {
        this.meta = n;
    }

    public boolean isBlock() {
        return this.block;
    }

    public void gG(boolean bl) {
        this.block = bl;
    }

    public MutableBoolean biM() {
        return this.overrideGraphicsSettings;
    }

    public MutableBoolean biN() {
        return this.hideWhenNoItems;
    }

    public int getID() {
        return this.id;
    }

    public void kS(String string) {
        this.name = string;
    }

    @Override
    public C05203_f aDT() {
        return this.cfx;
    }

    @Override
    public String getName() {
        return "ShowItem-" + this.itemName + "-" + this.id;
    }

    @Override
    public boolean apI() {
        return !(this.box instanceof C05362_i);
    }

    @Override
    public String getDisplayName() {
        return this.itemDisplayName;
    }

    @Override
    public void setName(String string) {
        this.itemDisplayName = string;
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

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.getParentMod().isEnabled();
    }

    @Override
    public String apw() {
        return this.itemDisplayName;
    }

    @Override
    public String aqJ() {
        return this.itemDisplayName;
    }

    @Override
    public boolean isForceEnabled() {
        return false;
    }

    public boolean biO() {
        return this.getRemaining() > 0;
    }

    @Override
    public C02797_aCO bfB() {
        return ((C04681_auH)this.getParentMod()).getGraphicModeSettings().jh();
    }

    @Override
    public int jt() {
        return ((C04681_auH)this.getParentMod()).getGraphicModeSettings().jt();
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getItemCounter();
    }
}

