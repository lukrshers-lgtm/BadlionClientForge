/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinEventCallback
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C04965_aza;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04967_azc;
import net.badlion.a.C04968_azd;
import net.badlion.a.C04970_azf;
import net.badlion.a.C04974_azj;
import net.badlion.a.C05125_db;
import net.badlion.a.C06213_yC;
import net.badlion.a.C06215_yE;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.odin.OdinEventCallback;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C04975_azk
extends OdinEventCallback {
    private static final Logger LOGGER = LogManager.getLogger(C04975_azk.class);
    private static final UUID cpm = new UUID(0L, 0L);
    private final C04974_azj coC;

    public C04975_azk(C04974_azj c04974_azj) {
        this.coC = c04974_azj;
    }

    private C04968_azd au(long l) {
        C04968_azd c04968_azd = this.coC.bnX();
        if (c04968_azd == null) {
            return null;
        }
        if (l != c04968_azd.getHandle()) {
            return null;
        }
        return c04968_azd;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private C04970_azf g(byte[] byArray) {
        if (byArray == null || byArray.length == 0) {
            LOGGER.warn("Received empty peerUserData");
            return null;
        }
        try (InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(byArray));){
            C04970_azf c04970_azf = (C04970_azf)C05125_db.iR.fromJson((Reader)inputStreamReader, C04970_azf.class);
            C04970_azf.N06293_a n06293_a = (C04970_azf.N06293_a)C05125_db.iR.fromJson(c04970_azf.bnP(), C04970_azf.N06293_a.class);
            if (n06293_a != null) {
                c04970_azf.a(n06293_a);
                C04970_azf c04970_azf2 = c04970_azf;
                return c04970_azf2;
            }
            LOGGER.error("Error loading peer data, extra data is null! {}", (Object)c04970_azf.bnP());
            return null;
        }
        catch (Exception exception) {
            LOGGER.error("Error loading peer data", (Throwable)exception);
        }
        return null;
    }

    private boolean e(C04968_azd c04968_azd) {
        C06215_yE c06215_yE = C05125_db.getInstance().fI().r(C06215_yE.class);
        if (c06215_yE != null) {
            c06215_yE.b(c04968_azd);
            return true;
        }
        return false;
    }

    protected void handleLog(String string) {
        C04965_aza c04965_aza = new C04965_aza("eventCallback", "handleLog");
        c04965_aza.j("logMessage", string);
        c04965_aza.execute();
    }

    protected void handleRoomLog(long l, String string) {
        C04965_aza c04965_aza = new C04965_aza("eventCallback", "handleRoomLog");
        c04965_aza.j("roomHandle", l);
        c04965_aza.j("logMessage", string);
        c04965_aza.execute();
    }

    protected void handleJoined(long l, String string, byte[] byArray, String string2, long l2, String string3) {
        C05125_db.jp.m(() -> {
            C04968_azd c04968_azd = this.au(l);
            C04965_aza c04965_aza = new C04965_aza("eventCallback", "handleJoined");
            c04965_aza.j("roomHandle", l);
            c04965_aza.j("roomId", string);
            c04965_aza.j("customer", string2);
            c04965_aza.j("ownPeerId/handle", l2);
            c04965_aza.j("ownUserId", string3);
            c04965_aza.j("activeRoom", C04965_aza.d(c04968_azd));
            c04965_aza.execute();
            if (c04968_azd == null) {
                return;
            }
            C04967_azc c04967_azc = new C04967_azc(l2, C05125_db.minecraft.lT().getPlayerUUID());
            c04967_azc.a(new C04970_azf(this.coC.bof()));
            c04968_azd.bnJ().add(c04967_azc);
            this.f(c04968_azd);
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            c06227_yQ.o(C06213_yC.class);
            if (!this.e(c04968_azd)) {
                c06227_yQ.a((C06223_yM)new C06215_yE(c06227_yQ.Ac(), c04968_azd), true);
            }
        });
    }

    protected void handlePeerJoined(long l, long l2, byte[] byArray, String string) {
        UUID uUID;
        try {
            uUID = UUID.fromString(string);
        }
        catch (Exception exception) {
            LOGGER.error("Error parsing userId {} {} {}", (Object)l, (Object)l2, (Object)string, (Object)exception);
            return;
        }
        if (cpm.equals(uUID)) {
            return;
        }
        if (this.coC.b(l, uUID, l2)) {
            return;
        }
        C04970_azf c04970_azf = this.g(byArray);
        C05125_db.jp.m(() -> {
            C04968_azd c04968_azd = this.au(l);
            C04965_aza c04965_aza = new C04965_aza("eventCallback", "handlePeerJoined");
            c04965_aza.j("roomHandle", l);
            c04965_aza.j("peerId/handle", l2);
            c04965_aza.j("userId", string);
            c04965_aza.j("activeRoom", C04965_aza.d(c04968_azd));
            if (c04968_azd == null) {
                c04965_aza.execute();
                return;
            }
            C04967_azc c04967_azc = new C04967_azc(l2, uUID);
            if (c04970_azf != null) {
                c04967_azc.a(c04970_azf);
                c04965_aza.j("peerData", C04965_aza.d(c04967_azc));
            } else {
                LOGGER.warn("Null loaded peer data {} {} {}", (Object)l, (Object)l2, (Object)string);
            }
            c04968_azd.bnJ().add(c04967_azc);
            this.f(c04968_azd);
            this.e(c04968_azd);
            if (c04968_azd.bnK()) {
                C04966_azb.bnB().a(c04968_azd.bnI(), c04968_azd.bnJ().size());
            }
            c04965_aza.execute();
        });
    }

    protected void handlePeerUserDataChanged(long l, long l2, byte[] byArray) {
        C04970_azf c04970_azf = this.g(byArray);
        C05125_db.jp.m(() -> {
            C04968_azd c04968_azd = this.au(l);
            C04965_aza c04965_aza = new C04965_aza("eventCallback", "handlePeerUserDataChanged");
            c04965_aza.j("roomHandle", l);
            c04965_aza.j("peerId/handle", l2);
            c04965_aza.j("activeRoom", C04965_aza.d(c04968_azd));
            if (c04968_azd == null) {
                c04965_aza.execute();
                return;
            }
            if (c04970_azf == null) {
                LOGGER.error("Null peer data in handlePeerUserDataChanged {} {}", (Object)l, (Object)l2);
                c04965_aza.j("peerData", "Loaded peer data is null!");
            } else {
                Optional<C04967_azc> optional = c04968_azd.as(l2);
                if (optional.isPresent()) {
                    C04967_azc c04967_azc = optional.get();
                    c04967_azc.a(c04970_azf);
                    c04965_aza.j("peerData", C04965_aza.d(c04967_azc));
                } else {
                    new C04965_aza("eventCallback", "noPeerByHandle/handlePeerUserDataChanged").j("roomHandle", l).j("peerId/handle", l2).execute();
                }
            }
            c04965_aza.execute();
        });
    }

    protected void handlePeerLeft(long l, long l2) {
        if (this.coC.g(l, l2)) {
            return;
        }
        C05125_db.jp.m(() -> {
            C04968_azd c04968_azd = this.au(l);
            C04965_aza c04965_aza = new C04965_aza("eventCallback", "handlePeerLeft");
            c04965_aza.j("roomHandle", l);
            c04965_aza.j("peerId/handle", l2);
            c04965_aza.j("activeRoom", C04965_aza.d(c04968_azd));
            c04965_aza.execute();
            if (c04968_azd == null) {
                return;
            }
            if (c04968_azd.bnJ().removeIf(c04967_azc -> c04967_azc.getHandle() == l2)) {
                this.f(c04968_azd);
                this.e(c04968_azd);
            }
        });
    }

    protected void handleMediaActiveStateChanged(long l, long l2, long l3, boolean bl) {
        C05125_db.jp.m(() -> {
            C04968_azd c04968_azd = this.au(l);
            C04965_aza c04965_aza = new C04965_aza("eventCallback", "handleMediaActiveStateChanged");
            c04965_aza.j("roomHandle", l);
            c04965_aza.j("peerId/handle", l2);
            c04965_aza.j("mediaHandle", l3);
            c04965_aza.j("active", bl);
            c04965_aza.j("activeRoom", C04965_aza.d(c04968_azd));
            c04965_aza.execute();
            if (c04968_azd == null) {
                return;
            }
            c04968_azd.as(l2).ifPresent(c04967_azc -> c04967_azc.gU(bl));
        });
    }

    private void f(C04968_azd c04968_azd) {
        this.coC.at(c04968_azd.bnJ().size() == 1 ? System.currentTimeMillis() : -1L);
    }
}

