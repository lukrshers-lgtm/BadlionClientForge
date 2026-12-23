/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.clientcommon.util;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02533_XQ;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03000_aGF;
import net.badlion.a.C03003_aGI;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import org.apache.commons.lang3.StringUtils;

public abstract class C07060_l
implements Runnable {
    private static final AtomicInteger cCS = new AtomicInteger(0);
    protected String ip;
    protected int port;
    protected String cCT;
    protected int cCU;
    protected boolean error;
    protected boolean cCV;

    protected abstract void t(String var1);

    protected abstract void d(String var1, boolean var2);

    private String a(C03003_aGI c03003_aGI) {
        String string;
        int n = c03003_aGI.bxM();
        switch (n) {
            case -1: {
                string = C01883_LC.b("There is a Badlion Client launcher update available. Restart the Badlion Client launcher.", new Object[0]);
                break;
            }
            case -2: {
                int n2 = this.port + 3001;
                string = C01883_LC.b("Cannot contact BAC servers. Contact the server owner and verify they have port {0} open.", n2);
                break;
            }
            case -9: {
                string = C01883_LC.b("[BAC] Please wait before reconnecting!", new Object[0]);
                break;
            }
            case -18: {
                string = C01883_LC.b("The Minecraft Client needs an update. Re-Launch your client.", new Object[0]);
                break;
            }
            case -19: {
                string = C01883_LC.b("BAC was unable to start. Try restarting Minecraft.", new Object[0]);
                break;
            }
            case -20: {
                string = C01883_LC.b("BAC wasn't ready due to an update. Please restart your computer.", new Object[0]);
                break;
            }
            case -21: {
                string = C01883_LC.b("BAC has encountered an error. Try restarting Minecraft.", new Object[0]);
                break;
            }
            case -22: {
                string = C01883_LC.b("BAC is not running, try again later.", new Object[0]);
                break;
            }
            case -23: {
                string = C01883_LC.b("You have been banned via BAC.", new Object[0]);
                if (c03003_aGI.ban_data == null || !c03003_aGI.ban_data.czE) break;
                string = string + "\n" + C01883_LC.b("You will be unbanned on {0}", SimpleDateFormat.getDateTimeInstance(1, 2, Locale.US).format(new Date(c03003_aGI.ban_data.czF)));
                break;
            }
            case -24: {
                string = C01883_LC.b("Badlion Anticheat (BAC) could not contact the anticheat servers at the moment. Maybe they are offline? Please try again later.", new Object[0]);
                break;
            }
            case -25: {
                string = C01883_LC.b("Error connecting to Badlion Servers. Check your internet.", new Object[0]);
                break;
            }
            case -26: {
                string = C01883_LC.b("You cannot join BAC servers when the Badlion Client Launcher is no longer open", new Object[0]);
                break;
            }
            case -28: {
                string = C01883_LC.b("The Badlion Client has detected active macros on your machine. Please disable them completely before using BAC.", new Object[0]);
                break;
            }
            case -29: {
                string = C01883_LC.b("Cannot connect to BAC servers, check your internet connection.", new Object[0]);
                break;
            }
            case -30: {
                string = C01883_LC.b("This BAC Server is currently full.", new Object[0]);
                break;
            }
            case -31: {
                string = C01883_LC.b("No BAC license can be found. This means that the server does you are trying to join does not have BAC properly setup.", new Object[0]);
                break;
            }
            case -33: {
                string = C01883_LC.b("BAC is still shutting down from the previous session. Please try rejoining again in a couple of minutes.", new Object[0]);
                break;
            }
            case -34: {
                string = C01883_LC.b("Please unload or update the following device driver ({0}) and reboot your PC to play with BAC. You can update outdated drivers via the Windows Update functionality. Contact Badlion support if you require further assistance.", c03003_aGI.bxP());
                break;
            }
            default: {
                string = C01883_LC.b("Badlion Client Error {0}", n);
            }
        }
        return string;
    }

    private C03003_aGI D(String string, int n) {
        C03003_aGI c03003_aGI = (C03003_aGI)C05125_db.iR.fromJson(C05125_db.getInstance().getWrapper().sendInitialHeartbeat(string, n, C05125_db.minecraft.lT().adv()), C03003_aGI.class);
        if (c03003_aGI.aoj() != null && !c03003_aGI.aoj().isEmpty()) {
            C05125_db.getInstance().getModProfileManager().i(c03003_aGI.aoj());
            ArrayList<String> arrayList = new ArrayList<String>();
            for (Map.Entry<String, C03000_aGF> entry : C05125_db.getInstance().getModProfileManager().aoj().entrySet()) {
                for (C02613_Yr c02613_Yr : C05125_db.getInstance().getActiveModProfile().getAllMods()) {
                    if (!c02613_Yr.getName().equals(entry.getKey())) continue;
                    c02613_Yr.handleDisallowedMods(entry.getValue());
                    if (entry.getValue() == null || !entry.getValue().Tx()) continue;
                    arrayList.add(c02613_Yr.getDisplayName());
                }
            }
            if (arrayList.size() > 0) {
                try {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Disabled Mods", new Object[0])).lN(C01883_LC.b("The following mods are disabled on this server: {0}", StringUtils.join(arrayList, (String)", "))).a(C03056_aHI.N04018_a.INFO).byT());
                }
                catch (Exception exception) {}
            }
        } else {
            C05125_db.getInstance().getModProfileManager().i((Map<String, C03000_aGF>)null);
        }
        if (c03003_aGI.bxN() != null) {
            this.ip = c03003_aGI.bxN();
            this.port = c03003_aGI.bxO();
            this.cCT = c03003_aGI.bxN();
            this.cCU = c03003_aGI.bxO();
        } else {
            this.ip = string;
            this.port = n;
        }
        return c03003_aGI;
    }

    @Override
    public void run() {
        Object object;
        Object object2;
        Thread.currentThread().setName("Connect Worker Thread" + cCS.incrementAndGet());
        while (this.ip == null) {
            try {
                Thread.sleep(10L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
        C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
        c05131_dh.setPremium(false);
        c05131_dh.setCurrentPremiumConnection(null);
        c05131_dh.setCurrentIp(null);
        c05131_dh.setConnectingHostname(this.ip);
        this.t("Contacting client");
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            object2 = C05125_db.minecraft.j(this.ip, this.port);
            if (object2 == null) {
                this.d("Unknown host", true);
                this.error = true;
                return;
            }
            this.ip = ((InetSocketAddress)object2).getHostName();
            this.port = ((InetSocketAddress)object2).getPort();
        }
        try {
            object = InetAddress.getByName(this.ip);
            object2 = ((InetAddress)object).getHostAddress();
        }
        catch (UnknownHostException unknownHostException) {
            this.d("Unknown host", true);
            this.error = true;
            return;
        }
        this.t("Checking server");
        object = C02533_XQ.eQ(this.ip + ":" + this.port);
        if (((C02533_XQ.N03411_a)object).isEnabled()) {
            c05131_dh.setPremium(true);
            c05131_dh.setCurrentPremiumConnection((String)object2 + ":" + this.port);
        } else {
            c05131_dh.setPremium(false);
            c05131_dh.setCurrentPremiumConnection(null);
        }
        if (c05131_dh.isPremium()) {
            this.t("Enabling Badlion Anticheat (BAC)");
            if (object2 == null) {
                this.d("Error with BAC connection", false);
                this.error = true;
                c05131_dh.setCurrentPremiumConnection(null);
                c05131_dh.setPremium(false);
                return;
            }
            c05131_dh.setCurrentIp((String)object2 + ":" + this.port);
            int n = 0;
            int n2 = 1337;
            C03003_aGI c03003_aGI = null;
            while (n2 == 1337) {
                c03003_aGI = this.D((String)(((C02533_XQ.N03411_a)object).akk() ? this.ip : object2), this.port);
                n2 = c03003_aGI == null ? 1337 : c03003_aGI.bxM();
                try {
                    Thread.sleep(100L);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (n++ <= 100) continue;
            }
            if (n2 != 0) {
                String string = this.a(c03003_aGI);
                this.d(string, true);
                this.error = true;
                c05131_dh.setCurrentPremiumConnection(null);
                c05131_dh.setPremium(false);
                return;
            }
        } else {
            c05131_dh.setCurrentPremiumConnection(null);
            c05131_dh.setPremium(false);
        }
        this.t(null);
        this.cCV = true;
    }

    public boolean isDone() {
        return this.cCV;
    }

    public String vf() {
        return this.ip;
    }

    public int getPort() {
        return this.port;
    }

    public String bAh() {
        return this.cCT;
    }

    public int bAi() {
        return this.cCU;
    }
}

