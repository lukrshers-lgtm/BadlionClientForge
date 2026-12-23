/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05111_dN;
import net.badlion.a.C05116_dS;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02744_aBO
public class C05110_dM
implements C05294_gl {
    private C02565_Xw.N03455_a openKey = C02565_Xw.N03455_a.KEY_G;
    private boolean migratedKeys = false;
    private C05295_gm openKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_G, false, false, false);
    private MutableDouble backgroundOpacity = new MutableDouble(0.6);
    private MutableDouble settingsBackgroundOpacity = new MutableDouble(0.6);
    private C05116_dS notificationPosition = C05116_dS.BOTTOM_RIGHT;
    private C06966_az showServerToFriends = new C06966_az(false);
    private C06966_az notifyFriendStatus = new C06966_az(false);
    private C06966_az notifyFavOnly = new C06966_az(false);
    private C06966_az showLastOnline = new C06966_az(true);

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openKey);
            this.migratedKeys = true;
        }
        this.openKeybind.c(C02565_Xw.N03455_a.KEY_G);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Friends", new Object[0]), C01883_LC.b("Toggle Friends Menu", new Object[0]), this.openKeybind, new C05111_dN(this)));
    }

    public C05295_gm iZ() {
        return this.openKeybind;
    }

    @Deprecated
    public MutableDouble ja() {
        return this.backgroundOpacity;
    }

    @Deprecated
    public MutableDouble jb() {
        return this.settingsBackgroundOpacity;
    }

    public C05116_dS hF() {
        return this.notificationPosition;
    }

    public C06966_az jc() {
        return this.showServerToFriends;
    }

    public C06966_az jd() {
        return this.notifyFriendStatus;
    }

    public C06966_az je() {
        return this.notifyFavOnly;
    }

    public void a(C05116_dS c05116_dS) {
        this.notificationPosition = c05116_dS;
    }

    public C06966_az jf() {
        return this.showLastOnline;
    }
}

