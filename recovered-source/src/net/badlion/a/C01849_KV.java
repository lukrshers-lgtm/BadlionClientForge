/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import net.badlion.a.C01850_KW;
import net.badlion.a.C01851_KX;
import net.badlion.a.C01852_KY;
import net.badlion.a.C01853_KZ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01907_La;
import net.badlion.a.C01909_Lc;
import net.badlion.a.C01910_Ld;
import net.badlion.a.C01911_Le;
import net.badlion.a.C01912_Lf;
import net.badlion.a.C01913_Lg;
import net.badlion.a.C01914_Lh;
import net.badlion.a.C01915_Li;
import net.badlion.a.C01916_Lj;
import net.badlion.a.C02755_aBZ;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02995_aGA;
import net.badlion.a.C02996_aGB;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03023_aGc;
import net.badlion.a.C03025_aGe;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C03027_aGg;
import net.badlion.a.C03028_aGh;
import net.badlion.a.C03031_aGk;
import net.badlion.a.C03046_aGz;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05110_dM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05401_im;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01849_KV {
    private static final Logger LOGGER = LogManager.getLogger(C01849_KV.class);
    public static final int aqH = 1000;
    public static final C03026_aGf[] aqI = new C03026_aGf[]{C03026_aGf.ONLINE, C03026_aGf.IDLE, C03026_aGf.DO_NOT_DISTURB, C03026_aGf.INVISIBLE};
    private static final String aqJ = "FETCH_LIST";
    private static final String aqK = "CHANGE_STATE";
    private static final String aqL = "FAVORITE";
    private static final String aqM = "UPDATE_SETTINGS";
    private static final String aqN = "CHANGE_SERVER";
    private final Executor aqO = C02777_aBv.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("Friend Thread #%d").build());
    private final List<C03022_aGb> aqP = new ArrayList<C03022_aGb>();
    private final List<C03027_aGg> aqQ = new ArrayList<C03027_aGg>();
    private boolean initialized = false;
    private C03022_aGb aqR;
    private C03025_aGe aqS = C03025_aGe.EVERYONE;

    public C03022_aGb LD() {
        return this.aqR;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public List<C03022_aGb> LE() {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            return new ArrayList<C03022_aGb>(this.aqP);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public List<C03027_aGg> LF() {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            return new ArrayList<C03027_aGg>(this.aqQ);
        }
    }

    public C03025_aGe LG() {
        return this.aqS;
    }

    public void b(C03026_aGf c03026_aGf) {
        this.aqR.c(c03026_aGf);
    }

    public void a(C03025_aGe c03025_aGe) {
        this.aqS = c03025_aGe;
    }

    public void LH() {
        this.aqR = new C03022_aGb(Launch.BADLION_USERNAME, Launch.BADLION_UUID, false, false);
        this.aqO.execute(new C01850_KW(this));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void cN(String string) {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            if (this.LI()) {
                return;
            }
            this.aqO.execute(new C01909_Lc(this, string));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(C03027_aGg c03027_aGg) {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            if (this.LI()) {
                return;
            }
            this.aqO.execute(new C01910_Ld(this, c03027_aGg));
        }
    }

    public void d(C03027_aGg c03027_aGg) {
        this.aqO.execute(new C01911_Le(this, c03027_aGg));
    }

    public void m(C03022_aGb c03022_aGb) {
        this.aqO.execute(new C01912_Lf(this, c03022_aGb));
    }

    public void n(C03022_aGb c03022_aGb) {
        this.aqO.execute(new C01913_Lg(this, c03022_aGb));
    }

    public void zc() {
        this.aqO.execute(new C01914_Lh(this));
    }

    public void cO(String string) {
        this.aqO.execute(new C01915_Li(this, string));
    }

    public void a(C03181_aJb c03181_aJb) {
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        switch (c03184_aJe.getType()) {
            case "FETCH_LIST_RESPONSE": {
                C02995_aGA c02995_aGA = (C02995_aGA)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02995_aGA.class);
                this.a(c02995_aGA);
                break;
            }
            case "CHANGE_STATE_RESPONSE": {
                C02996_aGB c02996_aGB = (C02996_aGB)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02996_aGB.class);
                this.a(c02996_aGB);
                break;
            }
            case "FAVORITE_RESPONSE": {
                C03046_aGz c03046_aGz = (C03046_aGz)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03046_aGz.class);
                this.a(c03046_aGz);
                break;
            }
            case "UPDATE_SETTINGS_RESPONSE": {
                C02755_aBZ c02755_aBZ = (C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02755_aBZ.class);
                this.a(c02755_aBZ);
                break;
            }
            case "CHANGE_STATE_MESSAGE": {
                C03031_aGk c03031_aGk = (C03031_aGk)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03031_aGk.class);
                this.a(c03031_aGk);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(C02995_aGA c02995_aGA) {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            this.aqP.clear();
            this.aqQ.clear();
            for (Map.Entry<UUID, C03023_aGc> object2 : c02995_aGA.bxK().entrySet()) {
                switch (object2.getValue().bxt()) {
                    case FRIEND: {
                        this.aqP.add(new C03022_aGb(object2.getKey(), object2.getValue()));
                        this.LJ();
                        break;
                    }
                    case PENDING: {
                        this.aqQ.add(new C03027_aGg(object2.getKey(), object2.getValue(), true));
                        break;
                    }
                    case REQUEST: {
                        this.aqQ.add(new C03027_aGg(object2.getKey(), object2.getValue(), false));
                    }
                }
            }
            Launch.BADLION_USERNAME = c02995_aGA.bxJ().getUsername();
            this.aqR = new C03022_aGb(Launch.BADLION_USERNAME, Launch.BADLION_UUID, false, false);
            this.aqR.c(c02995_aGA.bxJ().bxu());
            this.aqS = c02995_aGA.bxJ().bxx();
            C05110_dM c05110_dM = C05125_db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
            c05110_dM.jc().setValue(c02995_aGA.bxJ().bxy());
            c05110_dM.jf().setValue(c02995_aGA.bxJ().bxz());
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            int n = 0;
            Set<UUID> set = c05102_dE.hR();
            for (C03027_aGg c03027_aGg : this.aqQ) {
                if (!c03027_aGg.bxw() || !set.add(c03027_aGg.getUuid())) continue;
                ++n;
            }
            if (n != 0) {
                C05125_db.getInstance().fB();
                if (c05102_dE.hQ().booleanValue()) {
                    String string = n == 1 ? C01883_LC.b("You received a friend request while you were offline", new Object[0]) : C01883_LC.b("You received {0} new friend requests while you were offline", n);
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(string).a(C03056_aHI.N04018_a.INFO).byT());
                }
            }
            this.initialized = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(C02996_aGB c02996_aGB) {
        if (!c02996_aGB.isSuccess()) {
            this.handleError(c02996_aGB.getErrorMessage());
            return;
        }
        switch (c02996_aGB.bxL()) {
            case ADD: {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("You've sent a friend request to {0}", c02996_aGB.bxB().getName())).a(C03056_aHI.N04018_a.SUCCESS).byT());
                this.aqQ.add(new C03027_aGg(c02996_aGB.getUuid(), c02996_aGB.bxB(), false));
                this.i(true, false);
                C05125_db.getInstance().fu().hR().add(c02996_aGB.getUuid());
                C05125_db.getInstance().fB();
                break;
            }
            case ACCEPT_REQUEST: {
                List<C03022_aGb> list = this.aqP;
                synchronized (list) {
                    C03027_aGg c03027_aGg = this.d(c02996_aGB.getUuid());
                    if (c03027_aGg != null) {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("You are now friends with {0}", c03027_aGg.getUsername())).a(C03056_aHI.N04018_a.SUCCESS).byT());
                        this.aqQ.remove(c03027_aGg);
                        this.aqP.add(new C03022_aGb(c02996_aGB.getUuid(), c02996_aGB.bxB()));
                        this.LJ();
                        this.i(true, true);
                        C05125_db.getInstance().fu().hR().remove(c03027_aGg.getUuid());
                        C05125_db.getInstance().fB();
                    }
                    break;
                }
            }
            case DENY_REQUEST: {
                List<C03022_aGb> list = this.aqP;
                synchronized (list) {
                    C03027_aGg c03027_aGg = this.d(c02996_aGB.getUuid());
                    if (c03027_aGg != null) {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b(c03027_aGg.bxw() ? "Friend request with {0} has been denied" : "Friend request with {0} has been removed", c03027_aGg.getUsername())).a(C03056_aHI.N04018_a.SUCCESS).byT());
                        this.aqQ.remove(c03027_aGg);
                        this.i(true, false);
                        C05125_db.getInstance().fu().hR().remove(c03027_aGg.getUuid());
                        C05125_db.getInstance().fB();
                    }
                    break;
                }
            }
            case REMOVE: {
                List<C03022_aGb> list = this.aqP;
                synchronized (list) {
                    C03022_aGb c03022_aGb = this.e(c02996_aGB.getUuid());
                    if (c03022_aGb != null) {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("You are no longer friends with {0}", c03022_aGb.getUsername())).a(C03056_aHI.N04018_a.SUCCESS).byT());
                        this.aqP.remove(c03022_aGb);
                        this.i(false, true);
                    }
                    break;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(C03046_aGz c03046_aGz) {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            if (!c03046_aGz.isSuccess()) {
                this.handleError(c03046_aGz.getErrorMessage());
                return;
            }
            C03022_aGb c03022_aGb = this.e(c03046_aGz.bxI());
            if (c03022_aGb != null) {
                c03022_aGb.setFavorite(c03046_aGz.isFavorite());
                this.i(false, true);
            }
        }
    }

    private void a(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess()) {
            this.handleError(c02755_aBZ.getErrorMessage());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(C03031_aGk c03031_aGk) {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            C03023_aGc c03023_aGc = c03031_aGk.bxB();
            switch (c03031_aGk.bxA()) {
                case STATE: {
                    C03027_aGg c03027_aGg = this.d(c03031_aGk.getUuid());
                    if (c03027_aGg != null) {
                        if (c03023_aGc.bxt() == C03028_aGh.FRIEND) {
                            this.aqQ.remove(c03027_aGg);
                            this.aqP.add(new C03022_aGb(c03031_aGk.getUuid(), c03023_aGc));
                            this.LJ();
                            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("You are now friends with {0}", c03023_aGc.getName())).a(C03056_aHI.N04018_a.SUCCESS).byT());
                            this.i(true, true);
                            return;
                        }
                        if (c03023_aGc.bxt() == C03028_aGh.DENIED && !c03027_aGg.bxw()) {
                            this.aqQ.remove(c03027_aGg);
                            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("{0} denied your friend request", c03023_aGc.getName())).a(C03056_aHI.N04018_a.ERROR).byT());
                            this.i(true, false);
                            return;
                        }
                        return;
                    }
                    if (c03023_aGc.bxt() == C03028_aGh.PENDING) {
                        C03027_aGg c03027_aGg2 = new C03027_aGg(c03031_aGk.getUuid(), c03023_aGc, true);
                        this.aqQ.add(c03027_aGg2);
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("{0} sent you a friend request", c03023_aGc.getName())).a(C03056_aHI.N04018_a.SUCCESS).e(C01883_LC.b("Accept", new Object[0]), new C01851_KX(this, c03027_aGg2)).e(C01883_LC.b("Deny", new Object[0]), new C01916_Lj(this, c03027_aGg2)).byT());
                        this.i(true, false);
                        C05125_db.getInstance().fu().hR().add(c03031_aGk.getUuid());
                        C05125_db.getInstance().fB();
                        return;
                    }
                    C03022_aGb c03022_aGb = this.e(c03031_aGk.getUuid());
                    if (c03022_aGb == null || c03023_aGc.bxt() != C03028_aGh.REMOVED) break;
                    this.aqP.remove(c03022_aGb);
                    this.i(true, false);
                    return;
                }
                case STATUS: {
                    C03022_aGb c03022_aGb = this.e(c03031_aGk.getUuid());
                    if (c03022_aGb == null) break;
                    C05110_dM c05110_dM = C05125_db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
                    if (c05110_dM.jd().booleanValue() && (!c05110_dM.je().booleanValue() || c03022_aGb.isFavorite())) {
                        String string = null;
                        if (c03022_aGb.bxp() == C03026_aGf.ONLINE && (c03023_aGc.bxu() == C03026_aGf.INVISIBLE || c03023_aGc.bxu() == C03026_aGf.OFFLINE)) {
                            string = C01883_LC.b("{0} has logged off.", c03022_aGb.getUsername());
                        } else if ((c03022_aGb.bxp() == C03026_aGf.OFFLINE || c03022_aGb.bxp() == C03026_aGf.INVISIBLE) && c03023_aGc.bxu() == C03026_aGf.ONLINE) {
                            string = C01883_LC.b("{0} is now online.", c03022_aGb.getUsername());
                        }
                        if (string != null) {
                            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(string).a(C03056_aHI.N04018_a.INFO).byT());
                        }
                    }
                    c03022_aGb.c(c03023_aGc.bxu());
                    c03022_aGb.aB(c03023_aGc.bxr());
                    this.LJ();
                    this.i(false, true);
                    break;
                }
                case SERVER: {
                    C03022_aGb c03022_aGb = this.e(c03031_aGk.getUuid());
                    if (c03022_aGb == null) break;
                    c03022_aGb.lH(c03023_aGc.getServer());
                    this.i(false, true);
                }
            }
        }
    }

    private void handleError(String string) {
        String string2 = "";
        switch (string) {
            case "rate_limited": {
                string2 = C01883_LC.b("Please wait before doing this action again", new Object[0]);
                break;
            }
            case "failed": {
                string2 = C01883_LC.b("Failed to do this action. Please try again.", new Object[0]);
                break;
            }
            case "ERR_ALREADY_FRIENDS": {
                string2 = C01883_LC.b("You are already friends.", new Object[0]);
                break;
            }
            case "ERR_ALREADY_REQUESTED": {
                string2 = C01883_LC.b("You have already sent a request to this person.", new Object[0]);
                break;
            }
            case "ERR_CANNOT_ACCEPT": {
                string2 = C01883_LC.b("You can't accept that request.", new Object[0]);
                break;
            }
            case "ERR_INVALID_STATE": {
                string2 = C01883_LC.b("Invalid changed state.", new Object[0]);
                break;
            }
            case "ERR_INVALID_UUID_OR_USERNAME": {
                string2 = C01883_LC.b("Invalid friend UUID / Username sent to server.", new Object[0]);
                break;
            }
            case "ERR_MAX_FRIENDS": {
                string2 = C01883_LC.b("You have reached the maximum friend list limit.", new Object[0]);
                break;
            }
            case "ERR_MAX_FRIENDS_OTHER": {
                string2 = C01883_LC.b("This user has reached the maximum friend list limit.", new Object[0]);
                break;
            }
            case "ERR_NO_PENDING_REQUEST": {
                string2 = C01883_LC.b("You have no pending request with this person.", new Object[0]);
                break;
            }
            case "ERR_NO_RELATIONSHIP": {
                string2 = C01883_LC.b("You have no existing relationship with that player.", new Object[0]);
                break;
            }
            case "ERR_REQUESTS_DISABLED": {
                string2 = C01883_LC.b("This user has friend requests disabled.", new Object[0]);
                break;
            }
            case "ERR_SELF_RELATION": {
                string2 = C01883_LC.b("You can't have any relationship with yourself.", new Object[0]);
                break;
            }
            case "ERR_UNKNOWN": {
                string2 = C01883_LC.b("An unknown error occurred.", new Object[0]);
                break;
            }
            case "ERR_WAIT_RESEND": {
                string2 = C01883_LC.b("You must wait a minute to resend a friend request.", new Object[0]);
            }
        }
        if (string2.isEmpty()) {
            string2 = C01883_LC.b("An unknown error occurred.", new Object[0]);
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(string2).a(C03056_aHI.N04018_a.WARNING).byT());
    }

    private boolean LI() {
        if (this.aqP.size() >= 1000) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Friends", new Object[0])).lN(C01883_LC.b("You have reached the maximum friend list limit ({0} friends).", 1000)).a(C03056_aHI.N04018_a.ERROR).byT());
            return true;
        }
        return false;
    }

    private void i(boolean bl, boolean bl2) {
        if (!C05125_db.minecraft.isMainThread()) {
            C05125_db.minecraft.q(new C01852_KY(this, bl, bl2));
            return;
        }
        C05401_im c05401_im = C05125_db.getInstance().fI().r(C05401_im.class);
        if (c05401_im != null) {
            C05401_im c05401_im2 = c05401_im;
            if (bl) {
                c05401_im2.ps();
            }
            if (bl2) {
                c05401_im2.pr();
            }
        }
    }

    private void a(C03184_aJe c03184_aJe) {
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "friendservice", C05125_db.iR.toJsonTree((Object)c03184_aJe).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        LOGGER.debug("Sending request to friend service: " + string);
        C05125_db.jp.l(new C01853_KZ(this, string));
    }

    private C03027_aGg d(UUID uUID) {
        for (C03027_aGg c03027_aGg : this.aqQ) {
            if (!c03027_aGg.getUuid().equals(uUID)) continue;
            return c03027_aGg;
        }
        return null;
    }

    public C03022_aGb e(UUID uUID) {
        for (C03022_aGb c03022_aGb : this.aqP) {
            if (!c03022_aGb.getUuid().equals(uUID)) continue;
            return c03022_aGb;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void LJ() {
        List<C03022_aGb> list = this.aqP;
        synchronized (list) {
            Collections.sort(this.aqP, new C01907_La(this));
        }
    }

    static /* synthetic */ boolean a(C01849_KV c01849_KV) {
        return c01849_KV.initialized;
    }

    static /* synthetic */ void a(C01849_KV c01849_KV, C03184_aJe c03184_aJe) {
        c01849_KV.a(c03184_aJe);
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    static /* synthetic */ C03022_aGb b(C01849_KV c01849_KV) {
        return c01849_KV.aqR;
    }

    static /* synthetic */ C03025_aGe c(C01849_KV c01849_KV) {
        return c01849_KV.aqS;
    }

    static /* synthetic */ void a(C01849_KV c01849_KV, boolean bl, boolean bl2) {
        c01849_KV.i(bl, bl2);
    }
}

