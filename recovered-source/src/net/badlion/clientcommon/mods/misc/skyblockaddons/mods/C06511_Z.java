/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03686_abT;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C06511_Z
extends C04084_aiu {
    @C02746_aBQ
    public final MutableBoolean showLobbyDayUnder30 = new MutableBoolean(true);
    private final transient MutableInt bIX = new MutableInt(-1);

    public C06511_Z() {
        super("LobbyDay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0234f, 0.5f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    protected void eF(boolean bl) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        Pair<Double, C02555_Xm> pair = C06511_Z.aUz();
        if (pair.getA() > 30.0 && this.showLobbyDayUnder30.isTrue() && !bl) {
            return;
        }
        boolean bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
        this.fd(bl2);
        this.a(this.bIX, pair.getB());
        this.fe(bl2);
        super.eF(bl);
    }

    @NotNull
    public static Pair<Double, C02555_Xm> aUz() {
        long l = C03686_abT.asj();
        double d2 = (double)l / 20.0 / 60.0 / 20.0;
        String string = String.valueOf(C06431_C.e(d2, 2));
        return Pair.of(d2, C06942_ab.a(C06942_ab.a("Day", C02489_WZ.GOLD), C06942_ab.a("> ", C02489_WZ.GRAY), C06942_ab.a(string, C02489_WZ.WHITE)));
    }

    @Override
    public void reset() {
        this.showLobbyDayUnder30.setValue(true);
        super.reset();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Current Lobby Day", new Object[0]);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableLobbyDay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableLobbyDay.setValue(false);
        super.setDisabled();
    }
}

