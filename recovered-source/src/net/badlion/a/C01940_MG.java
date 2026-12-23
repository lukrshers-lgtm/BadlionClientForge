/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01944_MK;
import net.badlion.clientcommon.cef.C06337_b;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C01940_MG {
    private static final Logger LOGGER = LogManager.getLogger(C01940_MG.class);
    private static final Set<String> awD = new HashSet<String>();
    private static final Map<String, List<Runnable>> mS = new HashMap<String, List<Runnable>>();

    private C01940_MG() {
    }

    public static boolean dh(String string) {
        return awD.contains(string);
    }

    public static void b(String string2, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        mS.computeIfAbsent(string2, string -> new ArrayList()).add(runnable);
    }

    static void a(C01944_MK c01944_MK) {
        awD.addAll(c01944_MK.Pr());
        LOGGER.info("[FF] Processed feature flags: " + StringUtils.join(c01944_MK.Pr(), (String)","));
        for (String string : c01944_MK.Pr()) {
            List<Runnable> list = mS.remove(string);
            if (list == null) continue;
            list.forEach(runnable -> {
                try {
                    runnable.run();
                }
                catch (Exception exception) {
                    LOGGER.error("Error while running callback for feature flag '{}'", (Object)string, (Object)exception);
                }
            });
        }
        C06337_b.gD();
    }
}

