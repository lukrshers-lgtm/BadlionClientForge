/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.settings;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02468_WE;
import net.badlion.a.C03559_aQi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05245_fp;
import net.badlion.a.C06223_yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06930_aP;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IntHashMap;
import org.lwjgl.input.Keyboard;

public class KeyBinding
implements Comparable<KeyBinding> {
    public static final IntHashMap<KeyBinding> hash = new IntHashMap();
    private static final List<KeyBinding> keybindArray = Lists.newArrayList();
    private static final Set<String> keybindSet = Sets.newHashSet();
    private final String keyDescription;
    private final int keyCodeDefault;
    private final String keyCategory;
    private int keyCode;
    private boolean pressed;
    private int pressTime;
    private C02468_WE badlionKeyBinding;

    public static void onTick(int n) {
        KeyBinding keyBinding;
        if (n != 0 && (keyBinding = hash.lookup(n)) != null) {
            ++keyBinding.pressTime;
        }
    }

    public static void setKeyBindState(int n, boolean bl) {
        Object object;
        int n2 = C06223_yM.TF;
        C05125_db.jH.k(n, bl);
        if (!Keyboard.isRepeatEvent() || n < 0) {
            object = new C05245_fp(n, bl, C06930_aP.bBF(), C06930_aP.bBI(), C06930_aP.bBG());
            boolean bl2 = C05125_db.jI.e(n, bl);
            if (!bl2) {
                Wrapper.getInstance().getActiveModProfile().passEvent((Event)object);
            }
            if (((Event)object).isCancelled() || C06223_yM.TF > n2) {
                return;
            }
        }
        if (n != 0 && (object = hash.lookup(n)) != null) {
            ((KeyBinding)object).pressed = bl;
        }
    }

    public static void unPressAllKeys() {
        for (KeyBinding keyBinding : keybindArray) {
            keyBinding.unpressKey();
        }
    }

    public static void resetKeyBindingArrayAndHash() {
        hash.clearMap();
        for (KeyBinding keyBinding : keybindArray) {
            hash.addKey(keyBinding.keyCode, keyBinding);
        }
    }

    public static Set<String> getKeybinds() {
        return keybindSet;
    }

    public KeyBinding(String string, int n, String string2) {
        this.keyDescription = string;
        this.keyCode = n;
        this.keyCodeDefault = n;
        this.keyCategory = string2;
        keybindArray.add(this);
        hash.addKey(n, this);
        keybindSet.add(string2);
    }

    public static List<KeyBinding> getKeybindArray() {
        return keybindArray;
    }

    public static IntHashMap<KeyBinding> getHash() {
        return hash;
    }

    public boolean isKeyDown() {
        return this.pressed;
    }

    public String getKeyCategory() {
        return this.keyCategory;
    }

    public boolean isPressed() {
        if (this.pressTime == 0) {
            return false;
        }
        --this.pressTime;
        return true;
    }

    private void unpressKey() {
        this.pressTime = 0;
        this.pressed = false;
    }

    public String getKeyDescription() {
        return this.keyDescription;
    }

    public int getKeyCodeDefault() {
        return this.keyCodeDefault;
    }

    public int getKeyCode() {
        return this.keyCode;
    }

    public void setKeyCode(int n) {
        this.keyCode = n;
    }

    @Override
    public int compareTo(KeyBinding keyBinding) {
        int n = I18n.format(this.keyCategory, new Object[0]).compareTo(I18n.format(keyBinding.keyCategory, new Object[0]));
        if (n == 0) {
            n = I18n.format(this.keyDescription, new Object[0]).compareTo(I18n.format(keyBinding.keyDescription, new Object[0]));
        }
        return n;
    }

    public void setPressed(boolean bl) {
        this.pressed = bl;
    }

    public static void onReplaceRemoveKeyBind(KeyBinding keyBinding) {
        keybindArray.remove(keyBinding);
        if (hash.containsItem(keyBinding.keyCode) && hash.lookup(keyBinding.keyCode) == keyBinding) {
            hash.removeObject(keyBinding.keyCode);
        }
    }

    public C02468_WE getBadlionKeyBinding() {
        C02468_WE c02468_WE = this.badlionKeyBinding;
        if (c02468_WE == null) {
            this.badlionKeyBinding = new C03559_aQi(this);
            return this.badlionKeyBinding;
        }
        return c02468_WE;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.compareTo((KeyBinding)object);
    }
}

