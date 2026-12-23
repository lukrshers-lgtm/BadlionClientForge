/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03705_abm;
import net.badlion.a.C03706_abn;
import net.badlion.a.C03707_abo;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C03850_aeY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05629_nB;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03704_abl
extends C02615_Yt {
    @C02746_aBQ
    private C02565_Xw.N03455_a openMenuKeybind = C02565_Xw.N03455_a.KEY_SEMICOLON;
    @C02746_aBQ
    private C02565_Xw.N03455_a secondaryIngameKeybind = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private C05295_gm openKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_SEMICOLON, false, false, false);
    @C02746_aBQ
    private C05295_gm secondaryKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_UNKNOWN, false, false, false);
    @C02746_aBQ
    private MutableBoolean allowShiftRightClick = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean enableChatCommand = new MutableBoolean(true);

    public C03704_abl() {
        super(C01883_LC.cW("Name History"), C01883_LC.cW("Check the name history of a player."), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(57, 80);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openMenuKeybind);
            this.secondaryKeybind.b(this.secondaryIngameKeybind);
            this.migratedKeys = true;
        }
        this.openKeybind.c(C02565_Xw.N03455_a.KEY_SEMICOLON);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Name History", new Object[0]), C01883_LC.b("Open Menu", new Object[0]), this.openKeybind, new C03705_abm(this)));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Name History", new Object[0]), C01883_LC.b("Secondary Key (HOLD)", new Object[0]), this.secondaryKeybind, null));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02665_Zq(C01883_LC.b("Open Menu", new Object[0]), this.openKeybind), new C02665_Zq(C01883_LC.b("Secondary Key (HOLD)", new Object[0]), this.secondaryKeybind), new C02657_Zi(C01883_LC.b("Hold hotkey + right click on player shows history", new Object[0]), this.allowShiftRightClick), new C02657_Zi(C01883_LC.b("Enable /namehistory chat command", new Object[0]), this.enableChatCommand));
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        super.init();
        C05125_db.minecraft.Vm().a(new C03850_aeY(this));
        this.registerEvent(C06391_a.CLICK_MOUSE);
    }

    @Override
    public void reset() {
        this.openKeybind.reset();
        this.secondaryKeybind.reset();
        this.allowShiftRightClick.setValue(false);
        this.enableChatCommand.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        boolean bl;
        C02367_UJ c02367_UJ;
        C02566_Xx c02566_Xx;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05169_eS && this.allowShiftRightClick.booleanValue() && ((C05169_eS)event).kI() == 1 && !C05125_db.getInstance().fD().isOpen() && (c02566_Xx = C05125_db.minecraft.UV()) != null && (c02367_UJ = c02566_Xx.ajW()) != null && c02367_UJ.WD() && !c02367_UJ.lb() && (bl = C05125_db.minecraft.isKeyDown(C05125_db.jG.j(this.secondaryKeybind.mh()))) && this.secondaryKeybind.matches()) {
            String string = c02367_UJ.WM().toString().replace("-", "");
            C05125_db.jp.l(new C03706_abn(this, string));
        }
    }

    private void aqR() {
        C06223_yM c06223_yM;
        if (!C05125_db.getInstance().fD().isOpen() && (c06223_yM = C05125_db.getInstance().fI().f(new C05629_nB(null))) != null) {
            c06223_yM.focus();
        }
    }

    public void a(ArrayList<C03849_aeX> arrayList, String string) {
        C05125_db.minecraft.q(new C03707_abo(this, string, arrayList));
    }

    public MutableBoolean aqS() {
        return this.enableChatCommand;
    }

    static /* synthetic */ void a(C03704_abl c03704_abl) {
        c03704_abl.aqR();
    }
}

