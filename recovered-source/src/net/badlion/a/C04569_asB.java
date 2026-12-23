/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.annotations.SerializedName
 *  org.apache.commons.codec.binary.Base64
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04313_anK;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04569_asB {
    private static final Pattern bXc = Pattern.compile("[^0-9 /]");
    private static final Pattern bXd = Pattern.compile("[^.0-9]");
    private static final Date bXe;
    private static final Date bXf;
    private static final int bXg = 50;
    private static final int bXh = 1200;
    private static final int bXi = 1200000;
    private static final int bXj = 446400000;

    public static String repeat(String string, int n) {
        return new String(new char[string.length() * n]).replaceAll("\u0000", string);
    }

    public static String kb(String string) {
        return bXc.matcher(string).replaceAll("");
    }

    public static String kc(String string) {
        return bXd.matcher(string).replaceAll("");
    }

    public static boolean af(C02444_Vh c02444_Vh) {
        List<C02444_Vh> list = C05125_db.minecraft.UQ().YN().getContents();
        for (int i = 0; i < 9; ++i) {
            if (list.get(i) != c02444_Vh) continue;
            return true;
        }
        return false;
    }

    public static String ag(@NotNull C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional;
        if (c02444_Vh.isEmpty()) {
            return null;
        }
        if (c02444_Vh.aaN() && (optional = c02444_Vh.aaP()).isPresent()) {
            return C04569_asB.r(optional.get());
        }
        return null;
    }

    public static String r(C02425_VO c02425_VO) {
        return c02425_VO.getString("uuid");
    }

    @Nullable
    public static String ad(@NotNull C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty()) {
            return null;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        return optional.map(C04569_asB::s).orElse(null);
    }

    public static String s(C02425_VO c02425_VO) {
        return c02425_VO.getString("id");
    }

    public static Optional<String> ah(C02444_Vh c02444_Vh) {
        N05798_b n05798_b = C04569_asB.ai(c02444_Vh).orElse(null);
        if (n05798_b == null || n05798_b.textures == null || n05798_b.textures.skin == null || n05798_b.textures.skin.url == null) {
            return Optional.empty();
        }
        return Optional.of(n05798_b.textures.skin.url);
    }

    public static Optional<N05798_b> ai(C02444_Vh c02444_Vh) {
        if (c02444_Vh.kC() == null || !c02444_Vh.kC().aae()) {
            return Optional.empty();
        }
        C02425_VO c02425_VO = c02444_Vh.aaO();
        if (c02425_VO == null || !c02425_VO.ej("SkullOwner")) {
            return Optional.empty();
        }
        C02425_VO c02425_VO2 = c02425_VO.en("SkullOwner");
        try {
            String string = c02425_VO2.en("Properties").em("textures").cY(0).getString("Value");
            String string2 = new String(Base64.getDecoder().decode(string));
            return Optional.ofNullable(C05125_db.iR.fromJson(string2, N05798_b.class));
        }
        catch (Exception exception) {
            return Optional.empty();
        }
    }

    public static C04313_anK t(C02425_VO c02425_VO) {
        if (c02425_VO != null) {
            String string = c02425_VO.getString("id");
            if (!string.equals("PET") || !c02425_VO.ej("petInfo")) {
                return null;
            }
            return (C04313_anK)C05125_db.iQ.fromJson(c02425_VO.getString("petInfo"), C04313_anK.class);
        }
        return null;
    }

    public static int[] kd(String string) {
        string = string.replaceAll("-", "").toUpperCase(Locale.ROOT);
        int[] nArray = new int[4];
        if (string.length() == 32) {
            for (int i = 0; i < 4; ++i) {
                String string2 = "0123456789ABCDEF";
                String string3 = string.substring(i * 8, i * 8 + 8);
                int n = 0;
                for (int j = 0; j < string3.length(); ++j) {
                    char c2 = string3.charAt(j);
                    int n2 = string2.indexOf(c2);
                    n = 16 * n + n2;
                }
                nArray[i] = n;
            }
        }
        return nArray;
    }

    public static C02444_Vh b(String string, String string2, String string3, String string4) {
        C02444_Vh c02444_Vh = C05125_db.getInstance().fr().is1_14AndUp() ? C05125_db.minecraft.UX().a(C02382_UY.PLAYER_HEAD, 1, 3) : C05125_db.minecraft.UX().a(C02449_Vm.SKULL, 1, 3);
        C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
        c02425_VO.setString("Value", C04569_asB.ke(string4));
        C02426_VP c02426_VP = C05125_db.minecraft.Vq().ady();
        c02426_VP.g(c02425_VO);
        C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
        c02425_VO2.a("textures", c02426_VP);
        C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().adx();
        c02425_VO3.a("Properties", c02425_VO2);
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            c02425_VO3.b("Id", C04569_asB.kd(string3));
        } else {
            c02425_VO3.setString("Id", string3);
        }
        C04569_asB.a(c02444_Vh, "SkullOwner", c02425_VO3);
        if (string != null) {
            c02444_Vh.dR(string);
        }
        if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
            c02444_Vh.l(string3, C04569_asB.ke(string4));
        } else if (string2 != null) {
            C04569_asB.c(c02444_Vh, string2);
        }
        return c02444_Vh;
    }

    public static void c(C02444_Vh c02444_Vh, String string) {
        C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
        c02425_VO.setString("id", string);
        C04569_asB.a(c02444_Vh, "ExtraAttributes", c02425_VO);
    }

    public static void a(C02444_Vh c02444_Vh, String string, C02425_VO c02425_VO) {
        C02425_VO c02425_VO2 = c02444_Vh.aaO();
        if (c02425_VO2 == null) {
            c02425_VO2 = C05125_db.minecraft.Vq().adx();
            c02444_Vh.e(c02425_VO2);
        }
        c02425_VO2.a(string, c02425_VO);
    }

    public static String ke(String string) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("url", "http://textures.minecraft.net/texture/" + string);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("SKIN", (JsonElement)jsonObject);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("textures", (JsonElement)jsonObject2);
        return new String(org.apache.commons.codec.binary.Base64.encodeBase64((byte[])C05125_db.iR.toJson((JsonElement)jsonObject3).getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
    }

    public static long baU() {
        return (System.currentTimeMillis() - bXe.getTime()) / 446400000L + 1L;
    }

    public static long a(long l, long l2, long l3, long l4) {
        long l5 = (l - 1L) * 446400000L;
        long l6 = l2 * 1200000L;
        long l7 = l3 * 50L * 1000L;
        long l8 = l4 * 50L * 1000L / 60L;
        return l5 + l6 + l7 + l8 + bXe.getTime();
    }

    public static int baV() {
        int n = (int)((Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXe.getTime()) / 1200000L);
        return n % 372;
    }

    public static N05797_a baW() {
        long l = (Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXe.getTime()) / 37200000L + 1L;
        return N05797_a.fromMonth((int)(l % 12L));
    }

    public static int baX() {
        int n = C04569_asB.baV();
        return n % 31 + 1;
    }

    public static int baY() {
        double d2 = (double)(Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXe.getTime()) / 1000.0 % 4.464E8;
        int n = 37200;
        double d3 = Math.floor(d2 / (double)n);
        double d4 = (d2 - d3 * (double)n) % (double)n;
        double d5 = Math.floor(d4 / 1200.0);
        double d6 = (d4 - d5 * 1200.0) % 1200.0;
        return (int)Math.floor(d6 / 50.0);
    }

    public static int baZ() {
        double d2 = (double)(Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXe.getTime()) / 1000.0 % 4.464E8;
        int n = 37200;
        double d3 = Math.floor(d2 / (double)n);
        double d4 = (d2 - d3 * (double)n) % (double)n;
        double d5 = Math.floor(d4 / 1200.0);
        double d6 = (d4 - d5 * 1200.0) % 1200.0;
        int n2 = (int)Math.floor(d6 / 50.0);
        return (int)Math.floor((d6 - (double)(n2 * 50)) / 50.0 * 60.0);
    }

    public static long bba() {
        long l = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
        long l2 = l - bXf.getTime();
        return l + 446400000L - (l2 %= 446400000L);
    }

    public static boolean I(C02554_Xl c02554_Xl) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        Vector3dc vector3dc = C04569_asB.bbf();
        Vector3d vector3d = new Vector3d((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() + 0.5, (double)c02554_Xl.getZ() + 0.5);
        Vector3d vector3d2 = new Vector3d((Vector3dc)vector3d).sub(vector3dc).normalize(0.2);
        double d2 = vector3d.distance(vector3dc);
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        for (double d3 = 0.0; d3 < d2; d3 += 0.2) {
            if (n == (int)Math.floor((vector3dc = vector3dc.add((Vector3dc)vector3d2, C07002_bi.bBT())).x()) && n2 == (int)Math.floor(vector3dc.y()) && n3 == (int)Math.floor(vector3dc.z())) continue;
            n = (int)Math.floor(vector3dc.x());
            n2 = (int)Math.floor(vector3dc.y());
            n3 = (int)Math.floor(vector3dc.z());
            C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2, n3));
            if (c02541_XY == null || c02541_XY.alX().akL() || !c02541_XY.amo()) continue;
            return n == c02554_Xl.getX() && n2 == c02554_Xl.getY() && n3 == c02554_Xl.getZ();
        }
        return true;
    }

    public static Optional<C02437_Va> bbb() {
        if (C05125_db.minecraft.UQ() == null) {
            return Optional.empty();
        }
        if (!(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return Optional.empty();
        }
        return Optional.of((C02437_Va)C05125_db.minecraft.UQ().Zi());
    }

    public static Optional<String> bbc() {
        return C04569_asB.bbb().flatMap(c02437_Va -> Optional.ofNullable(c02437_Va.ZR())).map(C02489_WZ::getTextWithoutFormattingCodes);
    }

    public static String bbd() {
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (c02417_VG != null) {
            C02423_VM c02423_VM = C05125_db.minecraft.lT();
            UUID uUID = c02423_VM.getPlayerUUID();
            for (C02419_VI c02419_VI : c02417_VG.acU()) {
                UUID uUID2 = c02419_VI.getId();
                String string = c02419_VI.getName();
                boolean bl = uUID2 != null && uUID2.equals(uUID);
                if (!bl) continue;
                return string;
            }
        }
        return C05125_db.minecraft.UQ().getName();
    }

    public static boolean bbe() {
        long l = (System.currentTimeMillis() - bXe.getTime()) % 1200000L;
        int n = 300000;
        int n2 = 950000;
        return l >= (long)n && l < (long)n2;
    }

    public static Vector3dc bbf() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (C04617_asx.isOnGalatea()) {
            return c02374_UQ.bU(0.0f);
        }
        if (c02374_UQ.lL()) {
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                return c02374_UQ.Zq().add(0.0, 1.54 - (double)c02374_UQ.Zu(), 0.0);
            }
            return c02374_UQ.Zq().add(0.0, 1.54, 0.0);
        }
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return c02374_UQ.Zq().add(0.0, 1.7 - (double)c02374_UQ.Zu(), 0.0);
        }
        return c02374_UQ.Zq().add(0.0, 1.7, 0.0);
    }

    public static String an(long l) {
        if (l < 60000L) {
            return l / 1000L + "s";
        }
        if (l < 3600000L) {
            return l / 1000L / 60L + "m " + l / 1000L % 60L + "s";
        }
        if (l < 86400000L) {
            return l / 1000L / 60L / 60L + "h " + l / 1000L / 60L % 60L + "m";
        }
        return l / 1000L / 60L / 60L / 24L + "d " + l / 1000L / 60L / 60L % 24L + "h";
    }

    public static int kf(String string) {
        String[] stringArray;
        int n = 0;
        for (String string2 : stringArray = string.split(" ")) {
            try {
                if (string2.endsWith("d")) {
                    n += Integer.parseInt(string2.replace("d", "")) * 60 * 60 * 24;
                    continue;
                }
                if (string2.endsWith("h")) {
                    n += Integer.parseInt(string2.replace("h", "")) * 60 * 60;
                    continue;
                }
                if (string2.endsWith("m")) {
                    n += Integer.parseInt(string2.replace("m", "")) * 60;
                    continue;
                }
                if (!string2.endsWith("s")) continue;
                n += Integer.parseInt(string2.replace("s", ""));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return n;
    }

    public static String kg(String string) {
        String string2 = string.toLowerCase(Locale.ROOT).replace("_", " ");
        if (string2.length() == 0) {
            return "";
        }
        if (string2.length() == 1) {
            return string2.toUpperCase(Locale.ROOT);
        }
        String string3 = string2.substring(0, 1).toUpperCase(Locale.ROOT) + string2.substring(1);
        return string3;
    }

    public static String aj(C02444_Vh c02444_Vh) {
        if (c02444_Vh.aaN()) {
            C02425_VO c02425_VO = c02444_Vh.aaO();
            if (c02425_VO == null) {
                return null;
            }
            if (c02425_VO.m("SkullOwner", 10)) {
                if (c02425_VO.en("SkullOwner").ej("Name")) {
                    return c02425_VO.en("SkullOwner").getString("Name");
                }
            } else if (c02425_VO.m("SkullOwner", 8) && c02425_VO.getString("SkullOwner").length() > 0) {
                return c02425_VO.getString("SkullOwner");
            }
        }
        return null;
    }

    static {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(1, 2019);
        calendar.set(2, 5);
        calendar.set(5, 11);
        calendar.set(11, 17);
        calendar.set(12, 55);
        calendar.set(13, 0);
        bXe = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar2.set(1, 2019);
        calendar2.set(2, 5);
        calendar2.set(5, 12);
        calendar2.set(11, 23);
        calendar2.set(12, 15);
        calendar2.set(13, 0);
        bXf = calendar2.getTime();
    }

    @C02744_aBO
    public static class N05799_c {
        public String url;
    }

    @C02744_aBO
    public static class N05800_d {
        @SerializedName(value="SKIN")
        public N05799_c skin;
    }

    @C02744_aBO
    public static class N05798_b {
        public String profileId;
        public String profileName;
        public N05800_d textures;
        public long timestamp;
    }

    public static enum N05797_a {
        EARLY_SPRING(1, "Early Spring"),
        SPRING(2, "Spring"),
        LATE_SPRING(3, "Late Spring"),
        EARLY_SUMMER(4, "Early Summer"),
        SUMMER(5, "Summer"),
        LATE_SUMMER(6, "Late Summer"),
        EARLY_AUTUMN(7, "Early Autumn"),
        AUTUMN(8, "Autumn"),
        LATE_AUTUMN(9, "Late Autumn"),
        EARLY_WINTER(10, "Early Winter"),
        WINTER(11, "Winter"),
        LATE_WINTER(12, "Late Winter");

        private final int month;
        private final String name;

        private N05797_a(int n2, String string2) {
            this.month = n2;
            this.name = string2;
        }

        public int getMonth() {
            return this.month;
        }

        public String getName() {
            return this.name;
        }

        public static N05797_a fromMonth(int n) {
            for (N05797_a n05797_a : N05797_a.values()) {
                if (n05797_a.getMonth() != n) continue;
                return n05797_a;
            }
            return null;
        }
    }
}

