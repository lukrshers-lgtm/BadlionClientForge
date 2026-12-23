/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.badlion.a.C02022_Nj;
import net.badlion.a.C02023_Nk;
import net.badlion.a.C02024_Nl;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02106_PN;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07000_bg;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C02021_Ni {
    private static final Logger LOGGER = LogManager.getLogger(C02021_Ni.class);
    private final C02106_PN jN = new C02106_PN(9, 9);
    public boolean aAr;
    private int aAs;
    private int aAt;
    private final Map<N02865_b, N02864_a> aAu = new HashMap<N02865_b, N02864_a>();
    private final boolean aAv = C05125_db.getInstance().fr().is1_17AndUp();

    public C02021_Ni() {
        for (N02865_b n02865_b : N02865_b.values()) {
            this.aAu.put(n02865_b, new N02864_a(null));
        }
    }

    public void a(N02865_b n02865_b) {
        if (!this.Mm()) {
            return;
        }
        if (this.aAs != this.jN.getTextureWidth() || this.aAt != this.jN.getTextureHeight()) {
            this.aAs = this.jN.getTextureWidth();
            this.aAt = this.jN.getTextureHeight();
            for (N02864_a n02864_a : this.aAu.values()) {
                n02864_a.aql = true;
            }
        }
        this.aAu.get((Object)n02865_b).render();
    }

    public void a(N02865_b n02865_b, String string, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        this.aAu.get((Object)n02865_b).a(string, n, n2, n3, n4, n5, n6, n7, n8, bl);
    }

    public void a(C02024_Nl c02024_Nl, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
        this.aAu.get((Object)N02865_b.GUI_INGAME_OVERLAY).a(c02024_Nl, n, n2, n3, n4, n5, n6, n7, n8, n9, bl);
    }

    public void a(C02024_Nl c02024_Nl, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        this.a(c02024_Nl, n, n2, n3, n4, n5, n6, n7, n8, n9, true);
    }

    public boolean Mm() {
        if (this.aAr || C05125_db.getInstance().fr().is1_20_2AndUp()) {
            return false;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        boolean bl = C03637_aaX.aUz == C03637_aaX.N04710_c.HOTBAR && C03637_aaX.e(C03637_aaX.N04710_c.HOTBAR);
        return c02608_Ym.getBetterframesConfig().getFpsBoost().booleanValue() && C05125_db.iW.aez() && !bl;
    }

    public void a(String string, int[] nArray, int n, int n2) {
        this.jN.b(string, nArray, n, n2);
    }

    public void a(String string, BufferedImage bufferedImage) {
        this.jN.b(string, bufferedImage);
    }

    public boolean dj(String string) {
        return this.jN.dv(string) != null;
    }

    public void Qi() {
        this.jN.reset();
    }

    private class N02864_a {
        private List<C02024_Nl> aAw = new ArrayList<C02024_Nl>();
        private List<C02024_Nl> aqk = new ArrayList<C02024_Nl>();
        private int asO;
        private final C07000_bg aAx;
        private final C06925_aK aAy = new C06925_aK(2048);
        private boolean aql = false;

        private N02864_a() {
            this.aAy.flip();
            this.aAx = new C07000_bg(34962, 35048);
            if (C02021_Ni.this.aAv) {
                this.asO = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)this.asO);
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glEnableVertexAttribArray((int)2);
                this.aAx.aWE();
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)36, (long)0L);
                GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)36, (long)12L);
                GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)36, (long)20L);
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            }
        }

        private void render() {
            Object object;
            if (this.aAw.size() == 0) {
                return;
            }
            if (this.aql || !this.aqk.isEmpty()) {
                this.Qk();
                this.aql = false;
            }
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C02021_Ni.this.jN.Tj();
            if (C02021_Ni.this.aAv) {
                GL30.glBindVertexArray((int)this.asO);
                int n = this.aAw.size() * 6;
                object = C05125_db.jh.dc(n);
                GL15.glBindBuffer((int)34963, (int)((Pair)object).getA());
                C02023_Nk.Ql().bind();
                GL11.glDrawElements((int)4, (int)n, (int)((Pair)object).getB(), (long)0L);
                C02023_Nk.Ql().My();
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            } else {
                this.aAx.aWE();
                GL11.glEnableClientState((int)32884);
                GL11.glEnableClientState((int)32886);
                GL11.glEnableClientState((int)32888);
                GL11.glVertexPointer((int)3, (int)5126, (int)36, (long)0L);
                GL11.glTexCoordPointer((int)2, (int)5126, (int)36, (long)12L);
                GL11.glColorPointer((int)4, (int)5126, (int)36, (long)20L);
                GL11.glDrawArrays((int)7, (int)0, (int)(this.aAw.size() * 4));
                GL11.glDisableClientState((int)32888);
                GL11.glDisableClientState((int)32886);
                GL11.glDisableClientState((int)32884);
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            List<C02024_Nl> list = this.aAw;
            object = this.aqk;
            this.aqk = list;
            object.clear();
            this.aAw = object;
        }

        private void Qk() {
            this.aAy.clear();
            for (C02024_Nl c02024_Nl : this.aAw) {
                c02024_Nl.aB(C02021_Ni.this.jN.getTextureWidth(), C02021_Ni.this.jN.getTextureHeight());
                this.aAy.d(c02024_Nl.Qp());
            }
            this.aAy.flip();
            this.aAx.d(this.aAy.bBA());
            this.aAx.restore();
        }

        private void a(String string, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
            C02105_PM c02105_PM = C02021_Ni.this.jN.dv(string);
            if (c02105_PM == null) {
                return;
            }
            C02024_Nl c02024_Nl = new C02024_Nl(null, string, false);
            c02024_Nl.a(c02105_PM);
            c02024_Nl.a(n, n2, 0, n3, n4, n5, n6, n7, n8, bl);
            this.aAw.add(c02024_Nl);
            this.aql = true;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        private void a(C02024_Nl c02024_Nl, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
            boolean bl2;
            block10: {
                C02474_WK c02474_WK = c02024_Nl.Qo();
                String string = "/assets/" + c02474_WK.aiu() + "/" + c02474_WK.ait();
                try {
                    C02105_PM c02105_PM = C02021_Ni.this.jN.dv(string);
                    if (!(c02105_PM == null || c02024_Nl.Qq() != null && c02024_Nl.Qq().equals(c02105_PM))) {
                        c02024_Nl.a(c02105_PM);
                        c02024_Nl.a(n, n2, n3, n4, n5, n6, n7, n8, n9, bl);
                        this.aAw.add(c02024_Nl);
                        this.aql = true;
                        return;
                    }
                    if (c02105_PM != null) break block10;
                    C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
                    if (c02473_WJ == null) {
                        LOGGER.error("Error loading quad texture {}", (Object)c02474_WK);
                        return;
                    }
                    InputStream inputStream = c02473_WJ.getInputStream();
                    try {
                        BufferedImage bufferedImage = ImageIO.read(inputStream);
                        if (bufferedImage != null) {
                            c02105_PM = C02021_Ni.this.jN.b(string, bufferedImage);
                            c02024_Nl.a(c02105_PM);
                            c02024_Nl.a(n, n2, n3, n4, n5, n6, n7, n8, n9, bl);
                            this.aAw.add(c02024_Nl);
                            this.aql = true;
                        }
                    }
                    finally {
                        IOUtils.closeQuietly((InputStream)inputStream);
                    }
                    return;
                }
                catch (Exception exception) {
                    LOGGER.info("Error loading quad texture... {}", (Object)exception.getMessage());
                    LOGGER.catching((Throwable)exception);
                    return;
                }
            }
            this.aAw.add(c02024_Nl);
            boolean bl3 = c02024_Nl.a(n, n2, n3, n4, n5, n6, n7, n8, n9, bl);
            if (bl3) {
                this.aql = true;
            }
            if (!(bl2 = this.aqk.remove(c02024_Nl))) {
                this.aql = true;
            }
        }

        /* synthetic */ N02864_a(C02022_Nj c02022_Nj) {
            this();
        }
    }

    public static enum N02865_b {
        GUI_INGAME_OVERLAY,
        CONTAINER;

    }
}

