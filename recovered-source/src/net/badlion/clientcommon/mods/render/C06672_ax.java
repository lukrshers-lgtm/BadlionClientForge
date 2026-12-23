/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import net.badlion.clientcommon.mods.render.C06671_aw;
import net.badlion.clientcommon.mods.render.C06673_ay;
import net.badlion.clientcommon.util.C07072_x;

final class C06672_ax
implements Runnable {
    C06672_ax() {
    }

    @Override
    public void run() {
        try (InputStream inputStream = C07072_x.getResourceAsStream("assets/minecraft/blc/damagetint/heartbeat.wav");){
            if (inputStream == null) {
                C06671_aw.access$000().info("Damage Tint failed to load inputstream");
                return;
            }
            try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(inputStream));){
                C06671_aw.a(AudioSystem.getClip());
                C06671_aw.ber().open(audioInputStream);
                C06671_aw.ber().addLineListener(new C06673_ay(this));
            }
        }
        catch (Throwable throwable) {
            C06671_aw.access$000().info("Damage Tint failed to load heartbeat", throwable);
        }
    }
}

