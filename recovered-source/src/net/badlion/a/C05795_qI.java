/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01599_Fk;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.jetbrains.annotations.NotNull;

public class C05795_qI
extends C06223_yM {
    public C05795_qI(C02804_aCV c02804_aCV, String string, String string2, String string3, String string4, @NotNull Runnable runnable, @NotNull Runnable runnable2) {
        this.aM(true);
        this.aO(false);
        this.aW(true);
        this.p((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("confirm-modal-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("confirm-modal-header")).d(new C06310_zu[]{new C01331_Ah(string).bT("confirm-modal-header-title"), new C01299_AB("confirm-modal").f(this.d(runnable))}), new C01599_Fk().bT("confirm-modal-stripe"), ((C06309_zt)new C06309_zt().bT("confirm-modal-middle")).d(new C06310_zu[]{new C01400_Bx(c02804_aCV).bM(true).bT("confirm-modal-middle-cosmetic"), new C01331_Ah(string2).bT("confirm-modal-middle-description")}), ((C06309_zt)new C06309_zt().bT("confirm-modal-bottom")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(string3).f(this.d(runnable))).bT("confirm-modal-button"), ((C01312_AO)new C01312_AO(string4).f(this.d(runnable2))).bT("confirm-modal-button confirm-modal-accept-button")})}));
        this.a(new C06234_yX(C06292_zc.CENTER, 200L));
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @NotNull
    private C01343_At.N02094_a d(@NotNull Runnable runnable) {
        return () -> {
            this.close(false);
            runnable.run();
        };
    }
}

