/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02119_Pa;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02677_aAA;
import net.badlion.a.C02725_aAw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03680_abN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05244_fo;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07002_bi;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@C02744_aBO
public class C03679_abM
extends C02615_Yt {
    private final MutableBoolean transparentPixels = new MutableBoolean(true);
    private final MutableBoolean showOthers = new MutableBoolean(true);
    private final MutableFloat renderDistance = new MutableFloat(4.0f);
    private final MutableBoolean showHead = new MutableBoolean(true);
    private final MutableBoolean showBody = new MutableBoolean(true);
    private final MutableBoolean showLeftArm = new MutableBoolean(true);
    private final MutableBoolean showRightArm = new MutableBoolean(true);
    private final MutableBoolean showLeftLeg = new MutableBoolean(true);
    private final MutableBoolean showRightLeg = new MutableBoolean(true);
    private final MutableBoolean fancyCompiling = new MutableBoolean(false);

    public C03679_abM() {
        super(C01883_LC.cW("3D Skins"), C01883_LC.cW("Compiles second skin layers to 3D models."), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(200, 200);
        this.forceAddMod = true;
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Original concept by tr7zw")).a(C02617_Yv.N03516_a.GITHUB, "https://github.com/tr7zw"));
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Transparent Pixels", new Object[0]), C01883_LC.b("If transparent pixels of the overlay layer should be modeled as well", new Object[0]), this.transparentPixels), new C02657_Zi(C01883_LC.b("Show Others", new Object[0]), C01883_LC.b("If the 3D overlay should be rendered for other players", new Object[0]), this.showOthers), new C02657_Zi(C01883_LC.b("Fancy Compiling", new Object[0]), C01883_LC.b("Fast compiling only builds essential parts, while fancy replaces the entire skin overlay at the cost of reducing performance. ", new Object[0]), this.fancyCompiling, new C03680_abN(this)), new C02661_Zm(C01883_LC.b("Render Distance", new Object[0]), C01883_LC.b("Distance in chunks 3D overlays should be rendered from", new Object[0]), this.renderDistance, 0.5f, 16.0f, 0.1f));
        c02585_YP.fg(C01883_LC.b("Parts", new Object[0])).a(new C02657_Zi(C01883_LC.b("Head", new Object[0]), this.showHead), new C02657_Zi(C01883_LC.b("Body", new Object[0]), this.showBody), new C02657_Zi(C01883_LC.b("Left Arm", new Object[0]), this.showLeftArm), new C02657_Zi(C01883_LC.b("Right Arm", new Object[0]), this.showRightArm), new C02657_Zi(C01883_LC.b("Left Leg", new Object[0]), this.showLeftLeg), new C02657_Zi(C01883_LC.b("Right Leg", new Object[0]), this.showRightLeg));
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.transparentPixels.setValue(true);
        this.showOthers.setValue(true);
        this.renderDistance.setValue(4.0f);
        this.showHead.setValue(true);
        this.showBody.setValue(true);
        this.showLeftArm.setValue(true);
        this.showRightArm.setValue(true);
        this.showLeftLeg.setValue(true);
        this.showRightLeg.setValue(true);
        this.fancyCompiling.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        C02725_aAw c02725_aAw = C05125_db.getInstance().fc();
        if (event.getEventType() == C06391_a.WORLD_SWITCH && ((C05244_fo)event).kw() == C05125_db.minecraft.UQ()) {
            c02725_aAw.invalidateAll();
        }
    }

    @Override
    public String getForceReason() {
        return C01883_LC.b("This mod is not compatible with Shaders!", new Object[0]);
    }

    public C02677_aAA asc() {
        if (this.fancyCompiling.booleanValue()) {
            return C02677_aAA.FANCY;
        }
        return C02677_aAA.FAST;
    }

    public boolean a(C02373_UP c02373_UP) {
        Vector3f vector3f;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        float f2 = this.renderDistance.floatValue() * 16.0f;
        Vector3f vector3f2 = C07002_bi.N((float)c02374_UQ.lO(), (float)c02374_UQ.lP(), (float)c02374_UQ.lQ());
        return vector3f2.distanceSquared((Vector3fc)(vector3f = C07002_bi.N((float)c02373_UP.lO(), (float)c02373_UP.lP(), (float)c02373_UP.lQ()))) <= f2 * f2;
    }

    public static boolean b(C02491_Wb.N03367_a n03367_a) {
        C03679_abM c03679_abM = C05125_db.getInstance().getActiveModProfile().getSkinsMod();
        switch (n03367_a) {
            case BIPED_HEADWEAR: {
                return c03679_abM.showHead.booleanValue();
            }
            case PLAYER_BODY_WEAR: {
                return c03679_abM.showBody.booleanValue();
            }
            case PLAYER_LEFT_ARMWEAR: {
                return c03679_abM.showLeftArm.booleanValue();
            }
            case PLAYER_RIGHT_ARMWEAR: {
                return c03679_abM.showRightArm.booleanValue();
            }
            case PLAYER_LEFT_LEGWEAR: {
                return c03679_abM.showLeftLeg.booleanValue();
            }
            case PLAYER_RIGHT_LEGWEAR: {
                return c03679_abM.showRightLeg.booleanValue();
            }
        }
        return false;
    }

    public static boolean b(C02373_UP c02373_UP) {
        C03679_abM c03679_abM = C05125_db.getInstance().getActiveModProfile().getSkinsMod();
        if (!c03679_abM.isEnabled()) {
            return false;
        }
        C02119_Pa c02119_Pa = C05125_db.jA;
        boolean bl = c02119_Pa != null && c02119_Pa.ei();
        boolean bl2 = C05125_db.iV.isPresent() && C05125_db.iV.get().Wb();
        return !bl && !bl2 && !c02373_UP.zM() && (c03679_abM.showOthers.booleanValue() || c02373_UP.equals(C05125_db.minecraft.UQ())) && c03679_abM.a(c02373_UP) && C05125_db.getInstance().fa().G(c02373_UP.WM()) == null;
    }

    public static boolean asd() {
        C03679_abM c03679_abM = C05125_db.getInstance().getActiveModProfile().getSkinsMod();
        return c03679_abM.isEnabled() && c03679_abM.asc() == C02677_aAA.FANCY;
    }
}

