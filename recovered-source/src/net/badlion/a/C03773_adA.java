/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03722_acC;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03774_adB;
import net.badlion.a.C03775_adC;
import net.badlion.a.C03776_adD;
import net.badlion.a.C03777_adE;
import net.badlion.a.C03778_adF;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03780_adH;
import net.badlion.a.C03785_adM;
import net.badlion.a.C03824_adz;

@C02744_aBO
public abstract class C03773_adA {
    static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("dd/MM/yyyy");
    private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
    protected final transient C03728_acI settings;
    protected int tipsSent = 0;
    protected int tipsReceived = 0;
    protected int xpSent = 0;
    protected int xpReceived = 0;
    Map<String, C03824_adz> gameStatistics = new ConcurrentHashMap<String, C03824_adz>();

    public C03773_adA() {
        this.settings = C03628_aaO.aTK;
    }

    public String atX() {
        return FORMAT.format(this.atY());
    }

    public int atY() {
        return this.tipsSent + this.tipsReceived;
    }

    public String atZ() {
        return FORMAT.format(this.aua());
    }

    public int aua() {
        return this.tipsSent;
    }

    public void em(int n) {
        this.tipsSent += n;
    }

    public void en(int n) {
        this.eq(n);
        this.em(n / this.settings.atm());
    }

    public String aub() {
        return FORMAT.format(this.auc());
    }

    public int auc() {
        return this.tipsReceived;
    }

    public void eo(int n) {
        this.tipsReceived += n;
    }

    public void ep(int n) {
        this.er(n);
        this.eo(n / this.settings.atn());
    }

    public String aud() {
        return FORMAT.format(this.aue());
    }

    public int aue() {
        return this.xpSent + this.xpReceived;
    }

    public String auf() {
        return FORMAT.format(this.aug());
    }

    public int aug() {
        return this.xpSent;
    }

    public void eq(int n) {
        this.xpSent += n;
    }

    public String auh() {
        return FORMAT.format(this.aui());
    }

    public int aui() {
        return this.xpReceived;
    }

    public void er(int n) {
        this.xpReceived += n;
    }

    public Map<String, C03824_adz> auj() {
        return this.gameStatistics;
    }

    public void v(String string, int n) {
        this.e(string, n, 0);
    }

    public void w(String string, int n) {
        this.e(string, 0, n);
    }

    public void e(String string, int n, int n2) {
        this.a(string, new C03824_adz(n, n2));
    }

    protected void a(String string, C03824_adz c03824_adz) {
        c03824_adz = new C03824_adz(c03824_adz);
        for (C03728_acI.N04822_b object : this.settings.atp()) {
            if (!string.equals(object.getName())) continue;
            for (String string2 : object.atv()) {
                this.a(string2, c03824_adz);
            }
            return;
        }
        for (C03728_acI.N04821_a n04821_a : this.settings.atq()) {
            for (String string3 : n04821_a.att()) {
                if (!string.equals(string3)) continue;
                for (String string4 : n04821_a.atu()) {
                    this.a(string4, c03824_adz);
                }
                return;
            }
        }
        this.a(this.gameStatistics, string, c03824_adz, new C03774_adB(this));
    }

    private <K, V> void a(Map<K, V> map, K k, V v, C03785_adM<? super V, ? super V, ? extends V> c03785_adM) {
        V v2;
        Objects.requireNonNull(c03785_adM);
        Objects.requireNonNull(v);
        V v3 = map.get(k);
        V v4 = v2 = v3 == null ? v : c03785_adM.apply(v3, v);
        if (v2 == null) {
            map.remove(k);
        } else {
            map.put(k, v2);
        }
    }

    public C03773_adA a(C03773_adA c03773_adA) {
        this.tipsSent += c03773_adA.tipsSent;
        this.tipsReceived += c03773_adA.tipsReceived;
        this.xpSent += c03773_adA.xpSent;
        this.xpReceived += c03773_adA.xpReceived;
        for (Map.Entry<String, C03824_adz> entry : c03773_adA.gameStatistics.entrySet()) {
            this.a(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void print() {
        C03722_acC c03722_acC = C03628_aaO.aTA;
        c03722_acC.ata();
        ArrayList<Map.Entry<String, C03824_adz>> arrayList = new ArrayList<Map.Entry<String, C03824_adz>>(this.gameStatistics.entrySet());
        Collections.sort(arrayList, new C03775_adC(this));
        for (Map.Entry entry : arrayList) {
            String string = (String)entry.getKey();
            C03824_adz c03824_adz = (C03824_adz)entry.getValue();
            c03722_acC.fv("command.stats").a("coins", new C03776_adD(this, string, c03824_adz));
        }
        c03722_acC.fv("command.stats").a("tips", new C03778_adF(this)).a("xp", new C03777_adE(this));
        if (this instanceof C03779_adG) {
            c03722_acC.m("command.stats.date", ((C03779_adG)this).auk());
        } else if (this instanceof C03780_adH) {
            C03780_adH c03780_adH = (C03780_adH)this;
            c03722_acC.m("command.stats.dateRange", c03780_adH.auo(), c03780_adH.aup());
        }
        c03722_acC.ata();
    }
}

