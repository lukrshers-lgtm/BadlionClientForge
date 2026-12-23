/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07064_p;

public class C04468_aqG {
    private final transient C07064_p bOU = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
    private final transient C07064_p bOV = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
    private transient boolean bOW = false;
    @C02746_aBQ
    private final List<String> itemNbts = new ArrayList<String>();
    private transient List<C02444_Vh> bOX = null;
    @C02746_aBQ
    private int menuIndex;
    @C02746_aBQ
    private boolean isEnderChestPage;
    @C02746_aBQ
    private boolean itemsKnown = false;
    @C02746_aBQ
    private String name = "";
    private transient boolean bOY = false;
    private transient String bOZ = "";
    private boolean bPa = false;
    public boolean bPb = false;

    public C04468_aqG(int n, boolean bl) {
        this.menuIndex = n;
        this.isEnderChestPage = bl;
    }

    public C04468_aqG() {
    }

    public List<C02444_Vh> aWI() {
        if (this.bOX == null) {
            this.bOX = new ArrayList<C02444_Vh>();
            for (String string : this.itemNbts) {
                if (string == null) {
                    this.bOX.add(C05125_db.minecraft.UX().aaE());
                    continue;
                }
                this.bOX.add(C05125_db.minecraft.UX().dQ(string));
            }
        }
        return this.bOX;
    }

    public void aWJ() {
        if (!this.bPa || this.bOX == null) {
            return;
        }
        this.bPa = false;
        this.itemNbts.clear();
        for (C02444_Vh c02444_Vh : this.bOX) {
            if (c02444_Vh.isEmpty()) {
                this.itemNbts.add(null);
                continue;
            }
            this.itemNbts.add(c02444_Vh.aaQ().toString());
        }
    }

    public boolean jt(String string) {
        if (string == null) {
            return false;
        }
        string = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (!this.isEnderChestPage && string.contains(" Backpack ") && string.endsWith("(Slot #" + this.menuIndex + ")")) {
            return true;
        }
        return this.isEnderChestPage && string.startsWith("Ender Chest (" + this.menuIndex + "/");
    }

    public boolean aWK() {
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (!this.jt(c02437_Va.ZR())) {
            return false;
        }
        this.name = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        this.itemsKnown = true;
        if (this.bOX == null) {
            this.bOX = new ArrayList<C02444_Vh>();
        } else {
            this.bOX.clear();
        }
        for (int i = 9; i < c02437_Va.ZS(); ++i) {
            C02444_Vh c02444_Vh = c02437_Va.cJ(i);
            if (this.bOX.size() <= i - 9) {
                this.bOX.add(c02444_Vh);
                continue;
            }
            this.bOX.set(i - 9, c02444_Vh);
        }
        this.bOZ = "";
        this.bPa = true;
        return true;
    }

    public List<C02448_Vl> aWL() {
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (!this.jt(c02437_Va.ZR())) {
            return new ArrayList<C02448_Vl>();
        }
        ArrayList<C02448_Vl> arrayList = new ArrayList<C02448_Vl>();
        for (int i = 9; i < c02437_Va.ZS(); ++i) {
            C02448_Vl c02448_Vl = c02437_Va.cK(i);
            arrayList.add(c02448_Vl);
        }
        return arrayList;
    }

    public boolean ju(String string) {
        if ((string = string.toLowerCase(Locale.ROOT)).equals(this.bOZ)) {
            return this.bOY;
        }
        this.bOZ = string;
        this.bOY = false;
        for (C02444_Vh c02444_Vh : this.aWI()) {
            if (c02444_Vh.isEmpty() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).toLowerCase(Locale.ROOT).contains(string)) continue;
            this.bOY = true;
        }
        return this.bOY;
    }

    public void av(List<C02444_Vh> list) {
        if (this.bOX == null) {
            this.bOX = new ArrayList<C02444_Vh>();
        } else {
            this.bOX.clear();
        }
        this.bOX.addAll(list);
        while (this.bOX.size() % 9 != 0) {
            this.bOX.add(C05125_db.minecraft.UX().aaE());
        }
    }

    public C07064_p aWM() {
        return this.bOU;
    }

    public C07064_p aWN() {
        return this.bOV;
    }

    public boolean aWO() {
        return this.isEnderChestPage;
    }

    public int aWP() {
        return this.menuIndex;
    }

    public void gb(boolean bl) {
        this.bOW = bl;
    }

    public boolean aWQ() {
        return this.bOW;
    }

    public boolean aWR() {
        return this.itemsKnown;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }
}

