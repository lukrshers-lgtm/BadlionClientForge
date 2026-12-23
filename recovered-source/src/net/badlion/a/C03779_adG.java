/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 */
package net.badlion.a;

import com.google.common.base.Charsets;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03729_acJ;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03788_adP;
import net.badlion.a.C03824_adz;

public class C03779_adG
extends C03773_adA {
    private static final Pattern aWQ = Pattern.compile("^(?<sent>\\d+)(:(?<received>\\d+))?$");
    private static final Pattern aWR = Pattern.compile("^(?<game>[\\w\\s]+):(?<sent>\\d+)(:(?<received>\\d+))?$");
    @C02746_aBQ
    protected Date date;

    public C03779_adG() {
    }

    public C03779_adG(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return this.date;
    }

    public String auk() {
        return DATE_FORMATTER.format(this.date);
    }

    public File getFile() {
        return C03628_aaO.aTx.k(this.date);
    }

    public C03779_adG b(C03773_adA c03773_adA) {
        if (!(c03773_adA instanceof C03779_adG)) {
            throw new IllegalArgumentException("Cannot merge with StatsDaily");
        }
        C03779_adG c03779_adG = (C03779_adG)c03773_adA;
        if (!this.date.equals(c03779_adG.date)) {
            throw new IllegalArgumentException("Dates do not match!");
        }
        super.a(c03773_adA);
        return this;
    }

    public void save() {
        C03628_aaO.aTC.a(this);
    }

    public void aul() {
        C03788_adP c03788_adP = C03628_aaO.aTx;
        File file = c03788_adP.j(this.date);
        if (!file.exists()) {
            return;
        }
        C03729_acJ.N04824_a n04824_a = C03628_aaO.aTD.b(this.date);
        try {
            List<String> list = Files.readAllLines(file.toPath(), Charsets.UTF_8);
            if (list.size() < 2) {
                c03788_adP.delete(file);
                return;
            }
            Matcher matcher = aWQ.matcher(list.get(0));
            if (matcher.matches()) {
                this.tipsSent = Integer.parseInt(matcher.group("sent"));
                if (matcher.group("received") != null) {
                    this.tipsReceived = Integer.parseInt(matcher.group("received"));
                }
            }
            if (n04824_a == C03729_acJ.N04824_a.BACKTRACK) {
                this.tipsReceived /= 2;
            }
            this.xpSent = this.tipsSent * 50;
            this.xpReceived = (n04824_a == C03729_acJ.N04824_a.BEFORE ? 30 : 60) * this.tipsReceived;
            Iterator<String> iterator = list.iterator();
            for (int i = 0; i < 2; ++i) {
                if (!iterator.hasNext()) continue;
                iterator.next();
            }
            HashMap<String, C03824_adz> hashMap = new HashMap<String, C03824_adz>();
            while (iterator.hasNext()) {
                String string = iterator.next();
                if (!aWR.matcher(string).matches()) continue;
                String[] object = string.split(":");
                hashMap.put(object[0], new C03824_adz(Integer.parseInt(object[1]), object.length > 2 ? Integer.parseInt(object[2]) : 0));
            }
            this.gameStatistics = hashMap;
            for (C03728_acI.N04822_b n04822_b : this.settings.atp()) {
                if (!this.gameStatistics.containsKey(n04822_b.getName())) continue;
                C03824_adz c03824_adz = (C03824_adz)this.gameStatistics.get(n04822_b.getName());
                for (String string : n04822_b.atv()) {
                    this.a(string, c03824_adz);
                }
            }
            for (C03728_acI.N04821_a n04821_a : this.settings.atq()) {
                for (String string : n04821_a.att()) {
                    if (!this.gameStatistics.containsKey(string)) continue;
                    C03824_adz c03824_adz = (C03824_adz)this.gameStatistics.get(string);
                    for (String string2 : n04821_a.atu()) {
                        this.a(string2, c03824_adz);
                    }
                }
            }
            c03788_adP.delete(file);
            C03628_aaO.LOGGER.info("Migrated legacy stats file " + file.getName());
            this.save();
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not read file " + file.getName(), (Throwable)iOException);
            this.save();
        }
    }

    @Override
    public /* synthetic */ C03773_adA a(C03773_adA c03773_adA) {
        return this.b(c03773_adA);
    }
}

