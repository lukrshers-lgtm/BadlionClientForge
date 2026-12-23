/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04267_amR;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04324_anV;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05521_l;
import net.badlion.a.C05687_oG;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06498_M
extends C04084_aiu {
    private static final List<String> bHY = Arrays.asList("Tiger", "Bal", "Lion", "Ghoul", "Hound", "Megalodon", "Pigman", "Ocelot", "Blaze", "Ender Dragon");
    private static final Pattern bHZ = Pattern.compile("\u00a77Ferocity:( )?\u00a7a(\\+)?(?<ferocityNum>[0-9.]+)(:? \u00a78\\([+-][0-9.]+\\))?");
    private static final Pattern bIa = Pattern.compile("(\u00a73\u204d )?(\u00a77Gain )?\u00a7c\\+(?<ferocityNum>[0-9.]+%?)(( \\?)|\u2afd) Ferocity( \u00a77against)?( Endermen)?(\u00a77.)?");
    private static final Pattern bIb = Pattern.compile("(\u00a73\u204d )?((\u00a77)?Gain )?(\u00a7(c|a))?(?<ferocityNum>[0-9.]+%?) (\u00a77)?on ALL stats([a-zA-Z ])*");
    private static final Pattern bIc = Pattern.compile("[a-zA-Z ]*(?<ferocityNum>[0-9]*)%[a-zA-Z. ]*");
    private static final Pattern bId = Pattern.compile("(\u00a77)?Increases most stats by (\u00a7a)?(?<ferocityNum>[0-9]*)%");
    private static final Logger LOGGER = LogManager.getLogger(C05687_oG.class);
    private static boolean bIe = false;
    private static boolean bIf = false;
    private static boolean bIg = false;
    private static C03119_aIS.N04114_l bIh;
    private static C03119_aIS.N04114_l bIi;
    private final transient MutableInt[] bFZ = new MutableInt[4];
    private final transient Map<N07972_b, Float> bIj = new HashMap<N07972_b, Float>();
    private final transient Map<N07972_b, Float> bIk = new HashMap<N07972_b, Float>();
    private transient float bIl = 0.0f;
    private transient float bIm = 0.0f;
    private transient boolean bIn = false;
    private transient boolean bIo = false;
    private transient float bIp = 0.0f;
    private transient int adj = 0;
    private transient C02444_Vh bIq;

    public C06498_M() {
        super("Ferocity Indicator", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 175.0f, 18.0f, 1920, 1080));
        for (int i = 0; i < this.bFZ.length; ++i) {
            this.bFZ[i] = new MutableInt(-1);
        }
    }

    public void uX() {
        C04083_ait.bhc.a((Map<C04267_amR, C03119_aIS.N04122_t> map) -> {
            if (map != null && map.containsKey((Object)C04267_amR.PETS)) {
                this.aUd();
            }
        }, C04267_amR.PETS, C04267_amR.THAUMATURGY);
        C04083_ait.bgX.a("ferocity-inidcator-load", (C04324_anV c04324_anV) -> c04324_anV.allProfiles.forEach(n05496_a -> {
            boolean bl;
            Object object;
            if (!n05496_a.selected) {
                return;
            }
            C03258_aKz c03258_aKz = new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("inventory");
            C03258_aKz c03258_aKz2 = c03258_aKz.mN("equipment_contents").mN("data");
            C03258_aKz c03258_aKz3 = c03258_aKz.mN("talisman_bag").mN("data");
            Optional<String> optional = c03258_aKz3.bEw();
            boolean bl2 = optional.isPresent();
            if (bl2) {
                object = new C03119_aIS.N04114_l();
                ((C03119_aIS.N04114_l)object).data = optional.get();
                bIh = object;
            }
            if (bl = ((Optional)(object = c03258_aKz2.bEw())).isPresent()) {
                C03119_aIS.N04114_l n04114_l = new C03119_aIS.N04114_l();
                n04114_l.data = (String)((Optional)object).get();
                bIi = n04114_l;
            }
            this.aUe();
            this.bIj.put(N07972_b.ACCESSORY, Float.valueOf(this.aTY()));
            this.bIj.put(N07972_b.EQUIPMENT, Float.valueOf(this.W(null)));
            this.bIo = true;
            bIg = true;
        }));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.CLICK_MOUSE);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (event instanceof C05169_eS) {
            object2 = C05125_db.minecraft.UQ();
            if (((C05169_eS)event).kI() == 1 && C05125_db.minecraft.UT() == null && object2 != null && !object2.YL().isEmpty()) {
                this.bIo = true;
            }
        }
        if (event instanceof C05231_fb) {
            this.bIo = true;
            bIe = false;
        }
        if (event instanceof C05233_fd) {
            if (C05125_db.minecraft.UT().afK().isInventoryType()) {
                this.bIo = true;
            } else if (C05125_db.minecraft.UT().afO() && (object2 = C05125_db.minecraft.UQ().Zi()) instanceof C02437_Va) {
                C02437_Va c02437_Va = (C02437_Va)object2;
                object = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
                if (object == null) {
                    return;
                }
                if (((String)object).equals("Your Equipment and Stats") || ((String)object).contains("Wardrobe")) {
                    this.bIo = true;
                    bIe = true;
                }
            }
        }
        if (event instanceof C05206_fC) {
            String string;
            boolean bl = false;
            boolean bl2 = C05125_db.getInstance().fD().isOpen();
            boolean bl3 = c04083_ait.enableFerocityDecimal.isTrue();
            boolean bl4 = c04083_ait.fancyFont.isTrue();
            float f2 = bl3 ? 235.5f : 230.0f;
            float f3 = 0.0f;
            this.aDZ();
            C06920_aF.glScaled(0.8, 0.8, 1.0);
            int n = 0;
            if (!bl2) {
                f2 = this.aUa() + (this.bIn ? this.bIl : 0.0f);
                f3 = this.bIp + (this.bIn ? this.bIm : 0.0f);
                f2 += f2 * (this.aTZ() / 100.0f);
                f3 += f3 * (this.aTZ() / 100.0f);
                if (c04083_ait.enableFerocityEnderman.isTrue() && f3 > 0.0f) {
                    bl = true;
                    f2 -= f3;
                    string = bl3 ? String.format("%.2f", Float.valueOf(f3)) : String.valueOf((int)f3);
                    this.a(this.bFZ[0], 0.0f, (float)(n += 10), string + (Object)((Object)C02489_WZ.RED) + C01883_LC.b(" \u2afd Endermen", new Object[0]), bl4, true, C02797_aCO.afV);
                }
                if (c04083_ait.enableFerocityDamageBoost.isTrue()) {
                    n += 10;
                    int n2 = (int)(f2 / 100.0f);
                    float f4 = f2 % 100.0f;
                    if (f4 == 0.0f) {
                        --n2;
                        f4 = 100.0f;
                    }
                    String string2 = bl3 ? String.format("%.2f", Float.valueOf(f4)) : String.valueOf((int)f4);
                    this.a(this.bFZ[1], 0.0f, (float)n, string2 + C01883_LC.b("% to do ", new Object[0]) + (Object)((Object)C02489_WZ.RED) + (n2 + 2) + C01883_LC.b(" hits", new Object[0]), bl4, true, C02797_aCO.afV);
                    if (bl) {
                        int n3 = (int)(f3 / 100.0f) + n2;
                        float f5 = f3 % 100.0f;
                        if (n3 == 0) {
                            --n3;
                            f5 = 100.0f;
                        }
                        String string3 = bl3 ? String.format("%.2f", Float.valueOf(f5)) : String.valueOf((int)f5);
                        this.a(this.bFZ[2], 0.0f, (float)(n += 10), string3 + C01883_LC.b("% to do ", new Object[0]) + (Object)((Object)C02489_WZ.RED) + (n3 + 2) + C01883_LC.b(" hits on Endermen", new Object[0]), bl4, true, C02797_aCO.afV);
                    }
                }
            }
            string = bl3 ? String.format("%.2f", Float.valueOf(f2)) : String.valueOf((int)f2);
            this.a(this.bFZ[3], 0.0f, 0.0f, string + (Object)((Object)C02489_WZ.RED) + " \u2afd Ferocity", bl4, true, C02797_aCO.afV);
            this.aEa();
        }
        if (event instanceof C05223_fT) {
            long l = C04083_ait.bhp.gF("SOUL_CRY");
            boolean bl = this.bIn = l > 0L;
            if (bIe && (object = C05125_db.minecraft.UQ()) != null) {
                C02438_Vb c02438_Vb = object.Zi();
                this.bIj.put(N07972_b.EQUIPMENT, Float.valueOf(this.W(c02438_Vb.cJ(10)) + this.W(c02438_Vb.cJ(19)) + this.W(c02438_Vb.cJ(27)) + this.W(c02438_Vb.cJ(36))));
            }
            if (!bIf) {
                bIf = true;
                this.uX();
            }
            if (++this.adj > 50) {
                this.adj = 0;
                this.aTW();
                this.aUe();
                if (this.bIo) {
                    this.bIp = 0.0f;
                    this.bIo = false;
                    this.aTV();
                }
                this.bIj.put(N07972_b.POTION, Float.valueOf(this.aUb()));
            }
        }
    }

    private C02426_VP V(C02444_Vh c02444_Vh) {
        C02425_VO c02425_VO;
        if (c02444_Vh.aaN() && (c02425_VO = c02444_Vh.aaO()) != null && c02425_VO.ej("display") && c02425_VO.en("display").ej("Lore")) {
            return c02425_VO.en("display").n("Lore", 8);
        }
        return null;
    }

    private C02426_VP q(C02425_VO c02425_VO) {
        C02425_VO c02425_VO2;
        if (c02425_VO.ej("tag") && c02425_VO.en("tag").ej("display") && (c02425_VO2 = c02425_VO.en("tag").en("display")).ej("Lore")) {
            return c02425_VO2.n("Lore", 8);
        }
        return null;
    }

    private C02426_VP a(C02426_VP c02426_VP) {
        int n = c02426_VP.adB();
        for (int i = 0; i < n; ++i) {
            C02425_VO c02425_VO;
            C02425_VO c02425_VO2 = c02426_VP.cY(i);
            if (!c02425_VO2.ej("tag") || !c02425_VO2.en("tag").ej("display") || !(c02425_VO = c02425_VO2.en("tag").en("display")).ej("Lore")) continue;
            return c02425_VO.n("Lore", 8);
        }
        return null;
    }

    private float a(C02426_VP c02426_VP, N07972_b n07972_b) {
        if (c02426_VP == null) {
            return 0.0f;
        }
        boolean bl = false;
        for (int i = 0; i < c02426_VP.adB(); ++i) {
            String string = c02426_VP.cZ(i);
            if (bIg && C05125_db.getInstance().fr().is1_14AndUp()) {
                string = C05125_db.jd.dW(string).ajr().replace("\u00a7r", "");
            }
            if (string.contains("Requires")) {
                return 0.0f;
            }
            Matcher matcher = bHZ.matcher(string);
            if (matcher.matches() || (matcher = bIa.matcher(string)).matches()) {
                String string2 = matcher.group("ferocityNum");
                if (string2.contains("%")) {
                    this.bIk.put(n07972_b, Float.valueOf(Float.parseFloat(string2.replace("%", ""))));
                } else {
                    float f2 = Float.parseFloat(matcher.group("ferocityNum"));
                    if (bl) {
                        bl = false;
                        if (string.contains("against")) {
                            this.bIm = f2;
                        }
                        this.bIl = f2;
                    } else {
                        if (string.contains("against")) {
                            this.bIp = f2;
                        }
                        return Float.parseFloat(matcher.group("ferocityNum"));
                    }
                }
            }
            if (!string.contains("Ability:")) continue;
            bl = true;
        }
        return 0.0f;
    }

    private void aTU() {
        C04318_anP c04318_anP = C04083_ait.bhK.aQg().orElse(null);
        if (c04318_anP == null) {
            this.bIj.put(N07972_b.PET, Float.valueOf(0.0f));
            return;
        }
        for (C03119_aIS.N04123_u n04123_u : C04314_anL.bBR.pets) {
            if (!n04123_u.name.contains(c04318_anP.getDisplayName()) || c04318_anP.aQy().getLevel() < n04123_u.level || n04123_u.rarity != c04318_anP.aQz().ordinal()) continue;
            this.bIj.put(N07972_b.PET, Float.valueOf(this.b(n04123_u)));
            break;
        }
    }

    private void aTV() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        this.bIj.put(N07972_b.ARMOR, Float.valueOf(0.0f));
        float f2 = 0.0f;
        int n = 0;
        int n2 = 0;
        List<C02444_Vh> list = c02374_UQ.YN().abl();
        for (C02444_Vh c02444_Vh : list) {
            if (!c02444_Vh.aaH()) continue;
            String string = c02444_Vh.getDisplayName();
            if (string.contains("Werewolf")) {
                f2 += this.a(this.V(c02444_Vh), N07972_b.ARMOR);
                continue;
            }
            if (string.contains("Final Destination")) {
                ++n2;
                continue;
            }
            if (!string.contains("Superior Dragon")) continue;
            ++n;
        }
        if (n == 4) {
            this.bIk.put(N07972_b.ARMOR, Float.valueOf(5.0f));
            return;
        }
        if (n2 == 4) {
            this.bIp += 200.0f;
            f2 += 200.0f;
        }
        this.bIj.put(N07972_b.ARMOR, Float.valueOf(f2));
    }

    private void aTW() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YM();
        if (!c02444_Vh.isEmpty()) {
            if (c02444_Vh.equals(this.bIq)) {
                return;
            }
            if (c02444_Vh.aaH() && c02444_Vh.getDisplayName().contains("Daedalus Axe")) {
                Float f2 = this.bIj.get((Object)N07972_b.PET);
                if (f2 != null) {
                    this.bIj.put(N07972_b.WEAPON, f2);
                }
            } else {
                this.bIl = 0.0f;
                this.bIm = 0.0f;
                this.bIj.put(N07972_b.WEAPON, Float.valueOf(this.a(this.V(c02444_Vh), N07972_b.WEAPON)));
            }
        } else {
            this.bIj.put(N07972_b.WEAPON, Float.valueOf(0.0f));
        }
        this.bIq = c02444_Vh;
    }

    private float b(C03119_aIS.N04123_u n04123_u) {
        float f2 = 0.0f;
        boolean bl = false;
        if (bHY.contains(C02489_WZ.getTextWithoutFormattingCodes(n04123_u.name.replace(" ?", "")))) {
            C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
            String[] stringArray = n04123_u.lore.split("\n");
            boolean bl2 = false;
            for (String string : stringArray) {
                String string2;
                Matcher matcher;
                if (string.contains("Held Item")) {
                    if (string.contains("Minos Relic")) {
                        bl = true;
                        continue;
                    }
                    if (!string.contains("Reaper Gem")) continue;
                    f2 += 8.0f;
                    continue;
                }
                if (bl2) {
                    bl2 = false;
                    matcher = bIc.matcher(string);
                    if (!matcher.matches()) continue;
                    string2 = matcher.group("ferocityNum");
                    this.bIk.put(N07972_b.PET, Float.valueOf(Float.parseFloat(string2)));
                    continue;
                }
                if (string.contains("Increases most stats by")) {
                    matcher = bId.matcher(string);
                    if (matcher.matches()) {
                        if (n04123_u.name.contains("Blaze") && c04617_asx != C04617_asx.CRIMSON_ISLE) continue;
                        string2 = matcher.group("ferocityNum");
                        this.bIk.put(N07972_b.PET, Float.valueOf(Float.parseFloat(string2)));
                        continue;
                    }
                    bl2 = true;
                    continue;
                }
                matcher = bIb.matcher(string);
                if (matcher.matches()) {
                    if (n04123_u.name.contains("Bal") && c04617_asx != C04617_asx.MAGMA_FIELDS) continue;
                    string2 = matcher.group("ferocityNum");
                    this.bIk.put(N07972_b.PET, Float.valueOf(Float.parseFloat(string2.replace("%", ""))));
                    continue;
                }
                matcher = bHZ.matcher(string);
                if (matcher.matches()) {
                    string2 = matcher.group("ferocityNum");
                    f2 += Float.parseFloat(string2);
                    continue;
                }
                matcher = bIa.matcher(string);
                if (!matcher.matches()) continue;
                string2 = matcher.group("ferocityNum");
                if (string2.contains("%")) {
                    this.bIk.put(N07972_b.PET, Float.valueOf(Float.parseFloat(string2.replace("%", ""))));
                    continue;
                }
                if (string.contains("against")) {
                    this.bIp = f2;
                }
                f2 += Float.parseFloat(string2);
            }
        }
        if (bl) {
            f2 = (float)((double)f2 * 1.33);
        }
        return f2;
    }

    private float aTX() {
        float f2 = 0.0f;
        if (C04314_anL.bBR.pets.isEmpty()) {
            return f2;
        }
        for (C03119_aIS.N04123_u n04123_u : C04314_anL.bBR.pets) {
            if (!n04123_u.active) continue;
            f2 = this.b(n04123_u);
            break;
        }
        return f2;
    }

    private float aTY() {
        float f2 = 0.0f;
        if (bIh == null) {
            return f2;
        }
        C03119_aIS.N04114_l n04114_l = bIh;
        if (n04114_l.bzD() == null) {
            return f2;
        }
        C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
        int n = c02426_VP.adB();
        for (int i = 0; i < n; ++i) {
            float f3 = 0.0f;
            C02426_VP c02426_VP2 = this.a(c02426_VP);
            if (c02426_VP2 == null) continue;
            for (int j = 0; j < c02426_VP2.adB(); ++j) {
                String string = c02426_VP2.cZ(j);
                if (bIg && C05125_db.getInstance().fr().is1_14AndUp()) {
                    string = C05125_db.jd.dW(string).ajr().replace("\u00a7r", "");
                }
                if (string.contains("Requires")) {
                    f3 = 0.0f;
                    continue;
                }
                Matcher matcher = bIa.matcher(string);
                if (!matcher.matches()) continue;
                String string2 = matcher.group("ferocityNum");
                if (string2.contains("%")) {
                    this.bIk.put(N07972_b.ACCESSORY, Float.valueOf(Float.parseFloat(string2.replace("%", ""))));
                    continue;
                }
                if (string.contains("against")) {
                    this.bIp = f2;
                }
                f3 += Float.parseFloat(matcher.group("ferocityNum"));
            }
            f2 += f3;
        }
        return f2;
    }

    private float W(C02444_Vh c02444_Vh) {
        float f2 = 0.0f;
        if (c02444_Vh != null) {
            if (c02444_Vh.aaH() && c02444_Vh.getDisplayName().contains("Empty")) {
                return f2;
            }
            return this.a(this.V(c02444_Vh), N07972_b.EQUIPMENT);
        }
        if (bIi == null) {
            return f2;
        }
        C03119_aIS.N04114_l n04114_l = bIi;
        if (n04114_l.bzD() == null) {
            return f2;
        }
        C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
        int n = c02426_VP.adB();
        for (int i = 0; i < n; ++i) {
            C02426_VP c02426_VP2 = this.q(c02426_VP.cY(i));
            if (c02426_VP2 == null) continue;
            for (int j = 0; j < c02426_VP2.adB(); ++j) {
                String string = c02426_VP2.cZ(j);
                if (bIg && C05125_db.getInstance().fr().is1_14AndUp()) {
                    string = C05125_db.jd.dW(string).ajr().replace("\u00a7r", "");
                }
                if (string.contains("Requires")) {
                    return 0.0f;
                }
                Matcher matcher = bHZ.matcher(c02426_VP2.cZ(j));
                if (!matcher.matches()) continue;
                f2 += Float.parseFloat(matcher.group("ferocityNum"));
            }
        }
        return f2;
    }

    private float aTZ() {
        float f2 = 0.0f;
        for (Float f3 : this.bIk.values()) {
            f2 += f3.floatValue();
        }
        return f2;
    }

    private float aUa() {
        float f2 = 0.0f;
        for (Float f3 : this.bIj.values()) {
            f2 += f3.floatValue();
        }
        return f2;
    }

    private float aUb() {
        String string;
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        C02555_Xm c02555_Xm = c02505_Wp.afC();
        String string2 = string = c02555_Xm == null ? "" : C02489_WZ.getTextWithFormattingCodesFromAmpersand(c02555_Xm.ajp()).toLowerCase(Locale.ROOT);
        if (string.contains("jerry") || string.contains("century cake") || string.contains("god")) {
            return 2.0f;
        }
        if (string.contains("zombie brain")) {
            return 10.0f;
        }
        return 0.0f;
    }

    private float aUc() {
        for (int i = 0; i < N07971_a.values().length; ++i) {
            N07971_a n07971_a = N07971_a.values()[i];
            String string = C04083_ait.bhk.aEM();
            if (string == null || !string.toLowerCase().equals(n07971_a.name)) continue;
            return n07971_a.ferocity;
        }
        return 0.0f;
    }

    public void aUd() {
        this.bIk.put(N07972_b.PET, Float.valueOf(0.0f));
        this.bIj.put(N07972_b.PET, Float.valueOf(0.0f));
        this.aTU();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableFerocityIndicator.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableFerocityIndicator.setValue(false);
        super.setDisabled();
    }

    public void aUe() {
        this.bIj.put(N07972_b.POWER, Float.valueOf(this.aUc()));
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Ferocity Indicator", new Object[0]);
    }

    public static enum N07971_a {
        SHADED("shaded", 7),
        FORCEFUL("forceful", 4),
        SCORCHING("scorching", 3);

        public final String name;
        public final int ferocity;

        private N07971_a(String string2, int n2) {
            this.name = string2;
            this.ferocity = n2;
        }
    }

    private static enum N07972_b {
        PET,
        WEAPON,
        ARMOR,
        EQUIPMENT,
        ACCESSORY,
        POWER,
        POTION;

    }
}

