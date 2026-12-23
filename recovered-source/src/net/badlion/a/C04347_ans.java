/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03543_aQS;
import net.badlion.a.C05125_db;
import org.apache.commons.codec.binary.Base64;

public class C04347_ans
implements C03543_aQS {
    @Override
    public Object ia(String string) {
        try {
            return C05125_db.minecraft.Vq().f(new ByteArrayInputStream(Base64.decodeBase64((String)string)));
        }
        catch (IOException iOException) {
            return null;
        }
    }

    @Override
    public Object e(byte[] byArray) {
        try {
            return C05125_db.minecraft.Vq().f(new ByteArrayInputStream(byArray));
        }
        catch (IOException iOException) {
            return null;
        }
    }

    @Override
    public Set<String> J(Object object) {
        C02425_VO c02425_VO = (C02425_VO)object;
        return c02425_VO.adz();
    }

    @Override
    public Object a(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 10)) {
            return null;
        }
        return c02425_VO.en(string);
    }

    @Override
    public List<Object> b(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 9)) {
            return null;
        }
        C02426_VP c02426_VP = c02425_VO.em(string);
        if (c02426_VP == null) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (int i = 0; i < c02426_VP.adB(); ++i) {
            Object object2 = c02426_VP.da(i);
            if (object2 == null) {
                object2 = c02426_VP.cZ(i);
            }
            arrayList.add(object2);
        }
        return arrayList;
    }

    @Override
    public String c(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 8)) {
            return null;
        }
        return c02425_VO.getString(string);
    }

    @Override
    public Integer d(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 3)) {
            return null;
        }
        return c02425_VO.ek(string);
    }

    @Override
    public Long e(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 4)) {
            return null;
        }
        return c02425_VO.getLong(string);
    }

    @Override
    public Double f(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 6)) {
            return null;
        }
        return c02425_VO.getDouble(string);
    }

    @Override
    public Boolean g(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 1)) {
            return null;
        }
        return c02425_VO.getByte(string) == 1;
    }

    @Override
    public byte[] h(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 7)) {
            return null;
        }
        return c02425_VO.getByteArray(string);
    }

    @Override
    public boolean i(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        return c02425_VO.ej(string);
    }

    @Override
    public Byte j(Object object, String string) {
        C02425_VO c02425_VO = (C02425_VO)object;
        if (!c02425_VO.m(string, 1)) {
            return null;
        }
        return c02425_VO.getByte(string);
    }
}

