/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C02423_VM;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03722_acC;
import net.badlion.a.C03732_acM;
import net.badlion.a.C03733_acN;
import net.badlion.a.C03734_acO;
import net.badlion.a.C03735_acP;
import net.badlion.a.C03737_acR;
import net.badlion.a.C03752_acg;
import net.badlion.a.C03754_aci;
import net.badlion.a.C03756_ack;
import net.badlion.a.C03757_acl;
import net.badlion.a.C03759_acn;
import net.badlion.a.C03762_acq;
import net.badlion.a.C03764_acs;
import net.badlion.a.C03765_act;
import net.badlion.a.C03767_acv;
import net.badlion.a.C03780_adH;
import net.badlion.a.C03789_adQ;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.StringUtils;

public class C03731_acL {
    private final C03722_acC aWa;
    private final C03737_acR aWu;
    private final Queue<C03759_acn.N04856_a> aWv = new ConcurrentLinkedQueue<C03759_acn.N04856_a>();
    private C03756_ack aWw;
    private C03752_acg sessionKey = null;
    private boolean aWx = false;
    private boolean aWy = false;
    private long aWz;
    private long aWA;

    public C03731_acL() {
        this.aWa = C03628_aaO.aTA;
        this.aWu = C03628_aaO.aTB;
    }

    public C03752_acg atz() {
        return this.sessionKey;
    }

    public boolean atA() {
        return this.sessionKey != null;
    }

    public boolean atB() {
        return this.aWx;
    }

    public void eM(boolean bl) {
        this.aWx = bl;
    }

    public boolean isLoggedIn() {
        return this.aWy;
    }

    public long atC() {
        return this.aWz;
    }

    public long atD() {
        return this.aWA;
    }

    public void login() {
        C02423_VM c02423_VM = C05125_db.minecraft.lT();
        String string = c02423_VM.adv();
        String string2 = C03789_adQ.fF(string + C03789_adQ.auu());
        int n = this.e(c02423_VM.getToken(), string, string2);
        if (n / 100 != 2) {
            this.aWa.n("&cError {} during authentication: Session servers down?", n);
            return;
        }
        C03780_adH c03780_adH = C03628_aaO.aTC.atK();
        C03764_acs c03764_acs = C03764_acs.a(c02423_VM.getUsername(), c02423_VM.getPlayerUUID(), string2, c03780_adH.atY());
        long l = C03628_aaO.aTE.atN();
        long l2 = l + 5000L - System.currentTimeMillis();
        this.aWw = this.aWu.a(new C03732_acM(this, c03764_acs), (l2 /= 1000L) < 1L ? 1L : l2);
        if (this.aWw == null || !this.aWw.isSuccess()) {
            this.aWa.n("&cError during login: {}", this.aWw == null ? "null" : this.aWw.getCause());
            return;
        }
        this.sessionKey = this.aWw.asG();
        this.aWy = true;
        long l3 = this.aWw.asH();
        long l4 = this.aWw.asI();
        this.aWu.a(C03737_acR.N04833_a.KEEP_ALIVE, new C03733_acN(this), l3, l3);
        this.aWu.a(C03737_acR.N04833_a.TIP_WAVE, new C03734_acO(this), 0L, l4);
    }

    public void logout() {
        this.ej(-1);
    }

    public void ej(int n) {
        if (!this.aWy) {
            return;
        }
        C03757_acl c03757_acl = C03765_act.a(this.sessionKey, n).asU();
        if (!c03757_acl.isSuccess()) {
            C03628_aaO.LOGGER.warn("Error during logout: {}", (Object)c03757_acl.getCause());
        }
        this.aWy = false;
        this.sessionKey = null;
        this.aWu.a(C03737_acR.N04833_a.KEEP_ALIVE);
        this.aWv.clear();
    }

    private void atE() {
        if (!this.atB() || !this.aWy) {
            this.aWu.a(C03737_acR.N04833_a.KEEP_ALIVE);
            return;
        }
        C03754_aci c03754_aci = C03762_acq.a(this.sessionKey).asR();
        if (!c03754_aci.isSuccess()) {
            C03628_aaO.LOGGER.warn("KeepAliveRequest failed: {}", (Object)c03754_aci.getCause());
        }
    }

    private void atF() {
        if (!this.atB() || !this.aWy) {
            this.aWu.a(C03737_acR.N04833_a.TIP_WAVE);
            return;
        }
        this.aWz = System.currentTimeMillis();
        this.aWA = System.currentTimeMillis() + this.aWw.asI() * 1000L;
        C03759_acn c03759_acn = C03767_acv.c(this.sessionKey).asX();
        if (c03759_acn.isSuccess()) {
            this.aWv.addAll(c03759_acn.asM());
            C03628_aaO.LOGGER.info("Current tip queue: {}", (Object)StringUtils.join(this.aWv.iterator(), (String)", "));
        } else {
            this.aWv.addAll(C03759_acn.asL().asM());
            C03628_aaO.LOGGER.info("Failed to fetch tip queue, tipping 'all' instead.");
        }
        long l = this.aWw.asJ();
        this.aWu.a(C03737_acR.N04833_a.TIP_CYCLE, new C03735_acP(this), 0L, l);
    }

    private void atG() {
        if (this.aWv.isEmpty() || !this.atB()) {
            this.aWu.a(C03737_acR.N04833_a.TIP_CYCLE);
            return;
        }
        C03759_acn.N04856_a n04856_a = this.aWv.poll();
        if (n04856_a == null) {
            return;
        }
        C03628_aaO.LOGGER.info("Attempting to tip: {}", (Object)n04856_a.toString());
        this.aWa.fw(n04856_a.asO());
    }

    private int e(String string, String string2, String string3) {
        try {
            URL uRL = new URL("https://sessionserver.mojang.com/session/minecraft/join");
            HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("accessToken", string);
            jsonObject.addProperty("selectedProfile", string2);
            jsonObject.addProperty("serverId", string3);
            byte[] byArray = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
            httpURLConnection.setFixedLengthStreamingMode(byArray.length);
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpURLConnection.connect();
            try (OutputStream outputStream = httpURLConnection.getOutputStream();){
                outputStream.write(byArray);
            }
            return httpURLConnection.getResponseCode();
        }
        catch (IOException iOException) {
            return 400;
        }
    }

    static /* synthetic */ void a(C03731_acL c03731_acL) {
        c03731_acL.atE();
    }

    static /* synthetic */ void b(C03731_acL c03731_acL) {
        c03731_acL.atF();
    }

    static /* synthetic */ void c(C03731_acL c03731_acL) {
        c03731_acL.atG();
    }
}

