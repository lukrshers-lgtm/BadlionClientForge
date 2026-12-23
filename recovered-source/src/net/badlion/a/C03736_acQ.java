/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonSyntaxException
 *  org.apache.commons.io.FileUtils
 */
package net.badlion.a;

import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03780_adH;
import net.badlion.a.C03787_adO;
import net.badlion.a.C03788_adP;
import org.apache.commons.io.FileUtils;

public class C03736_acQ {
    private final C03788_adP aWr;
    private final Map<Date, C03779_adG> aWf = new ConcurrentHashMap<Date, C03779_adG>();
    private Date aWD;
    private final AtomicInteger aWE;

    public C03736_acQ() {
        this.aWr = C03628_aaO.aTx;
        this.aWD = C03787_adO.auq();
        this.aWE = new AtomicInteger(-1);
    }

    public synchronized C03779_adG atI() {
        return this.eN(false);
    }

    private synchronized C03779_adG eN(boolean bl) {
        Date date = C03787_adO.auq();
        if (!this.aWD.equals(date)) {
            this.a(this.c(this.aWD));
            this.aWD = date;
        }
        if (!bl) {
            this.aWE.set(140);
        }
        return this.c(this.aWD);
    }

    public C03779_adG atJ() {
        return this.eN(true);
    }

    public C03779_adG c(Date date) {
        if (this.aWf.containsKey(date)) {
            return this.aWf.get(date);
        }
        C03779_adG c03779_adG = this.b(new C03779_adG(date));
        this.aWf.put(date, c03779_adG);
        return c03779_adG;
    }

    public C03780_adH a(Date date, Date date2) {
        Date date3;
        if (date.before(this.aWr.aut())) {
            date = this.aWr.aut();
        }
        if (date2.after(date3 = C03787_adO.auq())) {
            date2 = date3;
        }
        C03780_adH c03780_adH = new C03780_adH(date, date2);
        int n = C03787_adO.b(date, date2);
        Date date4 = date;
        for (int i = 0; i < n; ++i) {
            c03780_adH.c(this.c(date4));
            date4 = C03787_adO.b(date4, 1L);
        }
        return c03780_adH;
    }

    public C03780_adH atK() {
        return this.a(this.aWr.aut(), C03787_adO.auq());
    }

    public void a(C03779_adG c03779_adG) {
        this.aWf.put(c03779_adG.getDate(), c03779_adG);
        File file = c03779_adG.getFile();
        try {
            String string = C03628_aaO.aTw.toJson((Object)c03779_adG);
            FileUtils.writeStringToFile((File)file, (String)string, (Charset)StandardCharsets.UTF_8);
            C03628_aaO.LOGGER.info("Saved " + c03779_adG.getFile().getName());
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not write to " + file, (Throwable)iOException);
        }
    }

    private C03779_adG b(C03779_adG c03779_adG) {
        File file = c03779_adG.getFile();
        try {
            String string = FileUtils.readFileToString((File)file);
            return c03779_adG.b((C03773_adA)C03628_aaO.aTw.fromJson(string, C03779_adG.class));
        }
        catch (FileNotFoundException fileNotFoundException) {
            return c03779_adG;
        }
        catch (JsonSyntaxException | IllegalArgumentException throwable) {
            C03628_aaO.LOGGER.warn(file.getName() + " has invalid contents, resetting...");
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not read " + file.getName() + "!", (Throwable)iOException);
        }
        this.a(c03779_adG);
        return c03779_adG;
    }

    public void atL() {
        if (this.aWE.get() > 0) {
            this.aWE.decrementAndGet();
            return;
        }
        if (this.aWE.get() == 0) {
            this.a(this.c(this.aWD));
            this.aWE.decrementAndGet();
        }
    }
}

