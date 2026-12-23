/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06924_aJ;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06989_bV;
import net.badlion.clientcommon.util.C07000_bg;
import net.badlion.clientcommon.util.C07005_bl;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C07004_bk {
    private static final Logger LOGGER = LogManager.getLogger(C07004_bk.class);
    public static final char cGU = '\u2758';
    private final Map<N08588_b, N08587_a> aAu = new EnumMap<N08588_b, N08587_a>(N08588_b.class);
    private final boolean cGV = C05125_db.iW.aeA();

    public C07004_bk() {
        for (N08588_b n08588_b : N08588_b.values()) {
            N08587_a n08587_a = new N08587_a(n08588_b, null);
            n08587_a.cHb = n08588_b == N08588_b.SIGN;
            this.aAu.put(n08588_b, n08587_a);
        }
    }

    public void b(N08588_b n08588_b) {
        this.aAu.get((Object)n08588_b).bCc();
        if (n08588_b == N08588_b.SCOREBOARD) {
            this.aAu.get((Object)N08588_b.SCOREBOARD_VANILLA).bCc();
        } else if (n08588_b == N08588_b.GUI_INGAME) {
            this.aAu.get((Object)N08588_b.GUI_INGAME_VANILLA).bCc();
        } else if (n08588_b == N08588_b.GUI_INGAME_BLUR) {
            this.aAu.get((Object)N08588_b.GUI_INGAME_VANILLA_BLUR).bCc();
        } else if (n08588_b == N08588_b.GUI_INGAME_CHAT_BLUR) {
            this.aAu.get((Object)N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR).bCc();
        } else if (n08588_b == N08588_b.POST_HUD) {
            this.aAu.get((Object)N08588_b.POST_HUD_VANILLA).bCc();
        }
    }

    public void a(N08588_b n08588_b, MutableInt mutableInt, String string, int n, int n2, int n3, boolean bl) {
        this.aAu.get((Object)n08588_b).a(mutableInt, C06942_ab.mr(string), n, n2, n3, bl);
    }

    public void a(MutableInt mutableInt, String string, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, C06942_ab.mr(string), n, n2, c02797_aCO, bl, bl2);
    }

    public void a(MutableInt mutableInt, String string, int n, int n2, int n3, boolean bl) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, C06942_ab.mr(string), n, n2, n3, bl);
    }

    public void a(MutableInt mutableInt, String string, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, C06942_ab.mr(string), n, n2, c02797_aCO, bl);
    }

    public void a(N08588_b n08588_b, MutableInt mutableInt, String string, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        this.aAu.get((Object)n08588_b).a(mutableInt, C06942_ab.mr(string), n, n2, c02797_aCO, bl);
    }

    public void a(N08588_b n08588_b, MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, int n3, boolean bl) {
        this.aAu.get((Object)n08588_b).a(mutableInt, c02555_Xm, n, n2, n3, bl);
    }

    public void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, c02555_Xm, n, n2, c02797_aCO, bl, bl2);
    }

    public void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, int n3, boolean bl) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, c02555_Xm, n, n2, n3, bl);
    }

    public void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        this.aAu.get((Object)N08588_b.GUI_INGAME).a(mutableInt, c02555_Xm, n, n2, c02797_aCO, bl);
    }

    public void a(N08588_b n08588_b, MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        this.aAu.get((Object)n08588_b).a(mutableInt, c02555_Xm, n, n2, c02797_aCO, bl);
    }

    public void clearCache() {
        for (N08587_a n08587_a : this.aAu.values()) {
            n08587_a.clearCache();
        }
    }

    public boolean Mm() {
        if (C05125_db.minecraft.getGameSettings().ahU()) {
            return false;
        }
        C05125_db c05125_db = C05125_db.getInstance();
        return c05125_db.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGV && C05125_db.minecraft.UP().ace();
    }

    public boolean bBZ() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        boolean bl = C03637_aaX.e(C03637_aaX.N04710_c.HOTBAR);
        return c02608_Ym.getBetterframesConfig().getFpsBoost().booleanValue() && this.cGV && !bl && C05125_db.minecraft.UP().ace();
    }

    public boolean bCa() {
        C05125_db c05125_db = C05125_db.getInstance();
        return c05125_db.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGV;
    }

    public int c(N08588_b n08588_b) {
        return this.aAu.get((Object)n08588_b).currentIndex++;
    }

    public int bCb() {
        return this.aAu.get((Object)N08588_b.GUI_INGAME).currentIndex++;
    }

    private static class N08587_a {
        private final transient C07000_bg aBb;
        private final transient C07000_bg cGW;
        private final transient C07000_bg cGX;
        private transient int asO;
        private transient boolean initialized = false;
        private final transient C06925_aK aqg;
        private final transient C06925_aK cGY;
        private final transient C06924_aJ asm;
        private transient int aqh;
        private int currentIndex = 0;
        private final Map<MutableInt, C06989_bV> aqi = new HashMap<MutableInt, C06989_bV>();
        private final Set<MutableInt> cGZ = new LinkedHashSet<MutableInt>();
        private final Set<MutableInt> cHa = new LinkedHashSet<MutableInt>();
        private boolean aql = false;
        private boolean cHb = false;
        private final N08588_b cHc;

        private N08587_a(N08588_b n08588_b) {
            this.cHc = n08588_b;
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                this.asO = GL30.glGenVertexArrays();
            }
            this.aqg = new C06925_aK();
            this.aqg.flip();
            this.aBb = new C07000_bg(34962, 35048);
            this.cGY = new C06925_aK();
            this.cGY.flip();
            this.cGW = new C07000_bg(34962, 35048);
            this.asm = new C06924_aJ();
            this.asm.flip();
            this.cGX = new C07000_bg(34962, 35048);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }

        private void clearCache() {
            this.aqi.clear();
        }

        private void gt() {
            try {
                this.aqg.clear();
                this.cGY.clear();
                this.asm.clear();
                this.aqh = 0;
                for (MutableInt mutableInt : this.cGZ) {
                    C06989_bV c06989_bV = this.aqi.get(mutableInt);
                    if (c06989_bV == null) continue;
                    float[] fArray = c06989_bV.PF();
                    if (fArray == null) {
                        boolean bl = this.cHc == N08588_b.GUI_INGAME_VANILLA || this.cHc == N08588_b.GUI_INGAME_VANILLA_BLUR || this.cHc == N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHc == N08588_b.POST_HUD_VANILLA;
                        c06989_bV.a(c06989_bV.cIO, (int)c06989_bV.azy, (int)c06989_bV.azz, c06989_bV.defaultColor, true, c06989_bV.shadow, bl);
                        fArray = c06989_bV.PF();
                        if (fArray == null) continue;
                    }
                    this.aqh += c06989_bV.PE() * 4;
                    this.aqg.d(fArray);
                    this.cGY.d(c06989_bV.bCN());
                    float[] fArray2 = c06989_bV.bCO();
                    for (int i = 0; i < fArray2.length / 4; ++i) {
                        int n = i * 4;
                        int n2 = (int)(fArray2[n] * 255.0f);
                        int n3 = (int)(fArray2[n + 1] * 255.0f);
                        int n4 = (int)(fArray2[n + 2] * 255.0f);
                        int n5 = (int)(fArray2[n + 3] * 255.0f);
                        int n6 = n5 << 24 | n4 << 16 | n3 << 8 | n2;
                        this.asm.putInt(n6);
                    }
                }
                this.aqg.flip();
                this.cGY.flip();
                this.asm.flip();
                this.aBb.d(this.aqg.bBA());
                this.cGW.d(this.cGY.bBA());
                this.cGX.h(this.asm.getByteBuffer());
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            catch (Exception exception) {
                String string = "Rendered string amount: " + this.aqi.size();
                LOGGER.warn("Something went wrong while updating the buffer data! " + string, (Throwable)exception);
            }
        }

        private void bCc() {
            if (C05125_db.customFontManager.Lr()) {
                return;
            }
            if (this.cGZ.isEmpty() && !this.cHa.isEmpty()) {
                this.cHa.clear();
            }
            if (this.aql || !this.cHa.isEmpty() || C05125_db.getInstance().fr().is1_14AndUp() && !this.cGZ.isEmpty() && this.aqh == 0) {
                this.gt();
                this.aql = false;
            }
            if (this.cGZ.isEmpty()) {
                return;
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aen();
            C05125_db.iW.adU();
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                this.bCd();
            } else {
                if (this.cHc.usesVanillaFont()) {
                    C05125_db.minecraft.UP().aca();
                } else {
                    C05125_db.minecraft.UP().abZ();
                }
                this.aBb.aWE();
                GL11.glVertexPointer((int)3, (int)5126, (int)0, (long)0L);
                this.cGX.aWE();
                GL11.glColorPointer((int)4, (int)5121, (int)0, (long)0L);
                this.cGW.aWE();
                GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
                GL11.glEnableClientState((int)32884);
                GL11.glEnableClientState((int)32888);
                GL11.glEnableClientState((int)32886);
                GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
                GL11.glDisableClientState((int)32886);
                GL11.glDisableClientState((int)32888);
                GL11.glDisableClientState((int)32884);
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            for (MutableInt mutableInt : this.cGZ) {
                C06989_bV c06989_bV = this.aqi.get(mutableInt);
                if (c06989_bV == null) continue;
                if (c06989_bV.aBq != null) {
                    for (C06989_bV.N08569_b n08569_b : c06989_bV.aBq) {
                        n08569_b.render();
                    }
                }
                if (c06989_bV.aBr.isEmpty()) continue;
                for (C06989_bV.N08568_a n08568_a : c06989_bV.aBr) {
                    n08568_a.render();
                }
            }
            this.cHa.clear();
            this.cHa.addAll(this.cGZ);
            this.cGZ.clear();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public void bCd() {
            int n;
            int n2 = C05125_db.minecraft.UP().dE(this.cHc == N08588_b.GUI_INGAME_VANILLA || this.cHc == N08588_b.GUI_INGAME_VANILLA_BLUR || this.cHc == N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHc == N08588_b.POST_HUD_VANILLA);
            GL30.glBindVertexArray((int)this.asO);
            if (!this.initialized) {
                this.initialized = true;
                n = GL20.glGetAttribLocation((int)n2, (CharSequence)"Position");
                int n3 = GL20.glGetAttribLocation((int)n2, (CharSequence)"Color");
                int n4 = GL20.glGetAttribLocation((int)n2, (CharSequence)"UV0");
                this.aBb.aWE();
                GL20.glEnableVertexAttribArray((int)n);
                GL20.glVertexAttribPointer((int)n, (int)3, (int)5126, (boolean)false, (int)0, (long)0L);
                this.cGX.aWE();
                GL20.glEnableVertexAttribArray((int)n3);
                GL20.glVertexAttribPointer((int)n3, (int)4, (int)5121, (boolean)true, (int)0, (long)0L);
                this.cGW.aWE();
                GL20.glEnableVertexAttribArray((int)n4);
                GL20.glVertexAttribPointer((int)n4, (int)2, (int)5126, (boolean)false, (int)0, (long)0L);
            }
            n = this.aqh / 4 * 6;
            Pair<Integer, Integer> pair = C05125_db.jh.dc(n);
            GL15.glBindBuffer((int)34963, (int)pair.getA());
            GL11.glDrawElements((int)4, (int)n, (int)pair.getB(), (long)0L);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL20.glUseProgram((int)C05125_db.iW.aeM());
        }

        private void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, int n3, boolean bl) {
            if ((n3 & 0xFC000000) == 0) {
                n3 |= 0xFF000000;
            }
            this.a(mutableInt, c02555_Xm, n, n2, new C02797_aCO(n3), bl, false);
        }

        private void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
            this.a(mutableInt, c02555_Xm, n, n2, c02797_aCO, bl, false);
        }

        private void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
            boolean bl3;
            Object object;
            if (C05125_db.getInstance().fr().is1_16AndUp() && (c02555_Xm.ajF() || c02555_Xm.ajH())) {
                C05125_db.minecraft.UP().a(c02555_Xm, n, n2, c02797_aCO, bl);
                return;
            }
            if (C05125_db.customFontManager.a(mutableInt, c02555_Xm, (float)n, (float)n2, c02797_aCO, bl)) {
                return;
            }
            if (C05125_db.minecraft.UP().acf() && (object = this.cHc == N08588_b.SCOREBOARD ? N08588_b.SCOREBOARD_VANILLA : (this.cHc == N08588_b.GUI_INGAME ? N08588_b.GUI_INGAME_VANILLA : (this.cHc == N08588_b.GUI_INGAME_BLUR ? N08588_b.GUI_INGAME_VANILLA_BLUR : (this.cHc == N08588_b.GUI_INGAME_CHAT_BLUR ? N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR : (this.cHc == N08588_b.POST_HUD ? N08588_b.POST_HUD_VANILLA : null))))) != null) {
                ((N08587_a)C05125_db.jn.aAu.get(object)).a(mutableInt, c02555_Xm, n, n2, c02797_aCO, bl, bl2);
                return;
            }
            object = this.aqi.get(mutableInt);
            if (bl2 || mutableInt.intValue() == -1 || object == null) {
                if (mutableInt.intValue() == -1) {
                    mutableInt.setValue(this.currentIndex++);
                }
                this.cGZ.add(mutableInt);
                C06989_bV c06989_bV = new C06989_bV(c02555_Xm, n, n2, c02797_aCO, bl, this.cHc == N08588_b.GUI_INGAME_VANILLA || this.cHc == N08588_b.GUI_INGAME_VANILLA_BLUR || this.cHc == N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHc == N08588_b.POST_HUD_VANILLA);
                c06989_bV.cHb = this.cHb;
                this.aqi.put(mutableInt, c06989_bV);
                this.aql = true;
                return;
            }
            this.cGZ.add(mutableInt);
            boolean bl4 = ((C06989_bV)object).a(c02555_Xm, n, n2, c02797_aCO, ((C06989_bV)object).azN, bl, this.cHc == N08588_b.GUI_INGAME_VANILLA || this.cHc == N08588_b.GUI_INGAME_VANILLA_BLUR || this.cHc == N08588_b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHc == N08588_b.POST_HUD_VANILLA);
            if (bl4) {
                this.aql = true;
            }
            if (!(bl3 = this.cHa.remove(mutableInt))) {
                this.aql = true;
            }
        }

        /* synthetic */ N08587_a(N08588_b n08588_b, C07005_bl c07005_bl) {
            this(n08588_b);
        }
    }

    public static enum N08588_b {
        F3_MENU(false),
        SCOREBOARD(false),
        SCOREBOARD_VANILLA(true),
        GUI_INGAME_BLUR(false),
        GUI_INGAME_CHAT_BLUR(false),
        GUI_INGAME(false),
        GUI_INGAME_VANILLA_BLUR(true),
        GUI_INGAME_CHAT_VANILLA_BLUR(true),
        GUI_INGAME_VANILLA(true),
        CONTAINER(false),
        SIGN(false),
        POST_HUD(false),
        POST_HUD_VANILLA(true);

        private final boolean vanillaFont;

        private N08588_b(boolean bl) {
            this.vanillaFont = bl;
        }

        public boolean usesVanillaFont() {
            return this.vanillaFont;
        }
    }
}

