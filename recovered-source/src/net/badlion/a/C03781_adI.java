/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class C03781_adI {
    private static Map<Class<?>, Map<String, Field>> aWT = new HashMap();

    public static Field a(Class<?> clazz, String ... stringArray) {
        if (!aWT.containsKey(clazz)) {
            aWT.put(clazz, new HashMap());
        }
        Map<String, Field> map = aWT.get(clazz);
        NoSuchFieldException noSuchFieldException = null;
        for (String string : stringArray) {
            if (map.containsKey(string)) {
                return map.get(string);
            }
            try {
                Field field = clazz.getDeclaredField(string);
                field.setAccessible(true);
                map.put(string, field);
                aWT.put(clazz, map);
                return field;
            }
            catch (NoSuchFieldException noSuchFieldException2) {
                noSuchFieldException = noSuchFieldException2;
            }
            catch (SecurityException securityException) {
                throw new N04880_a(stringArray, securityException);
            }
        }
        throw new N04881_b(stringArray, noSuchFieldException);
    }

    public static class N04881_b
    extends RuntimeException {
        private static final long serialVersionUID = 6746871885265039462L;

        N04881_b(String[] stringArray, Exception exception) {
            super("Could not find fields: " + Joiner.on((String)", ").join((Object[])stringArray), exception);
        }
    }

    public static class N04880_a
    extends RuntimeException {
        private static final long serialVersionUID = 3624431716334716913L;

        N04880_a(String[] stringArray, Exception exception) {
            super("Could not access fields: " + Joiner.on((String)", ").join((Object[])stringArray), exception);
        }
    }
}

