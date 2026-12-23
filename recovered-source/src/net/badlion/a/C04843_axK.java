/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.ImmutableList
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04841_axI;
import net.badlion.a.C04844_axL;
import net.badlion.a.C04846_axN;
import net.badlion.a.C04847_axO;
import net.badlion.a.C04850_axR;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04888_ayC;
import net.badlion.a.C04889_ayD;
import net.badlion.a.C04892_ayG;
import net.badlion.a.C04893_ayH;
import net.badlion.a.C04896_ayK;
import net.badlion.a.C04897_ayL;
import net.badlion.a.C04900_ayO;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05252_fw;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07006_bm;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C04843_axK
extends C02615_Yt
implements C02616_Yu {
    private static final Pattern cmN = Pattern.compile(".*?(BLCWP:[-A-Za-z0-9+/]*={0,3};).*");
    private static final Logger LOGGER = LogManager.getLogger(C04843_axK.class);
    @C02746_aBQ
    @Deprecated
    private final List<N06150_d> waypoints = new ArrayList<N06150_d>();
    @C02746_aBQ
    private final List<C04852_axT> newWaypoints = new ArrayList<C04852_axT>();
    @C02746_aBQ
    private C04850_axR globalVisualOptions = new C04850_axR();
    @C02746_aBQ
    private final C02565_Xw.N03455_a openKey = C02565_Xw.N03455_a.KEY_M;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm openKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_M, false, false, false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private final MutableBoolean allowTemporaryApiWaypoints = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private final MutableBoolean askToAddWaypoints = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean createDeathWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.1")
    private final MutableBoolean enableBlcPartyWaypoints = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    private final MutableBoolean enableChatCoordinateParsing = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    private final MutableBoolean underlineParsedCoordinates = new MutableBoolean(false);
    @C02746_aBQ
    public N06151_e expireSetting = N06151_e.NEVER;
    @C02746_aBQ
    public long expiryDurationMS = -1L;
    @C02746_aBQ
    public String lastSelectedGroupName = null;
    public static final C02474_WK cmO = C05125_db.jd.dY("textures/entity/beacon_beam.png");
    public static final C02474_WK cmP = C05125_db.jd.dY("textures/font/ascii.png");
    private static long biy;
    private static C04900_ayO cmQ;
    private static C03068_aHU cmR;
    private final transient C04852_axT cmS = new C04852_axT();
    private final transient List<C07006_bm.N08593_c> cmT = new ArrayList<C07006_bm.N08593_c>();
    private final transient Map<UUID, C07006_bm.N08593_c> cmU = new HashMap<UUID, C07006_bm.N08593_c>();
    private transient long cmV;

    public C04843_axK() {
        super(C01883_LC.cW("Waypoints"), C01883_LC.cW("Set markers in the world to go back to later"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(58, 84);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991259-Waypoints-Mod");
        this.forceAddMod = true;
    }

    public static long blD() {
        return biy;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openKey);
            this.migratedKeys = true;
        }
        this.openKeybind.c(C02565_Xw.N03455_a.KEY_M);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Waypoints", new Object[0]), C01883_LC.b("Open Waypoints Settings", new Object[0]), this.openKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (!this.isEnabled()) {
                return false;
            }
            if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
                C05656_nc c05656_nc = (C05656_nc)C05125_db.getInstance().fI().k(C05656_nc.rb());
                c05656_nc.d(this);
                return true;
            }
            return false;
        })));
    }

    @Override
    public void reset() {
        this.waypoints.clear();
        this.openKeybind.reset();
        this.allowTemporaryApiWaypoints.setValue(true);
        this.askToAddWaypoints.setValue(true);
        this.createDeathWaypoints.setValue(false);
        this.enableBlcPartyWaypoints.setValue(true);
        this.newWaypoints.clear();
        this.globalVisualOptions = new C04850_axR();
        this.enableChatCoordinateParsing.setValue(true);
        this.underlineParsedCoordinates.setValue(false);
        this.lastSelectedGroupName = null;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        return this.a(c01739_IR, f2, this::refreshSettingsPage);
    }

    public Map<String, Map<C06310_zu<?>, String>> a(C01739_IR c01739_IR, float f2, Runnable runnable) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Keybind", new Object[0]), this.openKeybind), new C02657_Zi(C01883_LC.b("Allow Mod API", new Object[0]), C01883_LC.b("Allow servers to hook into this mod and automatically create temporary waypoints.", new Object[0]), this.allowTemporaryApiWaypoints), new C02657_Zi(C01883_LC.b("Prompt Add Waypoint in Chat", new Object[0]), C01883_LC.b("Allow the client to ask you in the chat if you want to permanently save a temporary waypoint added by a server.", new Object[0]), this.askToAddWaypoints), new C02657_Zi(C01883_LC.b("Sync Extra Group With BLC Party", new Object[0]), C01883_LC.b("Will add an extra waypoint group that will be synced with BLC party members.", new Object[0]), this.enableBlcPartyWaypoints, mutableBoolean -> runnable.run()).ff("enableBlcPartyWaypoints"), new C02657_Zi(C01883_LC.b("Enable Death Waypoints", new Object[0]), this.createDeathWaypoints), new C02657_Zi(C01883_LC.b("Parse Coordinates Sent In Chat", new Object[0]), C01883_LC.b("When coordinates are sent in chat, you will{0}have the option to click on them to create a waypoint.", "\n"), this.enableChatCoordinateParsing, mutableBoolean -> runnable.run()), this.enableChatCoordinateParsing.isFalse() ? null : new C02657_Zi(C01883_LC.b("Underline Coordinates Sent In Chat", new Object[0]), this.underlineParsedCoordinates)}).a(C01883_LC.b("Edit Default Visual Options", new Object[0]), () -> C05125_db.getInstance().fI().a((C06223_yM)new C04893_ayH(null, null, runnable), true));
        float f3 = f2;
        f3 = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? (f3 -= 16.0f) : (f3 -= 12.0f);
        MutableObject mutableObject = new MutableObject();
        C04897_ayL c04897_ayL = new C04897_ayL(f3, this.newWaypoints, runnable, this, () -> {
            if (mutableObject.getValue() != null) {
                ((C04896_ayK)mutableObject.getValue()).bmY();
            }
        });
        c02585_YP.fg(C01883_LC.b("Waypoint Groups", new Object[0])).K(c04897_ayL).a(C01883_LC.b("Add Group", new Object[0]), () -> {
            C04852_axT c04852_axT = new C04852_axT();
            c04852_axT.bmt();
            this.newWaypoints.add(c04852_axT);
            runnable.run();
        });
        c02585_YP.fg(C01883_LC.b("Import/Export", new Object[0])).a(new C04892_ayG(C01883_LC.b("Import", new Object[0]), () -> {
            boolean bl = false;
            try {
                String string = C05125_db.jG.getClipboard();
                Optional<Collection<C04852_axT>> optional = C04853_axU.ld(string);
                if (optional.isPresent()) {
                    C05125_db.getInstance().fI().a((C06223_yM)new C04889_ayD(optional.get(), list -> {
                        this.newWaypoints.addAll((Collection<C04852_axT>)list);
                        this.refreshSettingsPage();
                    }), true);
                } else {
                    bl = true;
                }
            }
            catch (Exception exception) {
                bl = true;
            }
            if (bl) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("An error occured", new Object[0]), C01883_LC.b("Failed to load waypoints from your clipboard!", new Object[0]), C01883_LC.b("OK", new Object[0]), null, null), true);
            }
        }, C01883_LC.b("Export", new Object[0]), () -> C05125_db.getInstance().fI().a((C06223_yM)new C04888_ayC(this.blI()), true)));
        if (this.enableBlcPartyWaypoints.isTrue() && cmQ != null) {
            mutableObject.setValue((Object)C04896_ayK.a(f3, this::refreshSettingsPage, (C04852_axT)cmQ, null, this, c04897_ayL::bmY));
            c02585_YP.fg(C01883_LC.b("BLC Party Sync", new Object[0])).K((C06310_zu)mutableObject.getValue());
        }
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_DISCONNECT);
        this.registerEvent(C06391_a.PLAYER_DIED);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        C05125_db.minecraft.Vm().a(new N06147_a());
        C05125_db.minecraft.Vm().a(new N06149_c());
        C05125_db.minecraft.Vm().a(new C04846_axN());
        if (!this.waypoints.isEmpty()) {
            C04852_axT c04852_axT = this.p("Migrated", false);
            for (N06150_d n06150_d : this.waypoints) {
                if (n06150_d.backgroundColor == null) {
                    n06150_d.backgroundColor = new C02797_aCO(0x68000000);
                }
                if (n06150_d.fancyFont == null) {
                    n06150_d.fancyFont = new C06966_az(false);
                }
                if (n06150_d.dimensionSpecific == null) {
                    n06150_d.dimensionSpecific = new C06966_az(true);
                }
                if (n06150_d.beamColor == null) {
                    n06150_d.beamColor = new C02797_aCO(0x68000000);
                }
                if (n06150_d.beamMode == null) {
                    n06150_d.beamMode = N06148_b.SINGLE;
                }
                if (n06150_d.toBedrock == null) {
                    n06150_d.toBedrock = new C06966_az(false);
                }
                if (n06150_d.mapMarker == null) {
                    n06150_d.mapMarker = C02748_aBS.DOT;
                }
                if (n06150_d.mapMarkerColor == null) {
                    n06150_d.mapMarkerColor = new C02797_aCO(0x68000000);
                }
                if (n06150_d.directionMarker == null) {
                    n06150_d.directionMarker = C02748_aBS.DOT;
                }
                if (n06150_d.directionMarkerColor == null) {
                    n06150_d.directionMarkerColor = new C02797_aCO(0x68000000);
                }
                try {
                    C04851_axS c04851_axS = new C04851_axS(n06150_d);
                    c04852_axT.a(c04851_axS);
                }
                catch (Throwable throwable) {}
            }
            this.waypoints.clear();
        }
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event instanceof C05206_fC && this.isEnabled() && !this.isForceDisabled()) {
            this.globalVisualOptions.tickColors();
            this.blF().forEach(c04852_axT -> {
                if (!c04852_axT.isEnabled()) {
                    return;
                }
                if (c04852_axT.bmn() != null) {
                    c04852_axT.bmn().tickColors();
                }
                for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                    if (!c04851_axS.h((C04852_axT)c04852_axT) || c04851_axS.bmn() == null) continue;
                    c04851_axS.bmn().tickColors();
                }
            });
        }
        if (event instanceof C05228_fY && this.isEnabled()) {
            this.blF().forEach(C04841_axI::c);
            C04841_axI.c(this.cmS);
        }
        if (event instanceof C05244_fo && ((C05244_fo)(object2 = (C05244_fo)event)).kw().lb()) {
            biy = System.currentTimeMillis();
            this.blF().forEach(c04852_axT -> {
                c04852_axT.cno = -1;
            });
        }
        if (event instanceof C05252_fw && this.createDeathWaypoints.isTrue() && System.currentTimeMillis() - this.cmV > 5000L) {
            object2 = C05125_db.minecraft.UQ();
            object = new C04851_axS();
            ((C04851_axS)object).setName("Death @ " + new SimpleDateFormat().format(new Date()));
            ((C04851_axS)object).B(object2.lO());
            ((C04851_axS)object).C(object2.lP());
            ((C04851_axS)object).D(object2.lQ());
            ((C04851_axS)object).bmp();
            this.p("Deaths", false).a((C04851_axS)object);
            this.cmV = System.currentTimeMillis();
        }
        if (event instanceof C05165_eO) {
            C02555_Xm c02555_Xm;
            object2 = (C05165_eO)event;
            object = ((C05165_eO)object2).kE().ajq();
            Matcher matcher = cmN.matcher((CharSequence)object);
            if (matcher.matches()) {
                String string = matcher.group(1);
                C02555_Xm c02555_Xm2 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}Click to import waypoints from the following chat message:", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN})).b(C02380_UW.N03246_a.RUN_COMMAND, "/blcwpimport " + string).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click!", new Object[0])));
                C05125_db.minecraft.UQ().f(c02555_Xm2);
            } else if (this.enableChatCoordinateParsing.isTrue() && (c02555_Xm = C04847_axO.cmZ.b(((C05165_eO)object2).kE(), this.underlineParsedCoordinates.booleanValue())) != null) {
                ((C05165_eO)object2).b(c02555_Xm);
            }
        }
        if (event instanceof C05223_fT) {
            long l = System.currentTimeMillis();
            this.blF().forEach(c04852_axT -> c04852_axT.bmv().stream().filter(c04851_axS -> c04851_axS != null && c04851_axS.bmr() != -1L && l >= c04851_axS.bmr()).collect(Collectors.toList()).forEach(c04852_axT::b));
            this.blG();
        }
        super.onEvent(event);
    }

    private void blE() {
        this.cmS.bmv().clear();
        for (C07006_bm.N08593_c n08593_c : this.cmT) {
            this.cmS.a(n08593_c.bCf());
        }
    }

    public Stream<C04852_axT> blF() {
        if (cmQ != null && this.enableBlcPartyWaypoints.isTrue()) {
            return Stream.concat(this.newWaypoints.stream(), Stream.of(cmQ));
        }
        return this.newWaypoints.stream();
    }

    private C04852_axT p(String string, boolean bl) {
        Optional<C04852_axT> optional = this.newWaypoints.stream().filter(c04852_axT -> c04852_axT.getName().equals(string)).findFirst();
        if (optional.isPresent()) {
            return optional.get();
        }
        C04852_axT c04852_axT2 = new C04852_axT();
        c04852_axT2.lc(string);
        if (!bl) {
            c04852_axT2.bmy().b(C04934_ayw.TYPE).setValue(false);
        } else {
            c04852_axT2.bmt();
        }
        this.newWaypoints.add(c04852_axT2);
        return c04852_axT2;
    }

    public void blG() {
        C02046_OG c02046_OG = C05125_db.getInstance().fl();
        C03068_aHU c03068_aHU = c02046_OG.Rv();
        if (c03068_aHU != cmR) {
            cmR = c03068_aHU;
            if (c03068_aHU == null) {
                cmQ = null;
            } else {
                cmQ = new C04900_ayO((string, string2) -> C05125_db.jp.l(() -> c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("waypoints-sync", C05125_db.iR.toJson(Arrays.asList(string, string2))))), c03068_aHU.bzb().getUuid().equals(C05125_db.getInstance().getWrapper().getBadlionUUID()));
                cmQ.lc("BLC Party Sync Group");
                cmQ.bmy().b(C04934_ayw.TYPE).setValue(false);
            }
            if (C05656_nc.Gl == this) {
                this.refreshSettingsPage();
            }
        }
        if (cmQ != null && c03068_aHU != null) {
            cmQ.gP(c03068_aHU.bzb().getUuid().equals(C05125_db.getInstance().getWrapper().getBadlionUUID()));
        }
    }

    public void kZ(String string) {
        C05125_db.jp.b(() -> {
            try {
                List list = (List)C05125_db.iR.fromJson(string, new C04844_axL(this).getType());
                String string2 = (String)list.get(0);
                String string3 = (String)list.get(1);
                cmQ.ab(string2, string3);
            }
            catch (Throwable throwable) {
                LOGGER.error((Object)throwable);
            }
        }, 0L);
    }

    @Override
    public void h(JsonObject jsonObject) {
        if (this.allowTemporaryApiWaypoints.isFalse() || !this.isEnabled()) {
            return;
        }
        String string = jsonObject.get("action").getAsString();
        if ("add".equalsIgnoreCase(string)) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null || c02374_UQ.kA() == null) {
                return;
            }
            if (!jsonObject.has("waypoints")) {
                return;
            }
            JsonArray jsonArray = jsonObject.get("waypoints").getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                C07006_bm.N08593_c n08593_c = (C07006_bm.N08593_c)C05125_db.iR.fromJson(jsonElement, C07006_bm.N08593_c.class);
                if (n08593_c == null) continue;
                this.cmT.add(n08593_c);
                this.blE();
                if (n08593_c.bCi()) continue;
                C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.a("[BLC] ", C02489_WZ.YELLOW), C06942_ab.mr(C01883_LC.b("Waypoint named {0} was added by this server.", "\u00a76" + C02489_WZ.getTextWithFormattingCodesFromAmpersand(n08593_c.getName()) + "\u00a7e")));
                C05125_db.minecraft.UQ().f(c02555_Xm);
                if (!this.askToAddWaypoints.isTrue() || !n08593_c.bCh()) continue;
                UUID uUID = UUID.randomUUID();
                this.cmU.put(uUID, n08593_c);
                C02555_Xm c02555_Xm2 = C06942_ab.b(C01883_LC.b("Click to permanently add this waypoint!", new Object[0]), C02489_WZ.GREEN, 2).b(C02380_UW.N03246_a.RUN_COMMAND, "/blcwp " + uUID);
                C05125_db.minecraft.UQ().f(c02555_Xm2);
            }
        } else if ("delete".equalsIgnoreCase(string)) {
            int n = jsonObject.get("waypointId").getAsInt();
            C07006_bm.N08593_c n08593_c = null;
            for (C07006_bm.N08593_c n08593_c2 : this.cmT) {
                if (n08593_c2.getId() != (long)n) continue;
                n08593_c = n08593_c2;
                break;
            }
            if (n08593_c == null) {
                return;
            }
            this.cmT.remove(n08593_c);
            this.blE();
        } else if ("reset".equalsIgnoreCase(string)) {
            this.cmT.clear();
            this.blE();
        }
    }

    @Override
    public void anE() {
        this.cmT.clear();
        this.blE();
    }

    public C04850_axR blH() {
        return this.globalVisualOptions;
    }

    public List<C04852_axT> blI() {
        return this.newWaypoints;
    }

    public void E(UUID uUID) {
        C07006_bm.N08593_c n08593_c = this.cmU.get(uUID);
        if (n08593_c == null) {
            return;
        }
        C04851_axS c04851_axS = new C04851_axS();
        c04851_axS.setName(C02489_WZ.getTextWithoutFormattingCodes(n08593_c.getName()));
        c04851_axS.B(n08593_c.bCg().getX());
        c04851_axS.C(n08593_c.bCg().getY());
        c04851_axS.D(n08593_c.bCg().lg());
        c04851_axS.bmp();
        C04852_axT c04852_axT = this.p("Server Waypoints", false);
        c04852_axT.a(c04851_axS);
        this.cmU.remove(uUID);
        this.cmT.remove(n08593_c);
        this.blE();
        String string = (Object)((Object)C02489_WZ.YELLOW) + "\u00a7l[BLC] \u00a7a" + C01883_LC.b("Added waypoint {0} to your waypoints mod!", "\u00a72" + c04851_axS.getName() + "\u00a7a");
        C02555_Xm c02555_Xm = C06942_ab.mp(string);
        C02564_Xv c02564_Xv = c02555_Xm.ajx();
        c02564_Xv.f(C02489_WZ.GREEN);
        c02555_Xm.c(c02564_Xv);
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    static {
        cmQ = null;
        cmR = null;
    }

    @C02744_aBO
    public static enum N06151_e {
        NEVER(C01883_LC.cW("Never")),
        SECONDS(C01883_LC.cW("Seconds")),
        MINUTES(C01883_LC.cW("Minutes")),
        HOURS(C01883_LC.cW("Hours"));

        private final String label;

        private N06151_e(String string2) {
            this.label = string2;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.label, new Object[0]);
        }

        public long getTimeMS(String string) {
            int n;
            if (string == null || string.trim().isEmpty() || this == NEVER) {
                return -1L;
            }
            try {
                n = Integer.parseInt(string);
            }
            catch (Exception exception) {
                return -1L;
            }
            switch (this) {
                case SECONDS: {
                    return TimeUnit.SECONDS.toMillis(n);
                }
                case MINUTES: {
                    return TimeUnit.MINUTES.toMillis(n);
                }
                case HOURS: {
                    return TimeUnit.HOURS.toMillis(n);
                }
            }
            return -1L;
        }

        public String formatTime(long l) {
            if (this == NEVER || l == -1L) {
                return "";
            }
            switch (this) {
                case SECONDS: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toSeconds(l));
                }
                case MINUTES: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toMinutes(l));
                }
                case HOURS: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toHours(l));
                }
            }
            return "";
        }
    }

    public class N06149_c
    implements C02454_Vr.N03326_a {
        @Override
        public String getCommandName() {
            return "blcwpimport";
        }

        @Override
        public int abL() {
            return 0;
        }

        @Override
        public String abM() {
            return "/" + this.getCommandName() + " <id>";
        }

        @Override
        public List<String> abN() {
            return ImmutableList.of();
        }

        @Override
        public void i(String[] stringArray) {
            if (stringArray.length == 0) {
                return;
            }
            boolean bl = false;
            try {
                Optional<Collection<C04852_axT>> optional = C04853_axU.ld(stringArray[0]);
                if (optional.isPresent()) {
                    C05125_db.getInstance().fI().a((C06223_yM)new C04889_ayD(optional.get(), list -> {
                        C04843_axK.this.newWaypoints.addAll(list);
                        C05656_nc c05656_nc = (C05656_nc)C05125_db.getInstance().fI().k(C05656_nc.rb());
                        c05656_nc.d(C04843_axK.this);
                    }), true);
                } else {
                    bl = true;
                }
            }
            catch (Exception exception) {
                bl = true;
            }
            if (bl) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("An error occured", new Object[0]), C01883_LC.b("Failed to load waypoints from your clipboard!", new Object[0]), C01883_LC.b("OK", new Object[0]), null, null), true);
            }
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return ImmutableList.of();
        }

        @Override
        public boolean isEnabled() {
            return C05125_db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
        }
    }

    public static class N06147_a
    implements C02454_Vr.N03326_a {
        @Override
        public String getCommandName() {
            return "blcwp";
        }

        @Override
        public int abL() {
            return 0;
        }

        @Override
        public String abM() {
            return "/" + this.getCommandName() + " <id>";
        }

        @Override
        public List<String> abN() {
            return ImmutableList.of();
        }

        @Override
        public void i(String[] stringArray) {
            if (stringArray.length == 0) {
                return;
            }
            try {
                UUID uUID = UUID.fromString(stringArray[0]);
                C05125_db.getInstance().getActiveModProfile().getWaypoints().E(uUID);
            }
            catch (Exception exception) {
                C05125_db.minecraft.UQ().f(C06942_ab.a("You provided an invalid waypoint cache ID!", C02489_WZ.RED));
            }
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return ImmutableList.of();
        }

        @Override
        public boolean isEnabled() {
            return C05125_db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
        }
    }

    @Deprecated
    public static class N06150_d
    implements C03080_aHg {
        @C02746_aBQ
        private final C06966_az global;
        @C02746_aBQ
        private C06966_az dimensionSpecific;
        @C02746_aBQ
        private final C06966_az minimapMod;
        @C02746_aBQ
        public final C06966_az directionMod;
        @C02746_aBQ
        private final C06966_az beamMarker;
        @C02746_aBQ
        private final C06966_az textMarker;
        @C02746_aBQ
        private final C06966_az enabled;
        @C02746_aBQ
        private C06966_az fancyFont;
        @C02746_aBQ
        private double x;
        @C02746_aBQ
        private double y;
        @C02746_aBQ
        private double z;
        @C02746_aBQ
        private final int dimension;
        @C02746_aBQ
        private final C02797_aCO nameColor;
        @C02746_aBQ
        private C02797_aCO backgroundColor;
        @C02746_aBQ
        private C02797_aCO beamColor;
        @C02746_aBQ
        private String name;
        @C02746_aBQ
        private final String server;
        @C02746_aBQ
        private N06148_b beamMode;
        @C02746_aBQ
        private C06966_az toBedrock;
        @C02746_aBQ
        public C02748_aBS mapMarker;
        @C02746_aBQ
        private C02797_aCO mapMarkerColor;
        @C02746_aBQ
        private C02748_aBS directionMarker;
        @C02746_aBQ
        private C02797_aCO directionMarkerColor;
        @C02746_aBQ
        private String singleplayerWorldName;
        @C02746_aBQ
        private boolean isDeathWaypoint;
        private transient boolean subMenuOpen = false;
        private transient boolean cmY = false;

        public N06150_d(String string, double d2, double d3, double d4, boolean bl, boolean bl2, int n, String string2) {
            this.global = new C06966_az(bl);
            this.dimensionSpecific = new C06966_az(bl2);
            this.name = string;
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.server = string2;
            this.nameColor = new C02797_aCO(-1);
            this.backgroundColor = new C02797_aCO(0x68000000);
            this.beamColor = new C02797_aCO(0x68000000);
            this.enabled = new C06966_az(true);
            this.textMarker = new C06966_az(true);
            this.beamMarker = new C06966_az(false);
            this.minimapMod = new C06966_az(false);
            this.directionMod = new C06966_az(false);
            this.fancyFont = new C06966_az(true);
            this.dimension = n;
            this.beamMode = N06148_b.SINGLE;
            this.toBedrock = new C06966_az(false);
            this.mapMarker = C02748_aBS.DOT;
            this.mapMarkerColor = new C02797_aCO(-16777216);
            this.directionMarker = C02748_aBS.DOT;
            this.directionMarkerColor = new C02797_aCO(-16777216);
        }

        @Override
        public boolean isEnabled() {
            return this.enabled.isTrue();
        }

        @Override
        public void setEnabled(boolean bl) {
            this.enabled.setValue(bl);
        }

        @Override
        public String apw() {
            return this.name;
        }

        @Override
        public String aqJ() {
            return this.name;
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }

        @Override
        public String getName() {
            return this.name;
        }

        @Override
        public void setName(String string) {
            this.name = string;
        }

        @Override
        public boolean aqK() {
            return this.subMenuOpen;
        }

        @Override
        public void eH(boolean bl) {
            this.subMenuOpen = bl;
        }

        @Override
        public boolean aqL() {
            return this.cmY;
        }

        @Override
        public void eI(boolean bl) {
            this.cmY = bl;
        }

        public C02797_aCO blK() {
            return this.mapMarkerColor;
        }

        public C02748_aBS awx() {
            return this.directionMarker;
        }

        public C02797_aCO blL() {
            return this.directionMarkerColor;
        }

        public C02797_aCO Ic() {
            return this.backgroundColor;
        }

        public C02797_aCO blM() {
            return this.nameColor;
        }

        public C06966_az blN() {
            return this.textMarker;
        }

        public C06966_az blO() {
            return this.global;
        }

        public C06966_az blP() {
            return this.dimensionSpecific;
        }

        public int getDimension() {
            return this.dimension;
        }

        public C06966_az blQ() {
            return this.fancyFont;
        }

        public C06966_az blR() {
            return this.beamMarker;
        }

        public C06966_az blS() {
            return this.toBedrock;
        }

        public C02797_aCO blT() {
            return this.beamColor;
        }

        public N06148_b blU() {
            return this.beamMode;
        }

        public boolean blV() {
            return this.isDeathWaypoint;
        }

        public MutableBoolean blW() {
            return this.minimapMod;
        }

        public String getServer() {
            return this.server;
        }

        public String VL() {
            return this.singleplayerWorldName;
        }

        public MutableBoolean getEnabled() {
            return this.enabled;
        }
    }

    public static enum N06148_b {
        SINGLE,
        BEACON,
        MATRIX;

    }
}

