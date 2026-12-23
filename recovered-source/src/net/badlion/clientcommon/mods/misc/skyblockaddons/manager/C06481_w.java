/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.Header
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.client.utils.DateUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02437_Va;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04363_aoH;
import net.badlion.a.C04421_apM;
import net.badlion.a.C04422_apN;
import net.badlion.a.C04423_apO;
import net.badlion.a.C04424_apP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05246_fq;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.utils.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06481_w
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06481_w.class);
    private static final Pattern bmt = Pattern.compile("\\[Bazaar] (Sell Offer|Buy Order) Setup! (?<amount>([0-9.,]*))x (?<item>(.+)) for ([0-9.,]*) coins.");
    public static boolean bmu = false;
    private static final String bmv = "blc/notenoughupdates/bazaaritems.json";
    private static final int bmw = 5;
    private final Map<String, String> bmx = new HashMap<String, String>();
    private final Map<String, String> bmy = new HashMap<String, String>();
    private C04421_apM.N05614_a bmz;
    private boolean bmA = false;
    private int bmB = 1;
    private Map<String, C04422_apN> bmC = new HashMap<String, C04422_apN>();
    private C04424_apP bmD = null;
    private long bmE;
    @C04045_aiH
    private final C04170_aka.N05315_a bmF = new C04170_aka.N05315_a().ab(Arrays.asList("[Bazaar] Buy Order Setup!", "[Bazaar] Sell Offer Setup!")).a(C04175_akf.STARTS_WITH).a(() -> C04054_aiQ.getSkyblockAddons().enableBazaarHelper.getValue() != false && C04083_ait.bhF.aFK() != null).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string;
        String string2 = c04171_akb.bqA;
        Matcher matcher2 = bmt.matcher(string2);
        C04421_apM.N05614_a n05614_a = C04083_ait.bhF.aFK();
        if (matcher2.matches() && (string = matcher2.group("item")).equals(n05614_a.getProduct()) && matcher2.group("amount").equals(String.valueOf(n05614_a.aVl()))) {
            C04054_aiQ.getSkyblockAddons().aCA().aVj().add(n05614_a);
            C04083_ait.bhF.a((C04421_apM.N05614_a)null);
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmG = new C04170_aka.N05315_a().aHX().b(Pattern.compile("\\[Bazaar] Your (Buy Order|Sell Offer) for (?<amount>([0-9.,]*))x (?<item>(.+)) was filled!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = c04171_akb.bqA;
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (string.startsWith("[Bazaar] Your") && string.endsWith(" was filled!")) {
            String string2 = matcher.group("item");
            int n = C07015_bv.mB(matcher.group("amount")).orElse(0);
            if (n == 0) {
                return;
            }
            int n2 = 0;
            boolean bl = false;
            if (string.startsWith("[Bazaar] Your Buy Order")) {
                double d2 = Double.MIN_VALUE;
                for (int i = 0; i < c04083_ait.aCA().aVj().size(); ++i) {
                    C04421_apM.N05614_a n05614_a = c04083_ait.aCA().aVj().get(i);
                    if (!n05614_a.getProduct().equalsIgnoreCase(string2) || n05614_a.aVl() != n || !n05614_a.aVp() || !(n05614_a.aVm() > d2)) continue;
                    d2 = n05614_a.aVm();
                    n2 = i;
                    bl = true;
                }
            } else if (string.startsWith("[Bazaar] Your Sell Offer")) {
                double d3 = Double.MAX_VALUE;
                for (int i = 0; i < c04083_ait.aCA().aVj().size(); ++i) {
                    C04421_apM.N05614_a n05614_a = c04083_ait.aCA().aVj().get(i);
                    if (!n05614_a.getProduct().equalsIgnoreCase(string2) || n05614_a.aVl() != n || n05614_a.aVp() || !(n05614_a.aVm() < d3)) continue;
                    d3 = n05614_a.aVm();
                    n2 = i;
                    bl = true;
                }
            }
            if (bl) {
                c04083_ait.aCA().aVj().remove(n2);
            }
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bmH = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "[Bazaar] Claimed ").a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (C05125_db.minecraft.UQ().Zi() instanceof C02437_Va) {
            C04054_aiQ.getSkyblockAddons().aCA().b((C02437_Va)C05125_db.minecraft.UQ().Zi());
        }
    });

    public void aFG() {
        this.bmA = true;
        LOGGER.info("Loading skyblock bazaar items file!");
        InputStream inputStream = C07072_x.getResourceAsStream(bmv);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                for (Map.Entry<String, String> entry : ((C04363_aoH)C05125_db.iR.fromJson((Reader)bufferedReader, C04363_aoH.class)).aHE().entrySet()) {
                    this.bmy.put(entry.getKey(), entry.getValue());
                    this.bmx.put(entry.getValue(), entry.getKey());
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occured while trying to load the skyblock items file! " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the skyblock items file!");
        }
    }

    @C04045_aiH
    private void a(C05246_fq c05246_fq) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if ((c04083_ait.enableBazaarHelper.getValue().booleanValue() || c04083_ait.enableBazaarSuggestions.getValue().booleanValue()) && ++this.bmB / 20 > 5) {
            this.b(c04083_ait);
            this.bmB = 1;
        }
    }

    private void b(C04083_ait c04083_ait) {
        C05125_db.jp.l(() -> {
            LOGGER.debug("[BazaarData] Getting Bazaar data from server...");
            HttpGet httpGet = new HttpGet("https://api.hypixel.net/skyblock/bazaar");
            httpGet.setHeader("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
            try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                Header header = closeableHttpResponse.getFirstHeader("Last-Modified");
                boolean bl = true;
                if (header != null && this.bmE > 0L) {
                    long l = DateUtils.parseDate((String)header.getValue()).getTime();
                    boolean bl2 = bl = l >= this.bmE;
                }
                if (!bl) {
                    return;
                }
                this.bmE = System.currentTimeMillis();
                LOGGER.debug("[BazaarData] Got response code " + closeableHttpResponse.getStatusLine().getStatusCode());
                try (BufferedReader bufferedReader = C07072_x.j(closeableHttpResponse.getEntity().getContent());){
                    this.bmD = (C04424_apP)C05125_db.iR.fromJson((Reader)bufferedReader, C04424_apP.class);
                    if (c04083_ait.enableBazaarSuggestions.getValue().booleanValue()) {
                        this.aFH();
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.warn("[BazaarData] Failed to get bazaar data from the server: " + exception.getMessage());
            }
        });
    }

    private void aFH() {
        if (this.bmD == null) {
            return;
        }
        HashMap<String, C04422_apN> hashMap = new HashMap<String, C04422_apN>(this.bmC);
        for (Map.Entry<String, C04423_apO> entry : this.bmD.products.entrySet()) {
            C04423_apO c04423_apO = entry.getValue();
            if (!this.bmx.containsKey(c04423_apO.productId)) {
                this.bmx.put(c04423_apO.productId, c04423_apO.productId);
                this.bmy.put(c04423_apO.productId, c04423_apO.productId);
            }
            double d2 = c04423_apO.buySummary.size() > 0 && c04423_apO.sellSummary.size() > 0 ? c04423_apO.buySummary.get((int)0).pricePerUnit : 0.0;
            double d3 = c04423_apO.sellSummary.size() > 0 && c04423_apO.buySummary.size() > 0 ? c04423_apO.sellSummary.get((int)0).pricePerUnit : 0.0;
            C04422_apN c04422_apN = new C04422_apN(this.bmx.get(c04423_apO.productId), d2, d3, (long)c04423_apO.quickStatus.buyMovingWeek, (long)c04423_apO.quickStatus.sellMovingWeek);
            c04422_apN.ak(c04422_apN.aVt() * 0.99 - c04422_apN.aVw());
            c04422_apN.aj(c04422_apN.aVr() + c04422_apN.aVs() == 0L ? 0.0 : (double)(c04422_apN.aVr() * c04422_apN.aVs()) / (10080.0 * (double)(c04422_apN.aVr() + c04422_apN.aVs())) * c04422_apN.aVv());
            hashMap.put(c04422_apN.aVq(), c04422_apN);
        }
        this.bmC = this.t(hashMap);
    }

    private Map<String, C04422_apN> t(Map<String, C04422_apN> map) {
        LinkedList<Map.Entry<String, C04422_apN>> linkedList = new LinkedList<Map.Entry<String, C04422_apN>>(map.entrySet());
        linkedList.sort(Comparator.comparingDouble(entry -> ((C04422_apN)entry.getValue()).aVu()));
        LinkedHashMap<String, C04422_apN> linkedHashMap = new LinkedHashMap<String, C04422_apN>();
        for (Map.Entry entry2 : linkedList) {
            linkedHashMap.put((String)entry2.getKey(), (C04422_apN)entry2.getValue());
        }
        return linkedHashMap;
    }

    public Map<String, C04422_apN> aFI() {
        return this.bmC;
    }

    public C04424_apP aFJ() {
        return this.bmD;
    }

    public void a(C04421_apM.N05614_a n05614_a) {
        this.bmz = n05614_a;
    }

    public C04421_apM.N05614_a aFK() {
        return this.bmz;
    }

    public Map<String, String> aFL() {
        if (!this.bmA) {
            this.aFG();
        }
        return this.bmx;
    }

    public Map<String, String> aFM() {
        if (!this.bmA) {
            this.aFG();
        }
        return this.bmy;
    }
}

