/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03722_acC;
import net.badlion.a.C03723_acD;
import net.badlion.a.C03725_acF;
import net.badlion.a.C03727_acH;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03731_acL;
import net.badlion.a.C03736_acQ;
import net.badlion.a.C03737_acR;
import net.badlion.a.C03740_acU;
import net.badlion.a.C03770_acy;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03787_adO;
import org.jetbrains.annotations.NotNull;

public class C03724_acE
extends C03723_acD {
    private static final SimpleDateFormat aWk = new SimpleDateFormat("d/M/yyyy");
    private static final SimpleDateFormat aWl = new SimpleDateFormat("mm:ss");
    private final C03628_aaO autotip;

    public C03724_acE(C03628_aaO c03628_aaO) {
        this.autotip = c03628_aaO;
    }

    @Override
    public String getCommandName() {
        return "autotip";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return C03628_aaO.aTJ.ab("command.usage");
    }

    @Override
    public List<String> abN() {
        return Collections.singletonList("at");
    }

    @Override
    public void k(String[] stringArray) {
        C03727_acH c03727_acH = this.autotip.apC();
        C03722_acC c03722_acC = C03628_aaO.aTA;
        C03737_acR c03737_acR = C03628_aaO.aTB;
        C03731_acL c03731_acL = C03628_aaO.aTF;
        C03736_acQ c03736_acQ = C03628_aaO.aTC;
        C03728_acI c03728_acI = C03628_aaO.aTK;
        if (stringArray.length <= 0) {
            c03722_acC.m("command.usage", new Object[0]);
            return;
        }
        block19 : switch (stringArray[0].toLowerCase(Locale.ROOT)) {
            case "s": 
            case "stats": {
                String string;
                Date date = C03787_adO.auq();
                if (stringArray.length <= 1) {
                    c03736_acQ.c(date).print();
                    return;
                }
                switch (string = stringArray[1].toLowerCase(Locale.ROOT)) {
                    case "d": 
                    case "day": 
                    case "daily": 
                    case "today": {
                        c03736_acQ.c(date).print();
                        break block19;
                    }
                    case "yd": 
                    case "yesterday": {
                        c03736_acQ.c(C03787_adO.a(date, 1L)).print();
                        break block19;
                    }
                    case "w": 
                    case "week": 
                    case "weekly": {
                        c03736_acQ.a(C03787_adO.a(date, 1), C03787_adO.a(date, 7)).print();
                        break block19;
                    }
                    case "m": 
                    case "month": 
                    case "monthly": {
                        c03736_acQ.a(C03787_adO.b(date, 1), C03787_adO.b(date, C03787_adO.e(date))).print();
                        break block19;
                    }
                    case "y": 
                    case "year": 
                    case "yearly": {
                        c03736_acQ.a(C03787_adO.c(date, 1), C03787_adO.c(date, C03787_adO.f(date))).print();
                        break block19;
                    }
                    case "a": 
                    case "all": 
                    case "total": 
                    case "life": 
                    case "lifetime": {
                        c03736_acQ.atK().print();
                        break block19;
                    }
                }
                if (string.contains("-")) {
                    ArrayList<Date> arrayList = new ArrayList<Date>(2);
                    for (String string2 : string.split("-")) {
                        Date date2;
                        try {
                            date2 = aWk.parse(string2);
                        }
                        catch (ParseException parseException) {
                            continue;
                        }
                        arrayList.add(date2);
                        if (arrayList.size() != 2) continue;
                        Collections.sort(arrayList);
                        break;
                    }
                    if (arrayList.size() != 2) {
                        c03722_acC.m("command.stats.invalidRange", new Object[0]);
                        return;
                    }
                    c03736_acQ.a((Date)arrayList.get(0), (Date)arrayList.get(1)).print();
                    break;
                }
                if (string.contains("/")) {
                    try {
                        Date date3 = aWk.parse(string);
                        c03736_acQ.c(date3).print();
                    }
                    catch (ParseException parseException) {
                        c03722_acC.m("command.stats.invalidDate", new Object[0]);
                    }
                    break;
                }
                c03722_acC.m("command.stats.usage", new Object[0]);
                break;
            }
            case "?": 
            case "info": {
                C03779_adG c03779_adG = c03736_acQ.atJ();
                c03722_acC.fv("command.info").asY().l("version", C03628_aaO.aTy).a("credits", (C03770_acy.N04868_a n04868_a) -> n04868_a.h(new Object[0]).j(n04868_a.ab("creditsHover"), new Object[0]).send()).fs("Ported to the Badlion Client by the Badlion Developer Team").l("status." + (c03727_acH.isEnabled() ? "enabled" : "disabled"), new Object[0]).l("messages", new Object[]{c03727_acH.atf()}).l("tipsSent", c03779_adG.atZ()).l("tipsReceived", c03779_adG.aub()).l("statsCommand", new Object[0]).asY();
                break;
            }
            case "m": 
            case "messages": {
                try {
                    if (stringArray.length > 1) {
                        C03720_acA c03720_acA = C03720_acA.valueOfIgnoreCase(stringArray[1]);
                        c03727_acH.b(c03720_acA).ath();
                    } else {
                        c03727_acH.atg().ath();
                    }
                    c03722_acC.m("command.messages.next", new Object[]{c03727_acH.atf()});
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    c03722_acC.m("command.messages.error", stringArray.length > 1 ? stringArray[1] : null);
                }
                break;
            }
            case "t": 
            case "toggle": {
                if (!c03731_acL.atB()) {
                    c03727_acH.b(this.autotip).ath();
                    c03722_acC.fv("command.toggle").l(c03727_acH.isEnabled() ? "enabled" : "disabled", new Object[0]);
                    return;
                }
                if (!c03727_acH.isEnabled()) {
                    if (!c03731_acL.isLoggedIn()) {
                        this.autotip.login();
                        c03727_acH.a(this.autotip, true).ath();
                        c03722_acC.m("command.toggle.enabled", new Object[0]);
                        break;
                    }
                    c03722_acC.m("command.toggle.error", new Object[0]);
                    break;
                }
                if (c03731_acL.isLoggedIn()) {
                    c03737_acR.a(C03737_acR.N04833_a.LOGOUT, c03731_acL::logout);
                    c03727_acH.a(this.autotip, false).ath();
                    c03722_acC.m("command.toggle.disabled", new Object[0]);
                    break;
                }
                c03722_acC.m("command.toggle.error", new Object[0]);
                break;
            }
            case "w": 
            case "wave": {
                if (!c03727_acH.isEnabled()) {
                    c03722_acC.m("error.disabled", new Object[0]);
                    return;
                }
                if (!c03731_acL.atB()) {
                    c03722_acC.m("error.disabledHypixel", new Object[0]);
                    return;
                }
                if (c03731_acL.atD() == 0L) {
                    c03722_acC.m("command.wave.error", new Object[0]);
                    return;
                }
                long l = System.currentTimeMillis();
                String string = aWl.format(C03787_adO.t((c03731_acL.atD() - l) / 1000L + 1L));
                String string3 = aWl.format(C03787_adO.t((l - c03731_acL.atC()) / 1000L));
                c03722_acC.fv("command.wave").asY().l("nextWave", string).l("lastWave", string3).asY();
                break;
            }
            case "changelog": {
                c03722_acC.fv("command.changelog").asY().l("version", C03628_aaO.aTy).a("entry", new C03725_acF(this, c03728_acI)).asY();
                break;
            }
            case "debug": {
                C03740_acU c03740_acU = C03628_aaO.aTE;
                C02555_Xm c02555_Xm = c03740_acU.afB();
                c03722_acC.fv("command.debug").asY().l("serverIp", c03740_acU.Vz()).l("mcVersion", C03628_aaO.aTz).l("header." + (c02555_Xm == null ? "none" : "present"), c02555_Xm == null ? null : c02555_Xm.ajp()).asY();
                break;
            }
            case "reload": {
                try {
                    this.autotip.apA();
                    this.autotip.apB();
                    c03722_acC.m("command.reload.success", new Object[0]);
                }
                catch (IllegalStateException illegalStateException) {
                    c03722_acC.m("command.reload.error", new Object[0]);
                }
                break;
            }
            default: {
                c03722_acC.n(this.abM(), new Object[0]);
            }
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        switch (stringArray.length) {
            case 1: {
                return this.a(stringArray, "stats", "info", "messages", "toggle", "wave", "changelog");
            }
            case 2: {
                switch (stringArray[0].toLowerCase(Locale.ROOT)) {
                    case "s": 
                    case "stats": {
                        return this.a(stringArray, "day", "yesterday", "week", "month", "year", "lifetime");
                    }
                }
            }
        }
        return Collections.emptyList();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

