/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06802_dq;
import net.badlion.clientcommon.mods.render.mousestrokes.C06820_a;
import net.badlion.clientcommon.mods.render.mousestrokes.C06822_c;
import net.badlion.clientcommon.mods.render.mousestrokes.C06823_d;
import net.badlion.clientcommon.mods.render.mousestrokes.C06824_e;
import net.badlion.clientcommon.mods.render.mousestrokes.C06825_f;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02754_aBY(bpX="3.6")
public class MouseStrokes
extends C06637_aO<C06820_a> {
    @C02746_aBQ
    private final MutableDouble sensitivity = new MutableDouble(7.0);
    @C02746_aBQ
    private final C02797_aCO color = new C02797_aCO(-1);
    @C02746_aBQ
    private final MutableDouble scale = new MutableDouble(4.0);
    @C02746_aBQ
    private final MutableBoolean cps = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO cpsClickColor = new C02797_aCO(-2130706433);
    @C02746_aBQ
    private final MutableBoolean middleDot = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO middleDotColor = new C02797_aCO(-65536);
    @C02746_aBQ
    private C05112_dO graphicModeSettings = new C05112_dO();
    @C02746_aBQ
    private DotType dotType = DotType.DOT;
    private transient C05203_f ckN = null;
    private final transient C07049_cx<MutableBoolean> Pk = new C06822_c(this);

    public MouseStrokes() {
        super(C01883_LC.cW("Mouse Strokes"), C01883_LC.cW("Display your mouse movement on screen"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(128, 128);
    }

    @Override
    public void init() {
        if (this.childMods.isEmpty()) {
            this.addChild(new C06820_a(Type.TRACKER));
            this.addChild(new C06820_a(Type.LMB));
            this.addChild(new C06820_a(Type.RMB));
        }
        this.childMods.stream().filter(c06820_a -> c06820_a.mz() == null).findAny().ifPresent(c06820_a -> {
            this.box = null;
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            C05203_f c05203_f = c02608_Ym.getBoxForName(this.getName());
            c02608_Ym.removeBox(c05203_f);
            this.box = this.createDefaultBox();
            if (this.box != null) {
                this.box.setIdentifier(this.getName());
            }
        });
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.dotType = DotType.DOT;
        this.sensitivity.setValue(7.0);
        this.color.setColor(-1);
        this.color.d(C02797_aCO.N03726_a.STATIC);
        this.scale.setValue(4.0);
        this.cps.setValue(false);
        this.cpsClickColor.setColor(-2130706433);
        this.cpsClickColor.d(C02797_aCO.N03726_a.STATIC);
        this.middleDot.setValue(true);
        this.middleDotColor.setColor(-65536);
        this.middleDotColor.d(C02797_aCO.N03726_a.STATIC);
        this.graphicModeSettings = C05125_db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        super.reset();
    }

    @Override
    public C05309_h createDefaultBox() {
        Object object;
        Object object2;
        ArrayList<C05362_i> arrayList = new ArrayList<C05362_i>();
        float f2 = this.cps.booleanValue() ? 120.0f : 90.0f;
        C05362_i c05362_i = new C05362_i(0.0f, 0.0f, 1.0f, 90.0f / f2);
        C06681_bF c06681_bF = (C06681_bF)this.childMods.get(0);
        c05362_i.setIdentifier(c06681_bF.getBoxId());
        c06681_bF.g(c05362_i);
        arrayList.add(c05362_i);
        c06681_bF.a(C06647_aY.LEFT);
        c06681_bF.a(C06802_dq.TOP);
        if (this.cps.booleanValue()) {
            object2 = new C05362_i(0.0f, 91.0f / f2, 0.495f, 29.0f / f2);
            C06681_bF c06681_bF2 = (C06681_bF)this.childMods.get(1);
            ((C05362_i)object2).setIdentifier(c06681_bF2.getBoxId());
            c06681_bF2.g((C05203_f)object2);
            arrayList.add((C05362_i)object2);
            c06681_bF2.a(C06647_aY.LEFT);
            c06681_bF2.a(C06802_dq.TOP);
            C05362_i c05362_i2 = new C05362_i(0.505f, 91.0f / f2, 0.495f, 29.0f / f2);
            object = (C06681_bF)this.childMods.get(2);
            c05362_i2.setIdentifier(((C06681_bF)object).getBoxId());
            ((C06681_bF)object).g(c05362_i2);
            arrayList.add(c05362_i2);
            ((C06681_bF)object).a(C06647_aY.LEFT);
            ((C06681_bF)object).a(C06802_dq.TOP);
        }
        object2 = C05521_l.TOP_RIGHT;
        float f3 = 0.8430913f;
        float f4 = 0.0055555557f;
        if (this.ckN != null) {
            object2 = this.ckN.getQuadrant();
            f3 = this.ckN.getXPercentage();
            f4 = this.ckN.getYPercentage();
            this.ckN = null;
        }
        object = new C05309_h(arrayList, (C05521_l)((Object)object2), f3, f4, 130.0f, (int)f2, 1920, 1080);
        ((C04991_b)object).setIdentifier(this.getBoxId());
        ((C05309_h)object).setEditable(false);
        return object;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Mouse Buttons", new Object[0]), this.cps, this.Pk), new C02657_Zi(C01883_LC.b("Draw Middle Dot", new Object[0]), this.middleDot), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C06824_e(this)), new C02654_Zf<DotType>(C01883_LC.b("Dot Type", new Object[0]), this.dotType, DotType.values(), new C06825_f(this)), new C02661_Zm(C01883_LC.b("Sensitivity", new Object[0]), this.sensitivity, 1.0f, 30.0f, 0.1f), new C02661_Zm(C01883_LC.b("Scale", new Object[0]), this.scale, 1.0f, 8.0f, 0.1f), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C06823_d(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo(), mutableBoolean -> {
            for (C06820_a c06820_a : this.childMods) {
                c06820_a.getGraphicModeSettings().jo().setValue(mutableBoolean.booleanValue());
            }
        }));
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoM(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoM(), new C02659_Zk(C01883_LC.b("Dot", new Object[0]), this.color), new C02659_Zk(C01883_LC.b("Middle Dot", new Object[0]), this.middleDotColor), new C02659_Zk(C01883_LC.b("Text", new Object[0]), this.graphicModeSettings.ji()), new C02659_Zk(C01883_LC.b("Mouse Button Click", new Object[0]), this.cpsClickColor));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.color.awr();
            this.cpsClickColor.awr();
            this.middleDotColor.awr();
        }
        super.onEvent(event);
    }

    public DotType bkv() {
        return this.dotType;
    }

    protected MutableDouble bkw() {
        return this.sensitivity;
    }

    protected C02797_aCO bkx() {
        return this.color;
    }

    protected float getScale() {
        return this.scale.floatValue();
    }

    protected boolean bky() {
        return this.cps.booleanValue();
    }

    protected C02797_aCO bkz() {
        return this.cpsClickColor;
    }

    protected boolean bkA() {
        return this.middleDot.booleanValue();
    }

    protected C02797_aCO bkB() {
        return this.middleDotColor;
    }

    protected C05112_dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    static /* synthetic */ C05203_f a(MouseStrokes mouseStrokes) {
        return mouseStrokes.box;
    }

    static /* synthetic */ C05203_f a(MouseStrokes mouseStrokes, C05203_f c05203_f) {
        mouseStrokes.ckN = c05203_f;
        return mouseStrokes.ckN;
    }

    static /* synthetic */ C05203_f b(MouseStrokes mouseStrokes, C05203_f c05203_f) {
        mouseStrokes.box = c05203_f;
        return mouseStrokes.box;
    }

    static /* synthetic */ C05203_f b(MouseStrokes mouseStrokes) {
        return mouseStrokes.box;
    }

    static /* synthetic */ DotType a(MouseStrokes mouseStrokes, DotType dotType) {
        mouseStrokes.dotType = dotType;
        return mouseStrokes.dotType;
    }

    static /* synthetic */ C05112_dO c(MouseStrokes mouseStrokes) {
        return mouseStrokes.graphicModeSettings;
    }

    @C02746_aBQ
    public static enum DotType {
        DOT(C01883_LC.cW("Dot")),
        SNAKE(C01883_LC.cW("Snake"));

        String niceName;

        private DotType(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    @C02746_aBQ
    public static enum Type {
        TRACKER,
        LMB,
        RMB;

    }
}

