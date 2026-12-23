/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.IDN;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;
import net.badlion.a.C02534_XR;
import net.badlion.a.C02741_aBL;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02533_XQ {
    private static final Logger LOGGER = LogManager.getLogger(C02533_XQ.class);

    public static N03412_b eP(String string) {
        int n;
        Object object;
        int n2;
        if (string == null) {
            return null;
        }
        String[] stringArray = string.split(":");
        if (string.startsWith("[") && (n2 = string.indexOf("]")) > 0) {
            String string2 = string.substring(1, n2);
            object = string.substring(n2 + 1).trim();
            if (object.startsWith(":")) {
                object = object.substring(1);
                stringArray = new String[]{string2, object};
            } else {
                stringArray = new String[]{string2};
            }
        }
        if (stringArray.length > 2) {
            stringArray = new String[]{string};
        }
        String string3 = stringArray[0];
        int n3 = n = stringArray.length > 1 ? C02533_XQ.s(stringArray[1], 25565) : 25565;
        if (n == 25565) {
            object = C02533_XQ.eR(string3);
            string3 = object[0];
            n = C02533_XQ.s(object[1], 25565);
        }
        return new N03412_b(string3, n, null);
    }

    public static N03411_a eQ(String string) {
        return new N03411_a(false, false, null, null);
    }

    public static int b(String string, List<C02741_aBL> list) {
        if (string == null) {
            return -1;
        }
        string = string.toUpperCase(Locale.ROOT);
        for (C02741_aBL c02741_aBL : list) {
            if (!Objects.equals(string, c02741_aBL.getServerName())) continue;
            return c02741_aBL.vg();
        }
        return -1;
    }

    private static String[] eR(String string) {
        try {
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable<String, String> hashtable = new Hashtable<String, String>();
            hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            hashtable.put("java.naming.provider.url", "dns:");
            hashtable.put("com.sun.jndi.dns.timeout.retries", "1");
            InitialDirContext initialDirContext = new InitialDirContext(hashtable);
            Attributes attributes = initialDirContext.getAttributes("_minecraft._tcp." + string, new String[]{"SRV"});
            String[] stringArray = attributes.get("srv").get().toString().split(" ", 4);
            return new String[]{stringArray[3], stringArray[2]};
        }
        catch (Throwable throwable) {
            return new String[]{string, Integer.toString(25565)};
        }
    }

    private static int s(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n;
        }
    }

    public static class N03411_a {
        private final boolean enabled;
        private final boolean aPO;
        private final String serverName;

        private N03411_a(boolean bl, boolean bl2, String string) {
            this.enabled = bl;
            this.aPO = bl2;
            this.serverName = string;
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public boolean akk() {
            return this.aPO;
        }

        public String getServerName() {
            return this.serverName;
        }

        /* synthetic */ N03411_a(boolean bl, boolean bl2, String string, C02534_XR c02534_XR) {
            this(bl, bl2, string);
        }
    }

    public static class N03412_b {
        private final String aPP;
        private final int aPQ;

        private N03412_b(String string, int n) {
            this.aPP = string;
            this.aPQ = n;
        }

        public String getIP() {
            try {
                return IDN.toASCII(this.aPP);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return "";
            }
        }

        public int getPort() {
            return this.aPQ;
        }

        /* synthetic */ N03412_b(String string, int n, C02534_XR c02534_XR) {
            this(string, n);
        }
    }
}

