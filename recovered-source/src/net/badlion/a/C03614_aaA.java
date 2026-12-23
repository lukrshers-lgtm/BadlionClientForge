/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C03615_aaB;
import net.badlion.a.C03616_aaC;
import net.badlion.a.C03618_aaE;
import net.badlion.a.C03619_aaF;
import net.badlion.a.C03620_aaG;
import net.badlion.a.C03621_aaH;
import net.badlion.a.C03622_aaI;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03614_aaA
extends C02615_Yt {
    private static final String aTj = "https://assets.badlion.net/mods/autogg-triggers.json";
    private static final Logger LOGGER = LogManager.getLogger(C03614_aaA.class);
    private static final Pattern aTk = Pattern.compile(" +(?:Sumo|Bow Spleef) (?:Duel)? ?- \\d+:\\d+");
    @C02746_aBQ
    private final MutableDouble delayS = new MutableDouble(0.0);
    @C02746_aBQ
    private int delay = 0;
    @C02746_aBQ
    private final List<N04672_a> customMessages = new ArrayList<N04672_a>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final MutableBoolean useCustomMessages = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9", bpY="useCustomMessages")
    private N04673_b orderType = N04673_b.SMART;
    private final transient C07049_cx<MutableBoolean> refreshSettings = new C03615_aaB(this);
    private transient double aTl = -1.0;
    private transient List<N04674_c> aTm = new ArrayList<N04674_c>();
    private transient int aTn = 0;

    public C03614_aaA() {
        super(C01883_LC.cW("AutoGG"), C01883_LC.cW("Send \"gg\" automatically after a match"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(100, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991359-AutoGG-Mod");
        this.names.add("Hypixel");
        this.forceAddMod = true;
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        super.init();
        C07068_t.c(aTj, new C03616_aaC(this));
    }

    @Override
    public void reset() {
        this.delayS.setValue(0.0);
        this.delay = 0;
        this.useCustomMessages.setValue(false);
        this.customMessages.clear();
        this.orderType = N04673_b.SMART;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Send After", new Object[0]), this.delayS, 0.0f, 6.0f)});
        c02585_YP.fg(C01883_LC.b("Custom", new Object[0])).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Custom GG Messages", new Object[0]), this.useCustomMessages, this.refreshSettings)});
        if (this.useCustomMessages.isTrue()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02654_Zf<N04673_b>(C01883_LC.b("Custom Message Order", new Object[0]), this.orderType, N04673_b.values(), new C03618_aaE(this), new C03619_aaF(this))});
            String string = C01883_LC.b("Add AutoGG Message", new Object[0]);
            c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).f(new C03620_aaG(this)));
            if (this.customMessages.size() > 0) {
                c02585_YP.fg(C01883_LC.b("Manage Custom Messages", new Object[0])).b("", new C01565_FC(this, f2, this.customMessages, new C03621_aaH(this), new C03622_aaI(this)));
            }
        }
        return c02585_YP.r(this);
    }

    private String apx() {
        if (this.useCustomMessages.isFalse()) {
            return "gg";
        }
        List<N04672_a> list = this.apy();
        if (list.size() > 0) {
            N04672_a n04672_a;
            switch (this.orderType) {
                case RANDOM: {
                    n04672_a = list.get(ThreadLocalRandom.current().nextInt(0, list.size()));
                    break;
                }
                case SMART: {
                    if (this.aTn >= list.size()) {
                        this.aTn = 0;
                    }
                    n04672_a = list.get(this.aTn);
                    ++this.aTn;
                    break;
                }
                default: {
                    n04672_a = null;
                }
            }
            if (n04672_a != null && !n04672_a.getMessage().isEmpty()) {
                return n04672_a.getMessage();
            }
        }
        return "gg";
    }

    public List<N04672_a> apy() {
        ArrayList<N04672_a> arrayList = new ArrayList<N04672_a>();
        for (N04672_a n04672_a : this.customMessages) {
            if (!n04672_a.isEnabled() || n04672_a.getMessage().isEmpty()) continue;
            arrayList.add(n04672_a);
        }
        return arrayList;
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            if (event instanceof C05244_fo && ((C05244_fo)event).kw().lb()) {
                this.aTl = -1.0;
            }
            if (event instanceof C05246_fq) {
                this.delay = C02524_XH.w(this.delayS.getValue());
                if (this.aTl != -1.0) {
                    this.aTl += 0.05;
                    if (this.aTl >= (double)this.delay) {
                        String string = this.apx();
                        C05125_db.minecraft.UQ().dP("/achat " + string);
                        this.aTl = -1.0;
                    }
                }
            }
            if (event instanceof C05165_eO) {
                this.v(((C05165_eO)event).kE());
            }
        }
        super.onEvent(event);
    }

    private void v(C02555_Xm c02555_Xm) {
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (string != null && (string.startsWith(" ") || string.startsWith("\u25ac"))) {
            if (C04617_asx.isOnSkyblock()) {
                return;
            }
            if (aTk.matcher(string).matches()) {
                this.aTl = 0.0;
                return;
            }
            if (this.aTm == null || this.aTm.isEmpty()) {
                return;
            }
            for (N04674_c n04674_c : this.aTm) {
                if (!n04674_c.matches(string)) continue;
                this.aTl = 0.0;
                break;
            }
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ List a(C03614_aaA c03614_aaA, List list) {
        c03614_aaA.aTm = list;
        return c03614_aaA.aTm;
    }

    static /* synthetic */ N04673_b a(C03614_aaA c03614_aaA, N04673_b n04673_b) {
        c03614_aaA.orderType = n04673_b;
        return c03614_aaA.orderType;
    }

    static /* synthetic */ List a(C03614_aaA c03614_aaA) {
        return c03614_aaA.customMessages;
    }

    static /* synthetic */ C07049_cx b(C03614_aaA c03614_aaA) {
        return c03614_aaA.refreshSettings;
    }

    public static enum N04673_b {
        SMART(C01883_LC.cW("Smart Order")),
        RANDOM(C01883_LC.cW("Random Order"));

        private final String name;

        private N04673_b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    @C02744_aBO
    public static class N04674_c {
        private String invoke;
        private boolean trim;
        private boolean matchMessage;

        public boolean matches(String string) {
            if (this.invoke == null) {
                return false;
            }
            if (this.trim) {
                string = string.trim();
            }
            if (this.matchMessage) {
                return this.invoke.equals(string);
            }
            return string.contains(this.invoke);
        }
    }

    @C02744_aBO
    public static class N04672_a
    extends C03079_aHf {
        private String message;

        public N04672_a(String string, String string2) {
            super(string, true);
            this.message = string2;
        }

        @Override
        public String apw() {
            return super.getName();
        }

        public void setMessage(String string) {
            this.message = string;
        }

        public String getMessage() {
            return this.message;
        }
    }
}

