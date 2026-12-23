/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import javax.imageio.ImageIO;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C04641_atU;
import net.badlion.a.C04644_atX;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05521_l;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07058_j;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.GL11;

public class C04643_atW
extends C06681_bF {
    private static final ExecutorService cgm = C02777_aBv.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("Map Choose Thread #%d").build());
    private static final ConcurrentLinkedQueue<Pair<N05908_b, BufferedImage>> cgn = new ConcurrentLinkedQueue();
    private transient Class<? extends C04641_atU> cgo;
    private transient C04641_atU cgp;
    private transient C02474_WK cgq = C05125_db.jd.dY("blc/textures/slideout/mods/choosemap/default_border.png");
    private transient C02474_WK cgr = C05125_db.jd.dY("blc/textures/slideout/mods/choosemap/red_border.png");
    private transient Map<String, Integer> cgs = new HashMap<String, Integer>();
    public static final int cgt = 60;
    public static final int padding = 2;
    public static final int width = 618;
    public static final int height = 60;
    private final transient List<N05908_b> cgu = new ArrayList<N05908_b>();

    public C04643_atW(Class<? extends C04641_atU> clazz) {
        super("ChooseMap", "", false, new C02618_Yw[0]);
        try {
            this.cgo = clazz;
            this.cgp = clazz.newInstance();
            this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, 618.0f, 60.0f, 1920, 1080));
            this.setShowInModslist(false);
        }
        catch (IllegalAccessException | InstantiationException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.registerEvent(C06391_a.SERVER_JOIN);
        super.init();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        int n;
        int n2;
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof C05230_fa && ((C05230_fa)event).kM() == 0 && !C05125_db.getInstance().fD().isOpen()) {
            int n3 = C06227_yQ.aD(C05125_db.minecraft.kY());
            n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
            if (n3 >= this.getX() && n3 <= this.getX() + this.getWidth() && n2 >= this.getY() && n2 <= this.getY() + this.getHeight()) {
                List<N05908_b> list = this.cgu;
                synchronized (list) {
                    int n4 = (618 - (this.cgu.size() * 62 - 2)) / 2;
                    for (N05908_b n05908_b : this.cgu) {
                        if ((double)n3 <= (double)this.getX() + (double)(n4 + 60) * this.getScaleX() && (double)n3 >= (double)this.getX() + (double)n4 * this.getScaleX()) {
                            if (this.cgp == null) break;
                            n = 0;
                            for (N05908_b n05908_b2 : this.cgu) {
                                if (!n05908_b2.selected) continue;
                                ++n;
                            }
                            if (!n05908_b.selected && n >= 3 || this.cgu.size() == 1) break;
                            this.cgp.c(n05908_b.cgw, n05908_b.selected);
                            n05908_b.selected = !n05908_b.selected;
                            break;
                        }
                        n4 += 62;
                    }
                }
            }
        }
        if (event instanceof C05206_fC && this.isEnabled()) {
            if (this.cgu.size() > 1 && (C05125_db.minecraft.UT() == null || C05125_db.minecraft.UT().afK() != C02501_Wl.BADLION_OVERLAY)) {
                C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
            }
            while (!cgn.isEmpty()) {
                Pair<N05908_b, BufferedImage> pair = cgn.poll();
                n2 = GL11.glGenTextures();
                C07058_j.b(n2, pair.getB(), false, false);
                C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().cgs.put(pair.getA().cgw, n2);
            }
            this.aDZ();
            C05125_db.iW.r(1.0f, 1.0f, 999999.0f);
            List<N05908_b> list = this.cgu;
            synchronized (list) {
                n2 = (618 - (this.cgu.size() * 62 - 2)) / 2;
                for (N05908_b n05908_b : this.cgu) {
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.aen();
                    C05125_db.iW.aea();
                    if (this.cgs.containsKey(n05908_b.cgw)) {
                        C05125_db.iW.cw(this.cgs.get(n05908_b.cgw));
                        C05125_db.iY.b(n2, 0, 60.0f, 60.0f, 60, 60, 60.0f, 60.0f);
                    }
                    C05125_db.jl.a(n05908_b.selected ? this.cgr : this.cgq);
                    C05125_db.iY.b(n2, 0, 0.0f, 0.0f, 60, 60, 60.0f, 60.0f);
                    int n5 = 12;
                    int n6 = C05125_db.badlionFontRenderer.a(n05908_b.cgv, (float)n5, C07056_h.N08647_a.TEXT);
                    n = (60 - n6) / 2;
                    C05125_db.badlionFontRenderer.a((float)(n2 + n), 60 - n5 - 2, n05908_b.cgv, (float)n5, C07056_h.N08647_a.TEXT);
                    n2 += 62;
                }
                int n7 = 0;
                for (N05908_b n05908_b : this.cgu) {
                    if (!n05908_b.selected) continue;
                    ++n7;
                }
                Object object = "\u00a7fSperre noch \u00a7e" + (3 - n7) + "\u00a7f weitere Map" + (3 - n7 == 1 ? "" : "s") + "..";
                if (n7 >= 3) {
                    object = "Warten..";
                }
                if (this.cgu.size() > 1) {
                    this.a((String)object, 309.0, -30.0);
                } else if (this.cgu.size() == 1) {
                    this.a("Ausgew\u00e4hlte Karte: " + this.cgu.get(0).cgv, 309.0, -30.0);
                }
                int n8 = 15 - (int)(System.currentTimeMillis() - C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhy().bhe()) / 1000;
                if (n8 > 0 && this.cgu.size() > 1) {
                    this.a("\u00a7fNoch \u00a7c" + n8 + "\u00a7f Sekunde" + (n8 == 1 ? "" : "n"), 309.0, 90.0);
                }
                if (this.cgu.size() == 1) {
                    // empty if block
                }
                this.aEa();
            }
        }
        if (event instanceof C05213_fJ || event instanceof C05216_fM) {
            this.disable();
        }
        super.onEvent(event);
    }

    public static BufferedImage kK(String string) {
        try {
            URLConnection uRLConnection = new URL(string).openConnection();
            uRLConnection.addRequestProperty("User-Agent", "Mozilla/4.76");
            uRLConnection.connect();
            InputStream inputStream = uRLConnection.getInputStream();
            return ImageIO.read(inputStream);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public Map<String, Integer> getTextures() {
        return this.cgs;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void bhx() {
        List<N05908_b> list = this.cgu;
        synchronized (list) {
            this.cgu.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(N05908_b n05908_b) {
        List<N05908_b> list = this.cgu;
        synchronized (list) {
            this.cgu.add(n05908_b);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public N05908_b kL(String string) {
        List<N05908_b> list = this.cgu;
        synchronized (list) {
            for (N05908_b n05908_b : this.cgu) {
                if (!n05908_b.cgw.equals(string)) continue;
                return n05908_b;
            }
        }
        return null;
    }

    public C04641_atU bhy() {
        return this.cgp;
    }

    public void bhz() {
        try {
            this.cgp = this.cgo.newInstance();
        }
        catch (IllegalAccessException | InstantiationException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    public void disable() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().bhD();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhz();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().bhF().clear();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kJ("");
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kO("");
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().bhF().clear();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kJ("");
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kO("");
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().setEnabled(false);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().setEnabled(false);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().setEnabled(false);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().setEnabled(false);
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().getScoreboard().setForceDisabled(false);
        }
    }

    public void a(String string, double d2, double d3) {
        C05125_db.badlionFontRenderer.a((float)((int)(d2 - (double)(C05125_db.badlionFontRenderer.a(string, 12.0f, C07056_h.N08647_a.TEXT) / 2))), (int)d3, string, 12.0f, C07056_h.N08647_a.TEXT);
    }

    static /* synthetic */ C04641_atU a(C04643_atW c04643_atW) {
        return c04643_atW.cgp;
    }

    static /* synthetic */ ConcurrentLinkedQueue bhA() {
        return cgn;
    }

    public static enum N05907_a {
        NONE,
        OPEN_URL,
        SUGGEST_COMMAND,
        RUN_COMMAND;

    }

    public static class N05908_b {
        private String cgv;
        private String cgw;
        private String cgx;
        private boolean selected;

        public N05908_b(String string, String string2) {
            this.cgw = string;
            this.cgx = string2;
            cgm.submit(new C04644_atX(this, string));
            this.cgv = this.cgw.substring(0, 1).toUpperCase(Locale.ROOT) + this.cgw.substring(1, this.cgw.length());
        }
    }
}

