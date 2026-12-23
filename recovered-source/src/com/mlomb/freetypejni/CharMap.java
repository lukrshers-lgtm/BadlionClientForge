/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.Utils;

public class CharMap
extends Utils.Pointer {
    public CharMap(long l) {
        super(l);
    }

    public static int getCharmapIndex(CharMap charMap) {
        return FreeType.FT_Get_Charmap_Index(charMap.getPointer());
    }
}

