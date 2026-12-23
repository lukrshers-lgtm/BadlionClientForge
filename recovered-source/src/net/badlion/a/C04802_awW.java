/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04803_awX;
import net.badlion.a.C04805_awZ;
import net.badlion.a.C04860_axb;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04802_awW
extends C04803_awX {
    private static final Logger LOGGER = LogManager.getLogger(C04802_awW.class);

    @Override
    public C04786_awG v(C02425_VO c02425_VO) {
        short s;
        Object object;
        Object object2;
        int n;
        C02444_Vh c02444_Vh = C04805_awZ.w(c02425_VO);
        byte[] byArray = c02425_VO.getByteArray("Blocks");
        byte[] byArray2 = c02425_VO.getByteArray("Data");
        boolean bl = false;
        byte[] byArray3 = null;
        if (c02425_VO.ej("AddBlocks")) {
            bl = true;
            byte[] byArray4 = c02425_VO.getByteArray("AddBlocks");
            byArray3 = new byte[byArray4.length * 2];
            for (n = 0; n < byArray4.length; ++n) {
                byArray3[n * 2] = (byte)(byArray4[n] >> 4 & 0xF);
                byArray3[n * 2 + 1] = (byte)(byArray4[n] & 0xF);
            }
        } else if (c02425_VO.ej("Add")) {
            bl = true;
            byArray3 = c02425_VO.getByteArray("Add");
        }
        n = c02425_VO.getShort("Width");
        int n2 = c02425_VO.getShort("Length");
        int n3 = c02425_VO.getShort("Height");
        HashMap<Short, Short> hashMap = new HashMap<Short, Short>();
        String string = null;
        if (c02425_VO.ej("SchematicaMapping")) {
            string = "SchematicaMapping";
        } else if (c02425_VO.ej("SchematicMapping")) {
            string = "SchematicMapping";
        }
        if (string != null) {
            object2 = c02425_VO.en(string);
            object = object2.adz();
            Iterator<String> iterator = object.iterator();
            while (iterator.hasNext()) {
                String string2 = iterator.next();
                String string3 = string2.toLowerCase(Locale.ROOT);
                if (!string3.contains(":")) {
                    string3 = "minecraft:" + string3;
                }
                s = object2.getShort(string2);
                if (!C05125_db.getInstance().fr().is1_14AndUp() || s == 31) continue;
                hashMap.put(s, (short)C05125_db.minecraft.UX().a(C05125_db.minecraft.UX().l(C05125_db.jd.dY(string3))));
            }
        }
        object2 = new C02525_XI();
        object = new C04860_axb(c02444_Vh, n, n3, n2);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n3; ++j) {
                for (int k = 0; k < n2; ++k) {
                    s = i + (j * n2 + k) * n;
                    int n4 = byArray[s] & 0xFF | (bl ? (byArray3[s] & 0xFF) << 8 : 0);
                    int n5 = byArray2[s] & 0xF;
                    Short s2 = (Short)hashMap.get((short)n4);
                    if (s2 != null) {
                        n4 = s2.shortValue();
                    }
                    ((C02525_XI)object2).Q(i, j, k);
                    try {
                        C02541_XY c02541_XY = C05125_db.minecraft.UX().aR(n4, n5);
                        object.a((C02554_Xl)object2, c02541_XY);
                        continue;
                    }
                    catch (Exception exception) {
                        LOGGER.error("Could not set block state at {} to {} with metadata {}", object2, (Object)n4, (Object)n5, (Object)exception);
                    }
                }
            }
        }
        C02426_VP c02426_VP = c02425_VO.n("TileEntities", 10);
        for (int i = 0; i < c02426_VP.adB(); ++i) {
            try {
                C02378_UU c02378_UU = C05125_db.minecraft.Vq().f(c02426_VP.cY(i));
                if (c02378_UU == null) continue;
                object.a(c02378_UU.ZC(), c02378_UU);
                continue;
            }
            catch (Exception exception) {
                LOGGER.error("TileEntity failed to load properly!", (Throwable)exception);
            }
        }
        return object;
    }

    @Override
    public boolean a(C02425_VO c02425_VO, C04786_awG c04786_awG) {
        Object object;
        int n;
        Object object2;
        int n2;
        C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
        C02444_Vh c02444_Vh = c04786_awG.getIcon();
        c02444_Vh.d(c02425_VO2);
        c02425_VO.a("Icon", c02425_VO2);
        c02425_VO.setShort("Width", (short)c04786_awG.getWidth());
        c02425_VO.setShort("Length", (short)c04786_awG.getLength());
        c02425_VO.setShort("Height", (short)c04786_awG.getHeight());
        int n3 = c04786_awG.getWidth() * c04786_awG.getLength() * c04786_awG.getHeight();
        byte[] byArray = new byte[n3];
        byte[] byArray2 = new byte[n3];
        byte[] byArray3 = new byte[n3];
        byte[] byArray4 = new byte[(int)Math.ceil((double)n3 / 2.0)];
        boolean bl = false;
        C02525_XI c02525_XI = new C02525_XI();
        HashMap<Object, Short> hashMap = new HashMap<Object, Short>();
        for (n2 = 0; n2 < c04786_awG.getWidth(); ++n2) {
            for (int i = 0; i < c04786_awG.getHeight(); ++i) {
                for (int j = 0; j < c04786_awG.getLength(); ++j) {
                    int n4 = n2 + (i * c04786_awG.getLength() + j) * c04786_awG.getWidth();
                    object2 = c04786_awG.k(c02525_XI.Q(n2, i, j));
                    C02540_XX iterator2 = object2.alX();
                    n = C05125_db.minecraft.UX().a(iterator2);
                    byArray[n4] = (byte)n;
                    byArray2[n4] = (byte)C05125_db.minecraft.UX().a(iterator2, (C02541_XY)object2);
                    byArray3[n4] = (byte)(n >> 8);
                    if (byArray3[n4] > 0) {
                        bl = true;
                    }
                    if (hashMap.containsKey(object = String.valueOf(C05125_db.minecraft.UX().b(iterator2)))) continue;
                    hashMap.put(object, (short)n);
                }
            }
        }
        n2 = 20;
        C02426_VP c02426_VP = C05125_db.minecraft.Vq().ady();
        for (C02378_UU c02378_UU : c04786_awG.bkO()) {
            try {
                object2 = C05125_db.minecraft.Vq().b(c02378_UU);
                c02426_VP.g((C02425_VO)object2);
            }
            catch (Exception exception) {
                C02554_Xl c02554_Xl = c02378_UU.ZC();
                n = c02554_Xl.getX() + (c02554_Xl.getY() * c04786_awG.getLength() + c02554_Xl.getZ()) * c04786_awG.getWidth();
                if (--n2 > 0) {
                    C02540_XX c02540_XX;
                    object = c04786_awG.k(c02554_Xl);
                    LOGGER.error("Block {}[{}] with TileEntity {} failed to save! Replacing with bedrock...", (Object)c02540_XX, (Object)((c02540_XX = object.alX()) != null ? C05125_db.minecraft.UX().b(c02540_XX) : "?"), (Object)c02378_UU.getClass().getName(), (Object)exception);
                }
                byArray[n] = (byte)C05125_db.minecraft.UX().c(C02382_UY.BEDROCK);
                byArray2[n] = 0;
                byArray3[n] = 0;
            }
        }
        for (int i = 0; i < byArray4.length; ++i) {
            byArray4[i] = i * 2 + 1 < byArray3.length ? (byte)(byArray3[i * 2] << 4 | byArray3[i * 2 + 1]) : (byte)(byArray3[i * 2] << 4);
        }
        C02426_VP c02426_VP2 = C05125_db.minecraft.Vq().ady();
        List<C02367_UJ> list = c04786_awG.getEntities();
        for (C02367_UJ c02367_UJ : list) {
            try {
                C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().j(c02367_UJ);
                if (c02425_VO3 == null) continue;
                c02426_VP2.g(c02425_VO3);
            }
            catch (Throwable throwable) {
                LOGGER.error("Entity {} failed to save, skipping!", (Object)c02367_UJ, (Object)throwable);
            }
        }
        object2 = C05125_db.minecraft.Vq().adx();
        for (Map.Entry entry : hashMap.entrySet()) {
            object2.setShort((String)entry.getKey(), (Short)entry.getValue());
        }
        c02425_VO.setString("Materials", "Alpha");
        c02425_VO.setByteArray("Blocks", byArray);
        c02425_VO.setByteArray("Data", byArray2);
        if (bl) {
            c02425_VO.setByteArray("AddBlocks", byArray4);
        }
        c02425_VO.a("Entities", c02426_VP2);
        c02425_VO.a("TileEntities", c02426_VP);
        c02425_VO.a("SchematicMapping", (C02425_VO)object2);
        return true;
    }

    @Override
    public String getName() {
        return "Alpha (standard)";
    }

    @Override
    public String getExtension() {
        return ".schematic";
    }
}

