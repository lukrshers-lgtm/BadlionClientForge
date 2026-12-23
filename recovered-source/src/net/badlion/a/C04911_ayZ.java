/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.settings.AudioDeviceList$AudioDevice
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04974_azj;
import net.badlion.odin.settings.AudioDeviceList;

@C02744_aBO
public class C04911_ayZ {
    private final String name;

    public C04911_ayZ(String string) {
        this.name = string;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }

    public Optional<AudioDeviceList.AudioDevice> aI(List<AudioDeviceList.AudioDevice> list) {
        if (this.equals(C04974_azj.coV)) {
            Optional<Object> optional = list.stream().filter(AudioDeviceList.AudioDevice::isDefaultDevice).findFirst();
            if (!optional.isPresent()) {
                optional = list.stream().findFirst();
            }
            return optional;
        }
        return list.stream().filter(audioDevice -> this.getName().equals(audioDevice.getDeviceName())).findFirst();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04911_ayZ c04911_ayZ = (C04911_ayZ)object;
        return this.name.equals(c04911_ayZ.name);
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }
}

