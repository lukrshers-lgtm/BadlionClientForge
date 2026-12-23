/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Longs
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.common.primitives.Longs;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DeflaterOutputStream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03067_aHT;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04157_akN;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;
import net.badlion.a.C04613_ast;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05166_eP;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05174_eX;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05250_fu;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06593_y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06594_z;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06961_au;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C06592_x
extends C04084_aiu {
    public static final HashSet<String> bGY = new HashSet<String>(Arrays.asList("Decoy", "Defuse Kit", "Dungeon Chest Key", "Health Potion VIII", "Inflatable Jerry", "Spirit Leap", "Training Weights", "Trap", "Treasure Talisman", "Revive Stone"));
    private static final C02474_WK bnK = C05125_db.jd.dY("textures/entity/beacon_beam.png");
    private static final C02442_Vf bGZ = C05125_db.minecraft.UX().b(C02382_UY.CHEST).kC();
    private static final C02442_Vf bHa = C05125_db.minecraft.UX().b(C02382_UY.TRAPPED_CHEST).kC();
    private static final C02442_Vf bHb = C05125_db.minecraft.UX().b(C02382_UY.LEVER).kC();
    private static final List<String> bHc = Arrays.asList("minecraft:stone_slab", "minecraft:double_stone_slab", "minecraft:stone_brick_stairs", "minecraft:smooth_stone_slab", "minecraft:stone_brick_slab", "minecraft:diamond_block", "minecraft:gold_block");
    private static final String btC = "blc/skyblock/catacombs/";
    private static final String bHd = "blc/skyblock/DungeonRooms.json";
    private static final Logger LOGGER = LogManager.getLogger(C06592_x.class);
    private static final int bHe = 150;
    private static int bHf = 0;
    private transient Map<String, List<N08103_b>> bHg;
    private transient List<N08103_b> bHh;
    private transient boolean bHi = false;
    private transient int bHj = -1;
    private transient C02554_Xl bHk;
    private transient C02554_Xl bHl;
    private transient String bHm = "";
    private transient String bHn = "";
    private transient String bHo = "";
    private transient C04083_ait skyblockAddons;
    private transient boolean bHp = false;
    private transient C02554_Xl bHq;
    private final transient List<C03067_aHT> bHr = new ArrayList<C03067_aHT>();
    private final transient List<C03067_aHT> bHs = new ArrayList<C03067_aHT>();
    private transient C02367_UJ bHt;
    private transient boolean bHu = false;
    private transient C04205_alI bHv;
    private final transient Object lock = new Object();
    @C02746_aBQ
    private final List<String> fairysoulsFound = new ArrayList<String>();

    public C06592_x() {
        super("Dungeon Secret Waypoints", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    private void a(String string, String string2, String string3, C02554_Xl c02554_Xl) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C04208_alL c04208_alL = this.bHv.aLI();
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (C04277_amb object2 : this.bHv.getComponents()) {
            arrayList.add(new Vector2i((int)object2.aMb(), (int)object2.aMc()));
        }
        Object object3 = this.bHv.ae(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        N08103_b n08103_b = new N08103_b(string2, string3, (int)object3[0], (int)object3[1], (int)object3[2]);
        Map<String, List<N08103_b>> map = this.bHg != null ? this.bHg : new HashMap<String, List<N08103_b>>();
        List<N08103_b> list = map.get(string);
        if (list == null) {
            list = new ArrayList<N08103_b>();
        }
        list.add(n08103_b);
        map.put(string, list);
        try {
            URI exception = this.getClass().getClassLoader().getResource(bHd).toURI();
            File file = new File(exception);
            try (BufferedWriter bufferedWriter = C07072_x.v(file);){
                C05125_db.iQ.toJson(map, (Appendable)bufferedWriter);
            }
            c02374_UQ.f(C06942_ab.mp("WP Saved"));
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save auction values : " + exception.getMessage(), (Throwable)exception);
            c02374_UQ.f(C06942_ab.mp("WP Save failed"));
        }
    }

    private void aTp() {
        InputStream inputStream = C07072_x.getResourceAsStream(bHd);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bHg = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C06593_y(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the Dungeon Waypoints file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the Dungeon Waypoints file!");
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.skyblockAddons = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.ENTITY_DEATH);
        this.registerEvent(C06391_a.PICK_ITEM);
        this.registerEvent(C06391_a.CHAT_SENT);
        this.registerEvent(C06391_a.CLICK_MOUSE);
    }

    public void iL(String string) {
        Object object;
        List<C04207_alK> list;
        Object object222;
        C04246_alx c04246_alx = C04083_ait.bhE.aJB().orElse(null);
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c04246_alx == null || c02374_UQ == null) {
            LOGGER.warn("Tried saving a dungeon room when dungeon room is null");
            return;
        }
        if (c04246_alx.aKW() == null || c04246_alx.aKW().aLl() == null) {
            LOGGER.warn("Tried saving a dungeon room when dungeonPlayer or lastRoom is null");
            return;
        }
        C04205_alI c04205_alI = c04246_alx.aKW().aLl();
        HashMap<C02554_Xl, Integer> hashMap = this.i(c04205_alI);
        ArrayList<Long> arrayList = new ArrayList<Long>();
        ArrayList<Vector2i> arrayList2 = new ArrayList<Vector2i>();
        for (Object object222 : this.bHv.getComponents()) {
            arrayList2.add(new Vector2i((int)object222.aMb(), (int)object222.aMc()));
        }
        if (arrayList2.isEmpty()) {
            c02374_UQ.f(C06942_ab.mp("Error saving room"));
            return;
        }
        Vector2i vector2i = C04163_akT.a(C04207_alK.NORTH_WEST, c04205_alI.getComponents());
        object222 = C04207_alK.NORTH_WEST;
        C04208_alL c04208_alL = this.bHv.aLI();
        if (c04208_alL.equals((Object)C04208_alL.L_SHAPE) || !c04208_alL.equals((Object)C04208_alL.ONE_BY_ONE) && !c04208_alL.equals((Object)C04208_alL.TWO_BY_TWO)) {
            list = C04163_akT.a(c04208_alL, arrayList2);
            if (list.size() == 1) {
                vector2i = C04163_akT.a((C04207_alK)((Object)list.get(0)), c04205_alI.getComponents());
                object222 = (C04207_alK)((Object)list.get(0));
            } else if (c04208_alL.name.contains("1x")) {
                vector2i = C04163_akT.a((C04207_alK)((Object)list.get(0)), c04205_alI.getComponents());
                object222 = (C04207_alK)((Object)list.get(0));
            }
        }
        for (Map.Entry object3 : hashMap.entrySet()) {
            object = C04163_akT.b((C02554_Xl)object3.getKey(), (C04207_alK)((Object)object222), vector2i);
            arrayList.add(C04163_akT.a((short)object.getX(), (short)object.getY(), (short)object.getZ(), ((Integer)object3.getValue()).shortValue()));
        }
        Collections.sort(arrayList);
        list = (List<C04207_alK>)Longs.toArray(arrayList);
        try {
            URI exception = this.getClass().getClassLoader().getResource(btC).toURI();
            FileOutputStream fileOutputStream = new FileOutputStream(exception.getPath() + "/" + c04208_alL.name + "/" + string + ".lion", true);
            object = new ObjectOutputStream(new DeflaterOutputStream(fileOutputStream));
            ((ObjectOutputStream)object).writeObject(list);
            ((ObjectOutputStream)object).flush();
            ((ObjectOutputStream)object).close();
            File file = new File(exception.getPath() + "/" + c04208_alL.name + "/" + string + ".skeleton");
            if (file.exists() && file.delete()) {
                c02374_UQ.f(C06942_ab.mp("Saved"));
            }
        }
        catch (IOException | URISyntaxException exception) {
            exception.printStackTrace();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private void a(C02367_UJ c02367_UJ, List<N08104_c> list, double d2, C02554_Xl c02554_Xl) {
        Object object = this.lock;
        synchronized (object) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            if (this.bHv != null && this.bHh != null && !this.bHh.isEmpty() && this.bHv.aLT()) {
                Iterator<N08103_b> iterator = this.bHh.iterator();
                boolean bl = false;
                Object object2 = null;
                String string = this.bHv.aLM();
                while (iterator.hasNext()) {
                    Object object3;
                    Object object4;
                    N08103_b n08103_b = iterator.next();
                    if (list.contains((Object)N08104_c.getType(n08103_b.category.toUpperCase(Locale.ROOT)))) {
                        object4 = this.bHv.af(n08103_b.x, n08103_b.y, n08103_b.z);
                        object3 = C05125_db.minecraft.Vs().T((int)object4[0], (int)object4[1], (int)object4[2]);
                        C02046_OG c02046_OG = C05125_db.getInstance().fl();
                        int n = c02046_OG.Rv() != null && c02046_OG.Rw() != null ? 1 : 0;
                        C03067_aHT c03067_aHT = null;
                        if (n08103_b.category.equals("superboom") && this.bHq != null && this.bHq.equals(c02554_Xl) && c02374_UQ.b((C02554_Xl)object3) <= d2) {
                            object2 = this.a(n08103_b);
                            bl = false;
                            iterator.remove();
                            c03067_aHT = new C03067_aHT(string, n08103_b.secretName, n08103_b.category);
                        } else if (n08103_b.category.equals("lever") && c02374_UQ.b((C02554_Xl)object3) <= d2) {
                            object2 = this.a(n08103_b);
                            bl = false;
                            iterator.remove();
                        } else if (c02554_Xl != null && object3.getX() == c02554_Xl.getX() && object3.getY() == c02554_Xl.getY() && object3.getZ() == c02554_Xl.getZ() && !n08103_b.category.equals("lever")) {
                            object2 = this.a(n08103_b);
                            bl = true;
                            iterator.remove();
                            c03067_aHT = new C03067_aHT(string, n08103_b.secretName, n08103_b.category);
                        } else if (c02367_UJ != null) {
                            object2 = this.a(n08103_b);
                            if (n08103_b.secretType == N08104_c.BAT) {
                                List<N08103_b> list2 = this.aTu();
                                if (list2.size() == 2) {
                                    void object5;
                                    N08103_b n08103_b2 = list2.get(0);
                                    if (list2.get(0) == n08103_b) {
                                        N08103_b n08103_b3 = list2.get(1);
                                    }
                                    int[] nArray = this.bHv.af(object5.x, object5.y, object5.z);
                                    C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T(nArray[0], nArray[1], nArray[2]);
                                    if (c02374_UQ.b((C02554_Xl)object3) > c02374_UQ.b(c02554_Xl2)) {
                                        object2 = this.a((N08103_b)object5);
                                        c03067_aHT = new C03067_aHT(string, object5.secretName, object5.category);
                                    } else {
                                        iterator.remove();
                                        c03067_aHT = new C03067_aHT(string, n08103_b.secretName, n08103_b.category);
                                    }
                                }
                            } else {
                                if (c02374_UQ.a((C02554_Xl)object3) > d2) continue;
                                iterator.remove();
                                c03067_aHT = new C03067_aHT(string, n08103_b.secretName, n08103_b.category);
                            }
                            bl = true;
                        }
                        if (c03067_aHT != null) {
                            this.bHs.add(c03067_aHT);
                            if (n != 0) {
                                c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("dungeon-secret-guide", C05125_db.iR.toJson(c03067_aHT)));
                            }
                        }
                    }
                    if (!bl) continue;
                    object4 = this.bHh.iterator();
                    while (object4.hasNext()) {
                        object3 = (N08103_b)object4.next();
                        for (C02046_OG c02046_OG : object2) {
                            for (int n : this.a((N08103_b)object3)) {
                                if (n > c02046_OG) {
                                    return;
                                }
                                if (c02046_OG != n) continue;
                                object4.remove();
                            }
                        }
                    }
                    return;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void B(C02367_UJ c02367_UJ) {
        Object object = this.lock;
        synchronized (object) {
            if (!c02367_UJ.Xa()) {
                return;
            }
            C02444_Vh c02444_Vh = c02367_UJ.Xc();
            if (c02444_Vh != null) {
                String string = c02444_Vh.getDisplayName();
                for (String string2 : bGY) {
                    if (!string.contains(string2)) continue;
                    this.a(c02367_UJ, Collections.singletonList(N08104_c.ITEM), 36.0, null);
                }
            }
        }
    }

    private void Q(C02367_UJ c02367_UJ) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (c02367_UJ.WY()) {
            if (this.bHt == c02367_UJ) {
                return;
            }
            this.bHt = c02367_UJ;
            double d2 = c02374_UQ.f(c02367_UJ);
            if (d2 <= 150.0) {
                this.a(c02367_UJ, Collections.singletonList(N08104_c.BAT), 50.0, null);
            }
        }
    }

    private void b(C05169_eS c05169_eS) {
        C02566_Xx c02566_Xx;
        int n = c05169_eS.kI();
        if ((n == 0 || n == 1) && (c02566_Xx = C05125_db.minecraft.UV()) != null && c02566_Xx.ajW() != null) {
            this.h(c02566_Xx.ajX());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Object object = this.lock;
        synchronized (object) {
            Object object2;
            Object object3;
            if (!this.isEnabled()) {
                return;
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            if (event instanceof C05206_fC) {
                object3 = C05125_db.minecraft.UV();
                this.bHl = object3 != null && object3.ajV() == C02566_Xx.N03457_a.BLOCK && object3.kx() != null ? object3.kx() : null;
            }
            if (event instanceof C05166_eP && C04617_asx.isInDungeon()) {
                Object object4;
                if (this.bHv == null) {
                    return;
                }
                object3 = this.bHv.aLM();
                String object5 = ((C05166_eP)event).kH();
                if (this.bHj != -1) {
                    if (object5.equals("cancel")) {
                        this.bHj = -1;
                        return;
                    }
                    switch (this.bHj) {
                        case 0: {
                            if (object5.equals("roomname")) {
                                if (object3 == null) {
                                    c02374_UQ.f(C06942_ab.mp("Room name not found"));
                                    this.bHj = -1;
                                    return;
                                }
                                this.bHo = object3;
                            } else {
                                this.bHo = object5;
                            }
                            this.gp(1);
                            break;
                        }
                        case 1: {
                            this.bHm = object5;
                            this.gp(2);
                            break;
                        }
                        case 2: {
                            this.bHn = object5;
                            this.gp(3);
                        }
                    }
                }
                if (((Matcher)(object2 = Pattern.compile("\\/save (?<roomName>([a-zA-Z0-9- ]+))").matcher(object5))).matches()) {
                    object4 = ((Matcher)object2).group("roomName");
                    this.iL((String)object4);
                }
                if (Pattern.compile("\\/room").matcher(object5).matches()) {
                    if (object3 != null) {
                        c02374_UQ.f(C06942_ab.mp("Room name: " + (String)object3));
                    } else {
                        c02374_UQ.f(C06942_ab.mp("Not found"));
                    }
                }
                if (((Matcher)(object2 = Pattern.compile("\\/saveWaypoint (?<roomName>([a-zA-Z0-9- ]+)) (?<secretName>([a-zA-Z0-9- ]+)) (?<secretType>([a-zA-Z0-9- ]+))").matcher(object5))).matches()) {
                    object4 = C05125_db.minecraft.Vs().T((int)c02374_UQ.lO(), (int)c02374_UQ.lP() - 1, (int)c02374_UQ.lQ());
                    this.a(((Matcher)object2).group("roomName"), ((Matcher)object2).group("secretName"), ((Matcher)object2).group("secretType"), (C02554_Xl)object4);
                }
                if (Pattern.compile("\\/dwpreload").matcher(object5).matches()) {
                    this.aTp();
                    this.aTr();
                    C05125_db.jp.b(C04083_ait.bhE.bsX::aKg);
                    C04083_ait.bhE.bsX.aKi().aKk();
                    C04083_ait.bhE.aJB().ifPresent(C04246_alx::aLg);
                }
            }
            if (event instanceof C05250_fu) {
                this.B(((C05250_fu)event).kw());
            }
            if (event instanceof C05174_eX) {
                this.Q(((C05174_eX)event).kw());
            }
            if (event instanceof C05169_eS) {
                this.b((C05169_eS)event);
            }
            if (event instanceof C05223_fT) {
                if (!C04157_akN.btz && (object3 = (C04246_alx)C04083_ait.bhE.aJB().orElse(null)) != null && ((C04246_alx)object3).aKW() != null) {
                    object2 = ((C04246_alx)object3).aKW().aLl();
                    if (this.bHv != object2) {
                        this.aTr();
                        this.bHv = object2;
                        this.bHu = object2 != null;
                    } else if (object2 != null && ((C04205_alI)object2).aLM() != null && this.bHh == null && !((C04205_alI)object2).aLB().is0Secrets() && this.bHu) {
                        this.bHu = false;
                        this.aTt();
                    }
                }
                if (++bHf == 20) {
                    bHf = 0;
                    object3 = c02374_UQ.kA();
                    if (object3 == null) {
                        return;
                    }
                    if (this.bHp) {
                        for (C02367_UJ c02367_UJ : object3.e(this.bHq.getX() - 4, this.bHq.getY() - 4, this.bHq.getZ() - 4, this.bHq.getX() + 4, this.bHq.getY() + 4, this.bHq.getZ() + 4)) {
                            if (c02367_UJ.XB() == -1) continue;
                            this.a(null, Collections.singletonList(N08104_c.SUPERBOOM), 100.0, this.bHq);
                            break;
                        }
                        this.bHp = false;
                    }
                    if (!this.bHi) {
                        this.aTp();
                        this.bHi = true;
                    }
                }
            }
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.dungeonSecretDisplay.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.dungeonSecretDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dungeon Secrets Display", new Object[0]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void h(UUID uUID, String string) {
        if (this.skyblockAddons.dungeonSecretPartySupport.isFalse()) {
            return;
        }
        C03067_aHT c03067_aHT = (C03067_aHT)C05125_db.iR.fromJson(string, C03067_aHT.class);
        boolean bl = uUID.equals(Launch.BADLION_UUID);
        if (bl) {
            C02555_Xm c02555_Xm = C06942_ab.mr("\u00a73" + C01883_LC.b("You collected the {0} secret! Other players in your party have been informed.", "\u00a7b" + c03067_aHT.byZ() + "\u00a73"));
            C02555_Xm c02555_Xm2 = C06942_ab.a(C06942_ab.a("[Parties] ", C02489_WZ.BLUE, 2), c02555_Xm);
            C05125_db.minecraft.UQ().f(c02555_Xm2);
            return;
        }
        C03068_aHU c03068_aHU = C05125_db.getInstance().fl().Rv();
        if (c03068_aHU == null) {
            return;
        }
        C03071_aHX c03071_aHX = c03068_aHU.O(uUID);
        if (c03071_aHX == null) {
            return;
        }
        if (c03067_aHT.byY().equalsIgnoreCase(this.bHv.aLM())) {
            Object object = this.lock;
            synchronized (object) {
                N08103_b stringArray = null;
                for (N08103_b object32 : this.bHh) {
                    if (!object32.secretName.equals(c03067_aHT.byZ()) || !object32.category.equals(c03067_aHT.mq())) continue;
                    stringArray = object32;
                    break;
                }
                if (stringArray == null) {
                    return;
                }
                Object object4 = null;
                if (stringArray.secretName.contains(" - ")) {
                    String[] stringArray2 = stringArray.secretName.split(" - ");
                    for (N08103_b n08103_b : this.bHh) {
                        if (!n08103_b.secretName.startsWith(stringArray2[0]) || !n08103_b.secretName.endsWith("Entrance")) continue;
                        object4 = n08103_b;
                        break;
                    }
                }
                this.bHh.remove(stringArray);
                if (object4 != null) {
                    this.bHh.remove(object4);
                }
                String string2 = (Object)((Object)C02489_WZ.BLUE) + "\u00a7l[Parties] \u00a73" + C01883_LC.b("{0} has collected the {1} secret! It has now been hidden from your mod.", "\u00a7b" + c03071_aHX.getUsername() + "\u00a73", "\u00a7b" + c03067_aHT.byZ() + "\u00a73");
                C02555_Xm c02555_Xm = C06942_ab.mp(string2);
                C02564_Xv c02564_Xv = c02555_Xm.ajx();
                c02564_Xv.f(C02489_WZ.DARK_AQUA);
                c02555_Xm.c(c02564_Xv);
                C05125_db.minecraft.UQ().f(c02555_Xm);
            }
            return;
        }
        this.bHr.add(c03067_aHT);
        String string2 = (Object)((Object)C02489_WZ.BLUE) + "\u00a7l[Parties] \u00a73" + C01883_LC.b("{0} has collected the {1} secret in the {2} room! It will be hidden when you get there.", "\u00a7b" + c03071_aHX.getUsername() + "\u00a73", "\u00a7b" + c03067_aHT.byZ() + "\u00a73", "\u00a7b" + c03067_aHT.byY() + "\u00a73");
        C02555_Xm c02555_Xm = C06942_ab.mp(string2);
        C02564_Xv c02564_Xv = c02555_Xm.ajx();
        c02564_Xv.f(C02489_WZ.DARK_AQUA);
        c02555_Xm.c(c02564_Xv);
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    private int[] a(N08103_b n08103_b) {
        int[] nArray;
        String string = n08103_b.secretName;
        if (string.charAt(1) == '/') {
            if (string.charAt(3) == '/') {
                nArray = new int[3];
                nArray[2] = Character.getNumericValue(string.charAt(4));
            } else {
                nArray = new int[2];
            }
            nArray[1] = Character.getNumericValue(string.charAt(2));
        } else {
            nArray = new int[]{Character.getNumericValue(string.charAt(0))};
        }
        return nArray;
    }

    public void gp(int n) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        switch (n) {
            case 0: {
                if (this.bHl == null) {
                    c02374_UQ.f(C06942_ab.mp("Not looking at block"));
                    return;
                }
                this.bHk = this.bHl;
                c02374_UQ.f(C06942_ab.mp("Please provide room name"));
                break;
            }
            case 1: {
                c02374_UQ.f(C06942_ab.mp("Please provide waypoint name"));
                break;
            }
            case 2: {
                c02374_UQ.f(C06942_ab.mp("Please provide waypoint type"));
                break;
            }
            case 3: {
                this.a(this.bHo, this.bHm, this.bHn, this.bHk);
            }
        }
        this.bHj = n == 3 ? -1 : n;
    }

    public void aTq() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (this.isEnabled() && this.bHh != null) {
            this.a(c02374_UQ, Arrays.asList((Object[])N08104_c.values().clone()), 16.0, null);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void aTr() {
        Object object = this.lock;
        synchronized (object) {
            this.bHh = null;
            this.skyblockAddons.aCy().reset();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aTs() {
        Object object = this.lock;
        synchronized (object) {
            this.bHr.clear();
            this.bHs.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aTt() {
        Object object = this.lock;
        synchronized (object) {
            if (this.bHv != null && this.bHv.aLM() != null && this.bHg != null) {
                String string = this.bHv.aLM();
                ArrayList<N08103_b> arrayList = new ArrayList<N08103_b>();
                List<N08103_b> list = this.bHg.get(string);
                if (list != null) {
                    arrayList.addAll(list);
                }
                if (!arrayList.isEmpty()) {
                    this.bHh = arrayList;
                    if ((this.bHs.isEmpty() || this.bHr.isEmpty()) && this.skyblockAddons.dungeonSecretPartySupport.isTrue()) {
                        Object object2;
                        Object object32;
                        ArrayList<N08103_b> arrayList2 = new ArrayList<N08103_b>();
                        for (N08103_b object4 : this.bHh) {
                            object32 = new ArrayList<C03067_aHT>();
                            object32.addAll(this.bHr);
                            object32.addAll(this.bHs);
                            object2 = object32.iterator();
                            while (object2.hasNext()) {
                                C03067_aHT c03067_aHT = (C03067_aHT)object2.next();
                                if (!Objects.equals(string, c03067_aHT.byY()) || !object4.secretName.equals(c03067_aHT.byZ()) || !object4.category.equals(c03067_aHT.mq())) continue;
                                arrayList2.add(object4);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object object32 : arrayList2) {
                            if (!((N08103_b)object32).secretName.contains(" - ")) continue;
                            object2 = ((N08103_b)object32).secretName.split(" - ");
                            for (N08103_b n08103_b : this.bHh) {
                                if (!n08103_b.secretName.startsWith(object2[0]) || !n08103_b.secretName.endsWith("Entrance")) continue;
                                arrayList3.add(n08103_b);
                            }
                        }
                        arrayList2.addAll(arrayList3);
                        if (arrayList2.size() > 0) {
                            this.bHh.removeAll(arrayList2);
                            String string2 = (Object)((Object)C02489_WZ.BLUE) + "\u00a7l[Parties] \u00a73" + C01883_LC.b("{0} secrets have already been collected in this room.", "\u00a7b" + arrayList2.size() + "\u00a73");
                            object32 = C06942_ab.mp(string2);
                            object2 = ((C02555_Xm)object32).ajx();
                            object2.f(C02489_WZ.DARK_AQUA);
                            ((C02555_Xm)object32).c((C02564_Xv)object2);
                            C05125_db.minecraft.UQ().f((C02555_Xm)object32);
                        }
                    }
                }
            }
        }
    }

    private boolean U(C02444_Vh c02444_Vh) {
        C02426_VP c02426_VP;
        C02425_VO c02425_VO;
        C02425_VO c02425_VO2;
        if (c02444_Vh != null && c02444_Vh.aaN() && (c02425_VO2 = c02444_Vh.aaO().en("SkullOwner")) != null && (c02425_VO = c02425_VO2.en("Properties")) != null && (c02426_VP = c02425_VO.n("textures", 10)) != null && c02426_VP.adB() > 0) {
            for (int i = 0; i < c02426_VP.adB(); ++i) {
                String string = c02426_VP.cY(i).getString("Value");
                if (string == null || !string.equals("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjk2OTIzYWQyNDczMTAwMDdmNmFlNWQzMjZkODQ3YWQ1Mzg2NGNmMTZjMzU2NWExODFkYzhlNmIyMGJlMjM4NyJ9fX0=")) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void h(Vector3dc vector3dc) {
        Object object = this.lock;
        synchronized (object) {
            if (this.isEnabled()) {
                if (this.bHv == null || this.bHv.aLM() == null || vector3dc == null) {
                    return;
                }
                String string = this.bHv.aLM();
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                if (c02599_Yd == null) {
                    return;
                }
                List<C02367_UJ> list = c02599_Yd.e(vector3dc.x() - 1.0, vector3dc.y() - 3.0, vector3dc.z() - 1.0, vector3dc.x() + 1.0, vector3dc.y() + 3.0, vector3dc.z() + 1.0);
                for (C02367_UJ c02367_UJ : list) {
                    if (!c02367_UJ.WP() || !this.U(c02367_UJ.XF())) continue;
                    if (this.fairysoulsFound.contains(string)) {
                        this.a(c02367_UJ, Collections.singletonList(N08104_c.FAIRYSOUL), 36.0, null);
                        return;
                    }
                    this.fairysoulsFound.add(string);
                    C05125_db.getInstance().getModProfileManager().aof();
                    return;
                }
            }
        }
    }

    private HashMap<C02554_Xl, Integer> i(C04205_alI c04205_alI) {
        HashMap<C02554_Xl, Integer> hashMap = new HashMap<C02554_Xl, Integer>();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return hashMap;
        }
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (C04277_amb c04277_amb : c04205_alI.getComponents()) {
            arrayList.add(new Vector2i((int)c04277_amb.aMb(), (int)c04277_amb.aMc()));
        }
        if (!arrayList.isEmpty()) {
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                Vector2i vector2i;
                Vector2i vector2i2 = vector2i = (Vector2i)iterator.next();
                int n = C04163_akT.a(c02599_Yd, vector2i2.x, vector2i2.y);
                int n2 = C04163_akT.b(c02599_Yd, vector2i2.x, vector2i2.y);
                C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(vector2i2.x, n, vector2i2.y);
                C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T(vector2i2.x + 32, n2, vector2i2.y + 32);
                List<C02554_Xl> list = C05125_db.minecraft.Vs().c(c02554_Xl, c02554_Xl2);
                for (C02554_Xl c02554_Xl3 : list) {
                    C02540_XX c02540_XX;
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl3);
                    if (c02541_XY == null || (c02540_XX = c02541_XY.alX()) == null || c02540_XX.akL() || !C04163_akT.btO.contains(C04163_akT.c(c02541_XY, c02554_Xl3))) continue;
                    hashMap.put(c02554_Xl3, C04163_akT.c(c02541_XY, c02554_Xl3));
                }
            }
        }
        return hashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void C(C02554_Xl c02554_Xl) {
        Object object = this.lock;
        synchronized (object) {
            if (this.isEnabled()) {
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                if (c02599_Yd == null || c02374_UQ == null) {
                    return;
                }
                if (c02554_Xl == null || c02599_Yd.k(c02554_Xl) == null || this.bHv == null) {
                    return;
                }
                C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(0);
                if (!c02444_Vh.isEmpty() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).startsWith("Haunt")) {
                    return;
                }
                C02540_XX c02540_XX = c02599_Yd.k(c02554_Xl).alX();
                if (c02540_XX.akE().a(bHb)) {
                    this.a(null, Collections.singletonList(N08104_c.LEVER), 25.0, c02554_Xl);
                } else if ((c02540_XX.akE().a(bGZ) || c02540_XX.akE().a(bHa) || c02540_XX.aae()) && this.bHv.aLM() != null && this.bHh != null && !this.bHh.isEmpty()) {
                    this.a(null, Arrays.asList(N08104_c.CHEST, N08104_c.WITHER, N08104_c.FAIRYSOUL), 0.0, c02554_Xl);
                } else {
                    this.bHp = true;
                    this.bHq = c02554_Xl;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render() {
        Object object = this.lock;
        synchronized (object) {
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (c02599_Yd == null || this.bHh == null || this.bHv == null || this.bHv.aLQ() == null) {
                return;
            }
            C05125_db.iW.aet();
            C05125_db.iW.aeo();
            C05125_db.iW.dM(false);
            if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
                C05125_db.iW.adY();
            }
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
            C05125_db.iW.b((Vector3dc)vector3d.negate());
            C02496_Wg c02496_Wg = C05125_db.ja;
            boolean bl = this.skyblockAddons.customDungeonWaypointColors.getValue();
            for (N08103_b n08103_b : this.bHh) {
                if (n08103_b.secretType == null) {
                    n08103_b.secretType = N08104_c.valueOf(n08103_b.category.toUpperCase(Locale.ROOT));
                }
                if (n08103_b.secretType != N08104_c.FAIRYSOUL && this.bHv.aLK() == this.bHv.aLJ()) continue;
                int[] nArray = this.bHv.af(n08103_b.x, n08103_b.y, n08103_b.z);
                C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(nArray[0], nArray[1], nArray[2]);
                C04613_ast c04613_ast = this.a(n08103_b.secretType, c02554_Xl);
                if (c04613_ast == null) {
                    return;
                }
                N08104_c n08104_c = n08103_b.secretType;
                if (n08103_b.category.equals("fairysoul") && (this.skyblockAddons.dungeonSecretDisplayFairysouls.isFalse() || this.skyblockAddons.dungeonSecretDisplayHideClaimedFairysouls.isTrue() && this.fairysoulsFound.contains(this.bHv.aLM()))) continue;
                C02797_aCO c02797_aCO = new C02797_aCO();
                if (bl) {
                    int n = this.a(n08103_b)[0];
                    boolean bl2 = false;
                    for (N08105_d n08105_d : this.skyblockAddons.customDungeonWaypointColorList) {
                        if (!n08105_d.isEnabled() || n08105_d.secretNumber != n) continue;
                        c02797_aCO = n08105_d.color;
                        bl2 = true;
                        break;
                    }
                    if (!bl2) {
                        c02797_aCO.setColor(n08103_b.secretType.color);
                    }
                } else {
                    c02797_aCO.setColor(n08103_b.secretType.color);
                }
                if (c02554_Xl == null || this.skyblockAddons.dungeonSecretWaypointsHideEntrance.getValue().booleanValue() && n08103_b.secretType == N08104_c.ENTRANCE || this.skyblockAddons.dungeonSecretWaypointsHideLever.getValue().booleanValue() && n08103_b.secretType == N08104_c.LEVER || this.skyblockAddons.dungeonSecretWaypointsHideSuperboom.getValue().booleanValue() && n08103_b.secretType == N08104_c.SUPERBOOM) continue;
                if (n08103_b.category != null && this.skyblockAddons.dungeonSecretDisplayBeam.getValue().booleanValue()) {
                    if (!this.skyblockAddons.dungeonSecretWaypointsBeacon.getValue().booleanValue()) {
                        this.a(c02496_Wg, c02554_Xl, n08104_c, c02797_aCO);
                    }
                    this.a(c02496_Wg, c04613_ast, c02797_aCO);
                }
                if (!this.skyblockAddons.dungeonSecretDisplayName.getValue().booleanValue()) continue;
                this.a(n08103_b, c02554_Xl);
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeb();
            C05125_db.iW.adU();
            C05125_db.iW.aen();
            C05125_db.iW.dM(true);
            C05125_db.iW.adZ();
            C05125_db.iW.aeu();
        }
    }

    private void a(N08103_b n08103_b, C02554_Xl c02554_Xl) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = c02554_Xl.getX();
        double d3 = c02554_Xl.getY();
        double d4 = c02554_Xl.getZ();
        double d5 = (double)c02554_Xl.getX() - c02460_Vx.act();
        double d6 = (double)c02554_Xl.getY() - c02460_Vx.acu();
        double d7 = (double)c02554_Xl.getZ() - c02460_Vx.acv();
        double d8 = Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
        String string = n08103_b.secretName + " [" + (int)d8 + "m]";
        double d9 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
        if (d8 > d9) {
            d8 = d9;
        }
        float f2 = ((float)d8 * 0.1f + 1.0f) * 0.0266f;
        int n = C05125_db.badlionFontRenderer.a(string, 10.0f, C07056_h.N08647_a.TITLE) / 2;
        float f3 = -c02460_Vx.getPlayerViewY();
        float f4 = c02460_Vx.getPlayerViewX();
        float f5 = 180.0f;
        if (C05125_db.getInstance().fr().is1_14AndUp() && C05125_db.minecraft.getGameSettings().ahg() == 2) {
            f4 -= 180.0f;
            f5 = 0.0f;
        }
        C05125_db.iW.aet();
        C05125_db.iW.s((float)d2, (float)d3 + 0.5f, (float)d4);
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        C05125_db.iW.A(f3, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f4, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(f5, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.r(f2, f2, f2);
        C05125_db.iW.dM(false);
        C05125_db.iW.adZ();
        if (d8 < d9) {
            C05125_db.iW.dM(true);
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        C02797_aCO c02797_aCO = c04083_ait.dungeonSecretTextColor;
        C02797_aCO c02797_aCO2 = c04083_ait.dungeonSecretBGColor;
        C05125_db.iW.ael();
        C05125_db.iW.L(1.0f, 3.0f);
        C05125_db.iY.f(-n - 2, -2, n + 2, 9, c02797_aCO2.brd());
        C05125_db.iW.L(1.0f, 1.0f);
        C05125_db.iY.f(-n - 1, -1, n + 1, 8, C06910_W.S(38, 0, 0, 0));
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        C05125_db.iW.L(1.0f, 7.0f);
        C05125_db.iY.f(-n - 2, -2, n + 2, 9, C06910_W.S(40, c02797_aCO2.Ay().getRed(), c02797_aCO2.Ay().getGreen(), c02797_aCO2.Ay().getBlue()));
        C05125_db.iW.L(1.0f, 5.0f);
        C05125_db.iY.f(-n - 1, -1, n + 1, 8, C06910_W.S(38, 0, 0, 0));
        C05125_db.iW.aem();
        C05125_db.iW.aen();
        C05125_db.iW.color(c02797_aCO2.Ay().getRed(), c02797_aCO2.Ay().getGreen(), c02797_aCO2.Ay().getBlue(), c02797_aCO2.Ay().getAlpha());
        C05125_db.badlionFontRenderer.a((float)(-n), -2.0f, string, 10.0f, C07056_h.N08647_a.TITLE, c02797_aCO);
        C05125_db.iW.adZ();
        C05125_db.badlionFontRenderer.a((float)(-n), -2.0f, string, 10.0f, C07056_h.N08647_a.TITLE, c02797_aCO);
        C05125_db.iW.dM(true);
        C05125_db.iW.aea();
        if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
            C05125_db.iW.adY();
        }
        C05125_db.iW.dM(true);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    private void a(C02496_Wg c02496_Wg, C02554_Xl c02554_Xl, N08104_c n08104_c, C02797_aCO c02797_aCO) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        int n = 255 - (int)Math.ceil(c02554_Xl.getY());
        double d2 = (float)C05125_db.minecraft.kA().and() + C05125_db.minecraft.US().akf();
        double d3 = C02524_XH.x(-d2 * 0.2 - (double)C02524_XH.w(-d2 * 0.1));
        double d4 = -1.0 + d3;
        double d5 = (double)n + d4;
        c02797_aCO.dL(this.skyblockAddons.dungeonSecretWaypointsOpacity.floatValue());
        C05125_db.minecraft.UN().q(bnK);
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        double d6 = 0.0;
        if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue() && n08104_c != N08104_c.LEVER) {
            d6 = c02541_XY.alX().akY() && c02541_XY.alY() != null && c02541_XY.alY().equals((Object)C06961_au.BOTTOM) ? 0.5 : c02541_XY.alX().f(c02541_XY, c02599_Yd, c02554_Xl);
        }
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.2).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.2).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.2).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.2).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.8).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.8).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.8).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.8).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.2).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.2).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.8).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.8, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.8).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.8).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.8).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) + (double)n, (double)c02554_Xl.getZ() + 0.2).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)c02554_Xl.getX() + 0.2, (double)(c02554_Xl.getY() + 1) - d6, (double)c02554_Xl.getZ() + 0.2).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.RI();
    }

    private void a(C02496_Wg c02496_Wg, C04613_ast c04613_ast, C02797_aCO c02797_aCO) {
        if (c04613_ast == null) {
            return;
        }
        if (this.skyblockAddons.dungeonSecretWaypointsOutLines.getValue().booleanValue()) {
            C05125_db.iW.ci(3.0f);
            c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        } else {
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        }
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.RI();
    }

    private void a(Set<C02554_Xl> set, List<C02554_Xl> list, C02554_Xl c02554_Xl) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        if (!set.add(c02554_Xl)) {
            return;
        }
        String string = c02599_Yd.k(c02554_Xl).alX().akZ();
        if (bHc.contains(string)) {
            list.add(c02554_Xl);
            this.a(set, list, c02554_Xl.a(RenderDirection.UP, 1));
            this.a(set, list, c02554_Xl.a(RenderDirection.DOWN, 1));
            this.a(set, list, c02554_Xl.a(RenderDirection.EAST, 1));
            this.a(set, list, c02554_Xl.a(RenderDirection.WEST, 1));
            this.a(set, list, c02554_Xl.a(RenderDirection.NORTH, 1));
            this.a(set, list, c02554_Xl.a(RenderDirection.SOUTH, 1));
        }
    }

    private List<N08103_b> aTu() {
        ArrayList<N08103_b> arrayList = new ArrayList<N08103_b>();
        if (this.bHh != null) {
            for (N08103_b n08103_b : this.bHh) {
                if (n08103_b.secretType != N08104_c.BAT || this.bHr.contains(n08103_b) || this.bHs.contains(n08103_b)) continue;
                arrayList.add(n08103_b);
            }
        }
        return arrayList;
    }

    private C04613_ast a(N08104_c n08104_c, C02554_Xl c02554_Xl) {
        Object object;
        Object object2;
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return null;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 1.0;
        double d6 = 1.0;
        double d7 = 1.0;
        if (n08104_c == N08104_c.SUPERBOOM && this.skyblockAddons.dungeonSecretDisplayHighlightWholeCrypt.isTrue()) {
            object2 = new HashSet();
            object = new ArrayList();
            try {
                this.a((Set<C02554_Xl>)object2, (List<C02554_Xl>)object, c02554_Xl);
            }
            catch (StackOverflowError stackOverflowError) {
                // empty catch block
            }
            for (C02554_Xl c02554_Xl2 : object) {
                int n = c02554_Xl2.getX() - c02554_Xl.getX();
                int n2 = c02554_Xl2.getY() - c02554_Xl.getY();
                int n3 = c02554_Xl2.getZ() - c02554_Xl.getZ();
                d2 = Math.min(d2, (double)n);
                d3 = Math.min(d3, (double)n2);
                d4 = Math.min(d4, (double)n3);
                d5 = Math.max(d5, (double)(n + 1));
                d6 = Math.max(d6, (double)(n2 + 1));
                d7 = Math.max(d7, (double)(n3 + 1));
            }
            if (d2 != 0.0 && d3 != 0.0 && d4 != 0.0 && d5 != 1.0 && d6 != 1.0 && d7 != 1.0) {
                return new C04613_ast((double)c02554_Xl.getX() + d2, (double)c02554_Xl.getY() + d3, (double)c02554_Xl.getZ() + d4, (double)c02554_Xl.getX() + d5, (double)c02554_Xl.getY() + d6, (double)c02554_Xl.getZ() + d7).W(0.002f, 0.002f, 0.002f);
            }
        }
        object2 = c02599_Yd.k(c02554_Xl);
        if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue()) {
            if (object2.alX().akY()) {
                object = object2.alY();
                if (object != null) {
                    switch (C06594_z.bHx[((Enum)object).ordinal()]) {
                        case 1: {
                            d3 = 0.5;
                            break;
                        }
                        case 2: {
                            d3 = 0.0;
                            d6 = 0.5;
                            break;
                        }
                        case 3: {
                            d3 = 0.0;
                        }
                    }
                }
            } else {
                d6 = object2.alX().f((C02541_XY)object2, c02599_Yd, c02554_Xl);
                d3 = object2.alX().c((C02541_XY)object2, c02599_Yd, c02554_Xl);
            }
            d2 = object2.alX().b((C02541_XY)object2, c02599_Yd, c02554_Xl);
            d5 = object2.alX().e((C02541_XY)object2, c02599_Yd, c02554_Xl);
            d4 = object2.alX().d((C02541_XY)object2, c02599_Yd, c02554_Xl);
            d7 = object2.alX().g((C02541_XY)object2, c02599_Yd, c02554_Xl);
        }
        return new C04613_ast((double)c02554_Xl.getX() + d2, (double)c02554_Xl.getY() + d3, (double)c02554_Xl.getZ() + d4, (double)c02554_Xl.getX() + d5, (double)c02554_Xl.getY() + d6, (double)c02554_Xl.getZ() + d7).W(0.002f, 0.002f, 0.002f);
    }

    public void aTv() {
        this.aTq();
    }

    @C02744_aBO
    private static class N08103_b {
        public String secretName;
        public String category;
        public int x;
        public int y;
        public int z;
        private transient N08104_c secretType;

        public N08103_b(String string, String string2, int n, int n2, int n3) {
            this.secretName = string;
            this.category = string2;
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.secretType = null;
        }
    }

    @C02744_aBO
    public static class N08105_d
    extends C03079_aHf {
        public int secretNumber;
        public C02797_aCO color;
        public N08104_c type;

        public N08105_d(int n, N08104_c n08104_c) {
            super(null, true);
            this.secretNumber = n;
            this.type = n08104_c;
            this.color = new C02797_aCO(N08102_a.values()[this.secretNumber % 10].color);
        }

        public N08104_c aTw() {
            return this.type;
        }

        public void o(C02797_aCO c02797_aCO) {
            this.color = c02797_aCO;
        }

        public void a(N08104_c n08104_c) {
            this.type = n08104_c;
        }

        public void gq(int n) {
            this.secretNumber = n;
        }

        @Override
        public String apw() {
            return this.type == null ? C01883_LC.b("Waypoint", new Object[0]) : C01883_LC.b("Waypoint", new Object[0]) + "-" + this.secretNumber;
        }
    }

    private static enum N08102_a {
        DARK_RED(-1434451968),
        ORANGE(-1426750927),
        LIME(-1430261947),
        LIGHT_GREEN(-1431633981),
        LIGHT_BLUE(-1438460684),
        DARK_BLUE(-1438424104),
        LIGHT_PINK(-1426407724),
        PURPLE(-1433329996),
        DARK_PINK(-1427098906),
        WHITE(-1426063361);

        private final int color;

        private N08102_a(int n2) {
            this.color = n2;
        }
    }

    public static enum N08104_c {
        LEVER("lever", 1358907648),
        CHEST("chest", 1342636287),
        FAIRYSOUL("fairysoul", 1358889138),
        ITEM("item", 1342201343),
        SUPERBOOM("superboom", 0x50FF0000),
        WITHER("wither", 0x50000000),
        BAT("bat", 1352532223),
        ENTRANCE("entrance", 1357446912),
        PUZZLE("puzzle", 1342636287);

        private final String name;
        private final int color;

        private N08104_c(String string2, int n2) {
            this.name = string2;
            this.color = n2;
        }

        public int getColor() {
            return this.color;
        }

        private static N08104_c getType(String string) {
            try {
                return N08104_c.valueOf(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                LOGGER.debug(illegalArgumentException.getMessage());
                return ENTRANCE;
            }
        }
    }
}

