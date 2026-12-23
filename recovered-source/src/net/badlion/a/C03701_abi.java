/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06937_aW;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

@C02754_aBY(bpX="3.18.2")
public class C03701_abi
extends C02615_Yt {
    @C02746_aBQ
    private MutableFloat itemSize = new MutableFloat(1.0f);
    @C02746_aBQ
    private MutableFloat itemPosX = new MutableFloat(1.0f);
    @C02746_aBQ
    private MutableFloat itemPosY = new MutableFloat(1.0f);
    @C02746_aBQ
    private MutableFloat itemPosZ = new MutableFloat(1.0f);
    @C02746_aBQ
    private MutableBoolean ignoreHaste = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean scaleSwing = new MutableBoolean(false);
    @C02746_aBQ
    private MutableFloat rotateYaw = new MutableFloat(0.0f);
    @C02746_aBQ
    private MutableFloat rotatePitch = new MutableFloat(0.0f);
    @C02746_aBQ
    private MutableFloat rotateRoll = new MutableFloat(0.0f);
    @C02746_aBQ
    private MutableFloat swingSpeed = new MutableFloat(1.0f);
    @C02746_aBQ
    private final Map<String, N04789_a> customItemSettingsMap = new LinkedHashMap<String, N04789_a>();
    private transient C02444_Vh aUF;

    public C03701_abi() {
        super(C01883_LC.cW("Item Size"), C01883_LC.cW("Change the appearance of held items in first person."), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(58, 58);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Global", new Object[0]));
        C02587_YR c02587_YR2 = c02587_YR.fi(C01883_LC.b("Size", new Object[0]));
        c02587_YR2.a(new C02661_Zm(C01883_LC.b("Item Size", new Object[0]), this.itemSize, 0.2f, 1.5f, 0.01f), new C02657_Zi(C01883_LC.b("Scale Swing", new Object[0]), this.scaleSwing, this.refreshSettingsPageCallback()));
        C02587_YR c02587_YR3 = c02587_YR.fi(C01883_LC.b("Position", new Object[0]));
        c02587_YR3.a(new C02661_Zm(C01883_LC.b("X Position", new Object[0]), this.itemPosX, 0.0f, 2.0f, 0.01f), new C02661_Zm(C01883_LC.b("Y Position", new Object[0]), this.itemPosY, 0.0f, 2.0f, 0.01f), new C02661_Zm(C01883_LC.b("Z Position", new Object[0]), this.itemPosZ, 0.0f, 2.0f, 0.01f));
        C02587_YR c02587_YR4 = c02587_YR.fi(C01883_LC.b("Rotation", new Object[0]));
        c02587_YR4.a(new C02661_Zm(C01883_LC.b("Yaw Rotation", new Object[0]), this.rotateYaw, -1.0f, 1.0f, 0.01f), new C02661_Zm(C01883_LC.b("Pitch Rotation", new Object[0]), this.rotatePitch, -1.0f, 1.0f, 0.01f), new C02661_Zm(C01883_LC.b("Roll Rotation", new Object[0]), this.rotateRoll, -1.0f, 1.0f, 0.01f));
        C02587_YR c02587_YR5 = c02587_YR.fi(C01883_LC.b("Swing", new Object[0]));
        c02587_YR5.a(new C02657_Zi(C01883_LC.b("Ignore Haste", new Object[0]), this.ignoreHaste), new C02661_Zm(C01883_LC.b("Swing Speed", new Object[0]), this.swingSpeed, 0.25f, 3.0f, 0.25f));
        C02587_YR c02587_YR6 = c02585_YP.fg(C01883_LC.b("Custom Items", new Object[0]));
        ArrayList<N04789_a> arrayList = new ArrayList<N04789_a>(this.customItemSettingsMap.values());
        c02587_YR6.K(new C01565_FC(this, f3, arrayList, c03080_aHg -> {
            if (c03080_aHg instanceof N04789_a) {
                this.customItemSettingsMap.remove(((N04789_a)c03080_aHg).itemKey);
                this.refreshSettingsPage();
            }
        }, (c03080_aHg, f2) -> {
            if (!(c03080_aHg instanceof N04789_a)) {
                return new ArrayList();
            }
            N04789_a n04789_a = (N04789_a)c03080_aHg;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Item", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                try {
                    String string2;
                    String string3;
                    C02442_Vf c02442_Vf;
                    String string4 = string.toLowerCase(Locale.ROOT).replace(" ", "_");
                    C02444_Vh c02444_Vh = C06937_aW.H(string4, 0);
                    if (c02444_Vh.isEmpty() && (c02444_Vh = C06937_aW.H(string4 = this.fo(string4), 0)).isEmpty()) {
                        c02444_Vh = C05125_db.minecraft.UX().c(string4, 1, 0);
                    }
                    if (!c02444_Vh.isEmpty() && (c02442_Vf = c02444_Vh.kC()) != null && c02442_Vf.aaq() != 0 && !(string3 = n04789_a.aqM()).equals(string2 = this.p(c02444_Vh))) {
                        n04789_a.fp(string2);
                        this.refreshSettingsPage();
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
            })).ck(n04789_a.apw())}));
            arrayList.add(new C01312_AO("mod-list-options-option-sub-option-button", C01883_LC.b("Use held item", new Object[0])).f(() -> {
                C02442_Vf c02442_Vf;
                C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
                if (!c02444_Vh.isEmpty() && (c02442_Vf = c02444_Vh.kC()) != null && c02442_Vf.aaq() != 0) {
                    n04789_a.fp(this.p(c02444_Vh));
                    this.refreshSettingsPage();
                }
            }));
            arrayList.add(new C01331_Ah(C01883_LC.b("Size", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(C01883_LC.b("Item Size", new Object[0]), f2.floatValue(), 0.2f, 1.5f, n04789_a.itemSize));
            arrayList.add(this.a("Scale Swing", f2.floatValue(), n04789_a.scaleSwing));
            arrayList.add(new C01331_Ah(C01883_LC.b("Position", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(C01883_LC.b("X Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, n04789_a.itemPosX));
            arrayList.add(this.a(C01883_LC.b("Y Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, n04789_a.itemPosY));
            arrayList.add(this.a(C01883_LC.b("Z Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, n04789_a.itemPosZ));
            arrayList.add(new C01331_Ah(C01883_LC.b("Rotation", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(C01883_LC.b("Yaw Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, n04789_a.rotateYaw));
            arrayList.add(this.a(C01883_LC.b("Pitch Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, n04789_a.rotatePitch));
            arrayList.add(this.a(C01883_LC.b("Roll Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, n04789_a.rotateRoll));
            arrayList.add(new C01331_Ah(C01883_LC.b("Swing", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a("Ignore Haste", f2.floatValue(), n04789_a.ignoreHaste));
            arrayList.add(this.a(C01883_LC.b("Swing Speed", new Object[0]), f2.floatValue(), 0.25f, 3.0f, 0.25f, n04789_a.swingSpeed));
            return arrayList;
        }));
        c02587_YR6.a(C01883_LC.b("Add Custom Item", new Object[0]), () -> {
            N04789_a n04789_a = this.aqx();
            this.customItemSettingsMap.put(n04789_a.itemKey, n04789_a);
            this.refreshSettingsPage();
        });
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.itemSize.setValue(1.0f);
        this.scaleSwing.setValue(false);
        this.itemPosX.setValue(1.0f);
        this.itemPosY.setValue(1.0f);
        this.itemPosZ.setValue(1.0f);
        this.rotateYaw.setValue(0.0f);
        this.rotatePitch.setValue(0.0f);
        this.rotateRoll.setValue(0.0f);
        this.ignoreHaste.setValue(false);
        this.swingSpeed.setValue(1.0f);
        this.customItemSettingsMap.clear();
        super.reset();
    }

    public void cI(float f2) {
        this.cK(f2).ifPresent(c02444_Vh -> {
            Optional<N04789_a> optional = this.fn(this.p((C02444_Vh)c02444_Vh));
            if (optional.isPresent() && optional.get().isEnabled()) {
                optional.get().aqN();
            } else {
                float f2 = this.itemPosX.floatValue() - 1.0f;
                float f3 = this.itemPosY.floatValue() - 1.0f;
                float f4 = this.itemPosZ.floatValue() - 1.0f;
                C05125_db.iW.s(f2, f3, f4);
            }
        });
    }

    public void cJ(float f2) {
        this.cK(f2).ifPresent(c02444_Vh -> {
            Optional<N04789_a> optional = this.fn(this.p((C02444_Vh)c02444_Vh));
            if (optional.isPresent() && optional.get().isEnabled()) {
                optional.get().aqO();
            } else {
                float f2 = this.itemSize.floatValue();
                C05125_db.iW.r(f2, f2, f2);
                float f3 = 180.0f * this.rotateYaw.floatValue();
                C05125_db.iW.A(f3, 0.0f, 1.0f, 0.0f);
                float f4 = 180.0f * this.rotatePitch.floatValue();
                C05125_db.iW.A(f4, 0.0f, 0.0f, 1.0f);
                float f5 = 180.0f * this.rotateRoll.floatValue();
                C05125_db.iW.A(f5, 1.0f, 0.0f, 0.0f);
            }
        });
    }

    public int n(C02367_UJ c02367_UJ) {
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        if (c02374_UQ == null) {
            return -1;
        }
        C02447_Vk c02447_Vk = c02402_Us.Vf().cV(3);
        C02447_Vk c02447_Vk2 = c02402_Us.Vf().cV(4);
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (this.isEnabled() && c02402_Us.getGameSettings().ahg() == 0 && c02367_UJ.WM().equals(c02374_UQ.WM()) && !c02444_Vh.isEmpty()) {
            Optional<N04789_a> optional = this.fn(this.p(c02444_Vh));
            boolean bl = this.ignoreHaste.booleanValue();
            float f2 = this.swingSpeed.floatValue();
            if (optional.isPresent()) {
                N04789_a n04789_a = optional.get();
                bl = n04789_a.ignoreHaste.booleanValue();
                f2 = n04789_a.swingSpeed.floatValue();
            }
            int n = 6;
            if (!bl && c02374_UQ.a(c02447_Vk)) {
                n -= 1 + c02374_UQ.b(c02447_Vk).aka();
            } else if (!bl && c02374_UQ.a(c02447_Vk2)) {
                n += (1 + c02374_UQ.b(c02447_Vk2).aka()) * 2;
            }
            return (int)((float)n / f2);
        }
        return -1;
    }

    public float aqu() {
        if (!this.isEnabled()) {
            return 1.0f;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 1.0f;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (c02444_Vh.isEmpty()) {
            return 1.0f;
        }
        Optional<N04789_a> optional = this.fn(this.p(c02444_Vh));
        return optional.map(N04789_a::aqv).orElseGet(this::aqv).floatValue();
    }

    private float aqv() {
        if (!this.scaleSwing.booleanValue()) {
            return 1.0f;
        }
        return this.itemSize.floatValue();
    }

    private Optional<C02444_Vh> cK(float f2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return Optional.empty();
        }
        if (this.aUF == null || f2 < 0.1f) {
            this.aUF = c02374_UQ.YL();
        }
        return this.aUF.isEmpty() ? Optional.empty() : Optional.of(this.aUF);
    }

    public Optional<N04789_a> o(C02444_Vh c02444_Vh) {
        return this.fn(this.p(c02444_Vh));
    }

    private Optional<N04789_a> fn(String string) {
        N04789_a n04789_a = this.customItemSettingsMap.get(string);
        if (n04789_a != null) {
            return Optional.of(n04789_a);
        }
        return Optional.empty();
    }

    private Optional<N04789_a> aqw() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return Optional.empty();
        }
        C02444_Vh c02444_Vh = this.aUF;
        if (c02444_Vh == null || c02444_Vh.isEmpty()) {
            return Optional.empty();
        }
        return this.fn(this.p(c02444_Vh));
    }

    private String p(C02444_Vh c02444_Vh) {
        String string = c02444_Vh.aaG().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        return this.fo(string);
    }

    private String fo(String string) {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (c02749_aBT.is1_14AndUp()) {
            switch (string) {
                case "enchanted_golden_apple": {
                    string = "golden_apple";
                    break;
                }
                case "oak_planks": 
                case "spruce_planks": 
                case "birch_planks": 
                case "jungle_planks": 
                case "acacia_planks": 
                case "dark_oak_planks": {
                    string = "planks";
                    break;
                }
                case "oak_log": 
                case "spruce_log": 
                case "birch_log": 
                case "jungle_log": 
                case "acacia_log": 
                case "dark_oak_log": {
                    string = "log";
                    break;
                }
                case "splash_potion": {
                    string = "potion";
                }
            }
        } else {
            switch (string) {
                case "splash_potion": {
                    string = "potion";
                    break;
                }
                case "oak_wood": 
                case "spruce_wood": 
                case "birch_wood": 
                case "jungle_wood": 
                case "acacia_wood": 
                case "dark_oak_wood": {
                    string = "log";
                    break;
                }
                case "oak_wood_planks": 
                case "spruce_wood_planks": 
                case "birch_wood_planks": 
                case "jungle_wood_planks": 
                case "acacia_wood_planks": 
                case "dark_oak_wood_planks": {
                    string = "planks";
                    break;
                }
            }
        }
        return string;
    }

    private C06310_zu<?> a(String string, float f2, float f3, float f4, MutableFloat mutableFloat) {
        return this.a(string, f2, f3, f4, 0.01f, mutableFloat);
    }

    private C06310_zu<?> a(String string, float f3, float f4, float f5, float f6, MutableFloat mutableFloat) {
        return ((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f3 - 20.0f, 30.0f, f3 - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(string).bT("mod-list-options-option-sub-option-label"), ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> mutableFloat.setValue(f2)).bT("mod-option-slider")).D(f4, f5)).aM(f6)).aN(mutableFloat.floatValue())});
    }

    private C06310_zu<?> a(String string, float f2, MutableBoolean mutableBoolean) {
        return ((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(mutableBoolean).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")});
    }

    private N04789_a aqx() {
        N04789_a n04789_a = new N04789_a();
        n04789_a.setEnabled(true);
        n04789_a.itemSize.setValue((Number)this.itemSize.getValue());
        n04789_a.itemPosX.setValue(this.itemPosX.floatValue());
        n04789_a.itemPosY.setValue(this.itemPosY.floatValue());
        n04789_a.itemPosZ.setValue(this.itemPosZ.floatValue());
        n04789_a.ignoreHaste.setValue(this.ignoreHaste.getValue());
        n04789_a.scaleSwing.setValue(this.scaleSwing.getValue());
        n04789_a.rotateYaw.setValue((Number)this.rotateYaw.getValue());
        n04789_a.rotatePitch.setValue((Number)this.rotatePitch.getValue());
        n04789_a.rotateRoll.setValue((Number)this.rotateRoll.getValue());
        n04789_a.swingSpeed.setValue((Number)this.swingSpeed.getValue());
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return n04789_a;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (!c02444_Vh.isEmpty()) {
            n04789_a.fp(this.p(c02444_Vh));
        }
        return n04789_a;
    }

    public MutableFloat aqy() {
        MutableFloat mutableFloat = this.itemSize;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().itemSize;
        }
        return mutableFloat;
    }

    public MutableFloat aqz() {
        MutableFloat mutableFloat = this.itemPosX;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().itemPosX;
        }
        return mutableFloat;
    }

    public MutableFloat aqA() {
        MutableFloat mutableFloat = this.itemPosY;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().itemPosY;
        }
        return mutableFloat;
    }

    public MutableFloat aqB() {
        MutableFloat mutableFloat = this.itemPosZ;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().itemPosZ;
        }
        return mutableFloat;
    }

    public MutableBoolean aqC() {
        MutableBoolean mutableBoolean = this.ignoreHaste;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().ignoreHaste;
        }
        return mutableBoolean;
    }

    public MutableBoolean aqD() {
        MutableBoolean mutableBoolean = this.scaleSwing;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().scaleSwing;
        }
        return mutableBoolean;
    }

    public MutableFloat aqE() {
        MutableFloat mutableFloat = this.rotateYaw;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().rotateYaw;
        }
        return mutableFloat;
    }

    public MutableFloat aqF() {
        MutableFloat mutableFloat = this.rotatePitch;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().rotatePitch;
        }
        return mutableFloat;
    }

    public MutableFloat aqG() {
        MutableFloat mutableFloat = this.rotateRoll;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().rotateRoll;
        }
        return mutableFloat;
    }

    public MutableFloat aqH() {
        MutableFloat mutableFloat = this.swingSpeed;
        Optional<N04789_a> optional = this.aqw();
        if (optional.isPresent()) {
            return optional.get().swingSpeed;
        }
        return mutableFloat;
    }

    public C02444_Vh aqI() {
        return this.aUF;
    }

    public void q(C02444_Vh c02444_Vh) {
        this.aUF = c02444_Vh;
    }

    public static class N04789_a
    implements C03080_aHg {
        @C02746_aBQ
        private String itemKey = "golden_apple";
        @C02746_aBQ
        private MutableFloat itemSize = new MutableFloat(1.0f);
        @C02746_aBQ
        private MutableFloat itemPosX = new MutableFloat(1.0f);
        @C02746_aBQ
        private MutableFloat itemPosY = new MutableFloat(1.0f);
        @C02746_aBQ
        private MutableFloat itemPosZ = new MutableFloat(1.0f);
        @C02746_aBQ
        private MutableBoolean ignoreHaste = new MutableBoolean(false);
        @C02746_aBQ
        private MutableBoolean scaleSwing = new MutableBoolean(false);
        @C02746_aBQ
        private MutableFloat rotateYaw = new MutableFloat(0.0f);
        @C02746_aBQ
        private MutableFloat rotatePitch = new MutableFloat(0.0f);
        @C02746_aBQ
        private MutableFloat rotateRoll = new MutableFloat(0.0f);
        @C02746_aBQ
        private MutableFloat swingSpeed = new MutableFloat(1.0f);
        @C02746_aBQ
        private boolean enabled;
        private transient boolean subMenuOpen = false;
        private transient boolean confirmingDeletion = false;

        @Override
        public boolean isEnabled() {
            return this.enabled;
        }

        @Override
        public void setEnabled(boolean bl) {
            this.enabled = bl;
        }

        public float aqv() {
            if (!this.scaleSwing.booleanValue()) {
                return 1.0f;
            }
            return this.itemSize.floatValue();
        }

        @Override
        public String apw() {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : this.itemKey.split("_")) {
                stringBuilder.append(StringUtils.capitalize((String)string)).append(" ");
            }
            return stringBuilder.toString().trim();
        }

        @Override
        public String aqJ() {
            return this.apw();
        }

        @Override
        public String getName() {
            return "ItemSize-Item-" + this.itemKey;
        }

        @Override
        public void setName(String string) {
        }

        @Override
        public boolean aqK() {
            return this.subMenuOpen;
        }

        @Override
        public void eH(boolean bl) {
            this.subMenuOpen = bl;
        }

        @Override
        public boolean aqL() {
            return this.confirmingDeletion;
        }

        @Override
        public void eI(boolean bl) {
            this.confirmingDeletion = bl;
        }

        public String aqM() {
            return this.itemKey;
        }

        public void fp(String string) {
            this.itemKey = string;
        }

        public void aqN() {
            float f2 = this.itemPosX.floatValue() - 1.0f;
            float f3 = this.itemPosY.floatValue() - 1.0f;
            float f4 = this.itemPosZ.floatValue() - 1.0f;
            C05125_db.iW.s(f2, f3, f4);
        }

        public void aqO() {
            float f2 = this.itemSize.floatValue();
            C05125_db.iW.r(f2, f2, f2);
            float f3 = 180.0f * this.rotateYaw.floatValue();
            C05125_db.iW.A(f3, 0.0f, 1.0f, 0.0f);
            float f4 = 180.0f * this.rotatePitch.floatValue();
            C05125_db.iW.A(f4, 0.0f, 0.0f, 1.0f);
            float f5 = 180.0f * this.rotateRoll.floatValue();
            C05125_db.iW.A(f5, 1.0f, 0.0f, 0.0f);
        }
    }
}

