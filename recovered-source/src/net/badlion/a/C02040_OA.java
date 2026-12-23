/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02041_OB;
import net.badlion.a.C02042_OC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02755_aBZ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03072_aHY;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03127_aIa;
import net.badlion.a.C03128_aIb;
import net.badlion.a.C03129_aIc;
import net.badlion.a.C03130_aId;
import net.badlion.a.C03131_aIe;
import net.badlion.a.C03132_aIf;
import net.badlion.a.C03133_aIg;
import net.badlion.a.C03134_aIh;
import net.badlion.a.C03135_aIi;
import net.badlion.a.C03143_aIq;
import net.badlion.a.C03144_aIr;
import net.badlion.a.C03145_aIs;
import net.badlion.a.C03146_aIt;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02040_OA {
    private static final Logger LOGGER = LogManager.getLogger(C02040_OA.class);
    private final C02046_OG kq;
    private boolean aDx = false;

    public C02040_OA(C02046_OG c02046_OG) {
        this.kq = c02046_OG;
    }

    public void a(C03143_aIq c03143_aIq) {
        if (!c03143_aIq.isSuccess()) {
            String string;
            switch (c03143_aIq.getErrorMessage()) {
                case "UNKNOWN_ERROR": {
                    string = C01883_LC.b("An unknown party error occurred.", new Object[0]);
                    break;
                }
                case "USER_NOT_FOUND": {
                    string = C01883_LC.b("Given username does not exist!", new Object[0]);
                    break;
                }
                case "SAME_USER": {
                    string = C01883_LC.b("You can't invite yourself to a party!", new Object[0]);
                    break;
                }
                case "DISABLED_REQUESTS": {
                    string = C01883_LC.b("This user has disabled party requests!", new Object[0]);
                    break;
                }
                case "NOT_FRIENDS": {
                    string = C01883_LC.b("This user only accepts party invites from friends!", new Object[0]);
                    break;
                }
                case "NOT_ONLINE": {
                    string = C01883_LC.b("The player you tried to invite is not online.", new Object[0]);
                    break;
                }
                case "NOT_LEADER": {
                    string = C01883_LC.b("You are not the party leader!", new Object[0]);
                    break;
                }
                case "ALREADY_IN_PARTY": {
                    string = C01883_LC.b("The player you tried to invite is already in your party!", new Object[0]);
                    break;
                }
                case "ALREADY_INVITE_PENDING": {
                    string = C01883_LC.b("You already have a pending invite for this player!", new Object[0]);
                    break;
                }
                case "PARTY_FULL": {
                    string = C01883_LC.b("Your party is currently full.", new Object[0]);
                    break;
                }
                default: {
                    string = C01883_LC.b("Couldn't invite player {0}: {1}", c03143_aIq.bzh(), c03143_aIq.getErrorMessage());
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        this.kq.Ru().add(new C03069_aHV(c03143_aIq.bzm(), null, null, c03143_aIq.bzv(), c03143_aIq.bzh()));
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("Sent a party invite to {0}, they have 30 seconds to accept.", c03143_aIq.bzh())).a(C03056_aHI.N04018_a.SUCCESS).byT());
        this.kq.RA();
    }

    public void a(C03130_aId c03130_aId) {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("You have been invited to join {0}'s party!", c03130_aId.bzf())).a(C03056_aHI.N04018_a.INFO).aC(25000L).e(C01883_LC.b("Accept", new Object[0]), new C02042_OC(this, c03130_aId)).e(C01883_LC.b("Deny", new Object[0]), new C02041_OB(this, c03130_aId)).byT());
        this.kq.Ru().add(new C03069_aHV(c03130_aId.bzm(), c03130_aId.bzn(), c03130_aId.bzf(), null, null));
        this.kq.RA();
    }

    public void a(C03129_aIc c03129_aIc) {
        C03069_aHV c03069_aHV = this.kq.n(c03129_aIc.bzm());
        if (c03069_aHV != null) {
            if (c03069_aHV.bze() != null) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("The party invite from {0}'s party has expired.", c03069_aHV.bzf())).a(C03056_aHI.N04018_a.INFO).byT());
            } else {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("The party invite to {0} has expired.", c03069_aHV.bzh())).a(C03056_aHI.N04018_a.INFO).byT());
            }
            this.kq.Ru().remove(c03069_aHV);
            this.kq.RA();
        }
    }

    public void a(C03132_aIf c03132_aIf) {
        C03069_aHV c03069_aHV = this.kq.n(c03132_aIf.bzm());
        if (c03069_aHV != null) {
            if (!c03132_aIf.bzp()) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("{0} denied your party invite.", c03069_aHV.bzh())).a(C03056_aHI.N04018_a.INFO).byT());
            }
            this.kq.Ru().remove(c03069_aHV);
            this.kq.RA();
        }
    }

    public void a(C03144_aIr c03144_aIr) {
        if (!c03144_aIr.isSuccess()) {
            String string;
            switch (c03144_aIr.getErrorMessage()) {
                case "INVALID_INVITE": {
                    string = C01883_LC.b("The invite is invalid or might have expired.", new Object[0]);
                    break;
                }
                case "SENDER_NOT_LEADER": {
                    string = C01883_LC.b("The player who invited you is no longer the party leader!", new Object[0]);
                    break;
                }
                case "PARTY_FULL": {
                    string = C01883_LC.b("The party you tried to join is currently full.", new Object[0]);
                    break;
                }
                default: {
                    string = C01883_LC.b("An error occurred while responding to this invite!", new Object[0]);
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        C03069_aHV c03069_aHV = this.kq.n(c03144_aIr.bzm());
        if (c03069_aHV != null) {
            this.kq.Ru().remove(c03069_aHV);
            this.kq.RA();
        }
    }

    public void a(C03128_aIb c03128_aIb) {
        C03071_aHX c03071_aHX = this.kq.Rv().O(c03128_aIb.bzk());
        boolean bl = c03128_aIb.bzk().equals(Launch.BADLION_UUID);
        switch (c03128_aIb.getState()) {
            case "KICKED": {
                if (bl) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("You have been kicked from {0}'s party!", this.kq.Rv().bzb().getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
                    break;
                }
                if (c03071_aHX == null) break;
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("{0} has been kicked from the party.", c03071_aHX.getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
                break;
            }
            case "TIMEOUT": {
                if (bl) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("You have been kicked from the party for being AFK!", this.kq.Rv().bzb().getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
                    break;
                }
                if (c03071_aHX == null || !C05125_db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) break;
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("{0} was kicked from the party for being AFK!", c03071_aHX.getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
                break;
            }
            default: {
                if (c03071_aHX == null || !C05125_db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) break;
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("{0} left the party!", c03071_aHX.getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
            }
        }
        if (bl) {
            this.kq.a((C03068_aHU)null);
        } else {
            this.kq.Rv().P(c03128_aIb.bzk());
            C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().u(c03128_aIb.bzk());
        }
        this.kq.RA();
    }

    public void a(C03146_aIt c03146_aIt) {
        if (!c03146_aIt.isSuccess() || this.kq.Rv() == null) {
            String string;
            if (this.kq.Rv() == null) {
                string = C01883_LC.b("No party has been created yet!", new Object[0]);
            } else {
                switch (c03146_aIt.getErrorMessage()) {
                    case "NOT_LEADER": {
                        string = C01883_LC.b("You are not the party leader!", new Object[0]);
                        break;
                    }
                    case "NO_PARTY": {
                        string = C01883_LC.b("You are not currently in a party!", new Object[0]);
                        break;
                    }
                    case "NOT_IN_PARTY": {
                        string = C01883_LC.b("The player you tried to kick is not in your party!", new Object[0]);
                        break;
                    }
                    default: {
                        string = C01883_LC.b("An error occurred while kicking the player!", new Object[0]);
                    }
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
    }

    public void c(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess() || this.kq.Rv() == null) {
            String string;
            if (this.kq.Rv() == null) {
                string = C01883_LC.b("No party has been created yet!", new Object[0]);
            } else {
                switch (c02755_aBZ.getErrorMessage()) {
                    case "NO_PARTY": {
                        string = C01883_LC.b("You are not currently in a party!", new Object[0]);
                        break;
                    }
                    case "NOT_IN_PARTY": {
                        string = C01883_LC.b("The player you tried to kick is not in your party!", new Object[0]);
                        break;
                    }
                    default: {
                        string = C01883_LC.b("An error occurred while leaving the party!", new Object[0]);
                    }
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("You left the party!", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
        this.kq.a((C03068_aHU)null);
        this.kq.RA();
    }

    public void d(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess() || this.kq.Rv() == null) {
            String string;
            if (this.kq.Rv() == null) {
                string = C01883_LC.b("No party has been created yet!", new Object[0]);
            } else {
                switch (c02755_aBZ.getErrorMessage()) {
                    case "NO_PARTY": {
                        string = C01883_LC.b("You are not currently in a party!", new Object[0]);
                        break;
                    }
                    case "NOT_LEADER": {
                        string = C01883_LC.b("You are not the party leader!", new Object[0]);
                        break;
                    }
                    default: {
                        string = C01883_LC.b("An error occurred while disbanding the party!", new Object[0]);
                    }
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    public void a(C03134_aIh c03134_aIh) {
        if (c03134_aIh.bzs() != null) {
            this.kq.a(c03134_aIh.bzs());
            this.kq.RA();
        }
    }

    public void a(C03133_aIg c03133_aIg) {
        Object object;
        if (c03133_aIg.bzr() != C03072_aHY.MEMBER) {
            object = C01883_LC.b("{0} is now a {1}.", c03133_aIg.getUsername(), c03133_aIg.bzr().getName());
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN((String)object).a(C03056_aHI.N04018_a.INFO).byT());
        }
        if ((object = this.kq.Rv()) == null) {
            return;
        }
        C03071_aHX c03071_aHX = ((C03068_aHU)object).O(c03133_aIg.bzo());
        if (c03071_aHX == null) {
            return;
        }
        if (c03133_aIg.bzr() == C03072_aHY.LEADER) {
            C03071_aHX c03071_aHX2 = ((C03068_aHU)object).bzb();
            if (c03071_aHX2 != null) {
                c03071_aHX2.a(C03072_aHY.MEMBER);
            }
            ((C03068_aHU)object).a(c03071_aHX);
            c03071_aHX.a(c03133_aIg.bzr());
        } else {
            c03071_aHX.a(c03133_aIg.bzr());
        }
        this.kq.RA();
    }

    public void a(C03131_aIe c03131_aIe) {
        if (!c03131_aIe.bzo().equals(Launch.BADLION_UUID)) {
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("{0} has joined the party!", c03131_aIe.getUsername())).a(C03056_aHI.N04018_a.INFO).byT());
            }
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("You joined the party!", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        }
    }

    public void a(C03127_aIa c03127_aIa) {
        String string;
        switch (c03127_aIa.getReason()) {
            case "NO_LEADER": {
                string = C01883_LC.b("The party has been disbanded because there's no leader available.", new Object[0]);
                break;
            }
            case "1_USER": {
                string = C01883_LC.b("The party has been disbanded because you are the only user left.", new Object[0]);
                break;
            }
            default: {
                string = C01883_LC.b("The party has been disbanded!", new Object[0]);
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.WARNING).byT());
        this.kq.a((C03068_aHU)null);
        this.kq.RA();
    }

    public void b(C03146_aIt c03146_aIt) {
        if (!c03146_aIt.isSuccess() || this.kq.Rv() == null) {
            String string;
            if (this.kq.Rv() == null) {
                string = C01883_LC.b("No party has been created yet!", new Object[0]);
            } else {
                switch (c03146_aIt.getErrorMessage()) {
                    case "NOT_LEADER": {
                        string = C01883_LC.b("You are not the party leader!", new Object[0]);
                        break;
                    }
                    case "NO_PARTY": {
                        string = C01883_LC.b("You are not currently in a party!", new Object[0]);
                        break;
                    }
                    case "NOT_IN_PARTY": {
                        string = C01883_LC.b("The player you tried to kick is not in your party!", new Object[0]);
                        break;
                    }
                    case "SAME_ROLE": {
                        string = C01883_LC.b("The player already has this party role.", new Object[0]);
                        break;
                    }
                    default: {
                        string = C01883_LC.b("An error occurred while changing roles for the player!", new Object[0]);
                    }
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        C03071_aHX c03071_aHX = this.kq.Rv().O(c03146_aIt.bzo());
        if (c03071_aHX != null) {
            String string = C01883_LC.b("Made the user {0} a {1}.", c03071_aHX.getUsername(), c03071_aHX.bzi().getName());
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.INFO).byT());
        }
    }

    public void e(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess()) {
            String string = C01883_LC.b("Something went wrong updating your party team state.", new Object[0]);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            LOGGER.error("Team change response failed: " + c02755_aBZ.getErrorMessage());
        }
    }

    public void f(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess()) {
            LOGGER.error("Data sync response failed: " + c02755_aBZ.getErrorMessage());
        }
    }

    public void a(C03135_aIi c03135_aIi) {
        C03073_aHZ c03073_aHZ = c03135_aIi.bzt();
        switch (c03073_aHZ.bzj().toLowerCase(Locale.ROOT)) {
            case "dungeon-score-calculator": {
                C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDj().h(c03135_aIi.bzo(), c03073_aHZ.getData());
                break;
            }
            case "skyblock-auto-location-share": {
                C04083_ait.bhY.h(c03135_aIi.bzo(), c03073_aHZ.getData());
                break;
            }
            case "dungeon-secret-guide": {
                C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCM().h(c03135_aIi.bzo(), c03073_aHZ.getData());
                break;
            }
            case "party-fights": {
                this.kq.Rz().a(c03135_aIi.bzo(), c03073_aHZ);
                break;
            }
            case "tactical-marker": {
                C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().h(c03135_aIi.bzo(), c03073_aHZ.getData());
                break;
            }
            case "team-marker-position": {
                C03071_aHX c03071_aHX = this.kq.Rv().O(c03135_aIi.bzo());
                C05125_db.getInstance().getWrapper().getActiveModProfile().getTeamMarker().a(c03135_aIi.bzo(), c03073_aHZ.getData(), c03071_aHX);
                break;
            }
            case "waypoints-sync": {
                if (c03135_aIi.bzo().equals(C05125_db.getInstance().getWrapper().getBadlionUUID())) break;
                C05125_db.getInstance().getWrapper().getActiveModProfile().getWaypoints().kZ(c03073_aHZ.getData());
            }
        }
    }

    public void a(C03145_aIs c03145_aIs) {
        if (!c03145_aIs.isSuccess()) {
            String string = "LOAD_FAILED".equals(c03145_aIs.getErrorMessage()) ? C01883_LC.b("The party settings failed to load!", new Object[0]) : C01883_LC.b("An error occurred while loading your settings!", new Object[0]);
            if (!this.aDx) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
                this.aDx = true;
            }
            return;
        }
        this.kq.dq(true);
        C05125_db.getInstance().getWrapper().getActiveModProfile().setRemotePartySettings(c03145_aIs.bzw());
        this.kq.Ry().Ro();
    }

    public void g(C02755_aBZ c02755_aBZ) {
        if (!c02755_aBZ.isSuccess()) {
            String string = C01883_LC.b("An error occurred while updating your party settings!", new Object[0]);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
            LOGGER.error("Failed to update party user settings: " + c02755_aBZ.getErrorMessage());
            return;
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Parties", new Object[0])).lN(C01883_LC.b("Your party settings were updated.", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
    }

    static /* synthetic */ C02046_OG a(C02040_OA c02040_OA) {
        return c02040_OA.kq;
    }
}

