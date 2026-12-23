/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03199_aJt;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;

public enum C03198_aJs {
    NORMAL(C01883_LC.cW("Normal"), C05272_gP.wZ, Arrays.asList(C03199_aJt.SURVIVAL, C03199_aJt.CREATIVE)),
    HARD(C01883_LC.cW("Hard"), C05272_gP.xa, Arrays.asList(C03199_aJt.SURVIVAL, C03199_aJt.CREATIVE, C03199_aJt.HARDCORE)),
    PEACEFUL(C01883_LC.cW("Peaceful"), C05272_gP.wX, Arrays.asList(C03199_aJt.SURVIVAL, C03199_aJt.CREATIVE)),
    EASY(C01883_LC.cW("Easy"), C05272_gP.wY, Arrays.asList(C03199_aJt.SURVIVAL, C03199_aJt.CREATIVE));

    private final String name;
    private final List<C03199_aJt> allowedFormats;
    private final C05270_gN iconLocation;

    private C03198_aJs(String string2, C05270_gN c05270_gN, List<C03199_aJt> list) {
        this.name = string2;
        this.iconLocation = c05270_gN;
        this.allowedFormats = list;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public static List<C03198_aJs> getAllowedDifficulties(C03199_aJt c03199_aJt) {
        ArrayList<C03198_aJs> arrayList = new ArrayList<C03198_aJs>();
        for (C03198_aJs c03198_aJs : C03198_aJs.values()) {
            if (!c03198_aJs.allowedFormats.contains((Object)c03199_aJt)) continue;
            arrayList.add(c03198_aJs);
        }
        return arrayList;
    }

    public C05270_gN getIconLocation() {
        return this.iconLocation;
    }
}

