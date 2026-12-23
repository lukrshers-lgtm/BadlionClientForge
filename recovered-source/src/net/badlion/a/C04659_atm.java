/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02467_WD;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05247_fr;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C04659_atm
extends C02615_Yt {
    private static final int bYS = 171;
    private static long bYT;
    private transient boolean bYU = false;
    private transient C02565_Xw.N03455_a alF = null;

    public C04659_atm() {
        super("afk", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.MOUSE_EVENT);
        this.registerEvent(C06391_a.KEY_PRESS);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (c05102_dE.ic().isFalse() || !C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            bYT = System.currentTimeMillis();
            return;
        }
        double d2 = c05102_dE.ie().doubleValue() * 60.0 * 1000.0;
        if (event instanceof C05223_fT && this.gameInstance.kA() != null && (double)(System.currentTimeMillis() - bYT) >= d2 && !this.bYU) {
            this.bYU = true;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            object = C04659_atm.bcj();
            if (object == null) {
                return;
            }
            c02374_UQ.a((Emote)object, null);
            C05186_ej.d(171, false);
        }
        boolean bl = C05125_db.jG.k(this.alF);
        if (event instanceof C05247_fr || event instanceof C05245_fp || bl || C05125_db.minecraft.getGameSettings().agS().ahX() || C05125_db.minecraft.getGameSettings().agI().ahX()) {
            if (event instanceof C05245_fp) {
                object = (C05245_fp)event;
                C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(((C05245_fp)object).kO());
                if (((C05245_fp)object).isPressed() && this.alF == null) {
                    this.alF = n03455_a;
                } else if (!((C05245_fp)object).isPressed() && this.alF != null && this.alF == n03455_a || !bl) {
                    this.alF = null;
                }
            }
            bYT = System.currentTimeMillis();
            if (this.bYU && this.bcl()) {
                this.bYU = false;
                object = C05125_db.minecraft.UQ();
                if (object == null) {
                    return;
                }
                object.Zg();
            }
        }
    }

    private static Emote bcj() {
        return C05125_db.getInstance().fk().Z(171);
    }

    public boolean bck() {
        return this.bYU;
    }

    private boolean bcl() {
        C02467_WD c02467_WD = C05125_db.minecraft.getGameSettings();
        return c02467_WD.agH().ahX() || c02467_WD.agJ().ahX() || c02467_WD.agI().ahX() || c02467_WD.agK().ahX() || c02467_WD.agL().ahX() || c02467_WD.agM().ahX() || c02467_WD.agN().ahX() || c02467_WD.agS().ahX() || c02467_WD.agQ().ahX();
    }
}

