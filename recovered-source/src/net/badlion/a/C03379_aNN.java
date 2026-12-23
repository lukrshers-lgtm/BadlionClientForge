/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03374_aNI;
import net.badlion.a.C03376_aNK;
import net.badlion.a.C03377_aNL;
import net.badlion.a.C03378_aNM;
import net.badlion.a.C03380_aNO;
import net.badlion.a.C03381_aNP;
import net.badlion.a.C03382_aNQ;
import net.badlion.a.C03384_aNS;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03453_aOi;

@C03376_aNK
public class C03379_aNN {
    protected int cosmeticId;
    protected String name;
    private C03377_aNL animationData;
    protected String modelName;
    protected boolean hasModel = true;
    private C03453_aOi cloakParticleData;
    private C03446_aOb sizingData;
    private C03384_aNS wingData;
    private C03381_aNP itemData;
    private C03382_aNQ petData;
    private C03380_aNO iconData;
    private C03378_aNM defaultColor;
    private boolean allowChroma = false;
    private boolean allowSaturation = false;
    private boolean multiLayer = false;
    private int multiLayerColoredIndex = 1;
    private boolean glow = false;
    private boolean transparent = false;
    private String particleSupplier = null;
    private int particleSpawnRate = 1;
    private C03386_aNU filtering;
    private boolean renderPlayerHead = false;
    private transient C03374_aNI type;
    private transient String extraData;

    public C03379_aNN() {
    }

    public C03379_aNN(int n, String string, C03377_aNL c03377_aNL, String string2, C03453_aOi c03453_aOi) {
        this.cosmeticId = n;
        this.name = string;
        this.animationData = c03377_aNL;
        this.modelName = string2;
        this.cloakParticleData = c03453_aOi;
    }

    public void k(C03374_aNI c03374_aNI) {
        this.type = c03374_aNI;
    }

    public C03446_aOb bHz() {
        return this.sizingData == null ? C03446_aOb.DEFAULT : this.sizingData;
    }

    public C03384_aNS bHA() {
        return this.wingData == null ? C03384_aNS.DEFAULT : this.wingData;
    }

    public C03381_aNP bHB() {
        return this.itemData == null ? C03381_aNP.DEFAULT : this.itemData;
    }

    public C03382_aNQ bHC() {
        return this.petData == null ? C03382_aNQ.DEFAULT : this.petData;
    }

    public C03380_aNO bHD() {
        return this.iconData == null ? C03380_aNO.DEFAULT : this.iconData;
    }

    public boolean bHE() {
        return this.defaultColor != null;
    }

    public C03386_aNU bHF() {
        return this.filtering == null ? C03386_aNU.NEAREST : this.filtering;
    }

    public boolean bHG() {
        return this.renderPlayerHead;
    }

    public boolean bHH() {
        return this.hasModel;
    }

    public int brv() {
        return this.cosmeticId;
    }

    public String getName() {
        return this.name;
    }

    public C03377_aNL bHI() {
        return this.animationData;
    }

    public String bHJ() {
        return this.modelName;
    }

    public boolean bHK() {
        return this.hasModel;
    }

    public C03453_aOi bHL() {
        return this.cloakParticleData;
    }

    public C03378_aNM bHM() {
        return this.defaultColor;
    }

    public boolean bHN() {
        return this.allowChroma;
    }

    public boolean bHO() {
        return this.allowSaturation;
    }

    public boolean bHP() {
        return this.multiLayer;
    }

    public int bHQ() {
        return this.multiLayerColoredIndex;
    }

    public boolean bHR() {
        return this.glow;
    }

    public boolean bHS() {
        return this.transparent;
    }

    public String bHT() {
        return this.particleSupplier;
    }

    public int bHU() {
        return this.particleSpawnRate;
    }

    public C03374_aNI buJ() {
        return this.type;
    }

    public String bxv() {
        return this.extraData;
    }

    public void jp(int n) {
        this.cosmeticId = n;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void a(C03377_aNL c03377_aNL) {
        this.animationData = c03377_aNL;
    }

    public void nl(String string) {
        this.modelName = string;
    }

    public void hK(boolean bl) {
        this.hasModel = bl;
    }

    public void a(C03453_aOi c03453_aOi) {
        this.cloakParticleData = c03453_aOi;
    }

    public void a(C03446_aOb c03446_aOb) {
        this.sizingData = c03446_aOb;
    }

    public void a(C03384_aNS c03384_aNS) {
        this.wingData = c03384_aNS;
    }

    public void a(C03381_aNP c03381_aNP) {
        this.itemData = c03381_aNP;
    }

    public void b(C03382_aNQ c03382_aNQ) {
        this.petData = c03382_aNQ;
    }

    public void a(C03380_aNO c03380_aNO) {
        this.iconData = c03380_aNO;
    }

    public void a(C03378_aNM c03378_aNM) {
        this.defaultColor = c03378_aNM;
    }

    public void hL(boolean bl) {
        this.allowChroma = bl;
    }

    public void hM(boolean bl) {
        this.allowSaturation = bl;
    }

    public void hN(boolean bl) {
        this.multiLayer = bl;
    }

    public void jq(int n) {
        this.multiLayerColoredIndex = n;
    }

    public void hO(boolean bl) {
        this.glow = bl;
    }

    public void setTransparent(boolean bl) {
        this.transparent = bl;
    }

    public void nm(String string) {
        this.particleSupplier = string;
    }

    public void jr(int n) {
        this.particleSpawnRate = n;
    }

    public void a(C03386_aNU c03386_aNU) {
        this.filtering = c03386_aNU;
    }

    public void hP(boolean bl) {
        this.renderPlayerHead = bl;
    }

    public void l(C03374_aNI c03374_aNI) {
        this.type = c03374_aNI;
    }

    public void nn(String string) {
        this.extraData = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03379_aNN)) {
            return false;
        }
        C03379_aNN c03379_aNN = (C03379_aNN)object;
        if (!c03379_aNN.G(this)) {
            return false;
        }
        if (this.brv() != c03379_aNN.brv()) {
            return false;
        }
        if (this.bHK() != c03379_aNN.bHK()) {
            return false;
        }
        if (this.bHN() != c03379_aNN.bHN()) {
            return false;
        }
        if (this.bHO() != c03379_aNN.bHO()) {
            return false;
        }
        if (this.bHP() != c03379_aNN.bHP()) {
            return false;
        }
        if (this.bHQ() != c03379_aNN.bHQ()) {
            return false;
        }
        if (this.bHR() != c03379_aNN.bHR()) {
            return false;
        }
        if (this.bHS() != c03379_aNN.bHS()) {
            return false;
        }
        if (this.bHU() != c03379_aNN.bHU()) {
            return false;
        }
        if (this.bHG() != c03379_aNN.bHG()) {
            return false;
        }
        String string = this.getName();
        String string2 = c03379_aNN.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        C03377_aNL c03377_aNL = this.bHI();
        C03377_aNL c03377_aNL2 = c03379_aNN.bHI();
        if (c03377_aNL == null ? c03377_aNL2 != null : !((Object)c03377_aNL).equals(c03377_aNL2)) {
            return false;
        }
        String string3 = this.bHJ();
        String string4 = c03379_aNN.bHJ();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        C03453_aOi c03453_aOi = this.bHL();
        C03453_aOi c03453_aOi2 = c03379_aNN.bHL();
        if (c03453_aOi == null ? c03453_aOi2 != null : !((Object)c03453_aOi).equals(c03453_aOi2)) {
            return false;
        }
        C03446_aOb c03446_aOb = this.bHz();
        C03446_aOb c03446_aOb2 = c03379_aNN.bHz();
        if (c03446_aOb == null ? c03446_aOb2 != null : !((Object)c03446_aOb).equals(c03446_aOb2)) {
            return false;
        }
        C03384_aNS c03384_aNS = this.bHA();
        C03384_aNS c03384_aNS2 = c03379_aNN.bHA();
        if (c03384_aNS == null ? c03384_aNS2 != null : !((Object)c03384_aNS).equals(c03384_aNS2)) {
            return false;
        }
        C03381_aNP c03381_aNP = this.bHB();
        C03381_aNP c03381_aNP2 = c03379_aNN.bHB();
        if (c03381_aNP == null ? c03381_aNP2 != null : !((Object)c03381_aNP).equals(c03381_aNP2)) {
            return false;
        }
        C03382_aNQ c03382_aNQ = this.bHC();
        C03382_aNQ c03382_aNQ2 = c03379_aNN.bHC();
        if (c03382_aNQ == null ? c03382_aNQ2 != null : !((Object)c03382_aNQ).equals(c03382_aNQ2)) {
            return false;
        }
        C03380_aNO c03380_aNO = this.bHD();
        C03380_aNO c03380_aNO2 = c03379_aNN.bHD();
        if (c03380_aNO == null ? c03380_aNO2 != null : !((Object)c03380_aNO).equals(c03380_aNO2)) {
            return false;
        }
        C03378_aNM c03378_aNM = this.bHM();
        C03378_aNM c03378_aNM2 = c03379_aNN.bHM();
        if (c03378_aNM == null ? c03378_aNM2 != null : !((Object)c03378_aNM).equals(c03378_aNM2)) {
            return false;
        }
        String string5 = this.bHT();
        String string6 = c03379_aNN.bHT();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        C03386_aNU c03386_aNU = this.bHF();
        C03386_aNU c03386_aNU2 = c03379_aNN.bHF();
        return !(c03386_aNU == null ? c03386_aNU2 != null : !((Object)((Object)c03386_aNU)).equals((Object)c03386_aNU2));
    }

    protected boolean G(Object object) {
        return object instanceof C03379_aNN;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.brv();
        n2 = n2 * 59 + (this.bHK() ? 79 : 97);
        n2 = n2 * 59 + (this.bHN() ? 79 : 97);
        n2 = n2 * 59 + (this.bHO() ? 79 : 97);
        n2 = n2 * 59 + (this.bHP() ? 79 : 97);
        n2 = n2 * 59 + this.bHQ();
        n2 = n2 * 59 + (this.bHR() ? 79 : 97);
        n2 = n2 * 59 + (this.bHS() ? 79 : 97);
        n2 = n2 * 59 + this.bHU();
        n2 = n2 * 59 + (this.bHG() ? 79 : 97);
        String string = this.getName();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        C03377_aNL c03377_aNL = this.bHI();
        n2 = n2 * 59 + (c03377_aNL == null ? 43 : ((Object)c03377_aNL).hashCode());
        String string2 = this.bHJ();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        C03453_aOi c03453_aOi = this.bHL();
        n2 = n2 * 59 + (c03453_aOi == null ? 43 : ((Object)c03453_aOi).hashCode());
        C03446_aOb c03446_aOb = this.bHz();
        n2 = n2 * 59 + (c03446_aOb == null ? 43 : ((Object)c03446_aOb).hashCode());
        C03384_aNS c03384_aNS = this.bHA();
        n2 = n2 * 59 + (c03384_aNS == null ? 43 : ((Object)c03384_aNS).hashCode());
        C03381_aNP c03381_aNP = this.bHB();
        n2 = n2 * 59 + (c03381_aNP == null ? 43 : ((Object)c03381_aNP).hashCode());
        C03382_aNQ c03382_aNQ = this.bHC();
        n2 = n2 * 59 + (c03382_aNQ == null ? 43 : ((Object)c03382_aNQ).hashCode());
        C03380_aNO c03380_aNO = this.bHD();
        n2 = n2 * 59 + (c03380_aNO == null ? 43 : ((Object)c03380_aNO).hashCode());
        C03378_aNM c03378_aNM = this.bHM();
        n2 = n2 * 59 + (c03378_aNM == null ? 43 : ((Object)c03378_aNM).hashCode());
        String string3 = this.bHT();
        n2 = n2 * 59 + (string3 == null ? 43 : string3.hashCode());
        C03386_aNU c03386_aNU = this.bHF();
        n2 = n2 * 59 + (c03386_aNU == null ? 43 : ((Object)((Object)c03386_aNU)).hashCode());
        return n2;
    }

    public String toString() {
        return "CosmeticData(cosmeticId=" + this.brv() + ", name=" + this.getName() + ", animationData=" + this.bHI() + ", modelName=" + this.bHJ() + ", hasModel=" + this.bHK() + ", cloakParticleData=" + this.bHL() + ", sizingData=" + this.bHz() + ", wingData=" + this.bHA() + ", itemData=" + this.bHB() + ", petData=" + this.bHC() + ", iconData=" + this.bHD() + ", defaultColor=" + this.bHM() + ", allowChroma=" + this.bHN() + ", allowSaturation=" + this.bHO() + ", multiLayer=" + this.bHP() + ", multiLayerColoredIndex=" + this.bHQ() + ", glow=" + this.bHR() + ", transparent=" + this.bHS() + ", particleSupplier=" + this.bHT() + ", particleSpawnRate=" + this.bHU() + ", filtering=" + (Object)((Object)this.bHF()) + ", renderPlayerHead=" + this.bHG() + ", type=" + (Object)((Object)this.buJ()) + ", extraData=" + this.bxv() + ")";
    }
}

