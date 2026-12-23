/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05220_fQ;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04660_atn
extends C06681_bF {
    private transient boolean bYV;
    private transient int bYW = 0;
    private transient boolean bYX;
    @C02746_aBQ
    private N05933_a toggleSneakRenderMode = N05933_a.CLASSIC;
    @C02746_aBQ
    private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
    @C02746_aBQ
    private final C02565_Xw.N03455_a toggleSneakKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm toggleKeybind = new C05295_gm();
    @C02746_aBQ
    private String sneakingText = "Sneaking";
    @C02746_aBQ
    private boolean warned;
    @C02746_aBQ
    private final C06966_az inventorySneak = new C06966_az(false);
    @C02746_aBQ
    private final MutableBoolean indicator = new MutableBoolean(true);
    private final transient C05298_gp bYY = new C05298_gp("ToggleSneak");

    public C04660_atn() {
        super(C01883_LC.cW("ToggleSneak"), C01883_LC.cW("Toggle your sneak key"), false, C02618_Yw.PVP);
        this.setShowInModslist(false);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleSneakKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("ToggleSneak", new Object[0]), C01883_LC.b("Toggle Sneak Key", new Object[0]), this.toggleKeybind, null));
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.KEY_PRESS);
        this.registerEvent(C06391_a.SNEAK_EVENT);
        super.init();
    }

    @Override
    protected boolean bcm() {
        return true;
    }

    @Override
    public void reset() {
        for (N05933_a n05933_a : N05933_a.values()) {
            n05933_a.reset();
        }
        this.toggleSneakRenderMode = N05933_a.CLASSIC;
        this.toggleKeybind.reset();
        this.sneakingText = C01883_LC.cW("Sneaking");
        this.warned = false;
        this.inventorySneak.setValue(false);
        this.indicator.setValue(true);
        this.useSeparateToggleButtons.setValue(false);
        super.reset();
        this.bfA();
    }

    @Override
    public C05203_f aDT() {
        if (this.ccU == C05284_gb.TEXT) {
            return super.aDT();
        }
        return this.toggleSneakRenderMode.defaultBox;
    }

    @Override
    public boolean isEnabled() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getToggleSprint().isEnabled() && super.isEnabled();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        if (!this.isEnabled()) {
            this.bYV = false;
            super.onEvent(event);
            return;
        }
        if (event instanceof C05245_fp) {
            object = (C05245_fp)event;
            C02468_WE c02468_WE = C05125_db.minecraft.getGameSettings().agM();
            if (C05125_db.minecraft.UT() == null && !C05125_db.minecraft.UQ().XQ()) {
                if (((C05245_fp)object).isPressed()) {
                    if (((C05245_fp)object).kO() == c02468_WE.getKeyCode() && !C05125_db.minecraft.UQ().YT()) {
                        this.bYX = true;
                        this.bYW = 0;
                        if (!this.useSeparateToggleButtons.booleanValue()) {
                            this.bYV = !this.bYV;
                        }
                    } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(((C05245_fp)object).kO())) {
                        boolean bl = this.bYV = !this.bYV;
                        if (!this.bYV) {
                            c02468_WE.setPressed(false);
                        }
                    }
                } else if (((C05245_fp)object).kO() == c02468_WE.getKeyCode()) {
                    this.bYX = false;
                    if (this.bcp()) {
                        ((C05245_fp)object).setPressed(true);
                        ((Event)object).setCancelled(true);
                    }
                }
            }
        }
        if (event instanceof C05246_fq) {
            object = C05125_db.minecraft.getGameSettings().agM();
            if (this.bYX && C05125_db.minecraft.UT() == null) {
                this.bYW = Math.min(20, ++this.bYW);
            } else if (!this.bcs()) {
                this.bYW = 0;
            }
            if (this.bcs()) {
                if (this.bYX) {
                    this.bYV = false;
                }
                if (this.bcs() && !C05125_db.minecraft.UQ().lL()) {
                    this.bYW = 0;
                }
            }
            if (this.bcp() && this.bco()) {
                object.setPressed(true);
            }
            if (C05125_db.minecraft.UQ().YT() && this.bYV && C05125_db.minecraft.UQ().lL()) {
                object.setPressed(false);
                this.bYV = false;
            }
        }
        if (event instanceof C05220_fQ) {
            object = (C05220_fQ)event;
            if (this.bcp() && this.bco()) {
                ((C05220_fQ)object).E(true);
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean apI() {
        return this.indicator.isTrue();
    }

    public String bcn() {
        return this.kq(this.sneakingText);
    }

    private String kq(String string) {
        String string2 = C01883_LC.translate(string, new Object[0]);
        if (this.bcq()) {
            return C01883_LC.b("[{0} (Toggled)]", string2);
        }
        if (this.bcp()) {
            return C01883_LC.b("[{0} (Toggled)]", string2);
        }
        if (this.bcs() && C05125_db.minecraft.UQ().lL()) {
            return C01883_LC.b("[{0} (Key Held)]", string2);
        }
        return null;
    }

    private boolean bco() {
        return C05125_db.minecraft.UT() == null || this.bcr();
    }

    public boolean bcp() {
        return this.bYV;
    }

    private boolean bcq() {
        return C05125_db.getInstance().fD().isOpen() || this.ccO;
    }

    private boolean bcr() {
        return this.inventorySneak.booleanValue();
    }

    public boolean bcs() {
        return this.bYW >= 10;
    }

    public String bct() {
        return this.sneakingText;
    }

    public void kr(String string) {
        this.sneakingText = string;
    }

    public C05295_gm getToggleKeybind() {
        return this.toggleKeybind;
    }

    public C06966_az bcu() {
        return this.inventorySneak;
    }

    public boolean bcv() {
        return this.warned;
    }

    public void gh(boolean bl) {
        this.warned = bl;
    }

    public MutableBoolean bcw() {
        return this.indicator;
    }

    public void ks(String string) {
        float f2;
        float f3;
        if (this.sneakingText.equals(string)) {
            return;
        }
        this.ccO = true;
        String string2 = this.bYY.getPrefix();
        String string3 = this.textModeSettings.jO().getValue().formatString(string2, this.bcn());
        String string4 = this.textModeSettings.jO().getValue().formatString(string2, this.kq(string));
        if (this.graphicModeSettings.iG().isTrue()) {
            f3 = C05125_db.badlionFontRenderer.a(string3, 10.0f, C07056_h.N08647_a.TITLE);
            f2 = C05125_db.badlionFontRenderer.a(string4, 10.0f, C07056_h.N08647_a.TITLE);
        } else {
            f3 = C05125_db.minecraft.UP().cq(string3);
            f2 = C05125_db.minecraft.UP().cq(string4);
        }
        this.ccO = false;
        double d2 = f2 - f3;
        d2 *= 2.0;
        if (this.box instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.box);
        }
        this.box.setSize((int)Math.round((double)this.box.getWidth() + d2), this.box.getHeight());
        this.toggleSneakRenderMode.defaultBox.setSize(Math.round(f2 * 2.0f), this.toggleSneakRenderMode.defaultBox.getHeight());
        this.sneakingText = string;
    }

    public static enum N05933_a {
        CLASSIC(215, 17),
        ICONS(92, 74);

        private final int width;
        private final int height;
        public final C05203_f defaultBox;

        private N05933_a(int n2, int n3) {
            this.width = n2;
            this.height = n3;
            this.defaultBox = new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, n2, n3, 1920, 1080);
        }

        public void reset() {
            this.defaultBox.setSize(this.width, this.height);
        }
    }
}

