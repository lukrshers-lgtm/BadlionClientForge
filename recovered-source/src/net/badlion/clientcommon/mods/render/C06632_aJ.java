/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02177_Qf;
import net.badlion.a.C02396_Um;
import net.badlion.clientcommon.mods.render.C06624_aB;
import org.jetbrains.annotations.Nullable;

class C06632_aJ
implements C02396_Um<Integer> {
    final /* synthetic */ AtomicReference aJN;
    final /* synthetic */ C06624_aB cbz;

    C06632_aJ(C06624_aB c06624_aB, AtomicReference atomicReference) {
        this.cbz = c06624_aB;
        this.aJN = atomicReference;
    }

    public String i(@Nullable Integer n) {
        ((C02177_Qf)((C02107_PO)this.aJN.get()).B(1)).setColor(n);
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        return "Red: " + n2 + " Green: " + n3 + " Blue: " + n4;
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

