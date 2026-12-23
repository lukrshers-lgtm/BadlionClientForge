/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03790_adR;
import net.badlion.a.C03791_adS;
import net.badlion.a.C03809_adk;
import net.badlion.a.C03811_adm;

@C02744_aBO
public class C03728_acI {
    private C03790_adR latestVersion;
    private List<C03791_adS> versions;
    private String hypixelHeader;
    private int xpPerTipSent;
    private int xpPerTipReceived;
    private Date xpChangeDate;
    private List<N04822_b> gameGroups;
    private List<N04821_a> gameAliases;
    private List<C03809_adk> messages;
    private List<C03811_adm> statsMessages;

    public C03790_adR atk() {
        return this.latestVersion;
    }

    public C03791_adS a(C03790_adR c03790_adR) {
        for (C03791_adS c03791_adS : this.versions) {
            if (!c03791_adS.auv().equals(c03790_adR)) continue;
            return c03791_adS;
        }
        return new C03791_adS(c03790_adR, C03791_adS.N04892_a.OPTIONAL, "&cVersion not found.");
    }

    public List<C03791_adS> b(C03790_adR c03790_adR) {
        LinkedList<C03791_adS> linkedList = new LinkedList<C03791_adS>();
        for (C03791_adS c03791_adS : this.versions) {
            C03790_adR c03790_adR2 = c03791_adS.auv();
            if (c03790_adR2.d(c03790_adR) <= 0 || c03790_adR2.d(this.latestVersion) >= 1) continue;
            linkedList.add(c03791_adS);
        }
        return linkedList;
    }

    public String atl() {
        return this.hypixelHeader;
    }

    public int atm() {
        return this.xpPerTipSent;
    }

    public int atn() {
        return this.xpPerTipReceived;
    }

    public Date ato() {
        return this.xpChangeDate;
    }

    public List<N04822_b> atp() {
        return this.gameGroups;
    }

    public List<N04821_a> atq() {
        return this.gameAliases;
    }

    public List<C03809_adk> atr() {
        return this.messages;
    }

    public List<C03811_adm> ats() {
        return this.statsMessages;
    }

    @C02744_aBO
    public static class N04821_a {
        private String alias;
        private List<String> aliases;
        private String game;
        private List<String> games;

        public List<String> att() {
            if (this.alias != null) {
                return Collections.singletonList(this.alias);
            }
            return this.aliases;
        }

        public List<String> atu() {
            if (this.game != null) {
                return Collections.singletonList(this.game);
            }
            return this.games;
        }
    }

    @C02744_aBO
    public static class N04822_b {
        private String name;
        private Set<String> games;

        public String getName() {
            return this.name;
        }

        public Set<String> atv() {
            return this.games;
        }
    }
}

