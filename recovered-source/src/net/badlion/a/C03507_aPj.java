/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 */
package net.badlion.a;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;
import net.badlion.a.C02412_VB;
import net.badlion.a.C02423_VM;
import net.badlion.a.C03508_aPk;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.util.Session;

public class C03507_aPj
implements C02412_VB {
    private static final Field cUX;
    private final SkinManager cUY;

    public C03507_aPj(SkinManager skinManager) {
        this.cUY = skinManager;
    }

    @Override
    public void a(C02423_VM c02423_VM, C02412_VB.N03280_a n03280_a, boolean bl) {
        this.cUY.loadProfileTextures(((Session)c02423_VM.adw()).getProfile(), new C03508_aPk(this, n03280_a), bl);
    }

    private Map<String, String> a(MinecraftProfileTexture minecraftProfileTexture) {
        Field field = cUX;
        Map map = null;
        if (field != null) {
            try {
                map = (Map)field.get(minecraftProfileTexture);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return map == null ? Collections.emptyMap() : map;
    }

    static /* synthetic */ Map a(C03507_aPj c03507_aPj, MinecraftProfileTexture minecraftProfileTexture) {
        return c03507_aPj.a(minecraftProfileTexture);
    }

    static {
        Field field;
        try {
            field = MinecraftProfileTexture.class.getDeclaredField("metadata");
            field.setAccessible(true);
        }
        catch (Exception exception) {
            field = null;
        }
        cUX = field;
    }
}

