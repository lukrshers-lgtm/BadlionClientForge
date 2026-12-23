/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import net.badlion.a.C01730_II;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04967_azc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05267_gK;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06211_yA;
import net.badlion.a.C06212_yB;
import net.badlion.a.C06217_yG;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06262_yz
extends C06309_zt {
    private static final Logger LOGGER = LogManager.getLogger(C06262_yz.class);
    private static final C01807_Jg Tt = new C01807_Jg(3.0f, C06260_yx.Tl);
    private static final C01809_Ji Tu = new C01809_Ji(10.0f);
    private static final C02797_aCO Tv = new C02797_aCO(-11513776);
    private String Tw = null;

    public C06262_yz(C04967_azc c04967_azc, boolean bl) {
        this.a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.FORCE, C06312_zw.N07718_d.FORCE));
        this.s(69.0f, 69.0f);
        this.P(100.0f);
        C06211_yA c06211_yA = new C06211_yA(this, (C05270_gN)new C05267_gK(this.a(c04967_azc)), c04967_azc, bl);
        int n = c06211_yA.getLayer();
        c06211_yA.aH(c06211_yA.getLayer() + 1);
        c06211_yA.Ca().aH(n);
        c06211_yA.Ca().d(() -> {
            boolean bl2 = c06211_yA.tl() && bl;
            boolean bl3 = c04967_azc.bnj();
            boolean bl4 = c04967_azc.bni();
            return bl2 || bl3 || bl4 ? Tv : null;
        });
        c06211_yA.p(68.0f, 68.0f);
        c06211_yA.a(Tu);
        c06211_yA.a(new C01807_Jg(false));
        c06211_yA.Ca().bU("transparent-icon-button-btn-icon");
        c06211_yA.Ca().a(new C01809_Ji(4.0f));
        c06211_yA.Ca().p(54.0f, 54.0f);
        c06211_yA.Ca().O(7.5f);
        c06211_yA.Ca().R(1.5f);
        c06211_yA.Ca().nx();
        c06211_yA.nx();
        if (bl) {
            c06211_yA.y(new C01730_II(C01883_LC.b("Click to Ban {0}", c04967_azc.bnF().get().getUsername()), new String[0]));
            c06211_yA.f(() -> C05125_db.getInstance().fI().c(new C06217_yG(c04967_azc), true));
        }
        this.y(c06211_yA);
        this.y((C06310_zu<?>)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.FORCE, C06312_zw.N07718_d.FORCE))).a(C01872_Ks.N02669_a.CENTER)).h(68.0f, 50.0f, 68.0f, 50.0f)).O(4.0f)).y((C06310_zu)((C05269_gM)((C05269_gM)new C06212_yB(this, c04967_azc.bnF().get().getUsername()).bT("voice-text-content-style")).a(C01872_Ks.N02669_a.CENTER)).od()));
    }

    private String a(C04967_azc c04967_azc) {
        String string = C05272_gP.uA.nz();
        if (!c04967_azc.bnF().isPresent()) {
            LOGGER.info("No peer data for {} {}", (Object)c04967_azc.getHandle(), (Object)c04967_azc.bnE());
            return string;
        }
        try {
            byte[] byArray = Base64.decodeBase64((String)c04967_azc.bnF().get().bnM());
            BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(byArray));
            if (bufferedImage != null) {
                C07058_j c07058_j = C05125_db.jl;
                this.Tw = string = "voice_user_icon" + c04967_azc.bnE();
                if (!c07058_j.isRegistered(string)) {
                    c07058_j.e(string, bufferedImage);
                }
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load user skin head {}", (Object)c04967_azc.toString(), (Object)exception);
        }
        return string;
    }

    @Override
    public void nQ() {
        if (this.Tw != null) {
            C05125_db.jl.mg(this.Tw);
            this.Tw = null;
        }
        super.nQ();
    }

    static /* synthetic */ C01807_Jg zi() {
        return Tt;
    }

    static /* synthetic */ C01809_Ji zj() {
        return Tu;
    }
}

