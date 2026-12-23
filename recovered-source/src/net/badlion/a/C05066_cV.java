/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.input.Keyboard
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.client.Wrapper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;

public class C05066_cV {
    private static Map<KeyBinding, MutableBoolean> iG = new HashMap<KeyBinding, MutableBoolean>();

    public static void a(GameSettings gameSettings) {
        iG.put(gameSettings.keyBindForward, new MutableBoolean(false));
        iG.put(gameSettings.keyBindBack, new MutableBoolean(false));
        iG.put(gameSettings.keyBindLeft, new MutableBoolean(false));
        iG.put(gameSettings.keyBindRight, new MutableBoolean(false));
        iG.put(gameSettings.keyBindJump, new MutableBoolean(false));
        iG.put(gameSettings.keyBindSneak, new MutableBoolean(false));
        iG.put(gameSettings.keyBindSprint, new MutableBoolean(false));
    }

    public static void eT() {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getPersistMovement().isTrue()) {
            return;
        }
        for (Map.Entry<KeyBinding, MutableBoolean> entry : iG.entrySet()) {
            int n = entry.getKey().getKeyCode();
            if (n >= 256 || n < 0) {
                LogManager.getLogger().info("[PersistMovement] Invalid key code " + n);
                continue;
            }
            if (!Keyboard.isKeyDown((int)n)) continue;
            entry.getKey().setPressed(true);
            entry.getValue().setFalse();
        }
    }
}

