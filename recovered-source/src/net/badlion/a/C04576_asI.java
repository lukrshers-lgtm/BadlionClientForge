/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.badlion.a.C02474_WK;
import net.badlion.a.C04578_asK;
import net.badlion.a.C04579_asL;
import net.badlion.a.C04580_asM;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C04576_asI {
    public C04576_asI bXw;
    public List<C04576_asI> subCategories;
    public String bXx;
    public MutableDouble volume = new MutableDouble(1.0);
    private String bXy;
    private String bXz;

    public C04576_asI(C04576_asI c04576_asI, List<C04576_asI> list, String string) {
        this.bXw = c04576_asI;
        this.subCategories = list;
        this.bXx = string;
    }

    public int bbh() {
        if (this.bXw != null) {
            return 1 + this.bXw.bbh();
        }
        return 1;
    }

    public C04576_asI bbi() {
        if (this.bXw == null) {
            return this;
        }
        return this.bXw.bbi();
    }

    public String bbj() {
        return this.p(true, true);
    }

    public String p(boolean bl, boolean bl2) {
        if (this.bXy != null) {
            return this.bXy;
        }
        C04580_asM c04580_asM = C04580_asM.OLD_NAME_TO_NEW_NAME.get(this.bXx.toLowerCase(Locale.ROOT));
        String string = this.bXx;
        if (c04580_asM != null && (c04580_asM.parentCategory.equals("") || this.bXw != null && this.bXw.bXx.equals(c04580_asM.parentCategory))) {
            string = c04580_asM.newName;
        }
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            if (bl2) {
                String[] stringArray;
                string = string.replace("_", " ");
                for (String string2 : stringArray = string.split(" ")) {
                    stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1)).append(" ");
                }
                return stringBuilder.toString();
            }
            return stringBuilder.append(Character.toUpperCase(string.charAt(0))).append(string.substring(1)).toString();
        }
        this.bXy = string;
        return this.bXy;
    }

    public String bbk() {
        Object object3;
        Object object2;
        if (this.bXz != null) {
            return this.bXz;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        C04576_asI c04576_asI = this;
        for (int i = 0; i < this.bbh(); ++i) {
            object2 = c04576_asI.bXx;
            if (object2 == null) continue;
            arrayList.add((String)object2);
            c04576_asI = c04576_asI.bXw;
        }
        Collections.reverse(arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        for (Object object3 : arrayList) {
            stringBuilder.append((String)object3).append(".");
        }
        stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        object2 = stringBuilder.toString();
        object3 = C04578_asK.FIXED_SOUND_MAPPING.get(object2);
        this.bXz = object3 == null ? object2 : ((C04578_asK)((Object)object3)).fixedResourceName;
        return this.bXz;
    }

    public String bbl() {
        return C04579_asL.getUniversalNameForSound(this.bbk());
    }

    public C02474_WK getResourceLocation() {
        String string = this.bbk().replace("none.", "");
        return C05125_db.jd.dY(string);
    }

    public boolean equals(Object object) {
        if (object instanceof C04576_asI) {
            return Objects.equals(this.bXx, ((C04576_asI)object).bXx);
        }
        return false;
    }

    public int hashCode() {
        return this.bXx.hashCode();
    }
}

