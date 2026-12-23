/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05238_fi;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03687_abU
extends C02615_Yt {
    private static final String aVn = "Game Menu (Right Click)";
    private static final Pattern aVo = Pattern.compile("-+");
    private static final Pattern aVp = Pattern.compile("[> ]*[\\[\\]+A-Z]+ \\w{1,16} (?:joined|spooked into) the lobby![< ]*");
    private static final Pattern aVq = Pattern.compile("\\[SHOUT] .*");
    private static final Pattern aVr = Pattern.compile("(?:\u272b [A-Za-z ]+)?(?:\\[?[A-Za-z0-9\u272b-]+]? )?(?:\u272c )?(?:[\\[\\]+A-Z]* )?\\w{1,16}: .*");
    private static final Pattern aVs = Pattern.compile("(?:\\[?[A-Za-z0-9\u272b]+]? )?\\[TEAM] .*");
    private static final Pattern aVt = Pattern.compile("(?:From|To) [\\[\\]+A-Z]* ?\\w{1,16}:.*");
    private static final Pattern aVu = Pattern.compile("Friend > \\w{1,16} (?:joined|left).");
    private static final Pattern aVv = Pattern.compile("(?:Friend request from [\\[\\]+A-Z]* ?\\w{1,16})|(?:\\[ACCEPT] - \\[DENY] - \\[IGNORE])|(?:The friend request from Biscuut has expired\\.)");
    private static final Pattern aVw = Pattern.compile("Party > [\\[\\]+A-Z]* ?\\w{1,16}:.*");
    private static final Pattern aVx = Pattern.compile("(?:[\\[\\]+A-Z]* ?\\w{1,16} has invited you to join their party!)|(?:You have 60 seconds to accept. Click here to join!)|(?:The party invite from [\\[\\]+A-Z]* ?\\w{1,16} has expired\\.)");
    private static final Pattern aVy = Pattern.compile("Guild > \\w{1,16} (?:joined|left).");
    private static final Pattern aVz = Pattern.compile("Guild > [\\[\\]+A-Z]* ?\\w{1,16}.*: .*");
    private static final Pattern aVA = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\+?\\u00a7\\w)?] )");
    private static final Pattern aVB = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\u00a7\\w\\+?\\u00a7\\w\\u00a7\\w)?] )");
    private static final Pattern aVC = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\+{0,2}\\u00a7\\w)?] )");
    private static final Pattern aVD = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\u00a7\\w\\+{0,2}\\u00a7\\w\\u00a7\\w)?] )");
    private static final Pattern aVE = Pattern.compile("(\\u00a7\\w\\[)(A)DMIN(\\u00a7\\w] )");
    private static final Pattern aVF = Pattern.compile("(\\u00a7\\w\\[)(\\u00a7\\wY)OU(T)UBE(\\u00a7\\w] )");
    private static final Pattern aVG = Pattern.compile("(P)arty (\\u00a7[A-Fa-f0-9K-Ok-orR])> |(G)uild > |(O)fficer > |(F)riend > ");
    @C02746_aBQ
    private MutableBoolean hideLineSeparators = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideFriendJoinLeaveMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideGuildJoinLeaveMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideLobbyJoinMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideDirectMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideGuildMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hidePartyMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideShoutMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hidePartyInvites = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideFriendRequests = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideLobbyMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hidePreGameMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideInGameTeamMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideInGameOtherMessages = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean hideGuildMOTD = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean abbrivateChatChannels = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean abbrivateRanks = new MutableBoolean(false);
    private transient boolean aVH;
    private transient boolean aVI;
    private transient int axv = 0;
    private transient N04772_a aVJ;

    public C03687_abU() {
        super(C01883_LC.cW("ToggleChat"), C01883_LC.cW("Toggle specific Hypixel chat messages"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(92, 82);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.HYPIXEL_JOIN);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.hideLineSeparators.setValue(false);
        this.hideFriendJoinLeaveMessages.setValue(false);
        this.hideGuildJoinLeaveMessages.setValue(false);
        this.hideLobbyJoinMessages.setValue(false);
        this.hideDirectMessages.setValue(false);
        this.hideGuildMessages.setValue(false);
        this.hidePartyMessages.setValue(false);
        this.hideShoutMessages.setValue(false);
        this.hidePartyInvites.setValue(false);
        this.hideFriendRequests.setValue(false);
        this.hideLobbyMessages.setValue(false);
        this.hidePreGameMessages.setValue(false);
        this.hideInGameTeamMessages.setValue(false);
        this.hideInGameOtherMessages.setValue(false);
        this.hideGuildMOTD.setValue(false);
        this.abbrivateChatChannels.setValue(false);
        this.abbrivateRanks.setValue(false);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Abbreviate Chat Channels", new Object[0]), this.abbrivateChatChannels), new C02657_Zi(C01883_LC.b("Abbreviate Ranks", new Object[0]), this.abbrivateRanks), new C02657_Zi(C01883_LC.b("Hide Direct Messages", new Object[0]), this.hideDirectMessages), new C02657_Zi(C01883_LC.b("Hide Shout Messages", new Object[0]), this.hideShoutMessages), new C02657_Zi(C01883_LC.b("Hide In-Game Team Messages", new Object[0]), this.hideInGameTeamMessages), new C02657_Zi(C01883_LC.b("Hide In-Game Messages (Excludes Team Chat)", new Object[0]), this.hideInGameOtherMessages), new C02657_Zi(C01883_LC.b("Hide Line Separators", new Object[0]), this.hideLineSeparators));
        c02585_YP.fg(C01883_LC.b("Friends", new Object[0])).a(new C02657_Zi(C01883_LC.b("Hide Friend Join/Leave Messages", new Object[0]), this.hideFriendJoinLeaveMessages), new C02657_Zi(C01883_LC.b("Hide Friend Requests", new Object[0]), this.hideFriendRequests));
        c02585_YP.fg(C01883_LC.b("Guild", new Object[0])).a(new C02657_Zi(C01883_LC.b("Hide Guild Messages", new Object[0]), this.hideGuildMessages), new C02657_Zi(C01883_LC.b("Hide Guild MOTD", new Object[0]), this.hideGuildMOTD), new C02657_Zi(C01883_LC.b("Hide Guild Join/Leave Messages", new Object[0]), this.hideGuildJoinLeaveMessages));
        c02585_YP.fg(C01883_LC.b("Party", new Object[0])).a(new C02657_Zi(C01883_LC.b("Hide Party Messages", new Object[0]), this.hidePartyMessages), new C02657_Zi(C01883_LC.b("Hide Party Invites", new Object[0]), this.hidePartyInvites));
        c02585_YP.fg(C01883_LC.b("Lobby", new Object[0])).a(new C02657_Zi(C01883_LC.b("Hide Pre-Game Messages", new Object[0]), this.hidePreGameMessages), new C02657_Zi(C01883_LC.b("Hide Lobby Join Messages", new Object[0]), this.hideLobbyJoinMessages), new C02657_Zi(C01883_LC.b("Hide Lobby Messages", new Object[0]), this.hideLobbyMessages));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            if (event instanceof C05238_fi) {
                this.aVI = true;
            }
            if (event instanceof C05223_fT && this.aVI) {
                ++this.axv;
                if (this.axv > 60) {
                    this.aVI = false;
                    this.axv = 0;
                }
            }
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
                if (event instanceof C05246_fq) {
                    this.ask();
                }
                if (event instanceof C05165_eO) {
                    this.a((C05165_eO)event);
                }
            }
        }
    }

    public void ask() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ != null && c02599_Yd != null) {
            C02514_Wy c02514_Wy;
            Object object;
            N04772_a n04772_a = N04772_a.IN_GAME;
            if (c02374_UQ.YN() != null && !(object = c02374_UQ.YN().cJ(0)).isEmpty() && object.aaH() && C02489_WZ.getTextWithoutFormattingCodes(object.getDisplayName()).equals(aVn)) {
                n04772_a = N04772_a.LOBBY;
            }
            if (n04772_a != N04772_a.LOBBY && (c02514_Wy = (object = c02374_UQ.Zc()).dr(1)) != null) {
                List<C02513_Wx> list = object.a(c02514_Wy);
                for (C02513_Wx c02513_Wx : list) {
                    String string;
                    C02464_WA c02464_WA = object.eq(c02513_Wx.getPlayerName());
                    if (c02464_WA == null || !(string = c02464_WA.bd(c02513_Wx.agi()).replaceAll("[^\\w ]", "")).startsWith("Starting in")) continue;
                    n04772_a = N04772_a.PRE_GAME;
                    break;
                }
            }
            this.aVJ = n04772_a;
        }
    }

    public void a(C05165_eO c05165_eO) {
        String string;
        C02555_Xm c02555_Xm;
        List<C02555_Xm> list = this.w(c05165_eO.kE());
        boolean bl = false;
        Iterator<C02555_Xm> iterator = list.iterator();
        if (this.hideGuildMOTD.booleanValue()) {
            this.b(c05165_eO);
        }
        while (iterator.hasNext()) {
            c02555_Xm = iterator.next();
            if (c02555_Xm == null) {
                bl = true;
                iterator.remove();
                continue;
            }
            string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
            if (this.hideLineSeparators.isTrue() && aVo.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.hideFriendJoinLeaveMessages.isTrue() && aVu.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.hideGuildJoinLeaveMessages.isTrue() && aVy.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.hideLobbyJoinMessages.isTrue() && aVp.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.hidePartyInvites.isTrue() && aVx.matcher(string).matches()) {
                c05165_eO.setCancelled(true);
                return;
            }
            if (this.hideFriendRequests.isTrue() && aVv.matcher(string).matches()) {
                c05165_eO.setCancelled(true);
                return;
            }
            if (aVt.matcher(string).matches()) {
                if (!this.hideDirectMessages.isTrue()) continue;
                bl = true;
                iterator.remove();
                continue;
            }
            if (aVz.matcher(string).matches()) {
                if (!this.hideGuildMessages.isTrue()) continue;
                bl = true;
                iterator.remove();
                continue;
            }
            if (aVw.matcher(string).matches()) {
                if (!this.hidePartyMessages.isTrue()) continue;
                bl = true;
                iterator.remove();
                continue;
            }
            if (aVq.matcher(string).matches()) {
                if (!this.hideShoutMessages.isTrue()) continue;
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.aVJ == N04772_a.LOBBY && this.hideLobbyMessages.isTrue() && aVr.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.aVJ == N04772_a.PRE_GAME && this.hidePreGameMessages.isTrue() && aVr.matcher(string).matches()) {
                bl = true;
                iterator.remove();
                continue;
            }
            if (this.aVJ != N04772_a.IN_GAME || !this.hideInGameTeamMessages.isTrue() && !this.hideInGameOtherMessages.isTrue()) continue;
            if (aVs.matcher(string).matches()) {
                if (!this.hideInGameTeamMessages.isTrue()) continue;
                bl = true;
                iterator.remove();
                continue;
            }
            if (!aVr.matcher(string).matches() || !this.hideInGameOtherMessages.isTrue()) continue;
            bl = true;
            iterator.remove();
        }
        if (this.abbrivateChatChannels.booleanValue() || this.abbrivateRanks.booleanValue()) {
            c02555_Xm = c05165_eO.kE();
            string = c02555_Xm.ajr();
            if (this.abbrivateChatChannels.booleanValue() && aVG.matcher(string).find()) {
                c02555_Xm = c02555_Xm.r(aVG.pattern(), "$1$2$3$4$5 > ");
            }
            if (this.abbrivateRanks.booleanValue()) {
                if (aVC.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r(aVC.pattern(), "$1$2$3");
                }
                if (aVD.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r("(\\[M)VP", "$1");
                }
                if (aVB.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r("(\\[V)IP", "$1");
                }
                if (aVA.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r(aVA.pattern(), "$1$2$3");
                }
                if (aVF.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r(aVF.pattern(), "$1$2$3$4");
                }
                if (aVE.matcher(string).find()) {
                    c02555_Xm = c02555_Xm.r(aVE.pattern(), "$1$2$3");
                }
            }
            c05165_eO.b(c02555_Xm);
        }
        if (bl) {
            if (list.size() == 0) {
                c05165_eO.setCancelled(true);
            } else {
                c02555_Xm = list.get(0);
                for (int i = 1; i < list.size(); ++i) {
                    c02555_Xm.eG("\n");
                    c02555_Xm.s(list.get(i));
                }
                c05165_eO.b(c02555_Xm);
            }
        }
    }

    private void b(C05165_eO c05165_eO) {
        if (this.aVI) {
            if (c05165_eO.kE().ajr().startsWith("\u00a7b------------")) {
                this.aVH = !this.aVH;
                c05165_eO.setCancelled(true);
            } else if (this.aVH) {
                c05165_eO.setCancelled(true);
            }
        }
    }

    public List<C02555_Xm> w(C02555_Xm c02555_Xm) {
        if (c02555_Xm.ajp().contains("\n")) {
            ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
            C02555_Xm c02555_Xm2 = c02555_Xm.ajv();
            c02555_Xm2.ajt();
            List<C02555_Xm> list = c02555_Xm.ajs();
            for (C02555_Xm c02555_Xm3 : list) {
                if (c02555_Xm3.ajp().equals("\n")) {
                    arrayList.add(c02555_Xm2);
                    c02555_Xm2 = null;
                    continue;
                }
                if (c02555_Xm3.ajp().contains("\n")) {
                    String[] stringArray;
                    String string = c02555_Xm3.ajp();
                    for (String string2 : stringArray = string.split("\n")) {
                        C02555_Xm c02555_Xm4 = C06942_ab.mp(string2);
                        c02555_Xm4.c(c02555_Xm3.ajx().ajL());
                        c02555_Xm4.setDate(c02555_Xm3.getDate());
                        for (C02555_Xm c02555_Xm5 : c02555_Xm3.ajs()) {
                            c02555_Xm4.s(c02555_Xm5.ajv());
                        }
                        if (c02555_Xm2 != null) {
                            c02555_Xm2.s(c02555_Xm4);
                            arrayList.add(c02555_Xm2);
                            c02555_Xm2 = null;
                            continue;
                        }
                        arrayList.add(c02555_Xm4);
                    }
                    if (c02555_Xm3.ajp().endsWith("\n")) {
                        c02555_Xm2 = null;
                        continue;
                    }
                    c02555_Xm2 = (C02555_Xm)arrayList.remove(arrayList.size() - 1);
                    continue;
                }
                if (c02555_Xm2 == null) {
                    c02555_Xm2 = c02555_Xm3.ajv();
                    continue;
                }
                c02555_Xm2.s(c02555_Xm3);
            }
            if (c02555_Xm2 != null) {
                arrayList.add(c02555_Xm2);
            }
            return arrayList;
        }
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        arrayList.add(c02555_Xm);
        return arrayList;
    }

    public static enum N04772_a {
        LOBBY,
        PRE_GAME,
        IN_GAME;

    }
}

