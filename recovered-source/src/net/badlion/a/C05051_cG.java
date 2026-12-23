/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.C05052_cH;
import net.minecraft.block.properties.IProperty;

public class C05051_cG {
    private static final Function<IProperty, Iterable<Comparable>> ik = new C05052_cH();

    public static List<Iterable<Comparable>> c(List<IProperty> list) {
        return Lists.transform(list, ik);
    }
}

