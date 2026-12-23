/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

public class C02390_Ug
extends C02391_Uh {
    public static final C02391_Uh aKN = new C02390_Ug(Collections.singletonList("optifine/lang/"));

    public C02390_Ug(List<String> list) {
        super(list);
    }

    @Override
    @Nullable
    protected InputStream j(String string, String string2) {
        C02474_WK c02474_WK = C05125_db.jd.dY(string + (string.charAt(string.length() - 1) == '/' ? "" : "/") + string2);
        C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
        return c02473_WJ != null ? c02473_WJ.getInputStream() : null;
    }
}

