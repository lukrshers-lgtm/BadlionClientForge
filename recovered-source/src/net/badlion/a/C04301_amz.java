/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04250_amA;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04301_amz
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04301_amz.class);
    private final AtomicBoolean bxE = new AtomicBoolean(false);
    private long bxF = 0L;
    private String bxG = null;
    private String bxH = null;
    private Set<String> bxI = new HashSet<String>();
    private long bxJ = C04569_asB.bba();

    public String aNh() {
        return this.bxG;
    }

    public boolean a(N05468_c n05468_c) {
        return this.bxI.contains(n05468_c.getName());
    }

    @Deprecated
    public String aNi() {
        return this.bxH;
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (this.bxE.get()) {
            return;
        }
        long l = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
        if (l - this.bxF < 30000L) {
            return;
        }
        if (this.bxG == null) {
            this.bxE.set(true);
            this.bxF = l;
            C05125_db.jp.l(new N05467_b(false, null));
            return;
        }
        if (l > this.bxJ) {
            this.bxF = l;
            C05125_db.jp.l(new N05467_b(true, null));
        }
    }

    @C02744_aBO
    private static class N05466_a {
        public boolean success;
        public N05463_a_a mayor = new N05463_a_a(null);

        private N05466_a() {
        }
    }

    private class N05467_b
    implements Runnable {
        private final boolean bxK;

        private N05467_b(boolean bl) {
            this.bxK = bl;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void run() {
            HttpURLConnection httpURLConnection = null;
            try {
                N05466_a n05466_a;
                httpURLConnection = (HttpURLConnection)new URL("https://api.hypixel.net/resources/skyblock/election").openConnection();
                httpURLConnection.setDoOutput(true);
                try (InputStream inputStream = httpURLConnection.getInputStream();){
                    n05466_a = (N05466_a)C05125_db.iR.fromJson((Reader)new InputStreamReader(inputStream), N05466_a.class);
                }
                if (!n05466_a.success) {
                    throw new IllegalStateException("Success is false");
                }
                LOGGER.debug("Found skyblock mayor: " + n05466_a.mayor.name + " (" + n05466_a.mayor.key + ")");
                if (this.bxK) {
                    if (n05466_a.mayor.key.equals(C04301_amz.this.bxG)) {
                        return;
                    }
                    C04301_amz.this.bxJ = C04569_asB.bba();
                }
                C04301_amz.this.bxG = n05466_a.mayor.key;
                C04301_amz.this.bxH = n05466_a.mayor.name;
                C04301_amz.this.bxI = Stream.concat(n05466_a.mayor.perks.stream(), Stream.of(n05466_a.mayor.minister.perk)).map(n05464_a_b -> n05464_a_b.name).collect(Collectors.toSet());
            }
            catch (Exception exception) {
                LOGGER.warn("Failed to fetch skyblock mayor: " + exception.getMessage(), (Throwable)exception);
            }
            finally {
                C04301_amz.this.bxE.set(false);
                try {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
                catch (Exception exception) {}
            }
        }

        /* synthetic */ N05467_b(boolean bl, C04250_amA c04250_amA) {
            this(bl);
        }
    }

    public static enum N05468_c {
        SLAYER_EXP_BUFF("Slayer XP Buff"),
        FISHING_FESTIVAL("Fishing Festival"),
        EXTRA_EVENT("Extra Event"),
        MYTHOLOGICAL_RITUAL("Mythological Ritual"),
        PET_EXP_BUFF("Pet XP Buff"),
        EZPZ("EZPZ");

        private final String name;

        private N05468_c(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name;
        }
    }
}

