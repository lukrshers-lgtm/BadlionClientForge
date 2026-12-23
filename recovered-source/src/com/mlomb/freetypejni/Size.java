/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.SizeMetrics;
import com.mlomb.freetypejni.Utils;

public class Size
extends Utils.Pointer {
    public Size(long l) {
        super(l);
    }

    public SizeMetrics getMetrics() {
        long l = FreeType.FT_Size_Get_metrics(this.pointer);
        if (l <= 0L) {
            return null;
        }
        return new SizeMetrics(l);
    }
}

