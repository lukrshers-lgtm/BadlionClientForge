/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05056_cL;
import net.badlion.clientcommon.util.C06955_ao;
import net.minecraft.util.IChatComponent;

public class C05055_cK {
    private static final Function<IChatComponent, C02555_Xm> is = new C05056_cL();

    public static C06955_ao<IChatComponent> eP() {
        return new C06955_ao<IChatComponent>(is);
    }
}

