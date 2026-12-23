/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Set;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04366_aoK;
import net.badlion.a.C04574_asG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05652_nY;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import org.jetbrains.annotations.NotNull;

public class C04364_aoI {
    @NotNull
    private final C02444_Vh itemStack;
    private String bEv;
    private final C04574_asG itemRarity;
    private final int bEw;
    private String internalName;
    private final JsonObject recipe;
    private final String crafttext;
    private Set<C04366_aoK> bEx;

    public C04364_aoI(@NotNull C02444_Vh c02444_Vh, C04574_asG c04574_asG, int n, String string, JsonObject jsonObject, String string2) {
        this.itemStack = c02444_Vh;
        this.itemRarity = c04574_asG;
        this.bEw = n;
        this.internalName = string;
        this.recipe = jsonObject;
        this.crafttext = string2;
    }

    public JsonObject aRV() {
        return this.recipe;
    }

    public String getInternalName() {
        return this.internalName;
    }

    public void iv(String string) {
        this.internalName = string;
    }

    public void iw(String string) {
        this.bEv = string;
    }

    @NotNull
    public C02444_Vh BB() {
        return this.itemStack;
    }

    public C04574_asG getItemRarity() {
        return this.itemRarity;
    }

    public String aSe() {
        return this.bEv;
    }

    public Set<C04366_aoK> aSf() {
        Set<C04366_aoK> set = this.bEx;
        if (set == null) {
            this.bEx = C04366_aoK.fromMask(this.bEw);
            return this.bEx;
        }
        return set;
    }

    public String aSd() {
        return this.crafttext;
    }

    public String aSg() {
        if (this.itemStack.isEmpty() || this.itemStack.getDisplayName() == null) {
            return "";
        }
        return C02489_WZ.getTextWithoutFormattingCodes(this.itemStack.getDisplayName()).replaceAll("[^a-zA-Z0-9\\- ']", "").trim();
    }

    public String ix(String string) {
        String string2;
        String string3;
        String string4 = null;
        C02444_Vh c02444_Vh = this.itemStack;
        if (!c02444_Vh.isEmpty() && c02444_Vh.aaH() && !(string3 = C02489_WZ.getTextWithoutFormattingCodes(string2 = c02444_Vh.getDisplayName())).equals("Enchanted Book")) {
            string4 = string2;
            if (string3.startsWith("[Lvl ")) {
                string4 = string4.substring(string4.indexOf("]") + 1);
            }
        }
        if (string4 == null) {
            string4 = string;
        }
        return string4.trim();
    }

    public double aSh() {
        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(this.internalName);
        if (n07862_a == null) {
            return 0.0;
        }
        return n07862_a.average;
    }

    public double c(C05652_nY c05652_nY) {
        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(this.internalName);
        if (n07862_a == null) {
            return 0.0;
        }
        switch (c05652_nY) {
            case AVG_AH: {
                return n07862_a.average;
            }
            case AVG_BIN: {
                return n07862_a.lowestBinAverage;
            }
            case BAZAAR_SELL: {
                return n07862_a.bazaar ? n07862_a.lowestBin : 0.0;
            }
            case BAZAAR_BUY: {
                return n07862_a.bazaar ? n07862_a.average : 0.0;
            }
        }
        return 0.0;
    }

    public void aSi() {
        if (this.itemStack.isEmpty()) {
            return;
        }
        C05125_db.getInstance().fI().c(new C05651_nX(this), true);
    }
}

