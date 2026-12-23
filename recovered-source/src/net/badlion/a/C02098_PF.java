/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.base.Joiner
 *  org.apache.logging.log4j.Level
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02099_PG;
import net.badlion.a.C02101_PI;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C02103_PK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03191_aJl;
import net.badlion.a.C03194_aJo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02098_PF {
    private static final Logger LOGGER = LogManager.getLogger(C02098_PF.class);
    private static final Pair<C02101_PI, List<C02102_PJ>> aFQ = Pair.of(null, null);
    private final Map<String, String> aFR = new HashMap<String, String>(5);
    private final Queue<String> aFS = new ConcurrentLinkedQueue<String>();
    private volatile Socket aFT = null;
    private volatile PrintWriter aFU = null;
    private Thread aFV;
    private final Map<Integer, C02102_PJ> aFW;
    private final Map<Integer, C02101_PI> aFX;
    private final List<C02101_PI> aFY;
    private final List<String> aFZ;
    private final List<String> aGa;
    private final List<C02101_PI> aGb = new ArrayList<C02101_PI>();
    public final Object aGc = new Object();
    public final Object aGd = new Object();
    public final Object aGe = new Object();
    private AtomicBoolean aGf = new AtomicBoolean(false);
    private AtomicBoolean aGg = new AtomicBoolean(false);
    private AtomicBoolean aGh = new AtomicBoolean(false);
    private final C02103_PK aGi = new C02103_PK();
    private final Color[] colors;
    private String name = null;
    private int aGj = -1;

    public C02098_PF() {
        this.aFR.put("\\", "\\\\");
        this.aFR.put("/", "\\/");
        this.aFR.put(" ", "\\s");
        this.aFR.put("|", "\\p");
        this.aFR.put(";", "\\;");
        this.colors = new Color[16];
        for (int i = 0; i < 16; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            this.colors[i] = new Color((n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF);
        }
        this.aFW = new ConcurrentHashMap<Integer, C02102_PJ>();
        this.aFX = new ConcurrentHashMap<Integer, C02101_PI>();
        this.aFY = new ArrayList<C02101_PI>();
        this.aFZ = new LinkedList<String>();
        this.aGa = new LinkedList<String>();
    }

    public Map<Integer, C02102_PJ> SR() {
        return this.aFW;
    }

    public Map<Integer, C02101_PI> SS() {
        return this.aFX;
    }

    public List<C02101_PI> ST() {
        return this.aFY;
    }

    public List<String> SU() {
        return this.aFZ;
    }

    public String getName() {
        return this.name;
    }

    public int SV() {
        return this.aGj;
    }

    public C02102_PJ SW() {
        return this.aFW.get(this.aGj);
    }

    public void SX() {
        this.aFV = new Thread((Runnable)new C02099_PG(this), "TeamSpeak Thread-" + System.currentTimeMillis());
        this.aFV.start();
    }

    public void SY() {
        if (this.aFT != null) {
            try {
                this.aFT.close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
            this.aFT = null;
        }
        if (this.aFV != null) {
            this.aFV.interrupt();
            this.aFV = null;
        }
    }

    public boolean SZ() {
        return this.aFV != null && !this.aFV.isInterrupted();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void Ta() {
        boolean bl = true;
        while (true) {
            Object object;
            block111: {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                if (bl) {
                    try {
                        Thread.sleep(3000L);
                    }
                    catch (InterruptedException interruptedException) {
                        // empty catch block
                    }
                }
                bl = true;
                while (C05125_db.getInstance() == null || C05125_db.getInstance().getWrapper() == null) {
                    try {
                        Thread.sleep(10L);
                    }
                    catch (InterruptedException interruptedException) {
                        return;
                    }
                }
                try {
                    this.aFU = null;
                    this.aFT = new Socket("127.0.0.1", 25639);
                }
                catch (Exception exception) {
                    continue;
                }
                try {
                    String[] stringArray;
                    String string;
                    Object object2;
                    object = new File(System.getenv("APPDATA") + "/TS3Client/clientquery.ini");
                    PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(this.aFT.getOutputStream(), Charsets.UTF_8), true);
                    String string2 = null;
                    try {
                        Scanner scanner = new Scanner(new FileInputStream((File)object));
                        object2 = null;
                        try {
                            while (scanner.hasNextLine()) {
                                string = scanner.nextLine();
                                if (!string.startsWith("api_key=")) continue;
                                string2 = string.split("=")[1];
                            }
                        }
                        catch (Throwable throwable) {
                            object2 = throwable;
                            throw throwable;
                        }
                        finally {
                            if (scanner != null) {
                                if (object2 != null) {
                                    try {
                                        scanner.close();
                                    }
                                    catch (Throwable throwable) {
                                        ((Throwable)object2).addSuppressed(throwable);
                                    }
                                } else {
                                    scanner.close();
                                }
                            }
                        }
                    }
                    catch (IOException iOException) {
                        throw new IOException("Failed to read clientquery.ini file", iOException);
                    }
                    if (string2 == null) {
                        throw new IOException("Failed to get api key in clientquery.ini file");
                    }
                    InputStream inputStream = this.aFT.getInputStream();
                    object2 = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8));
                    while ((string = this.a((BufferedReader)object2)) != null && !string.startsWith("selected ")) {
                    }
                    printWriter.println("auth apikey=" + string2);
                    String string3 = this.a((BufferedReader)object2);
                    if (!"error id=0 msg=ok".equals(string3)) {
                        throw new IOException("Failed to auth to TeamSpeak : " + string3);
                    }
                    C03194_aJo c03194_aJo = new C03194_aJo();
                    printWriter.println("whoami");
                    string3 = this.a((BufferedReader)object2);
                    if (string3 != null && !string3.startsWith("error")) {
                        c03194_aJo.type = C03191_aJl.SELF;
                        c03194_aJo.userId = Integer.parseInt(this.g(string3.split(" ")).get("clid"));
                        this.a(c03194_aJo);
                        string3 = this.a((BufferedReader)object2);
                    }
                    if (!"error id=1794 msg=not\\sconnected".equals(string3) && !"id=512 msg=invalid\\sclientID".equals(string3)) {
                        Map<String, String> map;
                        if (!"error id=0 msg=ok".equals(string3)) {
                            throw new IOException("Failed to fetch self info from TeamSpeak : " + string3);
                        }
                        printWriter.println("servervariable virtualserver_name");
                        string3 = this.a((BufferedReader)object2);
                        if (string3 != null && !string3.startsWith("error")) {
                            c03194_aJo.type = C03191_aJl.SERVER_NAME;
                            c03194_aJo.serverName = this.g(string3.split(" ")).get("virtualserver_name");
                            this.a(c03194_aJo);
                            string3 = this.a((BufferedReader)object2);
                        }
                        if (!"error id=0 msg=ok".equals(string3)) {
                            throw new IOException("Failed to fetch server info from TeamSpeak : " + string3);
                        }
                        printWriter.println("channellist -flags -voice");
                        string3 = this.a((BufferedReader)object2);
                        if (string3 != null && !string3.startsWith("error")) {
                            stringArray = string3.split("\\|");
                            for (String string4 : stringArray) {
                                map = this.g(string4.split(" "));
                                c03194_aJo.type = C03191_aJl.CHANNEL_CREATED;
                                c03194_aJo.channelId = Integer.parseInt(map.get("cid"));
                                c03194_aJo.channelParent = Integer.parseInt(map.get("pid"));
                                c03194_aJo.channelName = map.get("channel_name");
                                c03194_aJo.channelOrder = Integer.parseInt(map.get("channel_order"));
                                c03194_aJo.channelVisible = Integer.parseInt(map.get("channel_flag_are_subscribed")) != 0;
                                c03194_aJo.channelTalkPower = Integer.parseInt(map.get("channel_needed_talk_power"));
                                c03194_aJo.channelHasPassword = Integer.parseInt(map.get("channel_flag_password")) != 0;
                                this.a(c03194_aJo);
                            }
                            string3 = this.a((BufferedReader)object2);
                        }
                        if (!"error id=0 msg=ok".equals(string3)) {
                            throw new IOException("Failed to fetch channels from TeamSpeak : " + string3);
                        }
                        printWriter.println("clientlist -voice -groups");
                        string3 = this.a((BufferedReader)object2);
                        if (string3 != null && !string3.startsWith("error")) {
                            stringArray = string3.split("\\|");
                            for (String string4 : stringArray) {
                                map = this.g(string4.split(" "));
                                c03194_aJo.type = C03191_aJl.USER_CONNECT;
                                c03194_aJo.userId = Integer.parseInt(map.get("clid"));
                                c03194_aJo.userName = map.get("client_nickname");
                                c03194_aJo.channelId = Integer.parseInt(map.get("cid"));
                                c03194_aJo.talking = Integer.parseInt(map.get("client_flag_talking")) != 0;
                                c03194_aJo.micMuted = Integer.parseInt(map.get("client_input_muted")) != 0;
                                c03194_aJo.soundMuted = Integer.parseInt(map.get("client_output_muted")) != 0;
                                c03194_aJo.whispering = false;
                                c03194_aJo.commander = Integer.parseInt(map.get("client_is_channel_commander")) != 0;
                                c03194_aJo.userTalkPower = Integer.parseInt(map.get("client_talk_power"));
                                this.a(c03194_aJo);
                            }
                            string3 = this.a((BufferedReader)object2);
                        }
                        if (!"error id=0 msg=ok".equals(string3)) {
                            throw new IOException("Failed to fetch clients from TeamSpeak : " + string3);
                        }
                    }
                    printWriter.println("clientnotifyregister schandlerid=0 event=any");
                    string3 = this.a((BufferedReader)object2);
                    if (!"error id=0 msg=ok".equals(string3)) {
                        throw new IOException("Failed to register events to TeamSpeak : " + string3);
                    }
                    while ((stringArray = this.aFS.peek()) != null) {
                        this.aFS.poll();
                        printWriter.println((String)stringArray);
                    }
                    this.aFU = printWriter;
                    block82: while ((string = this.a((BufferedReader)object2)) != null) {
                        stringArray = string.split(" ");
                        if (stringArray.length <= 0) continue;
                        Object object3 = this.g(stringArray);
                        if (!stringArray[0].equals("error") && !"1".equals(object3.get("schandlerid"))) continue;
                        switch (stringArray[0]) {
                            case "notifytalkstatuschange": {
                                boolean bl2 = ((String)object3.get("status")).equals("1");
                                boolean bl3 = ((String)object3.get("isreceivedwhisper")).equals("1");
                                c03194_aJo.type = C03191_aJl.TALKING;
                                c03194_aJo.userId = Integer.parseInt((String)object3.get("clid"));
                                c03194_aJo.talking = bl2;
                                c03194_aJo.whispering = bl3;
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifychannelcreated": {
                                String string5 = (String)object3.get("channel_needed_talk_power");
                                String string6 = (String)object3.get("channel_flag_password");
                                c03194_aJo.type = C03191_aJl.CHANNEL_CREATED;
                                c03194_aJo.channelId = Integer.parseInt((String)object3.get("cid"));
                                c03194_aJo.channelParent = Integer.parseInt((String)object3.get("cpid"));
                                c03194_aJo.channelName = (String)object3.get("channel_name");
                                c03194_aJo.channelOrder = Integer.parseInt((String)object3.get("channel_order"));
                                c03194_aJo.channelVisible = false;
                                c03194_aJo.channelTalkPower = Integer.parseInt(string5 == null ? "0" : string5);
                                c03194_aJo.channelHasPassword = Integer.parseInt(string6 == null ? "0" : string6) != 0;
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifychannelsubscribed": {
                                c03194_aJo.type = C03191_aJl.CHANNEL_SUB;
                                for (String string7 : string.split("\\|")) {
                                    object3 = this.g(string7.split(" "));
                                    c03194_aJo.channelId = Integer.parseInt((String)object3.get("cid"));
                                    c03194_aJo.channelVisible = true;
                                    this.a(c03194_aJo);
                                }
                                continue block82;
                            }
                            case "notifychannelunsubscribed": {
                                String[] stringArray2;
                                c03194_aJo.type = C03191_aJl.CHANNEL_SUB;
                                for (String string8 : ((String)object3.get("cid")).split("\\|")) {
                                    stringArray2 = string8.split("=");
                                    c03194_aJo.channelId = Integer.parseInt(stringArray2[stringArray2.length - 1]);
                                    c03194_aJo.channelVisible = false;
                                    this.a(c03194_aJo);
                                }
                                continue block82;
                            }
                            case "notifychannelmoved": {
                                c03194_aJo.type = C03191_aJl.CHANNEL_MOVED;
                                c03194_aJo.channelId = Integer.parseInt((String)object3.get("cid"));
                                c03194_aJo.channelParent = Integer.parseInt((String)object3.get("cpid"));
                                c03194_aJo.channelOrder = Integer.parseInt((String)object3.get("order"));
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifychanneledited": {
                                if (object3.containsKey("channel_order")) {
                                    c03194_aJo.type = C03191_aJl.CHANNEL_MOVED;
                                    c03194_aJo.channelId = Integer.parseInt((String)object3.get("cid"));
                                    c03194_aJo.channelParent = -1;
                                    c03194_aJo.channelOrder = Integer.parseInt((String)object3.get("channel_order"));
                                    this.a(c03194_aJo);
                                }
                                if (object3.containsKey("channel_name")) {
                                    c03194_aJo.type = C03191_aJl.CHANNEL_CHANGED;
                                    c03194_aJo.channelName = (String)object3.get("channel_name");
                                    c03194_aJo.channelTalkPower = null;
                                    c03194_aJo.channelHasPassword = null;
                                    this.a(c03194_aJo);
                                }
                                if (object3.containsKey("channel_needed_talk_power")) {
                                    c03194_aJo.type = C03191_aJl.CHANNEL_CHANGED;
                                    c03194_aJo.channelName = null;
                                    c03194_aJo.channelTalkPower = Integer.valueOf((String)object3.get("channel_needed_talk_power"));
                                    c03194_aJo.channelHasPassword = null;
                                    this.a(c03194_aJo);
                                }
                                if (!object3.containsKey("channel_flag_password")) break;
                                c03194_aJo.type = C03191_aJl.CHANNEL_CHANGED;
                                c03194_aJo.channelName = null;
                                c03194_aJo.channelTalkPower = null;
                                c03194_aJo.channelHasPassword = Integer.valueOf((String)object3.get("channel_flag_password")) != 0;
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifychanneldeleted": {
                                c03194_aJo.type = C03191_aJl.CHANNEL_DELETED;
                                c03194_aJo.channelId = Integer.parseInt((String)object3.get("cid"));
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifyclientmoved": {
                                c03194_aJo.type = C03191_aJl.USER_SWITCH;
                                c03194_aJo.userId = Integer.parseInt((String)object3.get("clid"));
                                c03194_aJo.channelId = Integer.parseInt((String)object3.get("ctid"));
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifyclientupdated": {
                                if (object3.containsKey("client_output_muted")) {
                                    c03194_aJo.type = ((String)object3.get("client_output_muted")).equals("1") ? C03191_aJl.SOUND_MUTED : C03191_aJl.SOUND_UNMUTED;
                                    c03194_aJo.userId = Integer.parseInt((String)object3.get("clid"));
                                    this.a(c03194_aJo);
                                    continue block82;
                                }
                                if (!object3.containsKey("client_input_muted")) break;
                                c03194_aJo.type = ((String)object3.get("client_input_muted")).equals("1") ? C03191_aJl.MIC_MUTED : C03191_aJl.MIC_UNMUTED;
                                c03194_aJo.userId = Integer.parseInt((String)object3.get("clid"));
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifytextmessage": {
                                if (!"2".equals(object3.get("targetmode"))) break;
                                c03194_aJo.type = C03191_aJl.CHAT_MESSAGE;
                                c03194_aJo.chatContent = (String)object3.get("msg");
                                c03194_aJo.chatAuthor = (String)object3.get("invokername");
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifycliententerview": {
                                stringArray = string.split("\\|");
                                for (String string9 : stringArray) {
                                    object3 = this.g(string9.split(" "));
                                    c03194_aJo.type = C03191_aJl.USER_CONNECT;
                                    c03194_aJo.userId = Integer.parseInt((String)object3.get("clid"));
                                    c03194_aJo.userName = (String)object3.get("client_nickname");
                                    c03194_aJo.talking = false;
                                    c03194_aJo.micMuted = Integer.parseInt((String)object3.get("client_input_muted")) != 0;
                                    c03194_aJo.soundMuted = Integer.parseInt((String)object3.get("client_output_muted")) != 0;
                                    c03194_aJo.whispering = false;
                                    c03194_aJo.commander = Integer.parseInt((String)object3.get("client_is_channel_commander")) != 0;
                                    c03194_aJo.userTalkPower = Integer.parseInt((String)object3.get("client_talk_power"));
                                    if (object3.containsKey("ctid")) {
                                        c03194_aJo.channelId = Integer.parseInt((String)object3.get("ctid"));
                                    }
                                    this.a(c03194_aJo);
                                }
                                continue block82;
                            }
                            case "notifyclientleftview": {
                                String[] stringArray2;
                                c03194_aJo.type = C03191_aJl.USER_DISCONNECT;
                                for (String string10 : ((String)object3.get("clid")).split("\\|")) {
                                    stringArray2 = string10.split("=");
                                    c03194_aJo.userId = Integer.parseInt(stringArray2[stringArray2.length - 1]);
                                    this.a(c03194_aJo);
                                }
                                continue block82;
                            }
                            case "notifyserveredited": {
                                if (!object3.containsKey("virtualserver_name")) break;
                                c03194_aJo.type = C03191_aJl.SERVER_NAME;
                                c03194_aJo.serverName = (String)object3.get("virtualserver_name");
                                this.a(c03194_aJo);
                                continue block82;
                            }
                            case "notifyconnectstatuschange": {
                                switch ((String)object3.get("status")) {
                                    case "connected": {
                                        bl = false;
                                        break block111;
                                    }
                                    case "disconnected": {
                                        c03194_aJo.type = C03191_aJl.CLEAR;
                                        this.a(c03194_aJo);
                                    }
                                }
                                continue block82;
                            }
                            case "channellist": {
                                String[] stringArray2;
                                for (String string11 : string.split("\\|")) {
                                    stringArray2 = this.g(string11.split(" "));
                                    c03194_aJo.type = C03191_aJl.CHANNEL_CREATED;
                                    c03194_aJo.channelId = Integer.parseInt((String)stringArray2.get("cid"));
                                    c03194_aJo.channelParent = Integer.parseInt((String)stringArray2.get("cpid"));
                                    c03194_aJo.channelName = (String)stringArray2.get("channel_name");
                                    c03194_aJo.channelOrder = Integer.parseInt((String)stringArray2.get("channel_order"));
                                    c03194_aJo.channelVisible = false;
                                    c03194_aJo.channelTalkPower = Integer.parseInt((String)stringArray2.get("channel_needed_talk_power"));
                                    c03194_aJo.channelHasPassword = Integer.parseInt((String)stringArray2.get("channel_flag_password")) != 0;
                                    this.a(c03194_aJo);
                                }
                                continue block82;
                            }
                            case "error": {
                                switch ((String)object3.get("msg")) {
                                    case "command not found": {
                                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("TeamSpeak", new Object[0])).lN(C01883_LC.b("This feature is not supported by your TeamSpeak version. Please update it.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                                        continue block82;
                                    }
                                    case "client is flooding": {
                                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("TeamSpeak", new Object[0])).lN(C01883_LC.b("Please do not spam.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                                        continue block82;
                                    }
                                }
                                continue block82;
                            }
                        }
                    }
                }
                catch (Exception exception) {
                    LOGGER.log(Level.WARN, "Error in teamspeak handling : " + exception.getMessage(), (Throwable)exception);
                    try {
                        this.aFU = null;
                        this.aFT.close();
                    }
                    catch (Exception exception2) {
                        // empty catch block
                    }
                }
            }
            object = new C03194_aJo();
            ((C03194_aJo)object).type = C03191_aJl.CLEAR;
            this.a((C03194_aJo)object);
        }
    }

    private String a(BufferedReader bufferedReader) {
        String string = bufferedReader.readLine();
        if (string == null) {
            return null;
        }
        return string.isEmpty() ? this.a(bufferedReader) : string;
    }

    private Map<String, String> g(String[] stringArray) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String string : stringArray) {
            String[] stringArray2 = string.split("=");
            String string2 = stringArray2.length == 1 ? "true" : Joiner.on((char)'=').join((Object[])Arrays.copyOfRange(stringArray2, 1, stringArray2.length));
            for (Map.Entry<String, String> entry : this.aFR.entrySet()) {
                string2 = string2.replace(entry.getValue(), entry.getKey());
            }
            String string3 = stringArray2[0];
            String object2 = (String)hashMap.get(string3);
            if (object2 != null) {
                string2 = object2 + "|" + string2;
            }
            hashMap.put(string3, string2);
        }
        return hashMap;
    }

    public void a(String string, Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string).append(" ");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String string2 = entry.getValue();
            for (Map.Entry<String, String> entry2 : this.aFR.entrySet()) {
                string2 = string2.replace(entry2.getKey(), entry2.getValue());
            }
            stringBuilder.append(entry.getKey()).append("=").append(string2).append(" ");
        }
        if (this.aFU == null) {
            this.aFS.add(stringBuilder.toString());
        } else {
            this.aFU.println(stringBuilder.toString());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public List<String> Tb() {
        Object object = this.aGe;
        synchronized (object) {
            return new ArrayList<String>(this.aGa);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Pair<C02101_PI, List<C02102_PJ>> Tc() {
        C02102_PJ c02102_PJ = this.aFW.get(this.aGj);
        if (c02102_PJ == null) {
            return aFQ;
        }
        for (C02101_PI c02101_PI : this.aFX.values()) {
            Object object = c02101_PI.aGo;
            synchronized (object) {
                if (c02101_PI.aGn.contains(c02102_PJ)) {
                    return Pair.of(c02101_PI, new ArrayList<C02102_PJ>(c02101_PI.aGn));
                }
            }
        }
        return aFQ;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(C03194_aJo c03194_aJo) {
        switch (c03194_aJo.type) {
            case TALKING: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ == null) break;
                c02102_PJ.talking = c03194_aJo.talking;
                c02102_PJ.whispering = c03194_aJo.whispering;
                break;
            }
            case CHANNEL_CREATED: {
                Object object;
                List<C02101_PI> list;
                C02101_PI c02101_PI = new C02101_PI(c03194_aJo.channelId, c03194_aJo.channelOrder, c03194_aJo.channelName, c03194_aJo.channelVisible, c03194_aJo.channelTalkPower, c03194_aJo.channelHasPassword, c03194_aJo.channelParent);
                this.aFX.put(c03194_aJo.channelId, c02101_PI);
                if (c03194_aJo.channelParent == 0) {
                    list = this.aFY;
                } else {
                    object = this.aFX.get(c03194_aJo.channelParent);
                    if (object == null) {
                        this.aGb.add(c02101_PI);
                        break;
                    }
                    list = ((C02101_PI)object).aGm;
                }
                object = this.aGc;
                synchronized (object) {
                    list.add(c02101_PI);
                    this.C(list);
                    this.a(c02101_PI);
                }
                this.Tf();
                break;
            }
            case CHANNEL_MOVED: {
                Object object;
                List<C02101_PI> list;
                C02101_PI c02101_PI = this.aFX.get(c03194_aJo.channelId);
                if (c02101_PI == null) break;
                if (c03194_aJo.channelParent == -1) {
                    c03194_aJo.channelParent = c02101_PI.aGs;
                }
                if (c03194_aJo.channelParent == 0) {
                    list = this.aFY;
                } else {
                    object = this.aFX.get(c03194_aJo.channelParent);
                    if (object == null) break;
                    list = ((C02101_PI)object).aGm;
                }
                for (C02101_PI c02101_PI2 : this.aFX.values()) {
                    c02101_PI2.aGm.remove(c02101_PI);
                }
                c02101_PI.channelOrder = c03194_aJo.channelOrder;
                object = this.aGc;
                synchronized (object) {
                    list.add(c02101_PI);
                    this.C(list);
                    this.a(c02101_PI);
                }
                c02101_PI.aGs = c03194_aJo.channelParent;
                this.Tf();
                break;
            }
            case CHANNEL_CHANGED: {
                C02101_PI c02101_PI = this.aFX.get(c03194_aJo.channelId);
                if (c02101_PI == null) break;
                if (c03194_aJo.channelName != null) {
                    c02101_PI.aGp = c03194_aJo.channelName.matches("\\[.*spacer.*\\].*");
                    c02101_PI.name = c03194_aJo.channelName;
                }
                if (c03194_aJo.channelTalkPower != null) {
                    c02101_PI.aGq = c03194_aJo.channelTalkPower;
                }
                if (c03194_aJo.channelHasPassword != null) {
                    c02101_PI.aGr = c03194_aJo.channelHasPassword;
                }
                this.Tf();
                break;
            }
            case CHANNEL_SUB: {
                C02101_PI c02101_PI = this.aFX.get(c03194_aJo.channelId);
                if (c02101_PI == null) break;
                c02101_PI.visible = c03194_aJo.channelVisible;
                this.Tf();
                break;
            }
            case CHANNEL_DELETED: {
                C02101_PI c02101_PI = this.aFX.remove(c03194_aJo.channelId);
                if (c02101_PI == null) break;
                Object object = this.aGc;
                synchronized (object) {
                    this.aFY.remove(c02101_PI);
                    for (C02101_PI c02101_PI3 : this.aFX.values()) {
                        c02101_PI3.aGm.remove(c02101_PI);
                    }
                }
                this.Tf();
                break;
            }
            case USER_SWITCH: {
                Object object;
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ == null) break;
                C02101_PI c02101_PI = null;
                for (C02101_PI c02101_PI4 : this.aFX.values()) {
                    object = c02101_PI4.aGo;
                    synchronized (object) {
                        if (c02101_PI4.aGn.remove(c02102_PJ)) {
                            c02101_PI = c02101_PI4;
                        }
                    }
                }
                C02101_PI c02101_PI5 = this.aFX.get(c03194_aJo.channelId);
                if (c02101_PI5 != null) {
                    Object object2 = c02101_PI5.aGo;
                    synchronized (object2) {
                        c02101_PI5.aGn.add(c02102_PJ);
                        Collections.sort(c02101_PI5.aGn, this.aGi);
                    }
                    if (c03194_aJo.userId == this.aGj) {
                        this.du(C01883_LC.b("You switched to {0}", c02101_PI5.name));
                    } else {
                        object2 = this.aFW.get(this.aGj);
                        boolean bl = false;
                        if (c02101_PI != null) {
                            object = c02101_PI.aGo;
                            synchronized (object) {
                                bl = c02101_PI.aGn.contains(object2);
                            }
                        }
                        if (bl) {
                            this.du(C01883_LC.b("{0}{1} has left the chat", new Object[]{C02489_WZ.GRAY, c02102_PJ.name}));
                        } else {
                            object = c02101_PI5.aGo;
                            synchronized (object) {
                                bl = c02101_PI5.aGn.contains(object2);
                            }
                            if (bl) {
                                this.du(C01883_LC.b("{0} has entered the chat", c02102_PJ.name));
                            }
                        }
                    }
                }
                c02102_PJ.aGu = false;
                this.Tf();
                break;
            }
            case MIC_MUTED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ != null) {
                    c02102_PJ.micMuted = true;
                }
                this.Td();
                break;
            }
            case MIC_UNMUTED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ != null) {
                    c02102_PJ.micMuted = false;
                }
                this.Td();
                break;
            }
            case SOUND_MUTED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ != null) {
                    c02102_PJ.soundMuted = true;
                }
                this.Td();
                break;
            }
            case SOUND_UNMUTED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ != null) {
                    c02102_PJ.soundMuted = false;
                }
                this.Td();
                break;
            }
            case CHAT_MESSAGE: {
                String string = c03194_aJo.chatAuthor + ": " + this.dt(c03194_aJo.chatContent);
                List<String> list = this.aGd;
                synchronized (list) {
                    if (this.aFZ.size() >= 100) {
                        this.aFZ.remove(99);
                    }
                    this.aFZ.add(string);
                }
                list = this.h(string.split(" "));
                for (String string2 : list) {
                    this.du(string2);
                }
                this.Th();
                break;
            }
            case USER_CHANGED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ == null) break;
                c02102_PJ.name = c03194_aJo.userName;
                c02102_PJ.commander = c03194_aJo.commander;
                break;
            }
            case TALK_GRANTED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ == null) break;
                c02102_PJ.aGu = true;
                break;
            }
            case TALK_REVOKED: {
                C02102_PJ c02102_PJ = this.aFW.get(c03194_aJo.userId);
                if (c02102_PJ == null) break;
                c02102_PJ.aGu = false;
                break;
            }
            case USER_CONNECT: {
                C02102_PJ c02102_PJ = new C02102_PJ(c03194_aJo.userId, c03194_aJo.userName, false, c03194_aJo.talking, c03194_aJo.micMuted, c03194_aJo.soundMuted, c03194_aJo.whispering, c03194_aJo.commander, c03194_aJo.userTalkPower);
                this.aFW.put(c03194_aJo.userId, c02102_PJ);
                C02101_PI c02101_PI = this.aFX.get(c03194_aJo.channelId);
                if (c02101_PI != null) {
                    Object object = c02101_PI.aGo;
                    synchronized (object) {
                        c02101_PI.aGn.add(c02102_PJ);
                        Collections.sort(c02101_PI.aGn, this.aGi);
                    }
                }
                this.Tf();
                break;
            }
            case USER_DISCONNECT: {
                C02102_PJ c02102_PJ = this.aFW.remove(c03194_aJo.userId);
                if (c02102_PJ != null) {
                    for (C02101_PI c02101_PI : this.aFX.values()) {
                        Object object = c02101_PI.aGo;
                        synchronized (object) {
                            c02101_PI.aGn.remove(c02102_PJ);
                        }
                    }
                }
                this.Tf();
                break;
            }
            case SERVER_NAME: {
                this.name = c03194_aJo.serverName;
                this.Tf();
                break;
            }
            case CLEAR: {
                this.aGj = -1;
                this.name = "";
                this.aFW.clear();
                this.aFX.clear();
                Object object = this.aGc;
                synchronized (object) {
                    this.aFY.clear();
                }
                object = this.aGd;
                synchronized (object) {
                    this.aFZ.clear();
                }
                this.Td();
                this.Tf();
                this.Th();
                break;
            }
            case SELF: {
                this.aGj = c03194_aJo.userId;
            }
        }
    }

    private void C(List<C02101_PI> list) {
        ArrayList<C02101_PI> arrayList = new ArrayList<C02101_PI>();
        int n = 0;
        for (C02101_PI c02101_PI : list) {
            if (c02101_PI.channelId <= n) continue;
            n = c02101_PI.channelId;
        }
        int n2 = 0;
        while (list.size() > 0 && n2 <= n) {
            C02101_PI c02101_PI;
            c02101_PI = this.a(list, n2);
            if (c02101_PI == null) {
                ++n2;
                continue;
            }
            arrayList.add(c02101_PI);
            list.remove(c02101_PI);
            n2 = c02101_PI.channelId;
        }
        if (list.size() != 0) {
            arrayList.addAll(list);
            list.clear();
        }
        list.addAll(arrayList);
    }

    private void a(C02101_PI c02101_PI) {
        Iterator<C02101_PI> iterator = this.aGb.iterator();
        boolean bl = false;
        while (iterator.hasNext()) {
            C02101_PI c02101_PI2 = iterator.next();
            if (c02101_PI2.aGs != c02101_PI.channelId) continue;
            c02101_PI.aGm.add(c02101_PI2);
            iterator.remove();
            bl = true;
        }
        if (bl) {
            this.C(c02101_PI.aGm);
        }
    }

    private C02101_PI a(List<C02101_PI> list, int n) {
        for (C02101_PI c02101_PI : list) {
            if (c02101_PI.channelOrder != n) continue;
            return c02101_PI;
        }
        return null;
    }

    private List<String> h(String[] stringArray) {
        String[] stringArray2 = new String[stringArray.length];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        stringArray = stringArray2;
        int n = C05125_db.badlionFontRenderer.a(" ", 6.0f, C07056_h.N08647_a.TEXT);
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        int n3 = stringArray.length;
        for (int i = 0; i < n3; ++i) {
            String string = stringArray[i];
            int n4 = C05125_db.badlionFontRenderer.a(string, 6.0f, C07056_h.N08647_a.TEXT);
            if (n2 == 0 && n4 > 72) {
                Pair<String, Integer> pair = C05125_db.badlionFontRenderer.a(72, string, 6, C07056_h.N08647_a.TEXT);
                arrayList.add(pair.getA());
                String string2 = string.substring(pair.getA().length());
                if (string2.isEmpty()) continue;
                stringArray[i] = string2;
                --i;
                continue;
            }
            if ((n2 += n4) > 72) {
                arrayList.add(stringBuilder.toString());
                stringBuilder = new StringBuilder();
                n2 = 0;
                --i;
                continue;
            }
            n2 += n;
            if (stringBuilder.length() != 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(string);
        }
        if (n2 != 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private String dt(String string) {
        String string2 = "\u00a7";
        string = string.replace(string2, string2 + string2);
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = string2 + "f";
        boolean bl = false;
        int n = string.length();
        block29: for (int i = 0; i < n; ++i) {
            char c2 = string.charAt(i);
            if (c2 == '[') {
                for (int j = i; j < n; ++j) {
                    char c3 = string.charAt(j);
                    if (c3 != ']') continue;
                    String string4 = string.substring(i + 1, j).toUpperCase(Locale.ROOT);
                    if (string4.equals("/NOPARSE")) {
                        bl = false;
                    }
                    if (bl) continue block29;
                    switch (string4) {
                        case "NOPARSE": {
                            bl = true;
                            break;
                        }
                        case "B": {
                            string3 = string3 + string2 + "l";
                            stringBuilder.append(string2).append("l");
                            break;
                        }
                        case "/B": {
                            string3 = string3.replaceFirst(string2 + "l", "");
                            stringBuilder.append(string3);
                            break;
                        }
                        case "I": {
                            string3 = string3 + string2 + "o";
                            stringBuilder.append(string2).append("o");
                            break;
                        }
                        case "/I": {
                            string3 = string3.replaceFirst(string2 + "o", "");
                            stringBuilder.append(string3);
                            break;
                        }
                        case "U": {
                            string3 = string3 + string2 + "n";
                            stringBuilder.append(string2).append("n");
                            break;
                        }
                        case "/U": {
                            string3 = string3.replaceFirst(string2 + "n", "");
                            stringBuilder.append(string3);
                            break;
                        }
                        case "S": {
                            string3 = string3 + string2 + "m";
                            stringBuilder.append(string2).append("m");
                            break;
                        }
                        case "/S": {
                            string3 = string3.replaceFirst(string2 + "m", "");
                            stringBuilder.append(string3);
                            break;
                        }
                        case "/COLOR": {
                            string3 = string2 + "f" + string3.substring(2);
                            stringBuilder.append(string3);
                            break;
                        }
                        case "URL": 
                        case "/URL": {
                            break;
                        }
                        default: {
                            if (string4.startsWith("COLOR=")) {
                                Color color = null;
                                String string5 = string4.substring(6);
                                if (string5.startsWith("#")) {
                                    color = Color.decode(string5);
                                } else {
                                    try {
                                        color = (Color)Color.class.getDeclaredField(string5.toLowerCase(Locale.ROOT)).get(null);
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                }
                                if (color == null) {
                                    stringBuilder.append(c2);
                                    continue block29;
                                }
                                int n2 = 0;
                                double d2 = Double.MAX_VALUE;
                                int n3 = this.colors.length;
                                for (int k = 0; k < n3; ++k) {
                                    Color color2 = this.colors[k];
                                    double d3 = this.a(color, color2);
                                    if (!(d3 < d2)) continue;
                                    n2 = k;
                                    d2 = d3;
                                }
                                string3 = string2 + (char)(n2 < 10 ? n2 + 48 : n2 + 97 - 10) + string3.substring(2);
                                stringBuilder.append(string3);
                                break;
                            }
                            if (string4.startsWith("URL=")) break;
                            stringBuilder.append(c2);
                            continue block29;
                        }
                    }
                    i = j;
                    continue block29;
                }
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void du(String string) {
        Object object = this.aGe;
        synchronized (object) {
            this.aGa.add(string);
            if (this.aGa.size() > 2) {
                this.aGa.remove(0);
            }
        }
    }

    private double a(Color color, Color color2) {
        int n = color.getRed();
        int n2 = color2.getRed();
        int n3 = n + n2 >> 1;
        int n4 = n - n2;
        int n5 = color.getGreen() - color2.getGreen();
        int n6 = color.getBlue() - color2.getBlue();
        return Math.sqrt(((512 + n3) * n4 * n4 >> 8) + 4 * n5 * n5 + ((767 - n3) * n6 * n6 >> 8));
    }

    private void Td() {
        this.aGf.set(true);
    }

    public boolean Te() {
        return this.aGf.getAndSet(false);
    }

    private void Tf() {
        this.aGg.set(true);
    }

    public boolean Tg() {
        return this.aGg.getAndSet(false);
    }

    private void Th() {
        this.aGh.set(true);
    }

    public boolean Ti() {
        return this.aGh.getAndSet(false);
    }

    static /* synthetic */ void a(C02098_PF c02098_PF) {
        c02098_PF.Ta();
    }
}

