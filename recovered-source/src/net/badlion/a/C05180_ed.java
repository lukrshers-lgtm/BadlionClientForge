/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02954_aFM;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05113_dP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05181_ee;
import net.badlion.a.C05182_ef;
import net.badlion.a.C05183_eg;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06947_ag;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C05180_ed
implements C05113_dP,
C05294_gl {
    public static final String[] DEFAULT_SPRAYS = new String[]{"40", "", "", "", "", ""};
    private String[] sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
    private transient String[] runtimeSprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
    private C02565_Xw.N03455_a wheelKey = C02565_Xw.N03455_a.KEY_Y;
    private C02565_Xw.N03455_a spraysKey = C02565_Xw.N03455_a.KEY_U;
    private C02565_Xw.N03455_a spray1Key = C02565_Xw.N03455_a.KEY_1;
    private C02565_Xw.N03455_a spray2Key = C02565_Xw.N03455_a.KEY_2;
    private C02565_Xw.N03455_a spray3Key = C02565_Xw.N03455_a.KEY_3;
    private C02565_Xw.N03455_a spray4Key = C02565_Xw.N03455_a.KEY_4;
    private C02565_Xw.N03455_a spray5Key = C02565_Xw.N03455_a.KEY_5;
    private C02565_Xw.N03455_a spray6Key = C02565_Xw.N03455_a.KEY_6;
    private boolean migratedKeys = false;
    private C05295_gm wheelKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_Y, false, false, false);
    private C05295_gm spraysKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_U, false, false, false);
    private C05295_gm spray1Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_1, false, false, false);
    private C05295_gm spray2Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_2, false, false, false);
    private C05295_gm spray3Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_3, false, false, false);
    private C05295_gm spray4Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_4, false, false, false);
    private C05295_gm spray5Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_5, false, false, false);
    private C05295_gm spray6Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_6, false, false, false);
    private Map<String, C05295_gm> sprayKeybindConfigs = new HashMap<String, C05295_gm>();
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient N06538_a icon = new N06538_a(null, 100, 100);

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.wheelKeybind.b(this.wheelKey);
            this.spraysKeybind.b(this.spraysKey);
            this.spray1Keybind.b(this.spray1Key);
            this.spray2Keybind.b(this.spray2Key);
            this.spray3Keybind.b(this.spray3Key);
            this.spray4Keybind.b(this.spray4Key);
            this.spray5Keybind.b(this.spray5Key);
            this.spray6Keybind.b(this.spray6Key);
            this.migratedKeys = true;
        }
        this.wheelKeybind.c(C02565_Xw.N03455_a.KEY_Y);
        this.spraysKeybind.c(C02565_Xw.N03455_a.KEY_U);
        this.spray1Keybind.c(C02565_Xw.N03455_a.KEY_1);
        this.spray1Keybind.H(true);
        this.spray2Keybind.c(C02565_Xw.N03455_a.KEY_2);
        this.spray2Keybind.H(true);
        this.spray3Keybind.c(C02565_Xw.N03455_a.KEY_3);
        this.spray3Keybind.H(true);
        this.spray4Keybind.c(C02565_Xw.N03455_a.KEY_4);
        this.spray4Keybind.H(true);
        this.spray5Keybind.c(C02565_Xw.N03455_a.KEY_5);
        this.spray5Keybind.H(true);
        this.spray6Keybind.c(C02565_Xw.N03455_a.KEY_6);
        this.spray6Keybind.H(true);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Sprays", new Object[0]), C01883_LC.b("Sprays Menu", new Object[0]), this.spraysKeybind, new C05181_ee(this)), new C05296_gn(C01883_LC.b("Sprays", new Object[0]), C01883_LC.b("Sprays Wheel", new Object[0]), this.wheelKeybind, new C05182_ef(this)));
        C06947_ag c06947_ag = C05125_db.jp.cT("emote-model-manager");
        C06947_ag c06947_ag2 = C05125_db.jp.cT("cosmetic-load-generic");
        C06947_ag c06947_ag3 = C05125_db.jp.cT("try-load-cosmetics");
        List list = Stream.of(c06947_ag, c06947_ag2, c06947_ag3).filter(Objects::nonNull).collect(Collectors.toList());
        if (list.isEmpty()) {
            this.jG();
            this.validate();
        } else {
            C06917_aC.w(list).U(() -> C05125_db.minecraft.q(() -> {
                this.jG();
                this.validate();
            }));
        }
    }

    @Override
    public void validate() {
        int n;
        if (this.sprays == null) {
            this.sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
        }
        String[] stringArray = Arrays.copyOf(this.sprays, this.sprays.length);
        for (n = 0; n < stringArray.length; ++n) {
            if (this.V(stringArray[n])) continue;
            stringArray[n] = "";
        }
        for (n = stringArray.length - 1; n >= 0 && stringArray[n].equals(""); --n) {
        }
        if (n != stringArray.length - 1) {
            String[] stringArray2 = new String[n + 1];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray2.length);
            stringArray = stringArray2;
        }
        this.runtimeSprays = stringArray;
    }

    @Override
    public C05295_gm iQ() {
        return this.wheelKeybind;
    }

    @Override
    public C05295_gm iR() {
        return this.spraysKeybind;
    }

    @Override
    public C05295_gm R(int n) {
        switch (n %= 6) {
            case 0: {
                return this.spray1Keybind;
            }
            case 1: {
                return this.spray2Keybind;
            }
            case 2: {
                return this.spray3Keybind;
            }
            case 3: {
                return this.spray4Keybind;
            }
            case 4: {
                return this.spray5Keybind;
            }
            case 5: {
                return this.spray6Keybind;
            }
        }
        return null;
    }

    @Override
    public C05295_gm S(int n) {
        if ((n %= 6) >= this.runtimeSprays.length) {
            return null;
        }
        C05295_gm c05295_gm = this.sprayKeybindConfigs.get(this.runtimeSprays[n]);
        if (c05295_gm == null) {
            c05295_gm = new C05295_gm(null, false, false, false);
            this.sprayKeybindConfigs.put(this.runtimeSprays[n], c05295_gm);
        }
        return c05295_gm;
    }

    @Override
    public String U(int n) {
        if (n < 0 || n >= this.runtimeSprays.length) {
            return "";
        }
        return this.runtimeSprays[n];
    }

    public void d(int n, String string) {
        if (n < 0) {
            return;
        }
        if (!this.V(string) && !string.isEmpty()) {
            return;
        }
        if (n >= this.sprays.length) {
            String[] stringArray = new String[n + 1];
            System.arraycopy(this.sprays, 0, stringArray, 0, this.sprays.length);
            for (int i = this.sprays.length; i < stringArray.length; ++i) {
                stringArray[i] = "";
            }
            this.sprays = stringArray;
        }
        this.sprays[n] = string;
        this.validate();
        C05125_db.getInstance().getModProfileManager().aof();
    }

    private void jG() {
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return;
        }
        for (C02804_aCV object : c06869_a.buL()) {
            C02952_aFK c02952_aFK;
            if (object.brw() != C03374_aNI.SPRAY || (c02952_aFK = C05125_db.getInstance().eY().bsF().bwK().get(object.brv())) == null || this.sprayKeybindConfigs.get("" + c02952_aFK.brv()) != null) continue;
            this.sprayKeybindConfigs.put("" + c02952_aFK.brv(), new C05295_gm(null, false, false, false));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C05295_gm> entry : this.sprayKeybindConfigs.entrySet()) {
            arrayList.add(new C05296_gn(C01883_LC.b("Sprays", new Object[0]), entry.getKey(), entry.getValue(), new C05183_eg(this, entry), false));
        }
        C05125_db.jI.a(arrayList.toArray(new C05296_gn[0]));
    }

    @Override
    public void c(int n, String string) {
        this.d(n, string);
    }

    @Override
    public String T(String string) {
        C02952_aFK c02952_aFK = this.Z(string);
        return c02952_aFK == null ? string : c02952_aFK.bwk();
    }

    @Override
    public C06353_a U(String string) {
        try {
            this.icon.oK = new C02804_aCV(Integer.parseInt(string), C03374_aNI.SPRAY, null);
        }
        catch (Exception exception) {
            this.icon.oK = null;
        }
        return this.icon;
    }

    public C02952_aFK Z(String string) {
        try {
            return C05125_db.getInstance().eY().bsF().bwK().get(Integer.parseInt(string));
        }
        catch (Exception exception) {
            return null;
        }
    }

    public C02952_aFK W(int n) {
        return this.Z(this.U(n));
    }

    @Override
    public int iT() {
        return this.runtimeSprays.length;
    }

    @Override
    public boolean V(String string) {
        try {
            return C02954_aFM.X(Integer.parseInt(string));
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Override
    public Collection<String> iU() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Integer n : C05125_db.getInstance().eY().bsF().bwK().keySet()) {
            arrayList.add(n.toString());
        }
        return arrayList;
    }

    public boolean isEnabled() {
        return this.enabled.booleanValue();
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    static /* synthetic */ String[] a(C05180_ed c05180_ed) {
        return c05180_ed.runtimeSprays;
    }

    private class N06538_a
    extends C06353_a {
        public C02804_aCV oK;

        public N06538_a(C02804_aCV c02804_aCV, int n, int n2) {
            super(null, n, n2);
            this.oK = c02804_aCV;
        }

        @Override
        protected boolean jH() {
            return this.oK != null;
        }

        @Override
        public boolean jI() {
            C05125_db.iW.adU();
            return C05125_db.getInstance().eY().Q(this.oK);
        }
    }
}

