/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.Mutable
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 */
package net.badlion.clientcommon.cef;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05100_dC;
import net.badlion.a.C05101_dD;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05148_dy;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05659_nf;
import net.badlion.a.C05669_np;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06242_yf;
import net.badlion.clientcommon.cef.C06336_a;
import net.badlion.clientcommon.cef.C06348_m;
import net.badlion.clientcommon.cef.JSCallback;
import net.badlion.clientcommon.cef.Param;
import org.apache.commons.lang3.mutable.Mutable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;

public class C06349_n {
    private static final Logger LOGGER = LogManager.getLogger(C06349_n.class);
    private final CefBrowser nh;

    public C06349_n(CefBrowser cefBrowser) {
        this.nh = cefBrowser;
    }

    @JSCallback(value=C06348_m.READY)
    public void gJ() {
        C05125_db c05125_db = C05125_db.getInstance();
        C02608_Ym c02608_Ym = c05125_db.getWrapper().getActiveModProfile();
        C05102_dE c05102_dE = c05125_db.fu();
        C02749_aBT c02749_aBT = c05125_db.fr();
        C05148_dy c05148_dy = new C05148_dy(c02608_Ym, c05102_dE, c02749_aBT, C05125_db.getInstance().fm().SO());
        C06336_a.gz().a(this.nh, c05148_dy);
    }

    @JSCallback(value=C06348_m.MUTATE)
    public C05101_dD c(@Param(value="path") String string, @Param(value="value") Object object) {
        String string2 = string.substring(0, string.indexOf(":"));
        String string3 = string.substring(string.indexOf(":") + 1);
        switch (string2) {
            case "ModProfile": {
                try {
                    C06349_n.a(C05125_db.getInstance().getWrapper().getActiveModProfile(), string3, object);
                }
                catch (Throwable throwable) {
                    LOGGER.error("Failed to mutate mod profile", throwable);
                }
                break;
            }
            case "BadlionSettings": {
                try {
                    C06349_n.a(C05125_db.getInstance().fu(), string3, object);
                }
                catch (Throwable throwable) {
                    LOGGER.error("Failed to mutate mod profile", throwable);
                }
                break;
            }
        }
        return new C05101_dD(true);
    }

    private static void a(Object object, String string, Object object2) {
        String[] stringArray = string.split("\\.");
        Class clazz = C02608_Ym.class;
        Object object3 = object;
        int n = stringArray.length;
        block0: for (int i = 0; i < n; ++i) {
            Field field;
            String string2 = stringArray[i];
            if (i == n - 1) {
                if (object3 instanceof Mutable) {
                    ((Mutable)object3).setValue(object2);
                    continue;
                }
                field = clazz.getDeclaredField(string2);
                field.setAccessible(true);
                if (field.getType().isEnum()) {
                    Enum[] enumArray;
                    for (Enum enum_ : enumArray = (Enum[])field.getType().getEnumConstants()) {
                        if (!enum_.name().toUpperCase(Locale.US).equals(object2)) continue;
                        field.set(object3, enum_);
                        continue block0;
                    }
                    continue;
                }
                field.set(object3, object2);
                continue;
            }
            field = clazz.getDeclaredField(string2);
            field.setAccessible(true);
            object3 = field.get(object3);
            clazz = object3.getClass();
        }
    }

    @JSCallback(value=C06348_m.MOD_MENU_INTEROP)
    public void A(@Param(value="type") String string) {
        C03084_aHk c03084_aHk = null;
        C06110_wF c06110_wF = null;
        switch (string) {
            case "emotes": {
                c06110_wF = C06110_wF.EMOTES;
                break;
            }
            case "menus": {
                c06110_wF = C06110_wF.MENUS;
                break;
            }
            case "controls": {
                c06110_wF = C06110_wF.CONTROLS;
                break;
            }
            case "cosmetics": {
                c06110_wF = C06110_wF.COSMETICS;
                break;
            }
            case "social": {
                c06110_wF = C06110_wF.FRIENDS;
                break;
            }
            case "mods": {
                c03084_aHk = C03084_aHk.MODS;
                break;
            }
            case "profiles": {
                c03084_aHk = C03084_aHk.PROFILES;
                break;
            }
            case "premium": {
                c03084_aHk = C03084_aHk.PREMIUM;
                break;
            }
            case "editGui": {
                C05125_db.getInstance().fI().l(C05523_lB.qS());
                return;
            }
            default: {
                LOGGER.error("Unknown modMenuInterop " + string);
                return;
            }
        }
        if (c03084_aHk == null) {
            c03084_aHk = C03084_aHk.SETTINGS;
        }
        C05125_db.getInstance().fI().o(C05659_nf.class);
        Object object = c03084_aHk.getMenuSupplier().get();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k((Class<? extends C06223_yM>)object).aY(true);
        boolean bl = C05125_db.minecraft.kA() != null;
        C06223_yM c06223_yM2 = !bl ? new C06242_yf() : new C05669_np();
        c06223_yM.b(c06223_yM2);
        if (c06223_yM instanceof C06154_wx) {
            C06154_wx c06154_wx = (C06154_wx)c06223_yM;
            c06154_wx.b(c06110_wF);
        }
    }

    @JSCallback(value=C06348_m.CLOSE_MENU)
    public void gK() {
        C05125_db.getInstance().fI().o(C05659_nf.class);
    }

    @JSCallback(value=C06348_m.INVOKE_PROFILER)
    public C05100_dC gL() {
        C05125_db.getInstance().fI().d(new C05823_qk(C01883_LC.b("Badlion Profiler", new Object[0]), C01883_LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), C01883_LC.b("Ok", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
            if (bl.booleanValue()) {
                C06154_wx.xA();
            }
        }));
        return new C05100_dC(true);
    }

    @JSCallback(value=C06348_m.REPORT_WEB_CLIENT_EXCEPTION)
    public void b(@Param(value="name") String string, @Param(value="message") String string2, @Param(value="stack") String string3) {
        LOGGER.error("Got error name {} message {} stack {}", (Object)string, (Object)string2, (Object)string3);
    }

    @JSCallback(value=C06348_m.SEND_NOTIFICATION)
    public void a(@Param(value="title") String string, @Param(value="description") String string2, @Param(value="texture", nullable=true) String string3, @Param(value="textureColor", nullable=true) C02797_aCO c02797_aCO, @Param(value="uuid", nullable=true) UUID uUID, @Param(value="duration", nullable=true) long l, @Param(value="closeOnClick", nullable=true) boolean bl) {
        C03057_aHJ c03057_aHJ = new C03057_aHJ().lM(string).lN(string2).aC(l).hw(bl);
        if (string3 != null) {
            c03057_aHJ.lO(string3);
        }
        if (c02797_aCO != null) {
            c03057_aHJ.N(c02797_aCO);
        }
        if (uUID != null) {
            c03057_aHJ.N(uUID);
        }
        C05125_db.getInstance().fJ().a(c03057_aHJ.byT());
    }
}

