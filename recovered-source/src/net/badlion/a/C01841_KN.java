/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.Library;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.FloatBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01842_KO;
import net.badlion.a.C01843_KP;
import net.badlion.a.C01844_KQ;
import net.badlion.a.C01845_KR;
import net.badlion.a.C01847_KT;
import net.badlion.a.C01848_KU;
import net.badlion.a.C01945_ML;
import net.badlion.a.C01947_MN;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01951_MR;
import net.badlion.a.C01953_MT;
import net.badlion.a.C01954_MU;
import net.badlion.a.C01956_MW;
import net.badlion.a.C01957_MX;
import net.badlion.a.C01959_MZ;
import net.badlion.a.C02013_Na;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05129_df;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01841_KN {
    private static final List<Library> aqa = new ArrayList<Library>();
    private static final Logger LOGGER = LogManager.getLogger(C01841_KN.class);
    public static final C01959_MZ aqb = new C01959_MZ(null, 0, 0, 0, 0, 0, 0, 0.0f, false);
    public static final Random aqc = new SecureRandom();
    private final AtomicReference<Map<String, List<N02635_a>>> aqd;
    public final AtomicReference<C01949_MP> aqe;
    private final Executor Qz;
    private final int[] aqf;
    private int amN;
    private C06925_aK aqg;
    private int aqh;
    public final Map<Integer, C02013_Na> aqi = new HashMap<Integer, C02013_Na>();
    private final List<Integer> aqj = new ArrayList<Integer>();
    private final List<Integer> aqk = new ArrayList<Integer>();
    public boolean aql = false;
    private boolean aqm = false;
    private final Map<C01953_MT, C01949_MP> aqn = new EnumMap<C01953_MT, C01949_MP>(C01953_MT.class);
    private C01951_MR aqo = new C01951_MR(null);
    private int aqp;
    private C06925_aK aqq;
    private int aqr;
    public final Map<Integer, C01954_MU> aqs = new HashMap<Integer, C01954_MU>();
    private final List<Integer> aqt = new ArrayList<Integer>();
    private final List<Integer> aqu = new ArrayList<Integer>();
    public boolean aqv = false;
    private final Map<Class<? extends C06223_yM>, Map<Integer, C01957_MX>> aqw = new IdentityHashMap<Class<? extends C06223_yM>, Map<Integer, C01957_MX>>();
    private boolean aqx;
    private C02055_OP dS;
    private int amQ;
    private int aqy;
    private boolean loaded;
    public boolean rendering3D = false;

    public C01841_KN() {
        this.aqd = new AtomicReference(new HashMap());
        this.aqe = new AtomicReference<Object>(null);
        this.Qz = C02777_aBv.newSingleThreadExecutor(new C01842_KO(this));
        this.aqx = C05125_db.iW.aeD();
        this.aqf = new int[16];
        for (int i = 0; i < 16; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            this.aqf[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
        }
        Library library = C01841_KN.Ly();
        if (library == null) {
            LOGGER.warn("Failed to load FreeType, disabling new fonts");
            return;
        }
        this.loaded = true;
        C05129_df.gf().lb = library;
        aqa.add(library);
        this.aqh = 0;
        this.aqr = 0;
        this.aqg = new C06925_aK();
        this.aqg.flip();
        this.aqq = new C06925_aK();
        this.aqq.flip();
        if (this.aqx) {
            this.dS = new C02055_OP("blc/shaders/a/ptcv.glsl", "blc/shaders/a/ptcf.glsl", true, false);
            if (this.dS.getProgram() == 0) {
                return;
            }
            GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
            GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"texCoord");
            GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)2, (CharSequence)"color");
            this.dS.RF();
            if (this.dS.getProgram() == -1) {
                this.aqx = false;
            }
        }
        this.amN = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        if (this.aqx) {
            this.aqy = GL30.glGenVertexArrays();
            GL30.glBindVertexArray((int)this.aqy);
        }
        this.aqp = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.aqp);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqq.bBA(), (int)35048);
        if (this.aqx) {
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)36, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)36, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)36, (long)20L);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            this.dS.enable();
            this.amQ = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"projectionMatrix");
            this.dS.disable();
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        Runtime.getRuntime().addShutdownHook(new C01843_KP(this));
    }

    public void Lo() {
        C01953_MT[] c01953_MTArray = C01953_MT.values();
        CountDownLatch countDownLatch = new CountDownLatch(c01953_MTArray.length);
        Object object = new Object();
        for (C01953_MT c01953_MT : c01953_MTArray) {
            C05125_db.jp.l(new C01844_KQ(this, c01953_MT, object, countDownLatch));
        }
        try {
            if (!countDownLatch.await(5L, TimeUnit.MINUTES)) {
                LOGGER.error("Fonts did not load within 5 minutes");
            }
        }
        catch (InterruptedException interruptedException) {
            LOGGER.error("Could not load fonts as the thread got interrupted");
            Thread.currentThread().interrupt();
        }
    }

    public void s(List<N02635_a> list) {
        if (list == null) {
            C01949_MP c01949_MP = this.aqe.getAndSet(null);
            this.clearCache();
            if (c01949_MP != null) {
                c01949_MP.release();
            }
            return;
        }
        this.Qz.execute(new C01845_KR(this, list));
    }

    private void Lp() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Iterator iterator;
        Object object5;
        List<File> list;
        Object object6;
        if (SystemUtils.IS_OS_WINDOWS) {
            object6 = new File("C:\\Windows\\Fonts").listFiles(new C01847_KT(this));
            list = object6 == null ? null : Arrays.asList(object6);
        } else {
            boolean bl = SystemUtils.IS_OS_MAC_OSX;
            try {
                object5 = new ProcessBuilder("fc-list", ":", "file");
                ((ProcessBuilder)object5).environment();
                iterator = ((ProcessBuilder)object5).start();
                BufferedReader entry2 = new BufferedReader(new InputStreamReader(((Process)((Object)iterator)).getInputStream()));
                object4 = null;
                try {
                    list = new LinkedList<File>();
                    while ((object3 = entry2.readLine()) != null) {
                        object2 = ((String)object3).substring(0, ((String)object3).length() - 2);
                        if (!((String)object2).toLowerCase(Locale.ROOT).endsWith(".ttf") || bl && ((String)object2).startsWith("/opt/X11/") || !((File)(object = new File((String)object2))).exists()) continue;
                        list.add((File)object);
                    }
                }
                catch (Throwable throwable) {
                    object4 = throwable;
                    throw throwable;
                }
                finally {
                    if (entry2 != null) {
                        if (object4 != null) {
                            try {
                                entry2.close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object4).addSuppressed(throwable);
                            }
                        } else {
                            entry2.close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.warn("[CustomFontManager] Failed to load font list on MAC/Linux : " + exception.getMessage(), (Throwable)exception);
                list = null;
            }
        }
        object6 = new TreeMap(new C01848_KU(this));
        object6.put("Default", null);
        if (list == null) {
            LOGGER.warn("[CustomFontManager] No system font files found");
        } else {
            object5 = C01841_KN.Lz();
            for (File file : list) {
                object4 = ((Library)object5).newFace(file.getAbsolutePath(), 0);
                if (object4 == null) continue;
                object3 = ((Face)object4).getFamilyName();
                object2 = (List)object6.get(object3);
                if (object2 == null) {
                    object2 = new ArrayList<N02635_a>();
                    object6.put(object3, object2);
                }
                object2.add(new N02635_a(file, (Face)object4, null));
                ((Face)object4).delete();
            }
            iterator = object6.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                object4 = (List)entry.getValue();
                if (object4 == null) continue;
                object3 = null;
                object2 = null;
                object = null;
                N02635_a n02635_a = null;
                Iterator iterator2 = object4.iterator();
                while (iterator2.hasNext()) {
                    N02635_a n02635_a2 = (N02635_a)iterator2.next();
                    if (object3 == null && !n02635_a2.aqF && !n02635_a2.aqG) {
                        object3 = n02635_a2;
                    }
                    if (object2 == null && n02635_a2.aqF && !n02635_a2.aqG) {
                        object2 = n02635_a2;
                    }
                    if (object == null && !n02635_a2.aqF && n02635_a2.aqG) {
                        object = n02635_a2;
                    }
                    if (n02635_a != null || !n02635_a2.aqF || !n02635_a2.aqG) continue;
                    n02635_a = n02635_a2;
                }
                if (object3 == null) {
                    iterator.remove();
                    continue;
                }
                object4.clear();
                object4.add(object3);
                object4.add(object2);
                object4.add(object);
                object4.add(n02635_a);
            }
            LOGGER.warn("[CustomFontManager] Found " + object6.size() + " system font files");
        }
        this.aqd.set((Map<String, List<N02635_a>>)object6);
    }

    public boolean Lq() {
        return this.aqe.get() != null;
    }

    @C02746_aBQ
    public int drawMCString(float f2, float f3, String string, int n) {
        if (this.aqm) {
            return -1;
        }
        if ((n & 0xFC000000) == 0) {
            n |= 0xFF000000;
        }
        C06910_W.v(n, true);
        return (int)this.a(f2 - 1.0f, f3 - 2.0f, string, 9.0f / (float)C01947_MN.ayR, n, (float)(n >> 24 & 0xFF) / 255.0f);
    }

    public float a(float f2, float f3, String string, int n) {
        if (this.aqm) {
            return -1.0f;
        }
        if ((n & 0xFC000000) == 0) {
            n |= 0xFF000000;
        }
        C06910_W.v(n, true);
        return this.a(f2 - 1.0f, f3 - 2.0f, string, 9.0f / (float)C01947_MN.ayR, n, (float)(n >> 24 & 0xFF) / 255.0f);
    }

    private float a(float f2, float f3, String string, float f4, int n, float f5) {
        float f6;
        float f7;
        float f8;
        if (string == null) {
            return 0.0f;
        }
        C01949_MP c01949_MP = this.aqe.get();
        if (c01949_MP == null) {
            return -1.0f;
        }
        C05125_db.iW.aet();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.r(f4, f4, 1.0f);
        f2 /= f4;
        f3 /= f4;
        C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
        if (n08489_a == null) {
            f8 = 1.0f;
            f7 = 1.0f;
        } else {
            f6 = n08489_a.bBz().m11();
            f8 = Math.max((float)C02524_XH.cx(f6 * 2.0f) / 2.0f, 1.0f);
            f7 = 1.0f / f8;
            C05125_db.iW.r(f7, f7, 1.0f);
            f2 *= f8;
            f3 *= f8;
        }
        f6 = f8 * (float)C01947_MN.ayR;
        f3 += c01949_MP.a(f6, C01948_MO.ASCENT);
        boolean bl = false;
        boolean bl2 = false;
        C01956_MW c01956_MW = C01956_MW.azS;
        C01956_MW c01956_MW2 = C01956_MW.azS;
        C01949_MP.N02761_a n02761_a = c01949_MP.bJ(f6);
        boolean bl3 = false;
        int n2 = 0;
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        C06439_K c06439_K = C04083_ait.bhn;
        Map<Integer, Pair<C02797_aCO, Integer>> map = null;
        boolean bl4 = false;
        if (c06439_K.boZ) {
            map = c06439_K.n(string, true);
        }
        int n3 = 0;
        int n4 = string.codePointCount(0, string.length());
        while (n3 < n4) {
            Pair<C02797_aCO, Integer> pair;
            Object object;
            int n5;
            if (c06439_K.boZ && n3 == c06439_K.bpc) {
                bl4 = false;
                C06910_W.a(c06439_K.bpa);
            }
            if ((n5 = string.codePointAt(n3)) == 167 && n3 < n4 - 1) {
                int n6 = Character.toLowerCase(string.codePointAt(n3 + 1));
                int n7 = "0123456789abcdefklmnor".indexOf(n6);
                if (n7 != -1) {
                    if (n7 < 16) {
                        if (c01956_MW != C01956_MW.azS) {
                            c01956_MW.render(-1, -1);
                            c01956_MW = C01956_MW.azS;
                        }
                        if (c01956_MW2 != C01956_MW.azS) {
                            c01956_MW2.render(-1, -1);
                            c01956_MW2 = C01956_MW.azS;
                        }
                        int n8 = this.aqf[n7];
                        object = new C06908_U(n8 >> 16, n8 >> 8 & 0xFF, n8 & 0xFF, (int)(f5 * 255.0f));
                        c06439_K.bpa = object;
                        C06910_W.a((C06908_U)object);
                        bl = false;
                        bl2 = false;
                        bl3 = false;
                        n2 = 0;
                    } else if (n7 == 16) {
                        bl3 = true;
                    } else if (n7 == 17) {
                        n2 |= 1;
                    } else if (n7 == 18) {
                        bl2 = true;
                    } else if (n7 == 19) {
                        bl = true;
                    } else if (n7 == 20) {
                        n2 |= 2;
                    } else {
                        if (c01956_MW != C01956_MW.azS) {
                            c01956_MW.render(-1, -1);
                            c01956_MW = C01956_MW.azS;
                        }
                        if (c01956_MW2 != C01956_MW.azS) {
                            c01956_MW2.render(-1, -1);
                            c01956_MW2 = C01956_MW.azS;
                        }
                        bl = false;
                        bl2 = false;
                        bl3 = false;
                        n2 = 0;
                        C06910_W.v(n, true);
                    }
                }
                n3 += Character.charCount(n5) + Character.charCount(n6);
                continue;
            }
            if (map != null && (pair = map.get(n3)) != null) {
                C02797_aCO c02797_aCO;
                c06439_K.bpb = c02797_aCO = pair.getA();
                c06439_K.bpc = pair.getB();
                if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                    bl4 = true;
                } else {
                    C06910_W.a(c02797_aCO.Ay());
                }
            }
            if (bl4) {
                C06910_W.a(new C06908_U(C06910_W.getChromaColor((int)f2, (int)f3)));
            }
            C01945_ML c01945_ML = c01949_MP.d(n5, n2, f6);
            float f9 = c01945_ML.Ps().getAdvance();
            if (bl3) {
                c01945_ML = c01949_MP.e(n5, n2, f6);
            }
            if (n5 != 32) {
                c01949_MP.a(c01945_ML);
                if (!c01945_ML.isEmpty()) {
                    C01951_MR c01951_MR = c01949_MP.Px();
                    C05125_db.iW.cw(c01951_MR.Da());
                    C05125_db.iY.b((int)(f2 + (float)c01945_ML.Ps().PW()), (int)(f3 - (float)c01945_ML.Ps().PX()), c01945_ML.Pt(), c01945_ML.Pu(), c01945_ML.Ps().PU(), c01945_ML.Ps().PV(), c01951_MR.getSize(), c01951_MR.getSize());
                    C05125_db.iW.cw(0);
                } else {
                    float f10 = 1.0f / f4 / f7;
                    C05125_db.iW.aet();
                    C05125_db.iW.s(f2, f3 - 7.0f * f10, 0.0f);
                    C05125_db.iW.r(f10, f10, 1.0f);
                    object = new char[4];
                    int n9 = 0;
                    if (bl3) {
                        object[0] = 167;
                        object[1] = 107;
                        n9 += 2;
                    }
                    n9 += Character.toChars(n5, object, n9);
                    String string2 = new String((char[])object, 0, n9);
                    this.aqm = true;
                    f9 = (float)C05125_db.minecraft.UP().c(string2, 0.0f, 0.0f, n, false) * f10;
                    this.aqm = false;
                    C05125_db.iW.aeu();
                    C05125_db.iW.aea();
                }
            }
            if (bl) {
                if (c01956_MW != C01956_MW.azS) {
                    c01956_MW.bK(f9);
                } else {
                    float f11 = n02761_a.PC();
                    float f12 = n02761_a.getUnderlineThickness();
                    if (f12 > 0.0f) {
                        f12 = Math.max(1.0f, f12);
                        float f13 = f3 - f11 - f12 * 0.5f;
                        float f14 = f13 + f12;
                        c01956_MW = new C01956_MW(f13, f14, f2, f2 + f9);
                    }
                }
            }
            if (bl2) {
                if (c01956_MW2 != C01956_MW.azS) {
                    c01956_MW2.bK(f9);
                } else {
                    float f15 = (float)n02761_a.PA() * 0.5f;
                    float f16 = n02761_a.getUnderlineThickness();
                    if (f16 > 0.0f) {
                        f16 = Math.max(1.0f, f16);
                        float f17 = f3 - f15 - f16 * 0.5f;
                        float f18 = f17 + f16;
                        c01956_MW2 = new C01956_MW(f17, f18, f2, f2 + f9);
                    }
                }
            }
            f2 += f9;
            n3 += Character.charCount(n5);
        }
        if (c01956_MW != C01956_MW.azS) {
            c01956_MW.render(-1, -1);
        }
        if (c01956_MW2 != C01956_MW.azS) {
            c01956_MW2.render(-1, -1);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
        C06910_W.aer();
        return f2 * f4 / f8;
    }

    public boolean a(MutableInt mutableInt, C02555_Xm c02555_Xm, float f2, float f3, C02797_aCO c02797_aCO, boolean bl) {
        return this.a(mutableInt, c02555_Xm, f2, f3, c02797_aCO, 9.0f / (float)C01947_MN.ayR, bl);
    }

    private boolean a(MutableInt mutableInt, C02555_Xm c02555_Xm, float f2, float f3, C02797_aCO c02797_aCO, float f4, boolean bl) {
        boolean bl2;
        C01949_MP c01949_MP = this.aqe.get();
        if (c01949_MP == null) {
            return false;
        }
        C02013_Na c02013_Na = this.aqi.get(mutableInt.getValue());
        if (mutableInt.getValue() == -1 || c02013_Na == null) {
            if (mutableInt.getValue() == -1) {
                mutableInt.setValue(C05125_db.jn.bCb());
            }
            this.aqj.add(mutableInt.getValue());
            this.aqi.put(mutableInt.getValue(), new C02013_Na(this, c01949_MP, f4, c02555_Xm, f2, f3, c02797_aCO, bl));
            this.aql = true;
            return true;
        }
        this.aqj.add(mutableInt.getValue());
        boolean bl3 = c02013_Na.a(c01949_MP, f4, c02555_Xm, f2, f3, c02797_aCO, c02013_Na.PI(), bl);
        if (bl3) {
            this.aql = true;
        }
        if (!(bl2 = this.aqk.remove(mutableInt.getValue()))) {
            this.aql = true;
        }
        return true;
    }

    public boolean Lr() {
        C01949_MP c01949_MP = this.aqe.get();
        if (c01949_MP == null) {
            return false;
        }
        if (this.aql || !this.aqk.isEmpty()) {
            this.gt();
            this.aql = false;
            this.aqk.clear();
        }
        if (this.aqj.isEmpty()) {
            return true;
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.cw(c01949_MP.Px().Da());
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32888);
        GL11.glEnableClientState((int)32886);
        GL11.glVertexPointer((int)3, (int)5126, (int)36, (long)0L);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)36, (long)12L);
        GL11.glColorPointer((int)4, (int)5126, (int)36, (long)20L);
        GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
        GL11.glDisableClientState((int)32886);
        GL11.glDisableClientState((int)32888);
        GL11.glDisableClientState((int)32884);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        C05125_db.iW.cw(0);
        for (int n : this.aqj) {
            C02013_Na c02013_Na = this.aqi.get(n);
            if (c02013_Na == null) continue;
            c02013_Na.PJ();
        }
        this.aqk.addAll(this.aqj);
        this.aqj.clear();
        return true;
    }

    private void gt() {
        this.aqg.clear();
        this.aqh = 0;
        for (int n : this.aqj) {
            C02013_Na c02013_Na = this.aqi.get(n);
            if (c02013_Na == null) continue;
            this.aqh += c02013_Na.PE() * 4;
            this.aqg.a(c02013_Na.PF(), 0, c02013_Na.PE() * 36);
            this.aqh += c02013_Na.PG() * 4;
            this.aqg.a(c02013_Na.PH(), 0, c02013_Na.PG() * 36);
        }
        this.aqg.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void clearCache() {
        this.aqi.clear();
        this.aqs.clear();
    }

    @C02746_aBQ
    public int getMCStringWidth(String string) {
        if (this.aqm) {
            return -1;
        }
        return this.c(string, 9.0f / (float)C01947_MN.ayR);
    }

    private int c(String string, float f2) {
        float f3;
        float f4;
        if (string == null) {
            return 0;
        }
        C01949_MP c01949_MP = this.aqe.get();
        if (c01949_MP == null) {
            return -1;
        }
        C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
        if (n08489_a == null) {
            f4 = 1.0f;
        } else {
            f3 = n08489_a.bBz().m11();
            f4 = Math.max((float)C02524_XH.cx(f3 * 2.0f) / 2.0f, 1.0f);
        }
        f3 = f4 * (float)C01947_MN.ayR;
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = string.codePointCount(0, string.length());
        while (n3 < n4) {
            int n5;
            int n6;
            int n7 = string.codePointAt(n3);
            if (n7 == 167 && n3 < n4 - 1 && (n6 = "0123456789abcdefklmnor".indexOf(n5 = Character.toLowerCase(string.codePointAt(n3 + 1)))) != -1) {
                if (n6 == 17) {
                    n2 |= 1;
                } else if (n6 == 20) {
                    n2 |= 2;
                } else if (n6 < 16 || n6 == 21) {
                    n2 = 0;
                }
                n3 += Character.charCount(n5) + Character.charCount(n7);
                continue;
            }
            C01945_ML c01945_ML = c01949_MP.d(n7, n2, f3);
            if (!c01945_ML.isEmpty() || n7 == 32) {
                n = (int)((float)n + c01945_ML.Ps().getAdvance());
            } else {
                this.aqm = true;
                n += C05125_db.minecraft.UP().cq(new String(Character.toChars(n7)));
                this.aqm = false;
            }
            n3 += Character.charCount(n7);
        }
        return (int)((float)n * f2 / f4);
    }

    public boolean isEnabled() {
        return this.loaded && this.aqe.get() != null;
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, boolean bl) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, bl);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, boolean bl) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, bl);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, String string, boolean bl) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(mutableInt, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, bl);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, boolean bl) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, bl);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, C01948_MO c01948_MO, C01948_MO c01948_MO2) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), c01948_MO, c01948_MO2, 255, 255, 255, 255, false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, 255, 255, 255, 255, false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, C02797_aCO c02797_aCO) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        C06908_U c06908_U = c02797_aCO.Ay();
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha(), false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        C06908_U c06908_U = c02797_aCO.Ay();
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha(), false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, C02797_aCO c02797_aCO, boolean bl) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, c02797_aCO, bl, -1);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO, boolean bl) {
        return this.a(c01953_MT, f2, f3, f4, c02555_Xm, c02797_aCO, bl, -1);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO, boolean bl, int n) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, c02797_aCO, bl, n);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, int n, int n2, int n3, int n4, boolean bl) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, bl);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, int n, int n2, int n3, int n4, boolean bl, int n5) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, bl, false, 0.0f, n5);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, int n, int n2, int n3, int n4, boolean bl) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, bl);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, String string, int n, int n2, int n3, int n4) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(null, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, false);
    }

    public float a(C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, int n, int n2, int n3, int n4) {
        return this.a(null, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, false);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, String string, int n, int n2, int n3, int n4) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, string, n, n2, n3, n4, false);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, int n, int n2, int n3, int n4) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, n, n2, n3, n4, false);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, String string, int n, int n2, int n3, int n4, boolean bl) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(mutableInt, c01953_MT, f2, f3, f4, C06942_ab.mp(string), C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, bl);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, int n, int n2, int n3, int n4, boolean bl) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, n, n2, n3, n4, bl);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, String string, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        return this.a(mutableInt, c01953_MT, f2, f3, f4, C06942_ab.mp(string), c01948_MO, c01948_MO2, n, n2, n3, n4, false);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, false);
    }

    public float a(C06223_yM c06223_yM, int n, MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, String string, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n2, int n3, int n4, int n5) {
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        if (mutableInt != null && C05125_db.jn.bCa()) {
            C01957_MX c01957_MX = this.a(c06223_yM, n);
            return this.a(c01957_MX, mutableInt, c01953_MT, f2, f3, f4, C06942_ab.mp(string), c01948_MO, c01948_MO2, n2, n3, n4, n5, false);
        }
        return this.a(mutableInt, c01953_MT, f2, f3, f4, C06942_ab.mp(string), c01948_MO, c01948_MO2, n2, n3, n4, n5, false);
    }

    public float a(C06223_yM c06223_yM, int n, MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n2, int n3, int n4, int n5) {
        if (mutableInt != null && C05125_db.jn.bCa()) {
            C01957_MX c01957_MX = this.a(c06223_yM, n);
            return this.a(c01957_MX, mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n2, n3, n4, n5, false);
        }
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n2, n3, n4, n5, false);
    }

    public float b(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, boolean bl) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, 255, 255, 255, 255, bl);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, boolean bl, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, c02797_aCO, bl, -1);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl, false, 0.0f, -1);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl, boolean bl2, float f5, int n5) {
        return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, new C02797_aCO((float)n / 255.0f, (float)n2 / 255.0f, (float)n3 / 255.0f, (float)n4 / 255.0f), bl, n5);
    }

    public float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, C02797_aCO c02797_aCO, boolean bl, int n) {
        if (mutableInt != null && C05125_db.jn.bCa() && !C04083_ait.bhn.boZ && !c02797_aCO.bqW()) {
            return this.a(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, c02797_aCO, bl);
        }
        if (c02555_Xm == null) {
            return 0.0f;
        }
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return -1.0f;
        }
        MutableInt mutableInt2 = new MutableInt(Math.round(f2));
        MutableInt mutableInt3 = new MutableInt(Math.round(f3 += (c01949_MP.a(f4, c01948_MO2) + c01949_MP.a(f4, c01948_MO)) * 0.5f));
        C05125_db.iW.aen();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        int n2 = c02555_Xm.ajq().length();
        int n3 = 0;
        for (C02555_Xm.N03441_a n03441_a : c02555_Xm) {
            Object object;
            C05125_db.iW.aet();
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            int n4 = 0;
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            int n5 = -1;
            boolean bl5 = false;
            C01956_MW c01956_MW = C01956_MW.azS;
            C01956_MW c01956_MW2 = C01956_MW.azS;
            C01949_MP.N02761_a n02761_a = c01949_MP.bJ(f4);
            int n6 = c02797_aCO.Ay().getRed();
            int n7 = c02797_aCO.Ay().getGreen();
            int n8 = c02797_aCO.Ay().getBlue();
            int n9 = n6;
            int n10 = n7;
            int n11 = n8;
            int n12 = c02797_aCO.Ay().getAlpha();
            if (n03441_a.aNZ != null) {
                bl2 = n03441_a.aNZ.ajS();
                bl3 = n03441_a.aNZ.ajQ();
                bl4 = n03441_a.aNZ.ajR();
                if (n03441_a.aNZ.isBold()) {
                    n4 |= 1;
                }
                if (n03441_a.aNZ.isItalic()) {
                    n4 |= 2;
                }
                if (n03441_a.aNZ.getColor() > -1) {
                    object = new C06908_U(n03441_a.aNZ.getColor());
                    n9 = ((C06908_U)object).getRed();
                    n10 = ((C06908_U)object).getGreen();
                    n11 = ((C06908_U)object).getBlue();
                }
            }
            object = C04083_ait.bhn;
            Map<Integer, Pair<C02797_aCO, Integer>> map = null;
            boolean bl6 = false;
            if (((C06439_K)object).boZ) {
                map = ((C06439_K)object).n(n03441_a.text, true);
            }
            int n13 = 0;
            int n14 = n03441_a.text.length();
            while (n13 < n14) {
                Pair<C02797_aCO, Integer> pair;
                int n15;
                int n16;
                int n17;
                int n18;
                Object object2;
                int n19;
                if (((C06439_K)object).boZ && n13 == ((C06439_K)object).bpc) {
                    bl6 = false;
                    C06910_W.a(((C06439_K)object).bpa);
                }
                int n20 = n03441_a.text.codePointAt(n13);
                if (!C05125_db.getInstance().fr().is1_14AndUp() && (n19 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(n20)) == -1) {
                    object2 = new char[2];
                    n18 = Character.toChars(n20, (char[])object2, 0);
                    n17 = 0;
                    for (n16 = 0; n16 < n18; ++n16) {
                        n15 = C05125_db.minecraft.UP().abY()[object2[n16]];
                        n17 += n15;
                    }
                    if (n17 == 0) {
                        n13 += n18;
                        continue;
                    }
                }
                if (n20 == 167 && n13 < n14 - 1) {
                    n19 = Character.toLowerCase(n03441_a.text.codePointAt(n13 + 1));
                    int n21 = "0123456789abcdefklmnor".indexOf(n19);
                    if (n21 != -1) {
                        if (n21 < 16) {
                            if (bl5) {
                                bl5 = false;
                                C05125_db.ja.RI();
                                C05125_db.iW.cw(0);
                                n5 = -1;
                            }
                            if (c01956_MW != C01956_MW.azS) {
                                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                                c01956_MW.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
                                c01956_MW = C01956_MW.azS;
                            }
                            if (c01956_MW2 != C01956_MW.azS) {
                                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                                c01956_MW2.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
                                c01956_MW2 = C01956_MW.azS;
                            }
                            n18 = this.aqf[n21];
                            n9 = n18 >> 16;
                            n10 = n18 >> 8 & 0xFF;
                            n11 = n18 & 0xFF;
                            ((C06439_K)object).bpa = new C06908_U(n18);
                            C06910_W.a(((C06439_K)object).bpa);
                            bl3 = false;
                            bl4 = false;
                            bl2 = false;
                            n4 = 0;
                        } else if (n21 == 16) {
                            bl2 = true;
                        } else if (n21 == 17) {
                            n4 |= 1;
                        } else if (n21 == 18) {
                            bl4 = true;
                        } else if (n21 == 19) {
                            bl3 = true;
                        } else if (n21 == 20) {
                            n4 |= 2;
                        } else {
                            if (bl5) {
                                bl5 = false;
                                C05125_db.ja.RI();
                                C05125_db.iW.cw(0);
                                n5 = -1;
                            }
                            if (c01956_MW != C01956_MW.azS) {
                                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                                c01956_MW.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
                                c01956_MW = C01956_MW.azS;
                            }
                            if (c01956_MW2 != C01956_MW.azS) {
                                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                                c01956_MW2.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
                                c01956_MW2 = C01956_MW.azS;
                            }
                            bl3 = false;
                            bl4 = false;
                            bl2 = false;
                            n4 = 0;
                            n9 = n6;
                            n10 = n7;
                            n11 = n8;
                        }
                    }
                    n13 += Character.charCount(n19) + Character.charCount(n20);
                    continue;
                }
                if (map != null && (pair = map.get(n13)) != null) {
                    object2 = pair.getA();
                    ((C06439_K)object).bpb = object2;
                    ((C06439_K)object).bpc = pair.getB();
                    if (((C02797_aCO)object2).bqV() == C02797_aCO.N03726_a.CHROMA) {
                        bl6 = true;
                    } else {
                        C06908_U c06908_U = ((C02797_aCO)object2).Ay();
                        n9 = c06908_U.getRed();
                        n10 = c06908_U.getGreen();
                        n11 = c06908_U.getBlue();
                    }
                }
                if (bl6) {
                    C06908_U c06908_U = new C06908_U(C06910_W.getChromaColor((int)f2, (int)f3));
                    n9 = c06908_U.getRed();
                    n10 = c06908_U.getGreen();
                    n11 = c06908_U.getBlue();
                }
                C01945_ML c01945_ML = c01949_MP.d(n20, n4, f4);
                float f5 = c01945_ML.Ps().getAdvance();
                if (bl2) {
                    c01945_ML = c01949_MP.e(n20, n4, f4);
                }
                if (n20 != 32) {
                    c01949_MP.a(c01945_ML);
                    if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                        n18 = C06910_W.a(c02797_aCO.bre(), (double)n13 * 6.0, (double)f3);
                        n9 = n18 >> 16;
                        n10 = n18 >> 8 & 0xFF;
                        n11 = n18 & 0xFF;
                    } else if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
                        n18 = c02797_aCO.Y(n3++, n2 - 1);
                        C06908_U c06908_U = new C06908_U(n18);
                        n9 = c06908_U.getRed();
                        n10 = c06908_U.getGreen();
                        n11 = c06908_U.getBlue();
                    }
                    if (!c01945_ML.isEmpty()) {
                        C01951_MR c01951_MR = c01949_MP.Px();
                        if (c01951_MR.Da() != n5) {
                            C05125_db.iW.cw(c01951_MR.Da());
                            n5 = c01951_MR.Da();
                            if (!bl5) {
                                C05125_db.ja.a(7, n == -1 ? C02496_Wg.N03373_a.POSITION_TEX_COLOR : C02496_Wg.N03373_a.POSITION_TEX_COLOR_LIGHTMAP);
                                if (C05125_db.getInstance().fr().is1_17AndUp()) {
                                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                                }
                                bl5 = true;
                            }
                        }
                        if (bl) {
                            n17 = n9;
                            n16 = n10;
                            n15 = 30;
                            if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                                n17 = 30;
                                n16 = 30;
                                n15 = 30;
                            }
                            if (this.rendering3D) {
                                C05265_gI.tf = true;
                            }
                            C05265_gI.a((float)((int)((float)(mutableInt2.getValue() + c01945_ML.Ps().PW()) + 0.1f * f4)), (float)((int)((float)(mutableInt3.getValue() - c01945_ML.Ps().PX()) + 0.1f * f4)), c01945_ML.Pt(), c01945_ML.Pu(), (float)c01945_ML.Ps().PU(), (float)c01945_ML.Ps().PV(), (float)c01951_MR.getSize(), (float)c01951_MR.getSize(), (float)n17 * 0.003921569f * 0.125f, (float)n16 * 0.003921569f * 0.125f, (float)n15 * 0.003921569f * 0.125f, (float)n12 * 0.003921569f, n);
                            if (this.rendering3D) {
                                C05265_gI.tf = false;
                            }
                        }
                        C05265_gI.a((float)((int)((float)(mutableInt2.intValue() + c01945_ML.Ps().PW()) + 0.5f)), (float)((int)((float)(mutableInt3.intValue() - c01945_ML.Ps().PX()) + 0.5f)), c01945_ML.Pt(), c01945_ML.Pu(), (float)c01945_ML.Ps().PU(), (float)c01945_ML.Ps().PV(), (float)c01951_MR.getSize(), (float)c01951_MR.getSize(), (float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f, n);
                    } else {
                        if (bl5) {
                            bl5 = false;
                            C05125_db.ja.RI();
                            C05125_db.iW.cw(0);
                            n5 = -1;
                        }
                        float f6 = (float)n02761_a.PA() / 7.0f;
                        C05125_db.iW.aet();
                        if (C05125_db.getInstance().fr().is1_17AndUp()) {
                            float f7;
                            float f8;
                            float f9;
                            float f10;
                            float f11 = C07027_cb.bCU();
                            C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
                            if (n08489_a != null) {
                                f10 = n08489_a.bBz().m00();
                                f9 = n08489_a.bBz().m11();
                                f8 = n08489_a.bBz().m30();
                                f7 = n08489_a.bBz().m31();
                            } else {
                                f9 = 1.0f;
                                f10 = 1.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                            }
                            C05125_db.iW.aes();
                            C05125_db.iW.s(f8, f7, 1000.0f);
                            C05125_db.iW.r(f10 / f11, f9 / f11, 1.0f);
                        }
                        C05125_db.iW.s(mutableInt2.intValue(), mutableInt3.intValue() - n02761_a.PA(), 0.0f);
                        C05125_db.iW.r(f6, f6, 1.0f);
                        char[] cArray = new char[4];
                        n16 = 0;
                        if (bl2) {
                            cArray[0] = 167;
                            cArray[1] = 107;
                            n16 += 2;
                        }
                        n16 += Character.toChars(n20, cArray, n16);
                        String string = new String(cArray, 0, n16);
                        C02555_Xm c02555_Xm2 = C06942_ab.mp(string);
                        c02555_Xm2.c(n03441_a.aNZ);
                        f5 = (float)C05125_db.minecraft.UP().a(c02555_Xm2.ajr(), 0, 0, new C02797_aCO(C06910_W.S(n12, n9, n10, n11)), false, true) * f6;
                        C05125_db.iW.aeu();
                        C05125_db.iW.aea();
                    }
                }
                if (bl3) {
                    if (c01956_MW != C01956_MW.azS) {
                        c01956_MW.bK(f5);
                    } else {
                        float f12 = n02761_a.PC();
                        float f13 = n02761_a.getUnderlineThickness();
                        if (f13 > 0.0f) {
                            f13 = Math.max(1.0f, f13);
                            float f14 = (float)mutableInt3.intValue() - f12 - f13 * 0.5f;
                            float f15 = f14 + f13;
                            c01956_MW = new C01956_MW(f14, f15, mutableInt2.intValue(), (float)mutableInt2.intValue() + f5);
                        }
                    }
                }
                if (bl4) {
                    if (c01956_MW2 != C01956_MW.azS) {
                        c01956_MW2.bK(f5);
                    } else {
                        float f16 = (float)n02761_a.PA() * 0.5f;
                        float f17 = n02761_a.getUnderlineThickness();
                        if (f17 > 0.0f) {
                            f17 = Math.max(1.0f, f17);
                            float f18 = (float)mutableInt3.intValue() - f16 - f17 * 0.5f;
                            float f19 = f18 + f17;
                            c01956_MW2 = new C01956_MW(f18, f19, mutableInt2.intValue(), (float)mutableInt2.intValue() + f5);
                        }
                    }
                }
                mutableInt2.add((int)f5);
                n13 += Character.charCount(n20);
            }
            if (bl5) {
                C05125_db.ja.RI();
                C05125_db.iW.cw(0);
            }
            if (c01956_MW != C01956_MW.azS) {
                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                c01956_MW.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
            }
            if (c01956_MW2 != C01956_MW.azS) {
                C05265_gI.e((float)n9 * 0.003921569f, (float)n10 * 0.003921569f, (float)n11 * 0.003921569f, (float)n12 * 0.003921569f);
                c01956_MW2.render(n12 << 24 | n9 << 16 | n10 << 8 | n11, n);
            }
            C05125_db.iW.aeb();
            C05125_db.iW.aeu();
        }
        return mutableInt2.intValue();
    }

    private float a(C01957_MX c01957_MX, MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl) {
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return -1.0f;
        }
        return c01957_MX.a(this, c01949_MP, mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl);
    }

    private float a(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, C02797_aCO c02797_aCO, boolean bl) {
        C06908_U c06908_U = c02797_aCO.Ay();
        return this.b(mutableInt, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha(), bl);
    }

    private float b(MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl) {
        boolean bl2;
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return -1.0f;
        }
        C01954_MU c01954_MU = this.aqs.get(mutableInt.intValue());
        if (mutableInt.intValue() == -1 || c01954_MU == null) {
            if (mutableInt.intValue() == -1) {
                mutableInt.setValue(C05125_db.jn.bCb());
            }
            c01954_MU = new C01954_MU(this);
            this.aqt.add(mutableInt.intValue());
            this.aqs.put(mutableInt.intValue(), c01954_MU);
            c01954_MU.a(c01949_MP, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl, true);
            this.aqv = true;
            return c01954_MU.getWidth();
        }
        this.aqt.add(mutableInt.intValue());
        boolean bl3 = c01954_MU.a(c01949_MP, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl, c01954_MU.PI());
        if (bl3) {
            this.aqv = true;
        }
        if (!(bl2 = this.aqu.remove(mutableInt.getValue()))) {
            this.aqv = true;
        }
        return c01954_MU.getWidth();
    }

    public C01957_MX a(C06223_yM c06223_yM, int n) {
        Class<?> clazz = c06223_yM.getClass();
        Map<Integer, C01957_MX> map = this.aqw.get(clazz);
        if (map == null) {
            map = new HashMap<Integer, C01957_MX>();
            C01957_MX c01957_MX = new C01957_MX(this.aqx);
            map.put(n, c01957_MX);
            this.aqw.put(clazz, map);
            return c01957_MX;
        }
        C01957_MX c01957_MX = map.get(n);
        if (c01957_MX == null) {
            c01957_MX = new C01957_MX(this.aqx);
            map.put(n, c01957_MX);
        }
        return c01957_MX;
    }

    public void l(C06223_yM c06223_yM) {
        Class<?> clazz = c06223_yM.getClass();
        Map<Integer, C01957_MX> map = this.aqw.remove(clazz);
        if (map != null) {
            for (C01957_MX c01957_MX : map.values()) {
                c01957_MX.destroy();
            }
        }
    }

    public void a(C01957_MX c01957_MX) {
        if (!c01957_MX.shouldRender()) {
            return;
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.cw(this.aqo.Da());
        if (this.aqx) {
            this.dS.enable();
            C06920_aF.matrixToBuffer(5889);
            C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
            C05125_db.iW.aea();
            C05125_db.iW.adZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL30.glBindVertexArray((int)c01957_MX.PM());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glEnableVertexAttribArray((int)2);
            GL11.glDrawArrays((int)4, (int)0, (int)c01957_MX.PO());
            GL20.glDisableVertexAttribArray((int)0);
            GL20.glDisableVertexAttribArray((int)1);
            GL20.glDisableVertexAttribArray((int)2);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            this.dS.disable();
        } else {
            GL15.glBindBuffer((int)34962, (int)c01957_MX.PN());
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32888);
            GL11.glEnableClientState((int)32886);
            GL11.glVertexPointer((int)3, (int)5126, (int)36, (long)0L);
            GL11.glTexCoordPointer((int)2, (int)5126, (int)36, (long)12L);
            GL11.glColorPointer((int)4, (int)5126, (int)36, (long)20L);
            GL11.glDrawArrays((int)7, (int)0, (int)c01957_MX.PO());
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32888);
            GL11.glDisableClientState((int)32884);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
        C05125_db.iW.cw(0);
        c01957_MX.PK();
        c01957_MX.finish();
    }

    public void Ls() {
        if (this.aqv || !this.aqu.isEmpty()) {
            this.Lt();
            this.aqv = false;
            this.aqu.clear();
        }
        if (this.aqt.isEmpty()) {
            return;
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.cw(this.aqo.Da());
        if (this.aqx) {
            this.dS.enable();
            C06920_aF.matrixToBuffer(5889);
            C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
            C05125_db.iW.aea();
            C05125_db.iW.adZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL30.glBindVertexArray((int)this.aqy);
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glEnableVertexAttribArray((int)2);
            GL11.glDrawArrays((int)4, (int)0, (int)this.aqr);
            GL20.glDisableVertexAttribArray((int)0);
            GL20.glDisableVertexAttribArray((int)1);
            GL20.glDisableVertexAttribArray((int)2);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            this.dS.disable();
        } else {
            GL15.glBindBuffer((int)34962, (int)this.aqp);
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32888);
            GL11.glEnableClientState((int)32886);
            GL11.glVertexPointer((int)3, (int)5126, (int)36, (long)0L);
            GL11.glTexCoordPointer((int)2, (int)5126, (int)36, (long)12L);
            GL11.glColorPointer((int)4, (int)5126, (int)36, (long)20L);
            GL11.glDrawArrays((int)7, (int)0, (int)this.aqr);
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32888);
            GL11.glDisableClientState((int)32884);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
        C05125_db.iW.cw(0);
        for (int n : this.aqt) {
            C01954_MU c01954_MU = this.aqs.get(n);
            if (c01954_MU == null) continue;
            c01954_MU.PJ();
        }
        this.aqu.addAll(this.aqt);
        this.aqt.clear();
    }

    private void Lt() {
        this.aqq.clear();
        this.aqr = 0;
        for (int n : this.aqt) {
            C01954_MU c01954_MU = this.aqs.get(n);
            if (c01954_MU == null) continue;
            if (this.aqx) {
                this.aqr += c01954_MU.PE() * 6;
                this.aqq.a(c01954_MU.PF(), 0, c01954_MU.PE() * 54);
                this.aqr += c01954_MU.PG() * 6;
                this.aqq.a(c01954_MU.PH(), 0, c01954_MU.PG() * 54);
                continue;
            }
            this.aqr += c01954_MU.PE() * 4;
            this.aqq.a(c01954_MU.PF(), 0, c01954_MU.PE() * 36);
            this.aqr += c01954_MU.PG() * 4;
            this.aqq.a(c01954_MU.PH(), 0, c01954_MU.PG() * 36);
        }
        this.aqq.flip();
        GL15.glBindBuffer((int)34962, (int)this.aqp);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqq.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public float a(C01953_MT c01953_MT, float f2, String string) {
        return this.a(c01953_MT, f2, C06942_ab.mp(string));
    }

    public float a(C01953_MT c01953_MT, float f2, C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            return 0.0f;
        }
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return -1.0f;
        }
        int n = 0;
        for (C02555_Xm.N03441_a n03441_a : c02555_Xm) {
            C01949_MP.N02761_a n02761_a = c01949_MP.bJ(f2);
            int n2 = 0;
            if (n03441_a.aNZ != null) {
                if (n03441_a.aNZ.isBold()) {
                    n2 |= 1;
                }
                if (n03441_a.aNZ.isItalic()) {
                    n2 |= 2;
                }
            }
            int n3 = 0;
            int n4 = n03441_a.text.codePointCount(0, n03441_a.text.length());
            while (n3 < n4) {
                int n5 = n03441_a.text.codePointAt(n3);
                if (n5 == 167 && n3 < n4 - 1) {
                    int n6 = Character.toLowerCase(n03441_a.text.codePointAt(n3 + 1));
                    int n7 = "0123456789abcdefklmnor".indexOf(n6);
                    if (n7 != -1) {
                        if (n7 == 17) {
                            n2 |= 1;
                        } else if (n7 == 20) {
                            n2 |= 2;
                        } else if (n7 < 16 || n7 == 21) {
                            n2 = 0;
                        }
                    }
                    n3 += Character.charCount(n6) + Character.charCount(n5);
                    continue;
                }
                C01945_ML c01945_ML = c01949_MP.d(n5, n2, f2);
                n = !c01945_ML.isEmpty() || n5 == 32 ? (int)((float)n + c01945_ML.Ps().getAdvance()) : (int)((float)n + (float)(C05125_db.minecraft.UP().h((char)n5) * n02761_a.PA()) / 7.0f);
                n3 += Character.charCount(n5);
            }
        }
        return n;
    }

    public float a(C01953_MT c01953_MT, float f2, int n) {
        return this.a(c01953_MT, f2, 0, n);
    }

    public float a(C01953_MT c01953_MT, float f2, int n, int n2) {
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return -1.0f;
        }
        C01945_ML c01945_ML = c01949_MP.d(n2, n, f2);
        if (c01945_ML.isEmpty() && n2 != 32) {
            float f3 = C05125_db.minecraft.UP().h((char)n2);
            return f3 * (float)c01949_MP.bJ(f2).PA() / 7.0f;
        }
        return c01945_ML.Ps().getAdvance();
    }

    public String a(float f2, C01953_MT c01953_MT, float f3, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            if (c2 == '\u00a7' && i + 1 < string.length()) {
                ++i;
                continue;
            }
            if ((f2 -= this.a(c01953_MT, f3, string.charAt(i))) < 0.0f) break;
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public float a(C01953_MT c01953_MT, float f2, C01948_MO c01948_MO) {
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return 0.0f;
        }
        return c01949_MP.a(f2, c01948_MO);
    }

    public float a(C01953_MT c01953_MT, float f2, C01948_MO c01948_MO, C01948_MO c01948_MO2) {
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return 0.0f;
        }
        return c01949_MP.a(f2, c01948_MO) - c01949_MP.a(f2, c01948_MO2);
    }

    public float a(C01953_MT c01953_MT, float f2) {
        C01949_MP c01949_MP = this.aqn.get((Object)c01953_MT);
        if (c01949_MP == null) {
            return 0.0f;
        }
        return c01949_MP.bJ(f2).PB();
    }

    public Character.UnicodeScript cM(String string) {
        int[] nArray = new int[Character.UnicodeScript.values().length];
        Character.UnicodeScript unicodeScript = null;
        int n = 0;
        int n2 = string.codePointCount(0, string.length());
        int n3 = 0;
        while (n3 < n2) {
            int n4;
            int n5 = string.codePointAt(n3);
            Character.UnicodeScript unicodeScript2 = Character.UnicodeScript.of(n5);
            int n6 = unicodeScript2.ordinal();
            nArray[n6] = nArray[n6] + 1;
            if (unicodeScript == null || n4 > n) {
                n = n4;
                unicodeScript = unicodeScript2;
            }
            n3 = string.offsetByCodePoints(n3, 1);
        }
        return unicodeScript;
    }

    public Map<String, List<N02635_a>> Lu() {
        return this.aqd.get();
    }

    public int[] Lv() {
        return this.aqf;
    }

    public C01951_MR Lw() {
        return this.aqo;
    }

    public void a(int n, C01951_MR c01951_MR) {
        this.aqo = c01951_MR;
        for (C01954_MU object : this.aqs.values()) {
            object.aq(n, c01951_MR.getSize());
        }
        this.aqv = true;
        for (Map map : this.aqw.values()) {
            for (C01957_MX c01957_MX : map.values()) {
                c01957_MX.ar(n, c01951_MR.getSize());
            }
        }
    }

    public boolean Lx() {
        return this.aqx;
    }

    private static Library Ly() {
        try {
            return FreeType.newLibrary();
        }
        catch (Throwable throwable) {
            LOGGER.warn("Failed to load FreeType : " + throwable.getMessage(), throwable);
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static Library Lz() {
        C05129_df c05129_df = C05129_df.gf();
        Library library = c05129_df.lb;
        if (library == null) {
            library = C01841_KN.Ly();
            Objects.requireNonNull(library, "Failed to initialize FreeType");
            c05129_df.lb = library;
            List<Library> list = aqa;
            synchronized (list) {
                aqa.add(library);
            }
        }
        return library;
    }

    static /* synthetic */ List LA() {
        return aqa;
    }

    static /* synthetic */ Library LB() {
        return C01841_KN.Lz();
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    static /* synthetic */ Map a(C01841_KN c01841_KN) {
        return c01841_KN.aqn;
    }

    public static class N02635_a {
        private final File file;
        private final boolean aqF;
        private final boolean aqG;

        private N02635_a(File file, Face face) {
            this.file = file;
            long l = face.getStyleFlags();
            this.aqF = (l & 2L) != 0L;
            this.aqG = (l & 1L) != 0L;
        }

        static /* synthetic */ File a(N02635_a n02635_a) {
            return n02635_a.file;
        }

        /* synthetic */ N02635_a(File file, Face face, C01842_KO c01842_KO) {
            this(file, face);
        }
    }
}

