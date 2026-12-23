/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06806_h;
import net.badlion.clientcommon.mods.render.C06807_i;
import net.badlion.clientcommon.mods.render.C06808_j;
import net.badlion.clientcommon.mods.render.C06818_m;
import net.badlion.clientcommon.mods.render.C06826_n;
import net.badlion.clientcommon.mods.render.C06827_o;
import net.badlion.clientcommon.mods.render.C06833_u;
import net.badlion.clientcommon.mods.render.C06834_v;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06805_g
extends C02615_Yt {
    @C02746_aBQ
    private final List<N08352_c> entries = new ArrayList<N08352_c>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final List<N08351_b> actionEntries = new ArrayList<N08351_b>();
    private transient List<N08353_d> bZr = null;
    private final transient int bZs = 10;
    private final transient int bZt = 10;
    private final transient int bZu = 40;
    private transient int bZv;
    private transient String bZw;

    public C06805_g() {
        super(C01883_LC.cW("Auto Text"), C01883_LC.cW("Set small macros to execute commands quickly"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(58, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931360-AutoText-Mod");
        for (N08352_c n08352_c : this.entries) {
            n08352_c.bdn();
        }
    }

    @Override
    public void reset() {
        this.entries.clear();
        this.actionEntries.clear();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        CharSequence charSequence;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<C06310_zu<?>, String> map = C02615_Yt.addOrSetCategory(linkedHashMap, C01883_LC.b("Macros", new Object[0]));
        if (this.bZr != null) {
            charSequence = new StringBuilder("\n").append((Object)C02489_WZ.RED).append(C01883_LC.b("This server is using a message whitelist. You can only use the following messages:", new Object[0]));
            for (N08353_d object2 : this.bZr) {
                ((StringBuilder)charSequence).append("\n").append((Object)C02489_WZ.RED).append(" - ").append(object2.command);
            }
            map.put((C06310_zu<?>)((C01331_Ah)((C01331_Ah)new C01331_Ah(((StringBuilder)charSequence).toString()).bT("mod-options-auto-text-info")).aa(f2)).a(C06312_zw.N07715_a.INLINE), "");
        }
        charSequence = C01883_LC.b("Create Macro", new Object[0]);
        map.put((C06310_zu<?>)((C01312_AO)((C01312_AO)new C01312_AO((String)charSequence).bT("mod-option-button")).q(f2 - 28.0f, f2 - 28.0f)).f(new C06806_h(this)), (String)charSequence);
        map.put(new C01565_FC(this, f2, this.entries, new C06807_i(this), new C06808_j(this)), "");
        Map<C06310_zu<?>, String> map2 = C02615_Yt.addOrSetCategory(linkedHashMap, C01883_LC.b("Actions", new Object[0]));
        String string = C01883_LC.b("Create Text Action", new Object[0]);
        map2.put((C06310_zu<?>)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).q(f2 - 28.0f, f2 - 28.0f)).f(new C06818_m(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("A Text Action allows you to do something when a specific chat message is received", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_TOP)), string);
        map2.put(new C01565_FC(this, f2, this.actionEntries, new C06826_n(this), new C06827_o(this)), "");
        return linkedHashMap;
    }

    public void a(N08352_c n08352_c) {
        this.entries.remove(n08352_c);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.KEY_PRESS);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05245_fp) {
            if (C05125_db.minecraft.UQ() != null && this.entries != null) {
                C05245_fp c05245_fp = (C05245_fp)event;
                ArrayList<N08352_c> arrayList = new ArrayList<N08352_c>();
                for (N08352_c n08352_c : this.entries) {
                    if (n08352_c.toggleKeybind == null || !n08352_c.toggleKeybind.a(c05245_fp.kO(), c05245_fp.lc(), c05245_fp.ld(), c05245_fp.le())) continue;
                    arrayList.add(n08352_c);
                }
                for (N08352_c n08352_c : arrayList) {
                    if (!n08352_c.isEnabled() || n08352_c.toggleKeybind == null || !n08352_c.toggleKeybind.matches() || !c05245_fp.isPressed() || n08352_c.command == null || n08352_c.command.isEmpty()) continue;
                    boolean bl = true;
                    if (this.bZr != null) {
                        bl = false;
                        for (N08353_d n08353_d : this.bZr) {
                            if (!n08353_d.matches(n08352_c.command)) continue;
                            bl = true;
                            break;
                        }
                        if (!bl) {
                            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("You can't use this command on that server. Check the mod settings for more information.", new Object[0]), C02489_WZ.RED);
                            C05125_db.minecraft.UQ().f(c02555_Xm);
                        }
                    }
                    if (!bl) continue;
                    C05125_db.minecraft.UQ().dP(n08352_c.command);
                }
            }
        } else if (event instanceof C05165_eO) {
            String string = ((C05165_eO)event).kE().ajq();
            for (N08351_b n08351_b : this.actionEntries) {
                boolean bl = n08351_b.matches(string);
                if (!bl) continue;
                if (n08351_b.action == N08350_a.HIDE || n08351_b.action == N08350_a.HIDE_AND_SHOW_TITLE) {
                    event.setCancelled(true);
                }
                if (n08351_b.action != N08350_a.SHOW_TITLE && n08351_b.action != N08350_a.HIDE_AND_SHOW_TITLE) continue;
                if (n08351_b.titleMessage == null || n08351_b.titleMessage.trim().isEmpty()) {
                    return;
                }
                this.bZw = C02489_WZ.getTextWithFormattingCodesFromAmpersand(n08351_b.titleMessage);
                this.getClass();
                this.getClass();
                this.bZv = 10 + this.bZu + 10;
            }
        } else if (event instanceof C05206_fC) {
            this.bdl();
        } else if (event instanceof C05223_fT) {
            --this.bZv;
        }
        super.onEvent(event);
    }

    private void bdl() {
        if (this.bZv > 0 && this.bZw != null) {
            float f2 = (float)this.bZv - C05125_db.minecraft.US().akf();
            int n = 255;
            this.getClass();
            if (this.bZv > 10 + this.bZu) {
                this.getClass();
                this.getClass();
                float f3 = (float)(10 + this.bZu + 10) - f2;
                this.getClass();
                n = (int)(f3 * 255.0f / 10.0f);
            }
            this.getClass();
            if (this.bZv <= 10) {
                this.getClass();
                n = (int)(f2 * 255.0f / 10.0f);
            }
            if ((n = Math.min(255, Math.max(n, 0))) > 8) {
                C05125_db.minecraft.a(null, null, -1, -1, -1);
                C05125_db.iW.aea();
                C05125_db.iW.n(770, 771, 1, 0);
                C05125_db.iW.aet();
                C05125_db.iW.s((float)C05125_db.minecraft.UK() / 2.0f, (float)C05125_db.minecraft.UL() / 2.0f, 0.0f);
                C05125_db.iW.r(4.0f, 4.0f, 4.0f);
                C05125_db.minecraft.UP().c(this.bZw, -C05125_db.minecraft.UP().cq(this.bZw) / 2, -10.0f, 0xFFFFFF | n << 24 & 0xFF000000, true);
                C05125_db.iW.aeu();
                C05125_db.iW.aeb();
            }
        } else {
            this.bZw = null;
        }
    }

    public void sort() {
        Collections.sort(this.entries, new C06833_u(this));
    }

    public void b(N08352_c n08352_c) {
        N08352_c n08352_c2 = new N08352_c(n08352_c.name, n08352_c.command, n08352_c.toggleKeybind.mp());
        n08352_c2.setEnabled(n08352_c.isEnabled());
    }

    @Override
    public void handleModServerSetting(String string, JsonElement jsonElement, boolean bl) {
        if ("whitelistedCommands".equals(string)) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            ArrayList<N08353_d> arrayList = new ArrayList<N08353_d>();
            for (JsonElement jsonElement2 : jsonArray) {
                String string2 = jsonElement2.getAsString();
                arrayList.add(new N08353_d(string2, string2.split(" "), null));
            }
            this.bZr = arrayList;
            if (bl) {
                try {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("AutoText", new Object[0])).lN(C01883_LC.b("The AutoText mod is restricted on that server. Check the mod settings for more information.", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    @Override
    public void resetModServerSettings() {
        this.bZr = null;
    }

    static /* synthetic */ List a(C06805_g c06805_g) {
        return c06805_g.entries;
    }

    static /* synthetic */ List b(C06805_g c06805_g) {
        return c06805_g.actionEntries;
    }

    @C02744_aBO
    private static enum N08350_a {
        HIDE(C01883_LC.cW("Hide From Chat")),
        SHOW_TITLE(C01883_LC.cW("Show Text")),
        HIDE_AND_SHOW_TITLE(C01883_LC.cW("Both"));

        private final String text;

        private N08350_a(String string2) {
            this.text = string2;
        }

        public String getText() {
            return C01883_LC.translate(this.text, new Object[0]);
        }
    }

    private static class N08351_b
    extends C03079_aHf {
        @C02746_aBQ
        private String key;
        private transient Pattern pattern = null;
        @C02746_aBQ
        private MutableBoolean useRegex = new MutableBoolean(false);
        @C02746_aBQ
        private MutableBoolean containsMatching = new MutableBoolean(true);
        @C02746_aBQ
        private MutableBoolean caseSensitive = new MutableBoolean(false);
        @C02746_aBQ
        private N08350_a action = N08350_a.HIDE;
        @C02746_aBQ
        private String titleMessage = "";

        private N08351_b() {
        }

        @Override
        public String apw() {
            if (this.key == null || this.key.trim().isEmpty()) {
                return C01883_LC.b("Empty", new Object[0]);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append(" (");
            if (this.useRegex.isTrue()) {
                stringBuilder.append("Regex");
            } else {
                if (this.containsMatching.isTrue()) {
                    stringBuilder.append(C01883_LC.b("Contains", new Object[0]));
                } else {
                    stringBuilder.append(C01883_LC.b("Literal", new Object[0]));
                }
                if (this.caseSensitive.isTrue()) {
                    stringBuilder.append(", ");
                    stringBuilder.append("Case Sensitive");
                }
            }
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public void kt(String string) {
            this.key = string;
            if (this.key == null || this.key.isEmpty()) {
                this.pattern = null;
            } else {
                try {
                    this.pattern = Pattern.compile(this.key);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }

        private boolean matches(String string) {
            boolean bl;
            if (!this.isEnabled()) {
                return false;
            }
            String string2 = this.key;
            if (string2 == null || string2.trim().isEmpty()) {
                return false;
            }
            if (this.useRegex.isTrue()) {
                if (this.pattern == null) {
                    this.kt(string2);
                }
                if (this.pattern == null) {
                    return false;
                }
                Matcher matcher = this.pattern.matcher(string);
                return matcher.find();
            }
            if (this.caseSensitive.isFalse()) {
                string = string.toLowerCase(Locale.ROOT);
                string2 = string2.toLowerCase(Locale.ROOT);
            }
            return (bl = this.containsMatching.isFalse()) ? string.equals(string2) : string.contains(string2);
        }

        public boolean bdm() {
            try {
                Pattern.compile(this.key);
            }
            catch (Exception exception) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Text Action", new Object[0])).lN(C01883_LC.b("Invalid regex matching key '{0}'", this.key)).byT());
                return false;
            }
            return true;
        }

        /* synthetic */ N08351_b(C06806_h c06806_h) {
            this();
        }

        static /* synthetic */ String a(N08351_b n08351_b) {
            return n08351_b.key;
        }

        static /* synthetic */ MutableBoolean b(N08351_b n08351_b) {
            return n08351_b.useRegex;
        }

        static /* synthetic */ MutableBoolean c(N08351_b n08351_b) {
            return n08351_b.containsMatching;
        }

        static /* synthetic */ MutableBoolean d(N08351_b n08351_b) {
            return n08351_b.caseSensitive;
        }

        static /* synthetic */ N08350_a a(N08351_b n08351_b, N08350_a n08350_a) {
            n08351_b.action = n08350_a;
            return n08351_b.action;
        }

        static /* synthetic */ String a(N08351_b n08351_b, String string) {
            n08351_b.titleMessage = string;
            return n08351_b.titleMessage;
        }
    }

    private static class N08353_d {
        private final String command;
        private final String[] bZD;

        private N08353_d(String string, String[] stringArray) {
            this.command = string;
            this.bZD = stringArray;
        }

        private boolean matches(String string) {
            if (string == null || this.command.length() > string.length()) {
                return false;
            }
            String[] stringArray = string.split(" ");
            if (this.bZD.length > stringArray.length) {
                return false;
            }
            for (int i = 0; i < this.bZD.length; ++i) {
                String string2 = this.bZD[i];
                if (string2.equalsIgnoreCase(stringArray[i])) continue;
                return false;
            }
            return true;
        }

        /* synthetic */ N08353_d(String string, String[] stringArray, C06806_h c06806_h) {
            this(string, stringArray);
        }
    }

    public static class N08352_c
    extends C03079_aHf {
        @C02746_aBQ
        private C02565_Xw.N03455_a toggleKey;
        @C02746_aBQ
        private boolean migratedKeys = false;
        @C02746_aBQ
        private C05295_gm toggleKeybind;
        @C02746_aBQ
        private String command;
        @C02746_aBQ
        private String name;

        N08352_c(String string, String string2, C05295_gm c05295_gm) {
            super(string, false);
            this.command = string2;
            this.name = string;
            this.toggleKeybind = c05295_gm;
            this.bdn();
        }

        @Override
        public void setEnabled(boolean bl) {
            super.setEnabled(bl);
        }

        @Override
        public String apw() {
            return this.name;
        }

        @Override
        public String aqJ() {
            List list = C05125_db.getInstance().getWrapper().getActiveModProfile().getAutoText().bZr;
            if (list != null) {
                boolean bl = false;
                for (N08353_d n08353_d : list) {
                    if (!n08353_d.matches(this.command)) continue;
                    bl = true;
                    break;
                }
                if (!bl) {
                    return (Object)((Object)C02489_WZ.RED) + this.name;
                }
            }
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }

        public C05295_gm aoV() {
            this.bdn();
            return this.toggleKeybind;
        }

        private void bdn() {
            if (this.toggleKeybind == null) {
                this.toggleKeybind = new C05295_gm();
                C05125_db.jI.a(new C05296_gn(C01883_LC.b("Auto Text", new Object[0]), this.name, this.toggleKeybind, new C06834_v(this)));
            }
            if (!this.migratedKeys && this.toggleKey != null) {
                this.toggleKeybind.b(this.toggleKey);
                this.migratedKeys = true;
            }
        }

        static /* synthetic */ String a(N08352_c n08352_c, String string) {
            n08352_c.name = string;
            return n08352_c.name;
        }

        static /* synthetic */ String b(N08352_c n08352_c, String string) {
            n08352_c.command = string;
            return n08352_c.command;
        }
    }
}

