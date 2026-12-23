/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02660_Zl;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03053_aHF;
import net.badlion.a.C03054_aHG;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03842_aeQ;
import net.badlion.a.C03843_aeR;
import net.badlion.a.C04238_alp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C07022_cB;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL30;

@C02754_aBY(bpX="3.9")
public class C03844_aeS
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03844_aeS.class);
    public static final List<C03842_aeQ> baM = new ArrayList<C03842_aeQ>();
    private static C03842_aeQ baN;
    @C02746_aBQ
    private final C05295_gm menuKey = new C05295_gm(C02565_Xw.N03455_a.KEY_MOUSE_MIDDLE, false, false, false);
    @C02746_aBQ
    private final C05295_gm removeKey = new C05295_gm(C02565_Xw.N03455_a.KEY_DELETE, false, false, false);
    @C02746_aBQ
    private final MutableDouble blockAlpha = new MutableDouble((double)0.3f);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableBoolean renderOnDirection = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private C02748_aBS directionMarker = C02748_aBS.ICON;
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableBoolean renderOnMinimap = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private C02748_aBS minimapMarker = C02748_aBS.DOT;
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final MutableDouble markerSize = new MutableDouble(1.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final Set<UUID> mutedPlayers = new HashSet<UUID>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final C02797_aCO personalMarkerColor = new C02797_aCO(-65536);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final MutableBoolean playPingSound = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    private final MutableBoolean displayDistance = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    private final MutableBoolean showDistanceBackground = new MutableBoolean(true);
    private final transient Function<C03054_aHG, Float> aVe = c03054_aHG -> {
        if (c03054_aHG == null) {
            return Float.valueOf(1.0f);
        }
        float f2 = 0.5f * this.markerSize.floatValue();
        double d2 = C05125_db.minecraft.UQ().b(c03054_aHG.awo());
        return Float.valueOf(f2 += (float)(0.01 * (d2 / 100.0)));
    };
    private final transient Runnable aVf = () -> {
        for (C03842_aeQ c03842_aeQ : baM) {
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            boolean bl = betterFramesConfig.getLiteTextShadow().booleanValue();
            boolean bl2 = betterFramesConfig.getLiteFancyFont().booleanValue();
            double d2 = c03842_aeQ.getX() - c02460_Vx.act();
            double d3 = c03842_aeQ.getY() - c02460_Vx.acu();
            double d4 = c03842_aeQ.lg() - c02460_Vx.acv();
            String string = "[" + (int)Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4) + "m]";
            C07022_cB.N08611_a n08611_a = new C07022_cB.N08611_a(string, c03842_aeQ.awq());
            C07022_cB.a(Collections.singletonList(n08611_a), bl2, bl, c03842_aeQ.getX(), c03842_aeQ.getY() + 1.25, c03842_aeQ.lg(), this.showDistanceBackground.booleanValue());
        }
    };

    public C03844_aeS() {
        super(C01883_LC.cW("Tactical Markers"), C01883_LC.cW("Place tactical markers for your party"), false, C02618_Yw.VISUAL);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        super.init();
        this.menuKey.c(C02565_Xw.N03455_a.KEY_MOUSE_MIDDLE);
        this.removeKey.c(C02565_Xw.N03455_a.KEY_DELETE);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.RENDER_GAME);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Tactical Markers", new Object[0]), C01883_LC.b("Marker Keybind", new Object[0]), this.menuKey, (Function<Boolean, Boolean>)((Function)bl -> {
            if (!this.isEnabled() || !bl.booleanValue()) {
                return false;
            }
            if (C05125_db.minecraft.UT() == null) {
                this.a(C03843_aeR.LOCATION);
            }
            return true;
        })));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Tactical Markers", new Object[0]), C01883_LC.b("Remove Marker", new Object[0]), this.removeKey, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.awt();
            }
            return true;
        })));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C04238_alp(C01883_LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Play Ping Sound", new Object[0]), this.playPingSound), new C02665_Zq(C01883_LC.b("Marker Keybind", new Object[0]), this.menuKey), new C02665_Zq(C01883_LC.b("Remove Marker", new Object[0]), this.removeKey)), new C04238_alp(C01883_LC.b("Display", new Object[0]), (MutableBoolean)null, null).b(new C02661_Zm(C01883_LC.b("Block Opacity", new Object[0]), this.blockAlpha, 0.1f, 1.0f, 0.1f), new C02660_Zl(C01883_LC.b("Marker", new Object[0]), C01883_LC.b("Use slider for marker size", new Object[0]), this.markerSize, 0.5f, 2.0f, 0.1f).C(this.personalMarkerColor).eB(false), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Distance Above Markers", new Object[0]), this.displayDistance, this.refreshSettingsPageCallback()), "tactical_marker_display_distance", this::refreshSettingsPage).b(this.displayDistance.isTrue(), new C02657_Zi(C01883_LC.b("Show Background", new Object[0]), this.showDistanceBackground, this.refreshSettingsPageCallback()))), new C04238_alp(C01883_LC.b("Integrations", new Object[0]), (MutableBoolean)null, null).b(new C02654_Zf<C02748_aBS>(C01883_LC.b("Directions Mod Marker", new Object[0]), this.directionMarker, C02748_aBS.values(), c02748_aBS -> {
            this.directionMarker = c02748_aBS;
        }).N(this.renderOnDirection), new C02654_Zf<C02748_aBS>(C01883_LC.b("Minimap Mod Marker", new Object[0]), this.minimapMarker, new C02748_aBS[]{C02748_aBS.DOT, C02748_aBS.SMALL_DOT}, c02748_aBS -> {
            this.minimapMarker = c02748_aBS;
        }).N(this.renderOnMinimap)));
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        super.reset();
        this.menuKey.reset();
        this.removeKey.reset();
        this.blockAlpha.setValue((double)0.3f);
        this.renderOnDirection.setValue(false);
        this.directionMarker = C02748_aBS.ICON;
        this.renderOnMinimap.setValue(false);
        this.minimapMarker = C02748_aBS.DOT;
        this.markerSize.setValue(1.0);
        this.mutedPlayers.clear();
        this.personalMarkerColor.setColor(-65536);
        this.playPingSound.setValue(true);
        this.refreshSettingsPage();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        if (event.getEventType() == C06391_a.WORLD_RENDER) {
            List<C03842_aeQ> list = baM;
            synchronized (list) {
                for (C03842_aeQ c03842_aeQ : baM) {
                    c03842_aeQ.awr();
                }
                C03844_aeS.aws();
                C03053_aHF.a(baM, true, this.blockAlpha.floatValue(), this.aVe, this.displayDistance.isTrue() ? this.aVf : null);
            }
        } else if (event.getEventType() == C06391_a.WORLD_SWITCH && ((C05244_fo)event).lb() || event.getEventType() == C06391_a.SERVER_DISCONNECT) {
            this.awt();
        }
    }

    private static void aws() {
        C02433_VW c02433_VW;
        if (C05125_db.minecraft.getGameSettings().agv() && C05125_db.iX != null && (c02433_VW = C05125_db.iX.afd()) != null) {
            C02433_VW c02433_VW2 = C05125_db.minecraft.Vw();
            C05125_db.iX.a(c02433_VW, c02433_VW2);
            GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(C03843_aeR c03843_aeR) {
        boolean bl;
        Double d2;
        Object object;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        Vector3dc vector3dc = c02374_UQ.bU(0.0f);
        Vector3dc vector3dc2 = c02374_UQ.WN();
        int n = 300;
        C02566_Xx c02566_Xx = C05125_db.minecraft.kA().a(c02374_UQ, vector3dc, vector3dc2, n, false);
        if (c02566_Xx.ajV() != C02566_Xx.N03457_a.BLOCK) {
            return;
        }
        C02554_Xl c02554_Xl = c02566_Xx.kx();
        if (c02374_UQ.Zv() == C02539_XW.CREATIVE) {
            float f2;
            object = C05125_db.minecraft.VM();
            double d3 = c02374_UQ.b(c02554_Xl);
            if (d3 < (double)((f2 = object.adc()) * f2)) {
                return;
            }
        }
        object = baM;
        synchronized (object) {
            boolean bl2;
            Double d4 = null;
            d2 = null;
            boolean bl3 = bl2 = baN == null;
            if (!bl2) {
                d4 = baN.getX();
                d2 = baN.lg();
                baM.remove(baN);
            }
            baN = new C03842_aeQ(Launch.BADLION_UUID, c03843_aeR, (double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() + 1.5, (double)c02554_Xl.getZ() + 0.5, this.personalMarkerColor);
            baM.add(baN);
            if (d4 != null && (d4 != (double)c02554_Xl.getX() + 0.5 || d2 != (double)c02554_Xl.getZ() + 0.5) || bl2) {
                this.awv();
            }
            this.awu();
        }
        object = C05125_db.getInstance().fl();
        boolean bl4 = bl = ((C02046_OG)object).Rv() != null;
        if (!bl) {
            return;
        }
        d2 = new JsonObject();
        d2.addProperty("type", "add");
        d2.add("marker", C05125_db.iR.toJsonTree((Object)baN));
        ((C02046_OG)object).Ry().a(((C02046_OG)object).Rw(), new C03073_aHZ("tactical-marker", C05125_db.iR.toJson((JsonElement)d2)));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void h(UUID uUID, String string) {
        List<C03842_aeQ> list = baM;
        // MONITORENTER : list
        C03842_aeQ c03842_aeQ = null;
        if (!uUID.equals(Launch.BADLION_UUID)) {
            for (C03842_aeQ c03842_aeQ2 : baM) {
                if (!c03842_aeQ2.awm().equals(uUID)) continue;
                c03842_aeQ = c03842_aeQ2;
            }
            if (c03842_aeQ != null) {
                baM.remove(c03842_aeQ);
            }
        }
        try {
            JsonObject jsonObject = (JsonObject)C05125_db.iQ.fromJson(string, JsonObject.class);
            if (!jsonObject.has("type")) {
                return;
            }
            switch (jsonObject.get("type").getAsString()) {
                case "add": {
                    C03842_aeQ c03842_aeQ3 = (C03842_aeQ)C05125_db.iQ.fromJson(jsonObject.get("marker"), C03842_aeQ.class);
                    if (c03842_aeQ3.awp()) {
                        return;
                    }
                    if (c03842_aeQ3.awm().equals(Launch.BADLION_UUID)) {
                        return;
                    }
                    if (this.mutedPlayers.contains(c03842_aeQ3.awm())) {
                        return;
                    }
                    baM.add(c03842_aeQ3);
                    C05125_db.minecraft.q(this::awv);
                    return;
                }
                case "remove": {
                    UUID uUID2 = UUID.fromString(jsonObject.get("owner").getAsString());
                    this.u(uUID2);
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to parse marker", (Throwable)exception);
            return;
        }
        finally {
            this.awu();
        }
    }

    public void t(UUID uUID) {
        if (this.mutedPlayers.contains(uUID)) {
            this.mutedPlayers.remove(uUID);
        } else {
            this.mutedPlayers.add(uUID);
            this.u(uUID);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void awt() {
        if (baN == null) {
            return;
        }
        JsonObject jsonObject = baM;
        synchronized (jsonObject) {
            baM.remove(baN);
            baN = null;
            this.awu();
        }
        jsonObject = new JsonObject();
        jsonObject.addProperty("type", "remove");
        jsonObject.addProperty("owner", Launch.BADLION_UUID.toString());
        C02046_OG c02046_OG = C05125_db.getInstance().fl();
        c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("tactical-marker", C05125_db.iR.toJson((JsonElement)jsonObject)));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void u(UUID uUID) {
        List<C03842_aeQ> list = baM;
        synchronized (list) {
            C03842_aeQ c03842_aeQ = null;
            for (C03842_aeQ c03842_aeQ2 : baM) {
                if (!c03842_aeQ2.awm().equals(uUID)) continue;
                c03842_aeQ = c03842_aeQ2;
                break;
            }
            if (c03842_aeQ != null) {
                baM.remove(c03842_aeQ);
            }
        }
    }

    private void awu() {
        baM.sort(Comparator.comparingInt(c03842_aeQ -> c03842_aeQ.awn().ordinal()));
    }

    private void awv() {
        if (this.isEnabled() && this.playPingSound.booleanValue()) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            C05125_db.minecraft.o((float)c02374_UQ.lO(), (float)c02374_UQ.lP(), (float)c02374_UQ.lQ());
        }
    }

    public boolean v(UUID uUID) {
        return this.mutedPlayers.contains(uUID);
    }

    public MutableBoolean aww() {
        return this.renderOnDirection;
    }

    public C02748_aBS awx() {
        return this.directionMarker;
    }

    public MutableBoolean awy() {
        return this.renderOnMinimap;
    }

    public C02748_aBS awz() {
        return this.minimapMarker;
    }

    public C02797_aCO awA() {
        return this.personalMarkerColor;
    }
}

