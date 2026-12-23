/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.EnumUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01931_Ly;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02718_aAp;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02876_aDo;
import net.badlion.a.C03382_aNQ;
import net.badlion.a.C03385_aNT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import org.apache.commons.lang3.EnumUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C02875_aDn {
    private static final Logger LOGGER = LogManager.getLogger(C02875_aDn.class);
    private boolean animationEnabled;
    private long animationDelay;
    private N03815_b side;
    private N03814_a pose;
    private String petName;
    private C02876_aDo petSkin = null;
    private float nameTagScale;
    private float offsetX;
    private float offsetY;
    private float offsetZ;
    private transient long animationWaitTime;
    private transient C02555_Xm componentName;
    private transient boolean skinLoading = false;
    private transient Map<String, C02848_aDM.N03782_b> emoteNameToAnimation;

    public C02875_aDn() {
        this(true, 0L, N03815_b.RIGHT, N03814_a.SHOULDER, "", 1.0f, 0.0f, 0.0f, 0.0f);
    }

    public C02875_aDn(boolean bl, long l, N03815_b n03815_b, N03814_a n03814_a, String string, float f2, float f3, float f4, float f5) {
        this.animationEnabled = bl;
        this.animationDelay = l;
        this.side = n03815_b;
        this.pose = n03814_a;
        this.petName = string;
        this.nameTagScale = f2;
        this.offsetX = f3;
        this.offsetY = f4;
        this.offsetZ = f5;
    }

    public void a(UUID uUID, String string, Runnable runnable, C06943_ac<String> c06943_ac) {
        if (this.skinLoading) {
            return;
        }
        this.skinLoading = true;
        C05125_db.jp.l(() -> {
            try {
                C02718_aAp c02718_aAp = C05125_db.getInstance().fb();
                String string2 = uUID != null ? uUID.toString() : c02718_aAp.ls(string);
                C02717_aAo c02717_aAo = c02718_aAp.lr(string2);
                C05125_db.minecraft.q(() -> {
                    this.skinLoading = false;
                    if (c02717_aAo != null) {
                        UUID uUID2 = uUID == null ? new UUID(new BigInteger(string2.substring(0, 16), 16).longValue(), new BigInteger(string2.substring(16), 16).longValue()) : uUID;
                        this.a(new C02876_aDo(uUID2, c02717_aAo.getName(), c02717_aAo.bpb(), c02717_aAo.bpd(), c02717_aAo.blw()));
                        C01931_Ly.n(runnable);
                    } else {
                        C01931_Ly.a(c06943_ac, "Unable to fetch skin data, check logs for more info");
                    }
                });
            }
            catch (Exception exception) {
                LOGGER.error((Object)exception);
                C05125_db.minecraft.q(() -> {
                    this.skinLoading = false;
                    C01931_Ly.a(c06943_ac, exception.getMessage());
                });
            }
        });
    }

    public boolean buu() {
        return this.skinLoading;
    }

    public void a(C03382_aNQ c03382_aNQ) {
        if (this.emoteNameToAnimation != null) {
            return;
        }
        List<C03385_aNT> list = c03382_aNQ.bIe();
        if (list == null || list.isEmpty()) {
            this.emoteNameToAnimation = Collections.emptyMap();
            return;
        }
        this.emoteNameToAnimation = list.stream().collect(Collectors.toMap(C03385_aNT::getDisplayName, c03385_aNT -> new C02848_aDM.N03782_b(c03385_aNT.bHJ() + ".md5anim")));
    }

    public boolean buv() {
        return this.animationEnabled;
    }

    public void hk(boolean bl) {
        this.animationEnabled = bl;
    }

    public long buw() {
        return this.animationDelay;
    }

    public void aw(long l) {
        this.animationDelay = l;
    }

    public N03815_b bux() {
        return this.side;
    }

    public void a(N03815_b n03815_b) {
        this.side = n03815_b;
    }

    public N03814_a buy() {
        return this.pose;
    }

    public void a(N03814_a n03814_a) {
        this.pose = n03814_a;
    }

    public String buz() {
        return this.petName;
    }

    public void lA(String string) {
        this.petName = string;
        this.componentName = null;
    }

    @Nullable
    public C02876_aDo buA() {
        return this.petSkin;
    }

    public void a(@Nullable C02876_aDo c02876_aDo) {
        if (this.petSkin != null) {
            this.petSkin.cleanup();
        }
        this.petSkin = c02876_aDo;
    }

    public float buB() {
        return this.nameTagScale;
    }

    public void dM(float f2) {
        this.nameTagScale = f2;
    }

    public float bpp() {
        return this.offsetX;
    }

    public void dN(float f2) {
        this.offsetX = f2;
    }

    public float bpq() {
        return this.offsetY;
    }

    public void dO(float f2) {
        this.offsetY = f2;
    }

    public float bpr() {
        return this.offsetZ;
    }

    public void dP(float f2) {
        this.offsetZ = f2;
    }

    public void ax(long l) {
        this.animationWaitTime = l;
    }

    public long buC() {
        return this.animationWaitTime;
    }

    public C02555_Xm buD() {
        C02555_Xm c02555_Xm = this.componentName;
        if (c02555_Xm == null) {
            this.componentName = C02489_WZ.getComponentWithFormattingCodesFromAmpersand(this.petName);
            return this.componentName;
        }
        return c02555_Xm;
    }

    public C02848_aDM.N03782_b lB(String string) {
        return this.emoteNameToAnimation.get(string);
    }

    public static enum N03814_a {
        SHOULDER(true, C01883_LC.cW("Shoulder")),
        AIR(true, C01883_LC.cW("Floating")),
        HEAD(false, C01883_LC.cW("Head"));

        private final boolean sideChangeable;
        private final String translationKey;

        private N03814_a(boolean bl, String string2) {
            this.sideChangeable = bl;
            this.translationKey = string2;
        }

        public boolean isSideChangeable() {
            return this.sideChangeable;
        }

        public String displayName() {
            return C01883_LC.translate(this.translationKey, new Object[0]);
        }

        public static N03814_a fromDisplayName(String string, N03814_a n03814_a2) {
            return Arrays.stream(N03814_a.values()).filter(n03814_a -> n03814_a.displayName().equals(string)).findFirst().orElse(n03814_a2);
        }

        public static N03814_a fromGlobalData(JsonObject jsonObject) {
            if (jsonObject == null) {
                return SHOULDER;
            }
            JsonElement jsonElement = jsonObject.get("pose");
            if (jsonElement == null) {
                return SHOULDER;
            }
            String string = jsonElement.getAsString();
            return N03814_a.safeValueOf(string);
        }

        public static N03814_a safeValueOf(String string) {
            N03814_a n03814_a = (N03814_a)EnumUtils.getEnum(N03814_a.class, (String)string);
            return n03814_a == null ? SHOULDER : n03814_a;
        }
    }

    public static enum N03815_b {
        LEFT(C01883_LC.cW("Left")),
        RIGHT(C01883_LC.cW("Right"));

        private final String translationKey;

        private N03815_b(String string2) {
            this.translationKey = string2;
        }

        public String displayName() {
            return C01883_LC.translate(this.translationKey, new Object[0]);
        }

        public static N03815_b fromDisplayName(String string, N03815_b n03815_b2) {
            return Arrays.stream(N03815_b.values()).filter(n03815_b -> n03815_b.displayName().equals(string)).findFirst().orElse(n03815_b2);
        }

        public static N03815_b fromGlobalData(JsonObject jsonObject) {
            if (jsonObject == null) {
                return RIGHT;
            }
            JsonElement jsonElement = jsonObject.get("side");
            if (jsonElement == null) {
                return RIGHT;
            }
            String string = jsonElement.getAsString();
            return N03815_b.safeValueOf(string);
        }

        public static N03815_b safeValueOf(String string) {
            N03815_b n03815_b = (N03815_b)EnumUtils.getEnum(N03815_b.class, (String)string);
            return n03815_b == null ? RIGHT : n03815_b;
        }
    }
}

