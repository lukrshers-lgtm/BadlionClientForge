/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03183_aJd;
import net.badlion.a.C04940_azB;
import net.badlion.a.C04941_azC;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04943_azE;
import net.badlion.a.C04945_azG;
import net.badlion.a.C04947_azI;
import net.badlion.a.C04948_azJ;
import net.badlion.a.C04949_azK;
import net.badlion.a.C04951_azM;
import net.badlion.a.C04954_azP;
import net.badlion.a.C04955_azQ;
import net.badlion.a.C04965_aza;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04967_azc;
import net.badlion.a.C04968_azd;
import net.badlion.a.C04973_azi;
import net.badlion.a.C04974_azj;
import net.badlion.a.C04977_azm;
import net.badlion.a.C04981_azq;
import net.badlion.a.C04983_azs;
import net.badlion.a.C04984_azt;
import net.badlion.a.C04985_azu;
import net.badlion.a.C04986_azv;
import net.badlion.a.C04987_azw;
import net.badlion.a.C04988_azx;
import net.badlion.a.C04990_azz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06213_yC;
import net.badlion.a.C06214_yD;
import net.badlion.a.C06215_yE;
import net.badlion.a.C06218_yH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06259_yw;
import net.badlion.clientcommon.util.C07031_cf;
import net.badlion.clientcommon.util.C07040_co;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C04976_azl {
    public static final C07040_co<String> cpn = () -> C05125_db.minecraft.lT().getUsername() + "'s Room";
    private final C03183_aJd coE;
    private final C04974_azj coC;
    private final Set<C04973_azi> cpo = new LinkedHashSet<C04973_azi>();
    private final Set<C04942_azD> cpp = new LinkedHashSet<C04942_azD>();
    private final C07031_cf cpq = new C07031_cf(3500L, TimeUnit.MILLISECONDS);

    public C04976_azl(C03183_aJd c03183_aJd, C04974_azj c04974_azj) {
        this.coE = c03183_aJd;
        this.coC = c04974_azj;
        this.coE.b(C04987_azw.class, this::a);
        this.coE.b(C04984_azt.class, this::a);
        this.coE.a(new C04949_azK(), C04988_azx.class, (I c04988_azx) -> {
            if (c04988_azx.isSuccess()) {
                c04988_azx.boq().stream().map(C04973_azi::new).forEach(this.cpo::add);
            }
            new C04965_aza("sessionManager", "fetchBlockedUsers").j("response", C05125_db.iR.toJson(c04988_azx)).execute();
        });
    }

    public void bnY() {
        if (this.cpq.bDb() && C05125_db.getInstance().fI().p(C06213_yC.class)) {
            this.cpq.bDc();
            this.O(() -> {
                C06223_yM c06223_yM = C05125_db.getInstance().fI().Ac();
                if (c06223_yM != null && c06223_yM.getClass().equals(C06213_yC.class)) {
                    ((C06213_yC)c06223_yM).b(this.bop());
                }
            });
        }
    }

    private void O(Runnable runnable) {
        this.coE.a(new C04951_azM(), C04990_azz.class, (I c04990_azz) -> {
            if (!c04990_azz.isSuccess()) {
                new C04965_aza("sessionManager", "ListRoomsResponseError").j("error", c04990_azz.getError()).execute();
                return;
            }
            this.cpp.clear();
            this.cpp.addAll(c04990_azz.boB());
            C05125_db.jp.m(runnable);
        });
    }

    public void a(C04942_azD c04942_azD, @Nullable String string) {
        if (this.bon().isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unable to join room; you are already in a room.", new Object[0]));
            return;
        }
        this.coE.a(new C04948_azJ(c04942_azD.aLM(), string), C04986_azv.class, (I c04986_azv) -> {
            if (!c04986_azv.isSuccess()) {
                if ("ROOM_CAPACITY_REACHED".equals(c04986_azv.getError())) {
                    C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("The room you tried to join is full!", new Object[0]));
                    return;
                }
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Error while joining {0}: {1}", c04942_azD.aLM(), c04986_azv.getError()));
                return;
            }
            if (!this.coC.a(c04986_azv.box(), c04942_azD)) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unknown error while joining {0}", c04942_azD.aLM()));
            }
        });
    }

    public void lk(@Nullable String string) {
        if (this.boo().isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unable to create room; you are already in a room.", new Object[0]));
            return;
        }
        this.coE.a(new C04945_azG(cpn.get(), string), C04983_azs.class, (I c04983_azs) -> {
            if (!c04983_azs.isSuccess()) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Error while creating room: {0}", c04983_azs.getError()));
                return;
            }
            C04942_azD c04942_azD = c04983_azs.bnI();
            if (c04942_azD == null) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Error while creating room: No room data", new Object[0]));
                return;
            }
            C04966_azb.bnB().a(c04942_azD, 0);
            this.cpp.add(c04942_azD);
            this.a(c04942_azD, string);
        });
    }

    public boolean bom() {
        Optional<C04968_azd> optional = this.bon();
        if (!optional.isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unable to leave room; you are not in a room.", new Object[0]));
            return false;
        }
        if (!this.coC.bnW()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unknown error trying to leave room", new Object[0]));
            return false;
        }
        C05125_db.jp.m(() -> {
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            C06215_yE c06215_yE = c06227_yQ.r(C06215_yE.class);
            if (c06215_yE != null) {
                c06227_yQ.o(C06215_yE.class);
                c06227_yQ.a((C06223_yM)new C06213_yC(c06227_yQ.Ac(), this.bop()), true);
            }
        });
        return true;
    }

    public void ll(@Nullable String string) {
        Optional<C04942_azD> optional = this.boo();
        if (!optional.isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Unable to update pin; no room found.", new Object[0]));
            return;
        }
        String string2 = optional.get().aLM();
        this.coE.a(new C04955_azQ(string2, string), C04941_azC.class, (I c04941_azC) -> C04966_azb.bnB().a(!c04941_azC.isSuccess() ? C03056_aHI.N04018_a.ERROR : C03056_aHI.N04018_a.SUCCESS, !c04941_azC.isSuccess() ? C01883_LC.b("Error while updating Room Security Pin for {0}: {1}", string2, c04941_azC.getError()) : C01883_LC.b("Updated Room Security Pin for {0}", string2)));
    }

    public void a(C04967_azc c04967_azc, C04977_azm c04977_azm) {
        if (!c04967_azc.bnF().isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Error while banning user: No peer data!", new Object[0]));
            return;
        }
        UUID uUID = c04967_azc.bnE();
        String string = c04967_azc.bnF().get().getUsername();
        this.coE.a(new C04943_azE(uUID, c04977_azm), C04981_azq.class, (I c04981_azq) -> {
            if (!c04981_azq.isSuccess()) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Error while banning {0}: {1}", string, c04981_azq.getError()));
            } else {
                this.cpo.add(new C04973_azi(uUID, string));
            }
        });
    }

    public void c(C04973_azi c04973_azi) {
        String string = c04973_azi.getUsername();
        this.coE.a(new C04954_azP(c04973_azi.getUuid()), C04940_azB.class, (I c04940_azB) -> {
            C04966_azb.bnB().a(!c04940_azB.isSuccess() ? C03056_aHI.N04018_a.ERROR : C03056_aHI.N04018_a.SUCCESS, !c04940_azB.isSuccess() ? C01883_LC.b("Error trying to unban {0}: {1}", string, c04940_azB.getError()) : C01883_LC.b("{0} has been unbanned", string));
            if (!c04940_azB.isSuccess()) {
                return;
            }
            this.cpo.remove(c04973_azi);
            C05125_db.jp.m(() -> {
                C06214_yD c06214_yD = C05125_db.getInstance().fI().r(C06214_yD.class);
                if (c06214_yD != null) {
                    c06214_yD.b(this.boq());
                }
            });
        });
    }

    public void lm(String string) {
        Optional<C04968_azd> optional = this.bon();
        if (!optional.isPresent()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, "Can't invite player to room; no room exists");
            return;
        }
        C04968_azd c04968_azd = optional.get();
        if (c04968_azd.bnJ().size() >= c04968_azd.bnI().boF()) {
            C04966_azb.bnB().a(c04968_azd.bnI(), c04968_azd.bnJ().size());
            return;
        }
        Optional<C03022_aGb> optional2 = C05125_db.getInstance().eZ().LE().stream().filter(c03022_aGb -> c03022_aGb.getUsername().equalsIgnoreCase(string)).findAny();
        if (!optional2.isPresent()) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Voice", new Object[0]), C01883_LC.b("You are only allowed to invite your friends to your Voice room. {0} is not on your friend list, do you want to send them a friend request instead?", string), C01883_LC.b("Send", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
                if (bl.booleanValue()) {
                    C05125_db.getInstance().eZ().cN(string);
                }
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            return;
        }
        if (optional2.get().bxp() == C03026_aGf.OFFLINE || optional2.get().bxp() == C03026_aGf.INVISIBLE) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.INFO, C01883_LC.b("{0} is not online!", optional2.get().getUsername()));
            return;
        }
        this.coE.a(new C04947_azI(optional2.get().getUuid(), c04968_azd.bnI().aLM()), C04985_azu.class, (I c04985_azu) -> {
            if ("ALREADY_INVITED".equals(c04985_azu.getError())) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("You have already invited {0} to your room. You can send a new invite every 5 minutes.", ((C03022_aGb)optional2.get()).getUsername()));
                return;
            }
            C04966_azb.bnB().a(!c04985_azu.isSuccess() ? C03056_aHI.N04018_a.ERROR : C03056_aHI.N04018_a.SUCCESS, !c04985_azu.isSuccess() ? C01883_LC.b("Error trying to invite {0}: {1}", string, c04985_azu.getError()) : C01883_LC.b("{0} has been invited to your room", string));
        });
    }

    private void a(C04987_azw c04987_azw) {
        if (!c04987_azw.boy().equals(C05125_db.minecraft.lT().getPlayerUUID())) {
            return;
        }
        C04977_azm c04977_azm = c04987_azw.boz();
        this.bom();
        C05125_db.jp.m(() -> {
            C05125_db.getInstance().fI().o(C06215_yE.class);
            C05125_db.getInstance().fI().a((C06223_yM)new C06218_yH(C01883_LC.b("You have been banned from the room.{0}Reason: {1}", "\n", c04977_azm.getLocalizedName())), true);
        });
    }

    private void a(C04984_azt c04984_azt) {
        AtomicReference<C03056_aHI> atomicReference = new AtomicReference<C03056_aHI>();
        C03056_aHI c03056_aHI = new C03057_aHJ().aC(TimeUnit.MINUTES.toMillis(5L)).e(C01883_LC.b("Accept Invite", new Object[0]), () -> {
            new C04965_aza("sessionManager", "acceptRoomInvitePre").execute();
            if (!C04966_azb.bny().bob()) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.INFO, C01883_LC.b("Voice Mod is disabled, attempting to enable automatically...", new Object[0]));
                C04966_azb.bnB().setEnabled(true);
            }
            C04966_azb.coy.execute(() -> C05125_db.jp.m(() -> {
                new C04965_aza("sessionManager", "acceptRoomInvitePost").execute();
                if (!C04966_azb.bny().bob()) {
                    return;
                }
                this.O(() -> {
                    Optional<C04942_azD> optional = this.cpp.stream().filter(c04942_azD -> c04942_azD.aLM().equals(c04984_azt.aLM())).findFirst();
                    if (!optional.isPresent()) {
                        C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("{0} doesn't exist anymore!", c04984_azt.aLM()));
                        return;
                    }
                    if (optional.get().boE() >= optional.get().boF()) {
                        C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("{0} is full!", optional.get().aLM()));
                        return;
                    }
                    if (this.bon().isPresent() && !this.bom()) {
                        return;
                    }
                    new C06259_yw(optional.get()).aD(true);
                });
            }));
        }).e(C01883_LC.b("Reject Invite", new Object[0]), () -> {}).hw(true).a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Voice Room Invite", new Object[0])).lN(C01883_LC.b("You have been invited to join {0}!", c04984_azt.aLM())).byT();
        atomicReference.set(c03056_aHI);
        C05125_db.getInstance().fJ().a(c03056_aHI);
    }

    public Optional<C04968_azd> bon() {
        C04968_azd c04968_azd = this.coC.bnX();
        return c04968_azd == null ? Optional.empty() : Optional.of(c04968_azd);
    }

    public Optional<C04942_azD> boo() {
        return this.bop().stream().filter(C04942_azD::bnK).findFirst();
    }

    @NotNull
    public Set<C04942_azD> bop() {
        return new LinkedHashSet<C04942_azD>(this.cpp);
    }

    @NotNull
    public Set<C04973_azi> boq() {
        return new LinkedHashSet<C04973_azi>(this.cpo);
    }
}

