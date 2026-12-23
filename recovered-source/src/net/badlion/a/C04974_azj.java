/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinEventCallback
 *  net.badlion.odin.OdinNative
 *  net.badlion.odin.settings.AudioDeviceList
 *  net.badlion.odin.settings.AudioDeviceList$AudioDevice
 *  net.badlion.odin.settings.OdinSettings
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04909_ayX;
import net.badlion.a.C04911_ayZ;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04965_aza;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04968_azd;
import net.badlion.a.C04969_aze;
import net.badlion.a.C04970_azf;
import net.badlion.a.C04972_azh;
import net.badlion.a.C04975_azk;
import net.badlion.a.C05125_db;
import net.badlion.a.C06216_yF;
import net.badlion.a.C06257_yu;
import net.badlion.a.C06258_yv;
import net.badlion.odin.OdinEventCallback;
import net.badlion.odin.OdinNative;
import net.badlion.odin.settings.AudioDeviceList;
import net.badlion.odin.settings.OdinSettings;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C04974_azj {
    private static final Logger LOGGER = LogManager.getLogger(C04974_azj.class);
    public static final C04911_ayZ coV = new C04911_ayZ("System Default");
    private static final long coW = Duration.of(10L, ChronoUnit.MINUTES).toMillis();
    private static final long coX = Duration.of(15L, ChronoUnit.MINUTES).toMillis();
    private final OdinNative coY = OdinNative.getInstance();
    private final C04975_azk coZ = new C04975_azk(this);
    private boolean cpa = false;
    private boolean cpb = false;
    @Nullable
    private Boolean cpc = null;
    @Nullable
    private Boolean cpd = null;
    @Nullable
    private Boolean cpe = null;
    private boolean muted = false;
    private volatile boolean cpf = false;
    private C04969_aze cpg;
    private C04972_azh cph;
    private volatile long cpi = -1L;
    private volatile long cpj = -1L;
    private C04968_azd cpk = null;
    private C04970_azf.N06293_a cpl = null;

    boolean a(String string, C04942_azD c04942_azD) {
        if (!this.bob()) {
            this.cpk = null;
            return true;
        }
        if (this.cpk != null) {
            throw new IllegalStateException("Attempted to join room when activeRoom != null !");
        }
        if (!this.bnV()) {
            return false;
        }
        long l = this.coY.JoinRoom(string, 0.0f, 0.0f, 0.0f, true, false);
        if (l != -1L) {
            this.cpj = -1L;
            this.cpi = this.cpf ? System.currentTimeMillis() : -1L;
            this.cpk = new C04968_azd(l, c04942_azD);
        }
        new C04965_aza("odinBridge", "JoinRoom").j("roomHandle", l).execute();
        return l != -1L;
    }

    private boolean bnV() {
        String string = "";
        try {
            string = C05125_db.getInstance().fo().bzZ();
        }
        catch (Exception exception) {
            LOGGER.error("Error creating skin head", (Throwable)exception);
        }
        this.cpl = new C04970_azf.N06293_a(C05125_db.minecraft.lT().getUsername(), string);
        String string2 = C05125_db.iR.toJson((Object)this.cpl);
        if (!this.coY.UpdateUserExtraData(string2)) {
            new C04965_aza("eventCallback", "UpdateUserExtraData").j("success", false).j("json", string2).execute();
            return false;
        }
        return true;
    }

    boolean bnW() {
        if (!this.bob()) {
            this.cpk = null;
            return true;
        }
        if (this.cpk == null) {
            throw new IllegalStateException("Attempted to leave room when activeRoom == null !");
        }
        long l = this.cpk.getHandle();
        boolean bl = this.coY.LeaveRoom(l);
        if (bl) {
            this.cpj = -1L;
            this.cpi = -1L;
            this.cpk = null;
        }
        new C04965_aza("odinBridge", "LeaveRoom").j("roomHandle", l).j("success", bl).execute();
        return bl;
    }

    @Nullable
    C04968_azd bnX() {
        return this.cpk;
    }

    public void bnY() {
        if (!this.bob()) {
            return;
        }
        this.bnZ();
        this.boa();
        this.boh().update();
        this.boi().update();
    }

    private void bnZ() {
        if (this.cpk != null) {
            boolean bl;
            long l = System.currentTimeMillis();
            boolean bl2 = this.cpj >= 0L && l - this.cpj >= coW;
            boolean bl3 = bl = this.cpi >= 0L && l - this.cpi >= coX;
            if (bl2 || bl) {
                new C04965_aza("odinBridge", "autoDisconnect").j("roomHandle", this.cpk.getHandle()).j("timeSinceAlone", this.cpj).j("timeSinceDeafened", this.cpi).execute();
                C04966_azb.bnz().bom();
            }
        }
    }

    private void boa() {
        Boolean bl = this.muted;
        Boolean bl2 = this.cpf;
        Boolean bl3 = C05125_db.jG.k(C04966_azb.bnB().bnm().mh());
        if (bl != this.cpc || bl2 != this.cpd || bl3 != this.cpe) {
            this.cpc = bl;
            this.cpd = bl2;
            this.cpe = bl3;
            C04966_azb.coy.execute(() -> {
                if (!this.bob()) {
                    return;
                }
                boolean bl4 = this.coY.SetMuted(bl.booleanValue(), bl2.booleanValue(), bl3.booleanValue());
                if (!bl4) {
                    new C04965_aza("odinBridge", "SetMutedFailure").execute();
                }
            });
        }
    }

    private void reset() {
        this.cpe = null;
        this.cpd = null;
        this.cpc = null;
        this.cpk = null;
        this.cpj = -1L;
        this.cpi = -1L;
        this.boh().reset();
        this.boi().reset();
    }

    public void gV(boolean bl) {
        if (this.cpa) {
            return;
        }
        if (bl == this.cpb) {
            return;
        }
        if (bl) {
            this.start();
        } else {
            this.stop();
        }
    }

    private void start() {
        if (this.cpb || this.cpa) {
            return;
        }
        this.cpa = true;
        C04966_azb c04966_azb = C04966_azb.bnB();
        C04966_azb.coy.execute(() -> {
            try {
                Boolean bl = new C04965_aza("odinBridge", "Startup").d(() -> this.coY.Startup((OdinEventCallback)this.coZ, new OdinSettings(c04966_azb.bnr().toOdin(), c04966_azb.bns())));
                if (bl == null || !bl.booleanValue()) {
                    c04966_azb.a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Failed to connect to Voice platform", new Object[0]));
                    return;
                }
                AudioDeviceList audioDeviceList = this.boe();
                List list = audioDeviceList.getInputDevices();
                List list2 = audioDeviceList.getOutputDevices();
                if (list.isEmpty() || list2.isEmpty()) {
                    new C04965_aza("odinBridge", "StartupError").j("info", "No audio devices").j("inputDevices", list.size()).j("outputDevices", list2.size()).execute();
                    c04966_azb.a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Failed to initialize Voice Mod, no system audio devices found!", new Object[0]));
                    this.coY.Shutdown();
                    return;
                }
                C04911_ayZ c04911_ayZ = c04966_azb.bnt();
                C04911_ayZ c04911_ayZ2 = c04966_azb.bnu();
                Optional<AudioDeviceList.AudioDevice> optional = c04911_ayZ.aI(list);
                Optional<AudioDeviceList.AudioDevice> optional2 = c04911_ayZ2.aI(list2);
                if (!optional.isPresent()) {
                    new C04965_aza("odinBridge", "StartupWarning").j("info", "No odin input device '" + c04911_ayZ.getName() + "', reverting to default").execute();
                    c04966_azb.a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("No input audio device '{0}' found, reverting to {1}", c04911_ayZ.getName(), coV.getName()));
                    c04911_ayZ = coV;
                    optional = c04911_ayZ.aI(list);
                }
                if (!optional2.isPresent()) {
                    new C04965_aza("odinBridge", "StartupWarning").j("info", "No odin output device '" + c04911_ayZ2.getName() + "', reverting to default").execute();
                    c04966_azb.a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("No output audio device '{0}' found, reverting to {1}", c04911_ayZ2.getName(), coV.getName()));
                    c04911_ayZ2 = coV;
                    optional2 = c04911_ayZ2.aI(list2);
                }
                if (!optional.isPresent() || !optional2.isPresent()) {
                    new C04965_aza("odinBridge", "StartupError").j("info", "No odin audio devices").j("inputDevices", list.size()).j("outputDevices", list2.size()).j("targetInputDevice", c04911_ayZ.toString()).j("targetOutputDevice", c04911_ayZ2.toString()).j("odinInputDevice", optional.isPresent()).j("odinOutputDevice", optional2.isPresent()).execute();
                    c04966_azb.a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Failed to setup Voice Mod, invalid audio devices!", new Object[0]));
                    this.coY.Shutdown();
                    return;
                }
                try {
                    boolean bl2 = this.coY.SetAudioDevice(true, optional.get().getDeviceId());
                    boolean bl3 = this.coY.SetAudioDevice(false, optional2.get().getDeviceId());
                    new C04965_aza("odinBridge", "StartupInitDevices").j("inputDevice", bl2).j("outputDevice", bl3).execute();
                }
                finally {
                    C05125_db.jp.c(() -> {
                        this.cpb = true;
                        return true;
                    });
                }
            }
            finally {
                C05125_db.jp.m(() -> {
                    this.cpa = false;
                    new C04965_aza("odinBridge", "StartupPost").execute();
                    C06216_yF c06216_yF = C05125_db.getInstance().fI().r(C06216_yF.class);
                    if (c06216_yF != null) {
                        c06216_yF.zl();
                    }
                });
            }
        });
    }

    private void stop() {
        if (!this.cpb || this.cpa) {
            return;
        }
        if (C04966_azb.bnz().bon().isPresent()) {
            C04966_azb.bnz().bom();
        }
        this.cpa = true;
        new C04965_aza("odinBridge", "Shutdown").execute();
        this.cpb = false;
        C04966_azb.coy.execute(() -> {
            try {
                this.coY.Shutdown();
            }
            finally {
                C05125_db.jp.m(() -> {
                    this.reset();
                    this.cpa = false;
                    new C04965_aza("odinBridge", "ShutdownPost").execute();
                    C06216_yF c06216_yF = C05125_db.getInstance().fI().r(C06216_yF.class);
                    C05125_db.getInstance().fI().o(C06257_yu.class);
                    C05125_db.getInstance().fI().o(C06258_yv.class);
                    if (c06216_yF != null) {
                        c06216_yF.zl();
                    }
                });
            }
        });
    }

    public boolean bob() {
        return this.cpb && !this.cpa;
    }

    public boolean c(C04911_ayZ c04911_ayZ) {
        if (!this.bob()) {
            return true;
        }
        Optional<AudioDeviceList.AudioDevice> optional = c04911_ayZ.aI(this.coY.GetAudioDevices().getInputDevices());
        if (!optional.isPresent()) {
            new C04965_aza("odinBridge", "updateInputDevice").j("info", "No odin input device '" + c04911_ayZ.getName() + "'").execute();
            return false;
        }
        boolean bl = this.coY.SetAudioDevice(true, optional.get().getDeviceId());
        new C04965_aza("odinBridge", "updateInputDevice").j("success", bl).execute();
        return bl;
    }

    public boolean d(C04911_ayZ c04911_ayZ) {
        if (!this.bob()) {
            return true;
        }
        Optional<AudioDeviceList.AudioDevice> optional = c04911_ayZ.aI(this.coY.GetAudioDevices().getOutputDevices());
        if (!optional.isPresent()) {
            new C04965_aza("odinBridge", "updateOutputDevice").j("info", "No odin output device '" + c04911_ayZ.getName() + "'").execute();
            return false;
        }
        boolean bl = this.coY.SetAudioDevice(false, optional.get().getDeviceId());
        new C04965_aza("odinBridge", "updateOutputDevice").j("success", bl).execute();
        return bl;
    }

    public void a(C04965_aza c04965_aza) {
        c04965_aza.j("odinActive", this.cpb);
        c04965_aza.j("odinLoading", this.cpa);
    }

    public boolean boc() {
        return this.muted;
    }

    public boolean bod() {
        return this.cpf;
    }

    public void gW(boolean bl) {
        this.muted = bl;
    }

    public void gX(boolean bl) {
        this.cpf = bl;
        this.cpi = bl ? System.currentTimeMillis() : -1L;
    }

    public void a(C04909_ayX c04909_ayX, float f2) {
        if (!this.bob()) {
            return;
        }
        C04966_azb.coy.execute(() -> new C04965_aza("odinBridge", "UpdateSettings").j("setting", "micMode->" + c04909_ayX.toString()).j("setting", "voiceThreshold->" + f2).N(() -> {
            if (this.bob()) {
                this.coY.UpdateSettings(new OdinSettings(c04909_ayX.toOdin(), f2));
            }
        }));
    }

    boolean b(long l, UUID uUID, long l2) {
        this.boh().a(l, uUID, l2);
        this.boi().a(l, uUID, l2);
        return false;
    }

    boolean g(long l, long l2) {
        this.boh().f(l, l2);
        this.boi().f(l, l2);
        return false;
    }

    public AudioDeviceList boe() {
        return this.coY.GetAudioDevices();
    }

    C04970_azf.N06293_a bof() {
        return this.cpl;
    }

    void at(long l) {
        this.cpj = l;
    }

    public OdinNative bog() {
        return this.coY;
    }

    private C04969_aze boh() {
        if (this.cpg == null) {
            this.cpg = new C04969_aze(this);
        }
        return this.cpg;
    }

    public C04972_azh boi() {
        if (this.cph == null) {
            this.cph = new C04972_azh(this);
        }
        return this.cph;
    }
}

