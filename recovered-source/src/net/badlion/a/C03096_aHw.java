/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.commons.io.IOUtils
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipFile;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01924_Lr;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03048_aHA;
import net.badlion.a.C03049_aHB;
import net.badlion.a.C03050_aHC;
import net.badlion.a.C03051_aHD;
import net.badlion.a.C03052_aHE;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03097_aHx;
import net.badlion.a.C03098_aHy;
import net.badlion.a.C03099_aHz;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;
import net.badlion.a.C05843_rD;
import net.badlion.a.C05852_rM;
import net.badlion.a.C05855_rP;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03096_aHw {
    private static final Logger LOGGER = LogManager.getLogger(C03096_aHw.class);

    public void a(C03181_aJb c03181_aJb) {
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        switch (c03184_aJe.getType()) {
            case "BROWSE_MOD_PROFILES_RESPONSE": {
                this.a((C03051_aHD)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03051_aHD.class));
                break;
            }
            case "CREATE_MOD_PROFILE_RESPONSE": {
                this.a((C03052_aHE)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03052_aHE.class));
                break;
            }
            case "DELETE_MOD_PROFILE_RESPONSE": {
                this.b((C03052_aHE)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03052_aHE.class));
                break;
            }
            case "DOWNLOAD_MOD_PROFILE_RESPONSE": {
                this.c((C03052_aHE)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03052_aHE.class));
                break;
            }
            case "UPDATE_MOD_PROFILES_RESPONSE": {
                this.d((C03052_aHE)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C03052_aHE.class));
            }
        }
    }

    public void a(String string, List<String> list, UUID uUID, C03098_aHy.N04070_a n04070_a, int n, int n2) {
        C03098_aHy c03098_aHy = new C03098_aHy();
        c03098_aHy.name = string;
        c03098_aHy.tags = list;
        c03098_aHy.playerId = uUID;
        c03098_aHy.sortOrder = n04070_a;
        c03098_aHy.offset = n;
        c03098_aHy.limit = n2;
        this.g("BROWSE_MOD_PROFILES_REQUEST", c03098_aHy);
    }

    public void p(C02572_YC c02572_YC) {
        C03099_aHz c03099_aHz = new C03099_aHz();
        c03099_aHz.name = c02572_YC.getName();
        c03099_aHz.description = c02572_YC.getDescription();
        c03099_aHz.tags = c02572_YC.anG();
        c03099_aHz.mcVersion = c02572_YC.anL() != null ? c02572_YC.anL().toFormattedString() : null;
        c03099_aHz.badlionVersion = c02572_YC.anM();
        c03099_aHz.guiScale = c02572_YC.anU();
        c03099_aHz.imageUrl = c02572_YC.anS();
        try {
            File file = new File(C05125_db.getInstance().getModProfileManager().aop(), FilenameUtils.getName((String)(c02572_YC.getName() + ".zip")));
            byte[] byArray = FileUtils.readFileToByteArray((File)file);
            c03099_aHz.modProfileZipData = new String(Base64.encodeBase64((byte[])byArray), StandardCharsets.UTF_8);
        }
        catch (IOException iOException) {
            LOGGER.error("Could not encode mod profile zip!", (Throwable)iOException);
            return;
        }
        this.g("CREATE_MOD_PROFILE_REQUEST", c03099_aHz);
    }

    public void q(C02572_YC c02572_YC) {
        C03050_aHC c03050_aHC = new C03050_aHC();
        c03050_aHC.profileUuid = c02572_YC.anI();
        c03050_aHC.name = c02572_YC.getName();
        c03050_aHC.description = c02572_YC.getDescription();
        c03050_aHC.tags = c02572_YC.anG();
        c03050_aHC.mcVersion = c02572_YC.anL() != null ? c02572_YC.anL().toFormattedString() : null;
        c03050_aHC.badlionVersion = c02572_YC.anM();
        c03050_aHC.guiScale = c02572_YC.anU();
        c03050_aHC.imageUrl = c02572_YC.anS();
        try {
            File file = new File(C05125_db.getInstance().getModProfileManager().aop(), FilenameUtils.getName((String)(c02572_YC.getName() + ".zip")));
            byte[] byArray = FileUtils.readFileToByteArray((File)file);
            c03050_aHC.modProfileZipData = new String(Base64.encodeBase64((byte[])byArray), StandardCharsets.UTF_8);
        }
        catch (IOException iOException) {
            LOGGER.error("Could not encode mod profile zip!", (Throwable)iOException);
            return;
        }
        this.g("UPDATE_MOD_PROFILE_REQUEST", c03050_aHC);
    }

    public void L(UUID uUID) {
        C03048_aHA c03048_aHA = new C03048_aHA();
        c03048_aHA.profileUuid = uUID;
        this.g("DELETE_MOD_PROFILE_REQUEST", c03048_aHA);
    }

    public void M(UUID uUID) {
        C03049_aHB c03049_aHB = new C03049_aHB();
        c03049_aHB.profileUuid = uUID;
        this.g("DOWNLOAD_MOD_PROFILE_REQUEST", c03049_aHB);
    }

    public void a(C02572_YC c02572_YC, C07049_cx<C02608_Ym> c07049_cx) {
        C05125_db.jp.l(() -> {
            C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
            Path path = Paths.get(c02573_YD.aop().toURI()).resolve(FilenameUtils.getName((String)(c02573_YD.m(c02572_YC) + ".zip")));
            try (AutoCloseable autoCloseable = C01924_Lr.cR(path.toFile().getName());){
                Object object;
                Object object2;
                HttpGet httpGet = new HttpGet(c02572_YC.anR());
                httpGet.addHeader("User-Agent", "Badlion Client");
                Object object3 = C07072_x.bAt().execute((HttpUriRequest)httpGet);
                Object object4 = null;
                try {
                    object2 = Files.newOutputStream(path, new OpenOption[0]);
                    object = null;
                    try {
                        IOUtils.copy((InputStream)object3.getEntity().getContent(), (OutputStream)object2);
                    }
                    catch (Throwable throwable) {
                        object = throwable;
                        throw throwable;
                    }
                    finally {
                        if (object2 != null) {
                            if (object != null) {
                                try {
                                    ((OutputStream)object2).close();
                                }
                                catch (Throwable throwable) {
                                    ((Throwable)object).addSuppressed(throwable);
                                }
                            } else {
                                ((OutputStream)object2).close();
                            }
                        }
                    }
                }
                catch (Throwable throwable) {
                    object4 = throwable;
                    throw throwable;
                }
                finally {
                    if (object3 != null) {
                        if (object4 != null) {
                            try {
                                object3.close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object4).addSuppressed(throwable);
                            }
                        } else {
                            object3.close();
                        }
                    }
                }
                object3 = path.toFile();
                object4 = new ZipFile((File)object3);
                object2 = null;
                try {
                    object = c02573_YD.a((File)object3, (ZipFile)object4);
                    C02608_Ym c02608_Ym = c02573_YD.a((ZipFile)object4, (C02572_YC)object);
                    c02608_Ym.setModProfileInfo((C02572_YC)object);
                    c07049_cx.update(c02608_Ym);
                }
                catch (Throwable throwable) {
                    object2 = throwable;
                    throw throwable;
                }
                finally {
                    if (object4 != null) {
                        if (object2 != null) {
                            try {
                                ((ZipFile)object4).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object2).addSuppressed(throwable);
                            }
                        } else {
                            ((ZipFile)object4).close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to download mod profile zip!", (Throwable)exception);
                c07049_cx.update(null);
            }
        });
    }

    private void a(C03051_aHD c03051_aHD) {
        C05125_db.minecraft.q(() -> {
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            C05843_rD c05843_rD = c06227_yQ.r(C05852_rM.class);
            if (c05843_rD == null) {
                c05843_rD = c06227_yQ.r(C05855_rP.class);
            }
            if (c05843_rD instanceof C05852_rM) {
                C05843_rD c05843_rD2 = c05843_rD;
                ((C05852_rM)c05843_rD2).vZ().clear();
                c03051_aHD.modProfileDataList.stream().map(this::a).forEach(((C05852_rM)c05843_rD2).vZ()::add);
                ((C05852_rM)c05843_rD2).qG();
            } else if (c05843_rD instanceof C05855_rP) {
                C05855_rP c05855_rP = (C05855_rP)c05843_rD;
                c05855_rP.vZ().clear();
                c03051_aHD.modProfileDataList.stream().map(this::a).forEach(c05855_rP.vZ()::add);
                c05855_rP.wb();
            }
        });
    }

    private void a(C03052_aHE c03052_aHE) {
        C03056_aHI.N04018_a n04018_a = C03056_aHI.N04018_a.SUCCESS;
        String string = C01883_LC.b("Successfully uploaded mod profile!", new Object[0]);
        if (!c03052_aHE.success) {
            n04018_a = C03056_aHI.N04018_a.ERROR;
            switch (c03052_aHE.error) {
                case "PREMIUM_ONLY": {
                    string = C01883_LC.b("Only premium users can upload mod profiles!", new Object[0]);
                    break;
                }
                case "INVALID_PROFILE": {
                    string = C01883_LC.b("Rejected mod profile because of invalid name!", new Object[0]);
                    break;
                }
                case "CENSORED": {
                    string = C01883_LC.b("Rejected mod profile because of censored content!", new Object[0]);
                    break;
                }
                case "INTERNAL_ERROR": {
                    string = C01883_LC.b("An internal error occurred uploading this mod profile!", new Object[0]);
                }
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(string).a(n04018_a).byT());
    }

    private void b(C03052_aHE c03052_aHE) {
        C03056_aHI.N04018_a n04018_a = C03056_aHI.N04018_a.SUCCESS;
        String string = C01883_LC.b("Successfully deleted mod profile!", new Object[0]);
        if (!c03052_aHE.success) {
            n04018_a = C03056_aHI.N04018_a.ERROR;
            switch (c03052_aHE.error) {
                case "INVALID_USER": {
                    string = C01883_LC.b("You can only delete mod profiles created by yourself!", new Object[0]);
                    break;
                }
                case "INTERNAL_ERROR": {
                    string = C01883_LC.b("An internal error occurred uploading this mod profile!", new Object[0]);
                }
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(string).a(n04018_a).byT());
    }

    private void c(C03052_aHE c03052_aHE) {
        if (!c03052_aHE.success) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(C01883_LC.b("An internal error occurred uploading this mod profile!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    private void d(C03052_aHE c03052_aHE) {
        C03056_aHI.N04018_a n04018_a = C03056_aHI.N04018_a.SUCCESS;
        String string = C01883_LC.b("Successfully updated mod profile!", new Object[0]);
        if (!c03052_aHE.success) {
            n04018_a = C03056_aHI.N04018_a.ERROR;
            switch (c03052_aHE.error) {
                case "PREMIUM_ONLY": {
                    string = C01883_LC.b("Only premium users can upload mod profiles!", new Object[0]);
                    break;
                }
                case "INVALID_PROFILE": {
                    string = C01883_LC.b("Rejected mod profile because of invalid name!", new Object[0]);
                    break;
                }
                case "CENSORED": {
                    string = C01883_LC.b("Rejected mod profile because of censored content!", new Object[0]);
                    break;
                }
                case "INTERNAL_ERROR": {
                    string = C01883_LC.b("An internal error occurred uploading this mod profile!", new Object[0]);
                }
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(string).a(n04018_a).byT());
    }

    private void g(String string, Object object) {
        JsonObject jsonObject = C05125_db.iR.toJsonTree(object).getAsJsonObject();
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "mod-profile-service", C05125_db.iR.toJsonTree((Object)new C03184_aJe(string, jsonObject)).getAsJsonObject());
        String string2 = C05125_db.iR.toJson((Object)c03182_aJc);
        LOGGER.info("Sending mod profile request: {} - {}", (Object)string, object);
        C05125_db.jp.b(() -> C05125_db.getInstance().getWrapper().sendStreamsMessage(string2));
    }

    private C02572_YC a(C03097_aHx c03097_aHx) {
        C02572_YC c02572_YC = new C02572_YC();
        c02572_YC.eV(c03097_aHx.profileUuid.toString());
        c02572_YC.setName(c03097_aHx.name);
        c02572_YC.I(c03097_aHx.tags);
        c02572_YC.eT(c03097_aHx.playerName);
        c02572_YC.eX(c03097_aHx.playerUuid.toString());
        c02572_YC.setDescription(c03097_aHx.description);
        c02572_YC.d(c03097_aHx.createdAt);
        c02572_YC.ec(c03097_aHx.numberOfDownloads);
        c02572_YC.fa(c03097_aHx.imageUrl);
        c02572_YC.eZ(c03097_aHx.modProfileZipUrl);
        c02572_YC.a(C02749_aBT.fromFormattedString(c03097_aHx.mcVersion));
        c02572_YC.eW(c03097_aHx.badlionVersion);
        c02572_YC.fc(c03097_aHx.guiScale);
        return c02572_YC;
    }
}

