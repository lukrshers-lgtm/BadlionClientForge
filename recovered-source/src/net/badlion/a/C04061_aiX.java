/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02454_Vr;
import org.jetbrains.annotations.NotNull;

public class C04061_aiX
implements C02454_Vr.N03326_a {
    private static final Cache<String, Runnable> biX = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();

    public static String F(Runnable runnable) {
        String string = UUID.randomUUID().toString();
        biX.put((Object)string, (Object)runnable);
        return "/blccommandaction " + string;
    }

    @Override
    public String getCommandName() {
        return "blccommandaction";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/blccommandaction <id>";
    }

    @Override
    public List<String> abN() {
        return new ArrayList<String>();
    }

    @Override
    public void i(String[] stringArray) {
        if (stringArray.length == 0) {
            return;
        }
        String string = stringArray[0];
        Runnable runnable = (Runnable)biX.getIfPresent((Object)string);
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

