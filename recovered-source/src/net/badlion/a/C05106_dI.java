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
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05107_dJ;
import net.badlion.a.C05108_dK;
import net.badlion.a.C05109_dL;
import net.badlion.a.C05113_dP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06947_ag;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C05106_dI
implements C05113_dP,
C05294_gl {
    public static final String[] DEFAULT_EMOTES = new String[]{"default", "", "", "", "", ""};
    private String[] emotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
    private transient String[] runtimeEmotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
    private C02565_Xw.N03455_a wheelKey = C02565_Xw.N03455_a.KEY_B;
    private C02565_Xw.N03455_a emotesKey = C02565_Xw.N03455_a.KEY_H;
    private C02565_Xw.N03455_a emote1Key = C02565_Xw.N03455_a.KEY_1;
    private C02565_Xw.N03455_a emote2Key = C02565_Xw.N03455_a.KEY_2;
    private C02565_Xw.N03455_a emote3Key = C02565_Xw.N03455_a.KEY_3;
    private C02565_Xw.N03455_a emote4Key = C02565_Xw.N03455_a.KEY_4;
    private C02565_Xw.N03455_a emote5Key = C02565_Xw.N03455_a.KEY_5;
    private C02565_Xw.N03455_a emote6Key = C02565_Xw.N03455_a.KEY_6;
    private boolean migratedKeys = false;
    private C05295_gm wheelKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_B, false, false, false);
    private C05295_gm emotesKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_H, false, false, false);
    private C05295_gm emote1Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_1, false, false, false);
    private C05295_gm emote2Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_2, false, false, false);
    private C05295_gm emote3Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_3, false, false, false);
    private C05295_gm emote4Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_4, false, false, false);
    private C05295_gm emote5Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_5, false, false, false);
    private C05295_gm emote6Keybind = new C05295_gm(C02565_Xw.N03455_a.KEY_6, false, false, false);
    private Map<String, C05295_gm> emoteKeybindConfigs = new HashMap<String, C05295_gm>();
    private MutableBoolean enabled = new MutableBoolean(true);
    private List<String> infiniteEmotes = new ArrayList<String>();

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.wheelKeybind.b(this.wheelKey);
            this.emotesKeybind.b(this.emotesKey);
            this.emote1Keybind.b(this.emote1Key);
            this.emote2Keybind.b(this.emote2Key);
            this.emote3Keybind.b(this.emote3Key);
            this.emote4Keybind.b(this.emote4Key);
            this.emote5Keybind.b(this.emote5Key);
            this.emote6Keybind.b(this.emote6Key);
            this.migratedKeys = true;
        }
        this.wheelKeybind.c(C02565_Xw.N03455_a.KEY_B);
        this.emotesKeybind.c(C02565_Xw.N03455_a.KEY_H);
        this.emote1Keybind.c(C02565_Xw.N03455_a.KEY_1);
        this.emote1Keybind.H(true);
        this.emote2Keybind.c(C02565_Xw.N03455_a.KEY_2);
        this.emote2Keybind.H(true);
        this.emote3Keybind.c(C02565_Xw.N03455_a.KEY_3);
        this.emote3Keybind.H(true);
        this.emote4Keybind.c(C02565_Xw.N03455_a.KEY_4);
        this.emote4Keybind.H(true);
        this.emote5Keybind.c(C02565_Xw.N03455_a.KEY_5);
        this.emote5Keybind.H(true);
        this.emote6Keybind.c(C02565_Xw.N03455_a.KEY_6);
        this.emote6Keybind.H(true);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Emotes", new Object[0]), C01883_LC.b("Emotes Menu", new Object[0]), this.emotesKeybind, new C05107_dJ(this)), new C05296_gn(C01883_LC.b("Emotes", new Object[0]), C01883_LC.b("Emotes Wheel", new Object[0]), this.wheelKeybind, new C05108_dK(this)));
        C06947_ag c06947_ag = C05125_db.jp.cT("emote-model-manager");
        C06947_ag c06947_ag2 = C05125_db.jp.cT("cosmetic-load-generic");
        C06947_ag c06947_ag3 = C05125_db.jp.cT("try-load-cosmetics");
        List list = Stream.of(c06947_ag, c06947_ag2, c06947_ag3).filter(Objects::nonNull).collect(Collectors.toList());
        if (list.isEmpty()) {
            this.iS();
            this.validate();
        } else {
            C06917_aC.w(list).U(() -> C05125_db.minecraft.q(() -> {
                this.iS();
                this.validate();
            }));
        }
    }

    @Override
    public void validate() {
        int n;
        if (this.emotes == null) {
            this.emotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
        }
        String[] stringArray = Arrays.copyOf(this.emotes, this.emotes.length);
        for (n = 0; n < stringArray.length; ++n) {
            if (C05186_ej.V(stringArray[n])) continue;
            stringArray[n] = "";
        }
        for (n = stringArray.length - 1; n >= 0 && stringArray[n].equals(""); --n) {
        }
        if (n != stringArray.length - 1) {
            String[] stringArray2 = new String[n + 1];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray2.length);
            stringArray = stringArray2;
        }
        this.runtimeEmotes = stringArray;
    }

    @Override
    public C05295_gm iQ() {
        return this.wheelKeybind;
    }

    @Override
    public C05295_gm iR() {
        return this.emotesKeybind;
    }

    @Override
    public C05295_gm R(int n) {
        switch (n %= 6) {
            case 0: {
                return this.emote1Keybind;
            }
            case 1: {
                return this.emote2Keybind;
            }
            case 2: {
                return this.emote3Keybind;
            }
            case 3: {
                return this.emote4Keybind;
            }
            case 4: {
                return this.emote5Keybind;
            }
            case 5: {
                return this.emote6Keybind;
            }
        }
        return null;
    }

    @Override
    public C05295_gm S(int n) {
        if ((n %= 6) >= this.runtimeEmotes.length) {
            return null;
        }
        C05295_gm c05295_gm = this.emoteKeybindConfigs.get(this.runtimeEmotes[n]);
        if (c05295_gm == null) {
            c05295_gm = new C05295_gm(null, false, false, false);
            this.emoteKeybindConfigs.put(this.runtimeEmotes[n], c05295_gm);
        }
        return c05295_gm;
    }

    public String T(int n) {
        if (n < 0 || n >= this.runtimeEmotes.length) {
            return "";
        }
        return this.runtimeEmotes[n];
    }

    @Override
    public String U(int n) {
        return this.T(n);
    }

    public void b(int n, String string) {
        if (n < 0) {
            return;
        }
        if (!C05186_ej.V(string) && !string.isEmpty()) {
            return;
        }
        if (n >= this.emotes.length) {
            String[] stringArray = new String[n + 1];
            System.arraycopy(this.emotes, 0, stringArray, 0, this.emotes.length);
            for (int i = this.emotes.length; i < stringArray.length; ++i) {
                stringArray[i] = "";
            }
            this.emotes = stringArray;
        }
        if (C05125_db.getInstance().fk().oT.contains(string) || string.isEmpty()) {
            this.emotes[n] = string;
            this.validate();
            C05125_db.getInstance().getModProfileManager().aof();
        }
    }

    private void iS() {
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return;
        }
        List<C02804_aCV> list = c06869_a.i(C03374_aNI.EMOTE);
        for (C02804_aCV object : list) {
            Emote emote = C05125_db.getInstance().fk().Z(object.brv());
            if (emote == null || this.emoteKeybindConfigs.get(emote.id) != null) continue;
            this.emoteKeybindConfigs.put(emote.id, new C05295_gm(null, false, false, false));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C05295_gm> entry : this.emoteKeybindConfigs.entrySet()) {
            if (!C05186_ej.V(entry.getKey())) continue;
            arrayList.add(new C05296_gn(C01883_LC.b("Emotes", new Object[0]), entry.getKey(), entry.getValue(), new C05109_dL(this, entry), false));
        }
        C05125_db.jI.a(arrayList.toArray(new C05296_gn[0]));
    }

    @Override
    public void c(int n, String string) {
        this.b(n, string);
    }

    @Override
    public String T(String string) {
        return C05125_db.getInstance().fk().ab(string);
    }

    @Override
    public C06353_a U(String string) {
        Emote emote = C05125_db.getInstance().fk().ad(string);
        return emote == null ? null : emote.icon;
    }

    @Override
    public int iT() {
        return this.runtimeEmotes.length;
    }

    @Override
    public boolean V(String string) {
        return C05186_ej.V(string);
    }

    @Override
    public Collection<String> iU() {
        return C05125_db.getInstance().fk().oT;
    }

    public boolean isEnabled() {
        return this.enabled.booleanValue();
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public String[] iV() {
        return this.emotes;
    }

    public List<String> iW() {
        return this.infiniteEmotes;
    }

    public boolean W(String string) {
        return this.infiniteEmotes.contains(string) || C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAllEmotesInfinite().getValue() != false;
    }

    public void X(String string) {
        this.infiniteEmotes.add(string);
    }

    public void Y(String string) {
        this.infiniteEmotes.remove(string);
    }

    static /* synthetic */ String[] a(C05106_dI c05106_dI) {
        return c05106_dI.runtimeEmotes;
    }
}

