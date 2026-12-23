/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02607_Yl;
import net.badlion.a.C03563_aQm;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Vec4b;
import net.minecraft.world.storage.MapData;
import org.joml.Vector4i;

public class C03541_aQQ
implements C02607_Yl {
    private MapData cXJ;

    public C03541_aQQ(MapData mapData) {
        this.cXJ = mapData;
    }

    @Override
    public int eb(int n) {
        return this.cXJ.colors[n];
    }

    @Override
    public Map<String, Vector4i> anz() {
        HashMap<String, Vector4i> hashMap = new HashMap<String, Vector4i>();
        if (this.cXJ.mapDecorations != null) {
            for (Map.Entry<String, Vec4b> entry : this.cXJ.mapDecorations.entrySet()) {
                hashMap.put(entry.getKey(), new Vector4i((int)entry.getValue().func_176110_a(), (int)entry.getValue().func_176112_b(), (int)entry.getValue().func_176113_c(), (int)entry.getValue().func_176111_d()));
            }
        }
        return hashMap;
    }

    @Override
    public C02474_WK getResourceLocation() {
        return new C03563_aQm(Minecraft.getMinecraft().entityRenderer.getMapItemRenderer().getMapRendererInstance((MapData)this.cXJ).location);
    }
}

