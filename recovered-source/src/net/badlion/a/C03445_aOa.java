/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03376_aNK;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03447_aOc;
import net.badlion.a.C03448_aOd;
import net.badlion.a.C03452_aOh;
import org.joml.Vector3f;
import org.joml.Vector4f;

@C03376_aNK
public class C03445_aOa {
    private static final Vector3f EMPTY_VEC3 = new Vector3f();
    protected String modelName;
    protected Vector4f rotation;
    protected Vector3f translation;
    protected float scale;
    protected boolean flipUVs;
    protected boolean applyChroma;
    protected List<C03445_aOa> subModels;
    protected Map<String, C03445_aOa> extraModels;
    protected C03447_aOc animationData;
    protected C03448_aOd animationProperties;
    protected boolean md5format;
    protected boolean subModelTexture;
    protected boolean useSubFolder = true;
    private C03446_aOb sizingData;
    protected C03452_aOh shieldModelData;
    private transient C03374_aNI type;

    public C03445_aOa(String string) {
        this.modelName = string;
    }

    public C03445_aOa(String string, Vector4f vector4f, Vector3f vector3f, float f2) {
        this.modelName = string;
        this.rotation = vector4f;
        this.translation = vector3f;
        this.scale = f2;
    }

    public Vector3f bIv() {
        return this.translation != null ? this.translation : EMPTY_VEC3;
    }

    public C03448_aOd bIw() {
        return this.animationProperties == null ? C03448_aOd.DEFAULT : this.animationProperties;
    }

    public C03446_aOb bHz() {
        return this.sizingData == null ? C03446_aOb.DEFAULT : this.sizingData;
    }

    public C03452_aOh bIx() {
        if (this.shieldModelData == null) {
            return C03452_aOh.DEFAULT;
        }
        return this.shieldModelData;
    }

    public void a(C03445_aOa c03445_aOa) {
        if (this.subModels == null) {
            this.subModels = new LinkedList<C03445_aOa>();
        }
        this.subModels.add(c03445_aOa);
    }

    public void b(C03445_aOa c03445_aOa) {
        if (this.extraModels == null) {
            this.extraModels = new HashMap<String, C03445_aOa>();
        }
        this.extraModels.put(c03445_aOa.bHJ(), c03445_aOa);
    }

    public C03445_aOa np(String string) {
        if (this.extraModels != null) {
            return this.extraModels.get(string);
        }
        return null;
    }

    public String bHJ() {
        return this.modelName;
    }

    public Vector4f bIy() {
        return this.rotation;
    }

    public float getScale() {
        return this.scale;
    }

    public boolean bIz() {
        return this.flipUVs;
    }

    public boolean bIA() {
        return this.applyChroma;
    }

    public List<C03445_aOa> bur() {
        return this.subModels;
    }

    public Map<String, C03445_aOa> bus() {
        return this.extraModels;
    }

    public C03447_aOc bIB() {
        return this.animationData;
    }

    public boolean bIC() {
        return this.md5format;
    }

    public boolean bID() {
        return this.subModelTexture;
    }

    public boolean bIE() {
        return this.useSubFolder;
    }

    public C03374_aNI buJ() {
        return this.type;
    }

    public void nl(String string) {
        this.modelName = string;
    }

    public void g(Vector4f vector4f) {
        this.rotation = vector4f;
    }

    public void i(Vector3f vector3f) {
        this.translation = vector3f;
    }

    public void setScale(float f2) {
        this.scale = f2;
    }

    public void hX(boolean bl) {
        this.flipUVs = bl;
    }

    public void hY(boolean bl) {
        this.applyChroma = bl;
    }

    public void aT(List<C03445_aOa> list) {
        this.subModels = list;
    }

    public void D(Map<String, C03445_aOa> map) {
        this.extraModels = map;
    }

    public void a(C03447_aOc c03447_aOc) {
        this.animationData = c03447_aOc;
    }

    public void a(C03448_aOd c03448_aOd) {
        this.animationProperties = c03448_aOd;
    }

    public void hZ(boolean bl) {
        this.md5format = bl;
    }

    public void ia(boolean bl) {
        this.subModelTexture = bl;
    }

    public void ib(boolean bl) {
        this.useSubFolder = bl;
    }

    public void a(C03446_aOb c03446_aOb) {
        this.sizingData = c03446_aOb;
    }

    public void a(C03452_aOh c03452_aOh) {
        this.shieldModelData = c03452_aOh;
    }

    public void l(C03374_aNI c03374_aNI) {
        this.type = c03374_aNI;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03445_aOa)) {
            return false;
        }
        C03445_aOa c03445_aOa = (C03445_aOa)object;
        if (!c03445_aOa.G(this)) {
            return false;
        }
        if (Float.compare(this.getScale(), c03445_aOa.getScale()) != 0) {
            return false;
        }
        if (this.bIz() != c03445_aOa.bIz()) {
            return false;
        }
        if (this.bIA() != c03445_aOa.bIA()) {
            return false;
        }
        if (this.bIC() != c03445_aOa.bIC()) {
            return false;
        }
        if (this.bID() != c03445_aOa.bID()) {
            return false;
        }
        if (this.bIE() != c03445_aOa.bIE()) {
            return false;
        }
        String string = this.bHJ();
        String string2 = c03445_aOa.bHJ();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Vector4f vector4f = this.bIy();
        Vector4f vector4f2 = c03445_aOa.bIy();
        if (vector4f == null ? vector4f2 != null : !vector4f.equals(vector4f2)) {
            return false;
        }
        Vector3f vector3f = this.bIv();
        Vector3f vector3f2 = c03445_aOa.bIv();
        if (vector3f == null ? vector3f2 != null : !vector3f.equals(vector3f2)) {
            return false;
        }
        List<C03445_aOa> list = this.bur();
        List<C03445_aOa> list2 = c03445_aOa.bur();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        Map<String, C03445_aOa> map = this.bus();
        Map<String, C03445_aOa> map2 = c03445_aOa.bus();
        if (map == null ? map2 != null : !((Object)map).equals(map2)) {
            return false;
        }
        C03447_aOc c03447_aOc = this.bIB();
        C03447_aOc c03447_aOc2 = c03445_aOa.bIB();
        if (c03447_aOc == null ? c03447_aOc2 != null : !((Object)c03447_aOc).equals(c03447_aOc2)) {
            return false;
        }
        C03448_aOd c03448_aOd = this.bIw();
        C03448_aOd c03448_aOd2 = c03445_aOa.bIw();
        if (c03448_aOd == null ? c03448_aOd2 != null : !((Object)c03448_aOd).equals(c03448_aOd2)) {
            return false;
        }
        C03446_aOb c03446_aOb = this.bHz();
        C03446_aOb c03446_aOb2 = c03445_aOa.bHz();
        if (c03446_aOb == null ? c03446_aOb2 != null : !((Object)c03446_aOb).equals(c03446_aOb2)) {
            return false;
        }
        C03452_aOh c03452_aOh = this.bIx();
        C03452_aOh c03452_aOh2 = c03445_aOa.bIx();
        return !(c03452_aOh == null ? c03452_aOh2 != null : !((Object)c03452_aOh).equals(c03452_aOh2));
    }

    protected boolean G(Object object) {
        return object instanceof C03445_aOa;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.getScale());
        n2 = n2 * 59 + (this.bIz() ? 79 : 97);
        n2 = n2 * 59 + (this.bIA() ? 79 : 97);
        n2 = n2 * 59 + (this.bIC() ? 79 : 97);
        n2 = n2 * 59 + (this.bID() ? 79 : 97);
        n2 = n2 * 59 + (this.bIE() ? 79 : 97);
        String string = this.bHJ();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        Vector4f vector4f = this.bIy();
        n2 = n2 * 59 + (vector4f == null ? 43 : vector4f.hashCode());
        Vector3f vector3f = this.bIv();
        n2 = n2 * 59 + (vector3f == null ? 43 : vector3f.hashCode());
        List<C03445_aOa> list = this.bur();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        Map<String, C03445_aOa> map = this.bus();
        n2 = n2 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        C03447_aOc c03447_aOc = this.bIB();
        n2 = n2 * 59 + (c03447_aOc == null ? 43 : ((Object)c03447_aOc).hashCode());
        C03448_aOd c03448_aOd = this.bIw();
        n2 = n2 * 59 + (c03448_aOd == null ? 43 : ((Object)c03448_aOd).hashCode());
        C03446_aOb c03446_aOb = this.bHz();
        n2 = n2 * 59 + (c03446_aOb == null ? 43 : ((Object)c03446_aOb).hashCode());
        C03452_aOh c03452_aOh = this.bIx();
        n2 = n2 * 59 + (c03452_aOh == null ? 43 : ((Object)c03452_aOh).hashCode());
        return n2;
    }

    public String toString() {
        return "CosmeticModelData(modelName=" + this.bHJ() + ", rotation=" + this.bIy() + ", translation=" + this.bIv() + ", scale=" + this.getScale() + ", flipUVs=" + this.bIz() + ", applyChroma=" + this.bIA() + ", subModels=" + this.bur() + ", extraModels=" + this.bus() + ", animationData=" + this.bIB() + ", animationProperties=" + this.bIw() + ", md5format=" + this.bIC() + ", subModelTexture=" + this.bID() + ", useSubFolder=" + this.bIE() + ", sizingData=" + this.bHz() + ", shieldModelData=" + this.bIx() + ", type=" + (Object)((Object)this.buJ()) + ")";
    }
}

