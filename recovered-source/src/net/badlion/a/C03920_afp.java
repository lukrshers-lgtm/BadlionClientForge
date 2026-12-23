/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03918_afn;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03921_afq;
import net.badlion.a.C03922_afr;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03920_afp {
    private static final Logger LOGGER = LogManager.getLogger(C03920_afp.class);
    private static final Pattern bbn = Pattern.compile("We've generated a random username for you: \\s*(?<nick>\\S+)");
    private final List<C03918_afn> bbo = new ArrayList<C03918_afn>();
    private final Cache<String, String> bbp = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
    private final Cache<C02555_Xm, C02555_Xm> bbq = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
    private final Set<String> bbr = new HashSet<String>();
    private final List<Integer> bbs = new ArrayList<Integer>(128);
    private int bbt;

    void a(C03919_afo c03919_afo) {
        Object object;
        Object object2;
        Object object3;
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws != null && c02508_Ws.afL()) {
            object3 = c02508_Ws.afM();
            int n = c02508_Ws.afN();
            if (object3 != null && n < object3.adB()) {
                try {
                    object2 = object3.cZ(n);
                    if (object2 == null || ((String)object2).trim().isEmpty()) {
                        return;
                    }
                    try {
                        object2 = C05125_db.jd.dW((String)object2).ajp();
                    }
                    catch (JsonSyntaxException | NullPointerException throwable) {
                        // empty catch block
                    }
                    object2 = C02489_WZ.getTextWithoutFormattingCodes(((String)object2).replace("\n", " "));
                    object = bbn.matcher((CharSequence)object2);
                    if (((Matcher)object).find()) {
                        String string = ((Matcher)object).group("nick");
                        this.z(string, C05125_db.minecraft.lT().getUsername());
                    }
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to replace nick in book : " + exception.getMessage(), (Throwable)exception);
                }
            }
        }
        if ((object3 = C05125_db.minecraft.UZ()) != null) {
            C02423_VM c02423_VM = C05125_db.minecraft.lT();
            object2 = c02423_VM.getPlayerUUID();
            object = c02423_VM.getUsername();
            for (C02419_VI c02419_VI : object3.acU()) {
                boolean bl;
                UUID uUID = c02419_VI.getId();
                String string = c02419_VI.getName();
                boolean bl2 = bl = uUID != null && uUID.equals(object2);
                if (c03919_afo.hideOwnName.isTrue() && bl && !c03919_afo.selfName.isEmpty()) {
                    this.z(string, c03919_afo.selfName);
                    continue;
                }
                if (c03919_afo.hideOwnName.isFalse() && bl) {
                    if (string.equalsIgnoreCase((String)object)) continue;
                    this.z(string, (String)object);
                    continue;
                }
                if (!c03919_afo.hideOtherNames.isTrue()) continue;
                this.z(string, C03919_afo.wordManager.a(c03919_afo, string));
            }
        }
    }

    public String[] a(String[] stringArray, String string) {
        C03919_afo c03919_afo = C05125_db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        if (!c03919_afo.isEnabled() || c03919_afo.hideNames.isFalse()) {
            return stringArray;
        }
        String[] stringArray2 = string.split(" ");
        String string2 = stringArray2[stringArray2.length - 1];
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = this.apply(stringArray[i]);
        }
        for (C03918_afn c03918_afn : this.bbo) {
            if (!c03918_afn.axo().toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(c03918_afn.axo());
        }
        HashSet hashSet = Sets.newHashSet((Object[])stringArray);
        hashSet.addAll(arrayList);
        return hashSet.toArray(new String[0]);
    }

    public String fS(String string) {
        C03919_afo c03919_afo = C05125_db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        if (!c03919_afo.isEnabled() || c03919_afo.hideNames.isFalse()) {
            return string;
        }
        for (C03918_afn c03918_afn : this.bbo) {
            string = c03918_afn.axn().matcher(string).replaceAll(Matcher.quoteReplacement(c03918_afn.axm()));
        }
        return string;
    }

    @C02746_aBQ
    public String apply(String string) {
        if (string == null) {
            return null;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return string;
        }
        C03919_afo c03919_afo = c02608_Ym.getNickHider();
        if (!c03919_afo.isEnabled() || c03919_afo.hideNames.isFalse()) {
            return string;
        }
        String string2 = (String)this.bbp.getIfPresent((Object)string);
        if (string2 == null) {
            string2 = this.fT(string);
            this.bbp.put((Object)string, (Object)string2);
        }
        return string2;
    }

    @C02746_aBQ
    public C02555_Xm apply(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            return null;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return c02555_Xm;
        }
        C03919_afo c03919_afo = c02608_Ym.getNickHider();
        if (!c03919_afo.isEnabled() || c03919_afo.hideNames.isFalse()) {
            return c02555_Xm;
        }
        C02555_Xm c02555_Xm2 = (C02555_Xm)this.bbq.getIfPresent((Object)c02555_Xm);
        if (c02555_Xm2 == null) {
            c02555_Xm2 = c02555_Xm.ajv().b(new C03921_afq(this));
            this.bbq.put((Object)c02555_Xm, (Object)c02555_Xm2);
        }
        return c02555_Xm2;
    }

    private String fT(String string) {
        int n = 0;
        int n2 = 0;
        for (C03918_afn c03918_afn : this.bbo) {
            if (c03918_afn.axl().matcher(string).find()) {
                if (n2 >= this.bbs.size()) {
                    this.bbs.add(n);
                } else {
                    this.bbs.set(n2, n);
                }
                ++n2;
            }
            ++n;
        }
        n = 0;
        Iterator<Object> iterator = this.bbs.iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (++n > n2) break;
            C03918_afn c03918_afn = this.bbo.get(n3);
            string = c03918_afn.axl().matcher(string).replaceAll(Matcher.quoteReplacement(c03918_afn.axo()));
        }
        return string;
    }

    void reset() {
        this.bbo.clear();
        this.bbp.invalidateAll();
        this.bbq.invalidateAll();
        this.bbr.clear();
        this.bbs.clear();
        this.axq();
    }

    private void z(String string, String string2) {
        String string3 = string.toLowerCase(Locale.ROOT);
        if (this.bbr.contains(string3)) {
            return;
        }
        if (string.isEmpty() || string.contains(" ")) {
            return;
        }
        this.bbr.add(string3);
        int n = 66;
        String string4 = "\\b" + Pattern.quote(string2) + "\\b";
        C03918_afn c03918_afn = new C03918_afn(Pattern.compile(Pattern.quote(string), n), string, Pattern.compile(string4, n), string2);
        this.bbo.add(c03918_afn);
        Collections.sort(this.bbo, new C03922_afr(this));
        this.bbp.invalidateAll();
        this.bbq.invalidateAll();
        this.axq();
    }

    public int axp() {
        return this.bbt;
    }

    public void axq() {
        ++this.bbt;
    }

    public boolean isActive() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return false;
        }
        C03919_afo c03919_afo = c02608_Ym.getNickHider();
        return c03919_afo.isEnabled() && !c03919_afo.hideNames.isFalse();
    }

    static /* synthetic */ String a(C03920_afp c03920_afp, String string) {
        return c03920_afp.fT(string);
    }
}

