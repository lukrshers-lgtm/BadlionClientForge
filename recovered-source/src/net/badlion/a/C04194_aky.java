/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04144_akA;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04193_akx;
import net.badlion.a.C04195_akz;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04313_anK;
import net.badlion.a.C04569_asB;

public class C04194_aky {
    private static final List<C04195_akz> brM = Lists.newArrayList((Object[])new C04195_akz[]{C04195_akz.PROTECTOR, C04195_akz.SUPERIOR, C04195_akz.WISE});
    private transient boolean brN = false;
    private transient long brO = -1L;
    private transient int brP = 0;
    private transient Map<Long, List<C04268_amS>> brQ = new HashMap<Long, List<C04268_amS>>();
    @C04045_aiH
    private final C04170_aka.N05315_a brR = new C04170_aka.N05315_a().aHX().b(Pattern.compile(". You placed a Summoning Eye! \\(\\d/8\\)")).a((C04171_akb c04171_akb, Matcher matcher) -> ++this.brP);
    @C04045_aiH
    private final C04170_aka.N05315_a brS = new C04170_aka.N05315_a().aHX().b(Pattern.compile("You recovered a Summoning Eye!")).a((C04171_akb c04171_akb, Matcher matcher) -> --this.brP);
    @C04045_aiH
    private final C04170_aka.N05315_a brT = new C04170_aka.N05315_a().aHX().b(Pattern.compile("\u262c The (?<dragonType>[A-Za-z ]+) Dragon has spawned!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (this.brP > 0) {
            String string = matcher.group("dragonType");
            this.brN = true;
            C04193_akx c04193_akx = C04083_ait.bhr.aFf().dragonTracker;
            C04195_akz c04195_akz = C04195_akz.fromName(string);
            if (c04195_akz != null) {
                if (c04193_akx.aIB().size() == 3) {
                    c04193_akx.aIB().remove(0);
                }
                c04193_akx.aIB().add(c04195_akz);
            }
            for (C04144_akA c04144_akA : C04144_akA.values()) {
                int n = 0;
                Map<C04144_akA, Integer> map = C04083_ait.bhr.aFf().dragonTracker.aIC();
                if (map.containsKey((Object)c04144_akA)) {
                    n = map.get((Object)c04144_akA);
                }
                c04193_akx.aIC().put(c04144_akA, n + 1);
            }
            if (c04195_akz == C04195_akz.SUPERIOR) {
                c04193_akx.aIC().put(C04144_akA.SUPERIOR, 0);
            }
            c04193_akx.fu(c04193_akx.aID() + this.brP);
            this.brP = 0;
            C04083_ait.bhr.save();
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a brU = new C04170_aka.N05315_a().aHX().b(Pattern.compile(" *[A-Z]* DRAGON DOWN!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (!this.brN) {
            return;
        }
        this.brO = System.currentTimeMillis();
        this.brN = false;
    });

    public int a(C04144_akA c04144_akA) {
        Map<C04144_akA, Integer> map = C04083_ait.bhr.aFf().dragonTracker.aIC();
        if (map.containsKey((Object)c04144_akA)) {
            return map.get((Object)c04144_akA);
        }
        return 0;
    }

    public List<C04195_akz> aIB() {
        return C04083_ait.bhr.aFf().dragonTracker.aIB();
    }

    public void ac(List<C04268_amS> list) {
        this.brQ.entrySet().removeIf(entry -> System.currentTimeMillis() - (Long)entry.getKey() > 1000L);
        this.brQ.put(System.currentTimeMillis(), list);
        if (this.brO == -1L || System.currentTimeMillis() - this.brO > 60000L) {
            return;
        }
        for (List<C04268_amS> list2 : this.brQ.values()) {
            for (C04268_amS c04268_amS : list2) {
                String string;
                if (c04268_amS.aOz() < 1) continue;
                C04193_akx c04193_akx = C04083_ait.bhr.aFf().dragonTracker;
                switch (string = c04268_amS.aOy() == null ? "" : C04569_asB.s(c04268_amS.aOy())) {
                    case "ASPECT_OF_THE_DRAGON": {
                        c04193_akx.aIC().put(C04144_akA.ASPECT_OF_THE_DRAGONS, 0);
                        C04083_ait.bhr.save();
                        break;
                    }
                    case "PET": {
                        C04313_anK c04313_anK = C04569_asB.t(c04268_amS.aOy());
                        if (c04313_anK == null || !"ENDER_DRAGON".equals(c04313_anK.getType())) break;
                        c04193_akx.aIC().put(C04144_akA.ENDER_DRAGON_PET, 0);
                        C04083_ait.bhr.save();
                        break;
                    }
                }
            }
        }
        this.brQ.clear();
    }

    public void reset() {
        this.brP = 0;
        this.brN = false;
        this.brO = -1L;
    }

    public static List<C04195_akz> aIE() {
        return brM;
    }
}

