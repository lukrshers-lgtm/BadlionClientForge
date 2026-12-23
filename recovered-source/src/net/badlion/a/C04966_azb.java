/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03183_aJd;
import net.badlion.a.C03188_aJi;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04909_ayX;
import net.badlion.a.C04911_ayZ;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04952_azN;
import net.badlion.a.C04968_azd;
import net.badlion.a.C04974_azj;
import net.badlion.a.C04976_azl;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05521_l;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06213_yC;
import net.badlion.a.C06215_yE;
import net.badlion.a.C06216_yF;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C04966_azb
extends C06681_bF {
    public static final ExecutorService coy = Executors.newSingleThreadExecutor();
    public static final float coz = 20.0f;
    public static final String coA = "badlion:vp";
    public static final String coB = "badlion:vpr";
    private static C04974_azj coC;
    private static C04976_azl coD;
    private static C03183_aJd coE;
    @C02746_aBQ
    private final C05295_gm pushToTalk = new C05295_gm();
    @C02746_aBQ
    private final C05295_gm toggleMute = new C05295_gm();
    @C02746_aBQ
    private final C05295_gm toggleDeafen = new C05295_gm();
    @C02746_aBQ
    private final C05295_gm openSettings = new C05295_gm();
    @C02746_aBQ
    private final C05295_gm openMyRoom = new C05295_gm();
    @C02746_aBQ
    private C04909_ayX mode = C04909_ayX.VOICE_ACTIVITY;
    @C02746_aBQ
    private float voiceThreshold = 0.7f;
    @C02746_aBQ
    private C04911_ayZ inputDevice = C04974_azj.coV;
    @C02746_aBQ
    private C04911_ayZ outputDevice = C04974_azj.coV;
    @C02746_aBQ
    private final MutableBoolean enableProximityChat = new MutableBoolean(false);
    private final transient C04708_aui aUG;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient long coF = -1L;

    public C04966_azb() {
        super(C01883_LC.cW("Voice Mod"), C01883_LC.cW("Communicate via voice with other players around you."), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(256, 256);
        this.names.add("Voice");
        this.forceAddMod = true;
        this.setShowInModslist(true);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.46944445f, 420.0f, 30.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void reset() {
        super.reset();
        this.pushToTalk.reset();
        this.toggleMute.reset();
        this.toggleDeafen.reset();
        this.openSettings.reset();
        this.openMyRoom.reset();
        this.mode = C04909_ayX.VOICE_ACTIVITY;
        this.voiceThreshold = 0.7f;
        this.inputDevice = C04974_azj.coV;
        this.outputDevice = C04974_azj.coV;
        this.defaultBox.setSize(420.0f, 30.0f);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        return Collections.emptyMap();
    }

    @Override
    @Nullable
    public C06223_yM anA() {
        return new C06216_yF(C05125_db.getInstance().fI().Ac());
    }

    public boolean bnh() {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        if (!this.isEnabled()) {
            c06227_yQ.a((C06223_yM)new C05823_qk(C01883_LC.b("Voice Mod", new Object[0]), C01883_LC.b("Enable 'Voice Mod' from the mod menu to access this feature. This will establish a connection with our Voice platform", new Object[0]), C01883_LC.b("Take me there", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.CONFIRM, bl -> {
                C06223_yM c06223_yM;
                if (bl.booleanValue() && (c06223_yM = this.anA()) != null) {
                    c06227_yQ.a(c06223_yM, true);
                }
            }), true);
            return false;
        }
        if (!C04966_azb.bny().bob()) {
            this.a(C03056_aHI.N04018_a.INFO, C01883_LC.b("A connection is being established with our Voice platform, please wait", new Object[0]));
            return false;
        }
        C06223_yM c06223_yM = c06227_yQ.Ac();
        C04976_azl c04976_azl = C04966_azb.bnz();
        Optional<C04968_azd> optional = c04976_azl.bon();
        if (optional.isPresent()) {
            c06227_yQ.a((C06223_yM)new C06215_yE(c06223_yM, optional.get()), true);
        } else {
            c06227_yQ.a((C06223_yM)new C06213_yC(c06223_yM, c04976_azl.bop()), true);
        }
        return true;
    }

    public void a(C03056_aHI.N04018_a n04018_a, String string) {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(n04018_a).lM(C01883_LC.b("Voice", new Object[0])).lN(string).byT());
    }

    public void a(C04942_azD c04942_azD, int n) {
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        if (list.contains("premiumplus")) {
            if (n >= c04942_azD.boF()) {
                this.a(C03056_aHI.N04018_a.INFO, C01883_LC.b("Your room has reached its maximum capacity of {0} connected users.", c04942_azD.boF()));
            }
            return;
        }
        boolean bl = list.contains("insider");
        String string = bl ? "Premium" : "Free";
        String string2 = bl ? "Premium+" : "Premium";
        String string3 = bl ? C05272_gP.zG.nz() : C05272_gP.zF.nz();
        String string4 = "";
        if (n >= c04942_azD.boF()) {
            string4 = C01883_LC.b("Your room has reached its maximum capacity!{0}", "\n\n");
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Attention!", new Object[0])).lN(string4 + C01883_LC.b("{0} users are limited to a maximum of {1} players in their Voice room.{2}Upgrade your rank to increase the limit.", string, c04942_azD.boF(), "\n\n")).e(C01883_LC.b("Upgrade to {0}", string2), () -> C05125_db.minecraft.dI("https://store.badlion.net/category/premium")).lO(string3).aC(TimeUnit.SECONDS.toMillis(10L)).byT());
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("Push to Talk", new Object[0]), this.pushToTalk, null));
        Runnable runnable = () -> {
            C06213_yC c06213_yC = C05125_db.getInstance().fI().r(C06213_yC.class);
            C04976_azl c04976_azl = C04966_azb.bnz();
            if (c06213_yC != null) {
                c06213_yC.b(c04976_azl.bop());
            } else {
                C06215_yE c06215_yE = C05125_db.getInstance().fI().r(C06215_yE.class);
                if (c06215_yE != null) {
                    C04966_azb.bnz().bon().ifPresent(c06215_yE::b);
                }
            }
        };
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("Toggle Mute", new Object[0]), this.toggleMute, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.bnk();
                runnable.run();
                return true;
            }
            return false;
        })));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("Toggle Deafen", new Object[0]), this.toggleDeafen, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.bnl();
                runnable.run();
                return true;
            }
            return false;
        })));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("Open Voice Mod", new Object[0]), this.openSettings, (Function<Boolean, Boolean>)((Function)bl -> {
            C06223_yM c06223_yM;
            if (bl.booleanValue() && ((c06223_yM = C05125_db.getInstance().fI().Ac()) == null || !c06223_yM.zv())) {
                C05125_db.getInstance().fI().d(new C06216_yF(null));
                return true;
            }
            return false;
        })));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("Open my Room", new Object[0]), this.openMyRoom, (Function<Boolean, Boolean>)((Function)bl -> {
            C06223_yM c06223_yM;
            if (bl.booleanValue() && ((c06223_yM = C05125_db.getInstance().fI().Ac()) == null || !c06223_yM.zv())) {
                this.bnh();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        C04966_azb.bny().gV(bl);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.WORLD_LOAD);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.setShowInModslist(true);
        this.zc();
        C04966_azb.bny().gV(this.isEnabled());
    }

    public void zc() {
        C04974_azj c04974_azj = C04966_azb.bny();
        if (!c04974_azj.bob()) {
            return;
        }
        c04974_azj.a(this.mode, this.voiceThreshold);
        c04974_azj.c(this.inputDevice);
        c04974_azj.d(this.outputDevice);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT && this.isEnabled() && C04966_azb.bny().bob()) {
            C04966_azb.bny().bnY();
            C04966_azb.bnz().bnY();
        }
        if (event instanceof C05206_fC) {
            if (!this.isEnabled() || !C04966_azb.bny().bob()) {
                return;
            }
            Optional<C04968_azd> optional = C04966_azb.bnz().bon();
            if (!optional.isPresent()) {
                return;
            }
            String string = C01883_LC.b("You have {0} players in your voice room", optional.get().bnJ().size());
            boolean bl = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm();
            this.fd(bl);
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
            this.a(this.renderStringId, C06942_ab.mp(string));
            this.fe(bl);
        }
        if (event instanceof C05227_fX && this.isEnabled() && C04966_azb.bny().bob()) {
            C04966_azb.bny().boi().c(this);
        }
        if (event instanceof C05212_fI && this.isEnabled() && C04966_azb.bny().bob()) {
            C04966_azb.bny().boi().bnQ();
        }
    }

    public boolean bni() {
        return C04966_azb.bny().boc();
    }

    public boolean bnj() {
        return C04966_azb.bny().bod();
    }

    public void gR(boolean bl) {
        C04966_azb.bny().gW(bl);
    }

    public void gS(boolean bl) {
        C04966_azb.bny().gX(bl);
    }

    public void bnk() {
        this.gR(!this.bni());
    }

    public void bnl() {
        this.gS(!this.bnj());
    }

    public C05295_gm bnm() {
        return this.pushToTalk;
    }

    public C05295_gm bnn() {
        return this.toggleDeafen;
    }

    public C05295_gm bno() {
        return this.toggleMute;
    }

    public C05295_gm bnp() {
        return this.openSettings;
    }

    public C05295_gm bnq() {
        return this.openMyRoom;
    }

    @NotNull
    public C04909_ayX bnr() {
        return this.mode;
    }

    public void a(@NotNull C04909_ayX c04909_ayX) {
        this.mode = c04909_ayX;
        C04966_azb.bny().a(c04909_ayX, this.voiceThreshold);
    }

    public float bns() {
        return this.voiceThreshold;
    }

    public void dG(float f2) {
        this.voiceThreshold = f2;
        C04966_azb.bny().a(this.mode, f2);
    }

    @NotNull
    public C04911_ayZ bnt() {
        return this.inputDevice;
    }

    public boolean a(C04911_ayZ c04911_ayZ) {
        if (c04911_ayZ == null) {
            c04911_ayZ = C04974_azj.coV;
        }
        if (C04966_azb.bny().c(c04911_ayZ)) {
            this.inputDevice = c04911_ayZ;
            return true;
        }
        return false;
    }

    @NotNull
    public C04911_ayZ bnu() {
        return this.outputDevice;
    }

    public boolean b(C04911_ayZ c04911_ayZ) {
        if (c04911_ayZ == null) {
            c04911_ayZ = C04974_azj.coV;
        }
        if (C04966_azb.bny().d(c04911_ayZ)) {
            this.outputDevice = c04911_ayZ;
            return true;
        }
        return false;
    }

    public C04911_ayZ[] bnv() {
        ArrayList<C04911_ayZ> arrayList = new ArrayList<C04911_ayZ>();
        arrayList.add(C04974_azj.coV);
        if (C04966_azb.bny().bob()) {
            C04966_azb.bny().boe().getInputDevices().stream().map(audioDevice -> new C04911_ayZ(audioDevice.getDeviceName())).forEach(arrayList::add);
        }
        return arrayList.toArray(new C04911_ayZ[0]);
    }

    public C04911_ayZ[] bnw() {
        ArrayList<C04911_ayZ> arrayList = new ArrayList<C04911_ayZ>();
        arrayList.add(C04974_azj.coV);
        if (C04966_azb.bny().bob()) {
            C04966_azb.bny().boe().getOutputDevices().stream().map(audioDevice -> new C04911_ayZ(audioDevice.getDeviceName())).forEach(arrayList::add);
        }
        return arrayList.toArray(new C04911_ayZ[0]);
    }

    public void gT(boolean bl) {
        long l;
        if (bl && (l = System.currentTimeMillis()) - this.coF >= TimeUnit.SECONDS.toMillis(20L)) {
            this.coF = l;
            C04966_azb.bnA().L(new C04952_azN());
        }
    }

    public MutableBoolean bnx() {
        return this.enableProximityChat;
    }

    public static C04974_azj bny() {
        if (coC == null) {
            coC = new C04974_azj();
        }
        return coC;
    }

    public static C04976_azl bnz() {
        if (coD == null) {
            coD = new C04976_azl(C04966_azb.bnA(), C04966_azb.bny());
        }
        return coD;
    }

    public static C03183_aJd bnA() {
        if (coE == null) {
            coE = new C03183_aJd(new C03188_aJi("voiceservice", "voice-service"));
        }
        return coE;
    }

    public static C04966_azb bnB() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getVoiceMod();
    }
}

