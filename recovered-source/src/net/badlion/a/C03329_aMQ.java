/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.Objects;
import net.badlion.a.C03169_aJP;
import net.badlion.a.C03175_aJV;
import net.badlion.a.C03176_aJW;
import net.badlion.a.C03238_aKf;
import net.badlion.a.C03239_aKg;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03401_aNj;
import net.badlion.a.C03405_aNn;

public class C03329_aMQ
implements C03176_aJW {
    private final C03330_aMR aJH;
    private String cRw = null;

    public C03329_aMQ(C03330_aMR c03330_aMR) {
        this.aJH = c03330_aMR;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Object mJ(String string) {
        C03405_aNn c03405_aNn;
        Map<String, C03405_aNn> map;
        if (Objects.equals(this.cRw, string)) {
            throw new C03175_aJV(string + " references itself");
        }
        switch (string) {
            case "pi": {
                return Float.valueOf((float)Math.PI);
            }
            case "true": {
                return true;
            }
            case "false": {
                return false;
            }
        }
        Object object = this.aJH.bGL();
        if (object != null && (map = ((C03401_aNj)object).cSK.get()) != null && (c03405_aNn = map.get(string)) != null) {
            try {
                this.cRw = string;
                Object v = new C03169_aJP(this).a(c03405_aNn.bGX());
                this.cRw = null;
                return v;
            }
            catch (Throwable throwable) {
                try {
                    this.cRw = null;
                    throw throwable;
                }
                catch (C03238_aKf | C03239_aKg exception) {
                    throw new C03175_aJV(exception);
                }
            }
        }
        return null;
    }

    @Override
    public Object r(String string, Object[] objectArray) {
        switch (string) {
            case "sin": {
                return Float.valueOf((float)Math.sin(((Float)objectArray[0]).floatValue()));
            }
            case "cos": {
                return Float.valueOf((float)Math.cos(((Float)objectArray[0]).floatValue()));
            }
            case "asin": {
                return Float.valueOf((float)Math.asin(((Float)objectArray[0]).floatValue()));
            }
            case "acos": {
                return Float.valueOf((float)Math.acos(((Float)objectArray[0]).floatValue()));
            }
            case "tan": {
                return Float.valueOf((float)Math.tan(((Float)objectArray[0]).floatValue()));
            }
            case "atan": {
                return Float.valueOf((float)Math.atan(((Float)objectArray[0]).floatValue()));
            }
            case "atan2": {
                return Float.valueOf((float)Math.atan2(((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue()));
            }
            case "torad": {
                return Float.valueOf((float)Math.toRadians(((Float)objectArray[0]).floatValue()));
            }
            case "todeg": {
                return Float.valueOf((float)Math.toDegrees(((Float)objectArray[0]).floatValue()));
            }
            case "min": {
                return Float.valueOf(Math.min(((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue()));
            }
            case "max": {
                return Float.valueOf(Math.max(((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue()));
            }
            case "clamp": {
                return Float.valueOf(Math.max(Math.min(((Float)objectArray[0]).floatValue(), ((Float)objectArray[3]).floatValue()), ((Float)objectArray[1]).floatValue()));
            }
            case "abs": {
                return Float.valueOf(Math.abs(((Float)objectArray[0]).floatValue()));
            }
            case "floor": {
                return Float.valueOf((float)Math.floor(((Float)objectArray[0]).floatValue()));
            }
            case "ceil": {
                return Float.valueOf((float)Math.ceil(((Float)objectArray[0]).floatValue()));
            }
            case "exp": {
                return Float.valueOf((float)Math.exp(((Float)objectArray[0]).floatValue()));
            }
            case "frac": {
                return (double)((Float)objectArray[0]).floatValue() - Math.floor(((Float)objectArray[0]).floatValue());
            }
            case "log": {
                return Float.valueOf((float)Math.log(((Float)objectArray[0]).floatValue()));
            }
            case "pow": {
                return Float.valueOf((float)Math.pow(((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue()));
            }
            case "random": {
                return Float.valueOf((float)Math.random());
            }
            case "round": {
                return Float.valueOf(Math.round(((Float)objectArray[0]).floatValue()));
            }
            case "signum": {
                return Float.valueOf(Math.signum(((Float)objectArray[0]).floatValue()));
            }
            case "sqrt": {
                return Float.valueOf((float)Math.sqrt(((Float)objectArray[0]).floatValue()));
            }
            case "fmod": {
                return (double)((Float)objectArray[0]).floatValue() - Math.floor(((Float)objectArray[0]).floatValue() / ((Float)objectArray[1]).floatValue()) * (double)((Float)objectArray[1]).floatValue();
            }
            case "lerp": {
                return Float.valueOf(((Float)objectArray[1]).floatValue() + ((Float)objectArray[0]).floatValue() * (((Float)objectArray[2]).floatValue() - ((Float)objectArray[1]).floatValue()));
            }
            case "if": {
                return (Boolean)objectArray[0] != false ? objectArray[1] : objectArray[2];
            }
            case "smooth": {
                throw new C03175_aJV("'smooth' is not implemented");
            }
            case "between": {
                return ((Float)objectArray[0]).floatValue() >= ((Float)objectArray[1]).floatValue() && ((Float)objectArray[0]).floatValue() <= ((Float)objectArray[1]).floatValue();
            }
            case "equals": {
                return Math.abs(((Float)objectArray[0]).floatValue() - ((Float)objectArray[1]).floatValue()) <= ((Float)objectArray[2]).floatValue();
            }
            case "in": {
                for (int i = 1; i < objectArray.length; ++i) {
                    if (!Objects.equals(objectArray[0], objectArray[i])) continue;
                    return true;
                }
                return false;
            }
            case "vec2": {
                return new float[]{((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue()};
            }
            case "vec3": {
                return new float[]{((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue(), ((Float)objectArray[2]).floatValue()};
            }
            case "vec4": {
                return new float[]{((Float)objectArray[0]).floatValue(), ((Float)objectArray[1]).floatValue(), ((Float)objectArray[2]).floatValue(), ((Float)objectArray[3]).floatValue()};
            }
        }
        throw new C03175_aJV("Unknown function " + string);
    }
}

