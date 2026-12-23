/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonObject;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05222_fS;
import net.badlion.a.C05758_pY;
import net.badlion.a.C06178_xU;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06305_zp;
import net.badlion.clientcommon.util.C07020_c;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07052_d;
import net.badlion.clientcommon.util.C07053_e;
import net.badlion.clientcommon.util.C07054_f;
import net.badlion.clientcommon.util.C07055_g;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public abstract class C06967_b {
    private static final N08542_a cCe = new N08542_a(null, null);
    protected static final Logger LOGGER = LogManager.getLogger(C06967_b.class);
    public static final C02474_WK cCf = C05125_db.jd.dY(C05125_db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/steve.png" : "textures/entity/steve.png");
    public static final C02474_WK cCg = C05125_db.jd.dY(C05125_db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/alex.png" : "textures/entity/alex.png");
    protected Map<String, C02423_VM> cCh = new HashMap<String, C02423_VM>();
    protected List<String> cCi = new ArrayList<String>();
    protected Map<String, Boolean> cCj = new HashMap<String, Boolean>();
    protected final Map<UUID, N08542_a> cCk = new ConcurrentHashMap<UUID, N08542_a>();

    public void f(C02423_VM c02423_VM) {
        LOGGER.info("Adding session: " + c02423_VM.getUsername());
        this.cCh.put(c02423_VM.getUsername(), c02423_VM);
        this.cCi.add(c02423_VM.getUsername());
        this.l(c02423_VM.getPlayerUUID(), c02423_VM.getUsername());
    }

    public final void l(UUID uUID, String string) {
        if (uUID == null) {
            LOGGER.error("UUID is null for player {}", (Object)string);
            return;
        }
        Map<UUID, N08542_a> map = this.cCk;
        if (map.containsKey(uUID)) {
            return;
        }
        map.put(uUID, cCe);
        this.a(uUID, string);
    }

    public final void a(UUID uUID, C02474_WK c02474_WK, String string) {
        this.cCk.put(uUID, new N08542_a(c02474_WK, string));
    }

    protected abstract void a(UUID var1, String var2);

    public abstract C02423_VM a(N08543_b var1);

    public C02423_VM lV(String string) {
        return this.cCh.get(string);
    }

    public void bzU() {
        String string = C05125_db.getInstance().getWrapper().getAvailableProfiles(C05125_db.minecraft.UF().getAbsolutePath());
        if (string.equalsIgnoreCase("Fail")) {
            LOGGER.warn("Failed to reload sessions");
            return;
        }
        N08544_c n08544_c = (N08544_c)C05125_db.iQ.fromJson(string, N08544_c.class);
        LOGGER.info("Updating sessions mappings...");
        this.cCh.clear();
        this.cCi.clear();
        for (N08543_b object : n08544_c.wa()) {
            if (object.getUserID() != null && !object.getUserID().isEmpty() && object.getUuid() != null && !object.getUuid().isEmpty()) {
                this.f(this.a(object));
                continue;
            }
            LOGGER.error("Skipping session because it's missing a field!!!!!");
            LOGGER.error(C05125_db.iQ.toJson((Object)object));
            LOGGER.error("!!!!!!!!!!!!!!!");
        }
        for (String string2 : this.cCi) {
            this.cCj.put(string2, false);
        }
        Collections.sort(this.cCi, new C07020_c(this));
        LOGGER.info("Reload sessions done!");
    }

    public void a(String string, String string2, C07049_cx<String> c07049_cx) {
        if (C05125_db.minecraft.isMainThread()) {
            C05125_db.jp.l(new C07052_d(this, string, string2, c07049_cx));
            return;
        }
        N08543_b n08543_b = (N08543_b)C05125_db.iQ.fromJson(C05125_db.getInstance().getWrapper().loginProfile(C05125_db.minecraft.UF().getAbsolutePath(), string, string2), N08543_b.class);
        if (n08543_b.code == 0 && (n08543_b.error == null || n08543_b.error.isEmpty())) {
            C02423_VM c02423_VM = this.a(n08543_b);
            this.f(c02423_VM);
            this.lW(c02423_VM.getUsername());
            c07049_cx.update(null);
        } else {
            LOGGER.info("Error logging into account... ERROR: " + n08543_b.error + " CODE: " + n08543_b.code);
            switch (n08543_b.code) {
                case -7: {
                    c07049_cx.update(C01883_LC.b("Mojang servers are currently down!", new Object[0]));
                    break;
                }
                case -9: {
                    c07049_cx.update(C01883_LC.b("This account doesn't own Minecraft!", new Object[0]));
                    break;
                }
                default: {
                    c07049_cx.update(C01883_LC.b("Something went wrong.", new Object[0]));
                }
            }
        }
    }

    public void S(C07049_cx<Pair<String, String>> c07049_cx) {
        if (C05125_db.minecraft.isMainThread()) {
            C05125_db.jp.l(new C07053_e(this, c07049_cx));
            return;
        }
        N08543_b n08543_b = (N08543_b)C05125_db.iQ.fromJson(C05125_db.getInstance().getWrapper().loginMicrosoftProfile(), N08543_b.class);
        if (n08543_b.success != null && n08543_b.success.booleanValue() && n08543_b.err == 0) {
            C02423_VM c02423_VM = this.a(n08543_b);
            this.f(c02423_VM);
            this.lW(c02423_VM.getUsername());
            c07049_cx.update(null);
        } else if (n08543_b.cancelled == null || !n08543_b.cancelled.booleanValue()) {
            LOGGER.info("Error logging into account... ERROR: " + n08543_b.error + " CODE: " + n08543_b.err);
            switch (n08543_b.err) {
                case -20: {
                    c07049_cx.update(Pair.of(C01883_LC.b("Failed to reach the Microsoft authentication servers. Check your internet connection for any issues.", new Object[0]), null));
                    return;
                }
                case -22: {
                    c07049_cx.update(Pair.of(C01883_LC.b("The server is busy right now, try again in a few moments.", new Object[0]), null));
                    return;
                }
                case -23: {
                    c07049_cx.update(Pair.of(C01883_LC.b("Something went wrong with the Microsoft login flow. Please contact a Badlion staff member for support if this issue persists.", new Object[0]), null));
                    return;
                }
                case -24: {
                    c07049_cx.update(Pair.of(C01883_LC.b("We could not upgrade you to the newest launcher profile format. Please open and update your regular Minecraft launcher and then try again.", new Object[0]), null));
                    return;
                }
                case -50: {
                    JsonObject jsonObject = (JsonObject)C05125_db.iQ.fromJson(n08543_b.xstsPayload, JsonObject.class);
                    long l = jsonObject.get("XErr").getAsLong();
                    if (l == 2148916233L) {
                        c07049_cx.update(Pair.of(C01883_LC.b("You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game.", new Object[0]), "https://www.minecraft.net/"));
                        return;
                    }
                    if (l == 2148916238L) {
                        c07049_cx.update(Pair.of(C01883_LC.b("Your Microsoft is under the age of 18 and requires parental permission to use the Badlion Client. Please click here for more information.", new Object[0]), "https://support.badlion.net/hc/articles/360018435560"));
                        return;
                    }
                    c07049_cx.update(Pair.of(C01883_LC.b("Something went wrong.", new Object[0]), null));
                    return;
                }
                case -100: {
                    c07049_cx.update(Pair.of(C01883_LC.b("Invalid login credentials.", new Object[0]), null));
                    return;
                }
                case 5000: {
                    c07049_cx.update(Pair.of(C01883_LC.b("You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game.", new Object[0]), "https://www.minecraft.net/"));
                    return;
                }
            }
            c07049_cx.update(Pair.of(C01883_LC.b("Something went wrong.", new Object[0]), null));
        }
        c07049_cx.update(null);
    }

    public void cancelLoginMicrosoftProfile() {
        if (C05125_db.minecraft.isMainThread()) {
            C05125_db.jp.l(new C07054_f(this));
            return;
        }
        C05125_db.getInstance().getWrapper().cancelLoginMicrosoftProfile();
    }

    public boolean lW(String string) {
        if (C05125_db.minecraft.lT().getUsername().equals(string)) {
            return false;
        }
        LOGGER.info("Switching to account: " + string);
        C02423_VM c02423_VM = this.cCh.get(string);
        if (c02423_VM != null) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05222_fS(c02423_VM));
            C05125_db.minecraft.e(c02423_VM);
            C05125_db.getInstance().getWrapper().saveProfile(C05125_db.minecraft.UF().getAbsolutePath(), c02423_VM.getUserId(), c02423_VM.getPlayerUUID().toString(), c02423_VM.getUsername(), c02423_VM.getToken());
            C05125_db.getInstance().fe().clear();
            C05125_db.getInstance().eY().brW();
            LOGGER.info("Switched to account: " + string);
            C06178_xU.Sp = false;
            return true;
        }
        return false;
    }

    public void bzV() {
        if (!C05125_db.minecraft.isMainThread()) {
            C05125_db.minecraft.q(new C07055_g(this));
            return;
        }
        C05758_pY c05758_pY = new C05758_pY(null);
        c05758_pY.aq(true);
        C05125_db.getInstance().fI().a((C06223_yM)c05758_pY, true);
        c05758_pY.a(C06305_zp.N07706_a.ERROR, C01883_LC.b("Session is too old. Please re-login to your account.", new Object[0]), null);
    }

    public Map<String, C02423_VM> bzW() {
        return this.cCh;
    }

    public List<String> bzX() {
        return this.cCi;
    }

    public C02474_WK Q(UUID uUID) {
        N08542_a n08542_a = this.cCk.get(uUID);
        return n08542_a == null || n08542_a == cCe ? null : n08542_a.WC;
    }

    public String R(UUID uUID) {
        N08542_a n08542_a = this.cCk.get(uUID);
        return n08542_a == null || n08542_a == cCe ? null : n08542_a.type;
    }

    public Map<String, Boolean> bzY() {
        return this.cCj;
    }

    public String bzZ() {
        C02474_WK c02474_WK = this.Q(C05125_db.minecraft.lT().getPlayerUUID());
        if (c02474_WK == null) {
            return "";
        }
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)16384);
        Runnable runnable = () -> {
            C05125_db.minecraft.UN().q(c02474_WK);
            GL11.glGetTexImage((int)3553, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBuffer);
        };
        if (C05125_db.minecraft.isMainThread()) {
            runnable.run();
        } else {
            C05125_db.jp.b(runnable, 0L).get();
        }
        byteBuffer.rewind();
        BufferedImage bufferedImage = new BufferedImage(64, 64, 2);
        for (int i = 0; i < 64; ++i) {
            for (int j = 0; j < 64; ++j) {
                int n;
                int n2 = (i + j * 64) * 4;
                byte by = byteBuffer.get(n2);
                byte by2 = byteBuffer.get(n2 + 1);
                byte by3 = byteBuffer.get(n2 + 2);
                int n3 = n = byteBuffer.get(n2 + 3);
                n3 = (n3 << 8) + by;
                n3 = (n3 << 8) + by2;
                n3 = (n3 << 8) + by3;
                bufferedImage.setRGB(i, j, n3);
            }
        }
        BufferedImage bufferedImage2 = new BufferedImage(64, 64, 2);
        Graphics2D graphics2D = bufferedImage2.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        graphics2D.drawImage(bufferedImage.getSubimage(8, 8, 8, 8), 0, 0, 64, 64, null);
        graphics2D.drawImage(bufferedImage.getSubimage(40, 8, 8, 8), 0, 0, 64, 64, null);
        graphics2D.dispose();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ImageIO.write((RenderedImage)bufferedImage2, "PNG", byteArrayOutputStream);
        return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    protected static final class N08542_a {
        final C02474_WK WC;
        final String type;

        protected N08542_a(C02474_WK c02474_WK, String string) {
            this.WC = c02474_WK;
            this.type = string;
        }
    }

    @C02744_aBO
    protected static class N08543_b {
        private Boolean success;
        private String error;
        private int code;
        private int err;
        private String xstsPayload;
        private Boolean cancelled;
        private String userID;
        private String uuid;
        private String displayName;
        private String email;
        private String accessToken;

        protected N08543_b() {
        }

        public boolean bAa() {
            return this.email != null && this.email.contains("@");
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getAccessToken() {
            return this.accessToken;
        }

        public void lX(String string) {
            this.accessToken = string;
        }

        public String getUuid() {
            return this.uuid;
        }

        public String getUserID() {
            return this.userID;
        }
    }

    @C02744_aBO
    private static class N08544_c {
        private List<N08543_b> profiles;
        private String clientToken;

        private N08544_c() {
        }

        public List<N08543_b> wa() {
            return this.profiles;
        }
    }
}

