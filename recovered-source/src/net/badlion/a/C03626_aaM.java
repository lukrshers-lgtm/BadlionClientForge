/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05239_fj;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class C03626_aaM
extends C02615_Yt {
    private static final Pattern aTt = Pattern.compile("The game starts in (\\d+) second(s?)!");
    @C02746_aBQ
    private MutableFloat sendAt = new MutableFloat(5.0f);
    @C02746_aBQ
    private final List<N04687_a> customMessages = new ArrayList<N04687_a>();
    @C02746_aBQ
    private final MutableBoolean useCustomMessages = new MutableBoolean(false);
    @C02746_aBQ
    private N04688_b orderType = N04688_b.SMART;
    private transient int aTn = 0;
    private transient boolean aTu = false;

    public C03626_aaM() {
        super(C01883_LC.cW("AutoGL"), C01883_LC.cW("Send a good luck message to your opponent(s) automatically before a match"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(100, 58);
        this.names.add("Hypixel");
        this.forceAddMod = true;
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public void reset() {
        this.sendAt.setValue(5.0f);
        this.customMessages.clear();
        this.aTn = 0;
        this.useCustomMessages.setFalse();
        this.orderType = N04688_b.SMART;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.aTu && event instanceof C05165_eO) {
            int n;
            int n2;
            C05165_eO c05165_eO = (C05165_eO)event;
            String string = c05165_eO.kE().ajq();
            Matcher matcher = aTt.matcher(string);
            if (matcher.matches() && ((n2 = Integer.parseInt(matcher.group(1))) <= (n = this.sendAt.intValue()) || n == 0 && n2 == 1)) {
                this.sendMessage();
                this.aTu = true;
            }
        } else if (event instanceof C05239_fj) {
            this.aTu = false;
        }
        super.onEvent(event);
    }

    private void sendMessage() {
        String string = "";
        if (this.useCustomMessages.isTrue() && !this.customMessages.isEmpty()) {
            switch (this.orderType) {
                case SMART: {
                    string = this.customMessages.get(this.aTn++).getMessage();
                    this.aTn %= this.customMessages.size();
                    break;
                }
                case RANDOM: {
                    string = this.customMessages.get(ThreadLocalRandom.current().nextInt(this.customMessages.size())).getMessage();
                }
            }
        }
        if (string.isEmpty()) {
            string = "gl";
        }
        C05125_db.minecraft.UQ().dP("/achat " + string);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02661_Zm(C01883_LC.b("Send At", new Object[0]), C01883_LC.b("Example: a value of 15 means the message is sent{0}when the game start timer is at 15 seconds.", "\n"), this.sendAt, 0.0f, 15.0f, 5.0f), new C02657_Zi(C01883_LC.b("Custom Messages", new Object[0]), this.useCustomMessages, this.refreshSettingsPageCallback()));
        if (this.useCustomMessages.isTrue()) {
            c02587_YR.a(new C02584_YO[]{new C02654_Zf<N04688_b>(C01883_LC.b("Custom Message Order", new Object[0]), this.orderType, N04688_b.values(), n04688_b -> {
                this.orderType = n04688_b;
            }, N04688_b::getName)});
            c02587_YR.a(C01883_LC.b("Add AutoGL Message", new Object[0]), () -> {
                this.customMessages.add(new N04687_a("gl", "gl"));
                this.refreshSettingsPage();
            });
            if (!this.customMessages.isEmpty()) {
                c02587_YR.b("", new C01565_FC(this, f3, this.customMessages, c03080_aHg -> {
                    if (c03080_aHg instanceof N04687_a) {
                        this.customMessages.remove(c03080_aHg);
                        this.aTn = 0;
                    }
                }, (c03080_aHg, f2) -> {
                    if (!(c03080_aHg instanceof N04687_a)) {
                        return Collections.emptyList();
                    }
                    N04687_a n04687_a = (N04687_a)c03080_aHg;
                    return Collections.singletonList(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Message", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                        n04687_a.setMessage((String)string);
                        n04687_a.setName((String)string);
                    })).A(this.refreshSettingsPageCallback())).ck(n04687_a.getMessage())).bk(32)}));
                }));
            }
        }
        return c02585_YP.r(this);
    }

    private static enum N04688_b {
        SMART(C01883_LC.cW("Smart")),
        RANDOM(C01883_LC.cW("Random"));

        private final String name;

        private N04688_b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    @C02744_aBO
    private static class N04687_a
    extends C03079_aHf {
        private String message;

        public N04687_a(String string, String string2) {
            super(string, true);
            this.message = string2;
        }

        @Override
        public String apw() {
            return super.getName();
        }

        public String getMessage() {
            return this.message;
        }

        public void setMessage(String string) {
            this.message = string;
        }
    }
}

