/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02471_WH;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.mods.render.C06635_aM;
import net.badlion.clientcommon.mods.render.C06636_aN;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C06634_aL
extends C02615_Yt {
    private static C02471_WH cbA;
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final C05295_gm toggleKeybinding = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    private final MutableDouble brightness = new MutableDouble(100.0);
    @C02746_aBQ
    private boolean toggled;
    private transient C02474_WK cbB;

    public C06634_aL() {
        super(C01883_LC.cW("Fullbright"), C01883_LC.cW("Make game brighter by raising gamma value"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(71, 81);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931780-Fullbright-Mod");
        this.names.add("Light");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        if (cbA == null) {
            cbA = C05125_db.minecraft.UN().aS(16, 16);
        }
        this.bey();
        this.cbB = C05125_db.minecraft.UN().a("fullbrightLightMap", cbA);
        this.offsetX = 1;
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Toggle Key", new Object[0]), this.toggleKeybinding), new C02661_Zm(C01883_LC.b("Brightness", new Object[0]), new C06635_aM(this), this.brightness.floatValue(), 50.0f, 100.0f, 1.0f).ff("brightness")});
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Fullbright", new Object[0]), C01883_LC.b("Toggle", new Object[0]), this.toggleKeybinding, new C06636_aN(this)));
    }

    @Override
    public void reset() {
        this.toggleKeybinding.reset();
        this.brightness.setValue(100.0);
        super.reset();
        this.toggled = this.isEnabled();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.toggled = bl;
    }

    @C02746_aBQ
    public C02474_WK getFullbrightLightmapTexture() {
        return this.cbB;
    }

    @C02746_aBQ
    public boolean useFullbright() {
        return this.isEnabled() && this.toggled;
    }

    private void bey() {
        double d2 = this.brightness.doubleValue() / 100.0;
        Color color = Color.WHITE;
        color = new Color(Math.max((int)((double)color.getRed() * d2), 0), Math.max((int)((double)color.getGreen() * d2), 0), Math.max((int)((double)color.getBlue() * d2), 0), color.getAlpha());
        BufferedImage bufferedImage = new BufferedImage(16, 16, 1);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(0, 0, 16, 16);
        GradientPaint gradientPaint = new GradientPaint(0.0f, 0.0f, color, 16.0f, 16.0f, Color.WHITE);
        graphics2D.setPaint(gradientPaint);
        graphics2D.fillRect(0, 0, 13, 15);
        graphics2D.setPaint(Color.WHITE);
        graphics2D.fillRect(11, 12, 5, 5);
        int[] nArray = cbA.aip();
        System.arraycopy(C06407_o.getPixelData(bufferedImage), 0, nArray, 0, 256);
        cbA.aiq();
    }

    static /* synthetic */ MutableDouble a(C06634_aL c06634_aL) {
        return c06634_aL.brightness;
    }

    static /* synthetic */ void b(C06634_aL c06634_aL) {
        c06634_aL.bey();
    }

    static /* synthetic */ boolean c(C06634_aL c06634_aL) {
        return c06634_aL.toggled;
    }

    static /* synthetic */ boolean a(C06634_aL c06634_aL, boolean bl) {
        c06634_aL.toggled = bl;
        return c06634_aL.toggled;
    }
}

