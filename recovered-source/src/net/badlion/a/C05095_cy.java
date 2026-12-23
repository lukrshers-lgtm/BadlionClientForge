/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ListMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonParseException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.gson.JsonParseException;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05087_cq;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.util.vector.Vector3f;

public class C05095_cy {
    private static final boolean hP = false;
    private static final Vector3f hQ = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f hR = new Vector3f(16.0f, 16.0f, 16.0f);
    private static final List<ModelResourceLocation> hS = Lists.newArrayList();
    private static final ListMultimap<ResourceLocation, ModelBlockDefinition> hT = ArrayListMultimap.create();
    private static final ListMultimap<ResourceLocation, ModelBlock> hU = ArrayListMultimap.create();
    private static final Object lock = new Object();
    private static final Logger LOGGER = LogManager.getLogger();

    @C02746_aBQ
    public static void processTexture(BufferedImage[] bufferedImageArray, ResourceLocation resourceLocation) {
    }

    @C02746_aBQ
    public static void clearData() {
    }

    @C02746_aBQ
    public static void registerDefinition(ResourceLocation resourceLocation, List<ModelBlockDefinition> list) {
    }

    @C02746_aBQ
    public static void registerState(ModelResourceLocation modelResourceLocation) {
    }

    @C02746_aBQ
    public static void loadModels(IResourceManager iResourceManager) {
    }

    private static void d(IResourceManager iResourceManager) {
        ArrayDeque arrayDeque = Queues.newArrayDeque();
        HashSet hashSet = Sets.newHashSet();
        for (Object object : hU.keySet()) {
            hashSet.add(object);
            for (Object object2 : hU.get(object)) {
                ResourceLocation resourceLocation;
                if (object2 == null || (resourceLocation = ((ModelBlock)object2).getParentLocation()) == null) continue;
                arrayDeque.add(resourceLocation);
            }
        }
        while (!arrayDeque.isEmpty()) {
            ResourceLocation resourceLocation = (ResourceLocation)arrayDeque.pop();
            try {
                if (!hU.get((Object)resourceLocation).isEmpty()) continue;
                C05095_cy.b(iResourceManager, resourceLocation);
                for (Object object : hU.get((Object)resourceLocation)) {
                    Object object2;
                    if (object == null || (object2 = ((ModelBlock)object).getParentLocation()) == null || hashSet.contains(object2)) continue;
                    arrayDeque.add(object2);
                }
            }
            catch (Exception exception) {
                LOGGER.warn("Unable to load model: '" + resourceLocation + "'", (Throwable)exception);
            }
            hashSet.add(resourceLocation);
        }
    }

    @C02746_aBQ
    public static void mergeData(Map<ModelResourceLocation, ModelBlockDefinition.Variants> map, Map<ResourceLocation, ModelBlock> map2) {
    }

    private static ModelBlock a(ResourceLocation resourceLocation, ResourceLocation resourceLocation2) {
        C05087_cq c05087_cq = null;
        int n = Integer.MAX_VALUE;
        while (true) {
            ResourceLocation resourceLocation3 = resourceLocation2;
            C05087_cq c05087_cq2 = null;
            int n2 = 0;
            while (resourceLocation3 != null) {
                C05087_cq c05087_cq3 = C05095_cy.b(resourceLocation3, n);
                if (c05087_cq3 == null) {
                    return null;
                }
                if (c05087_cq == null) {
                    c05087_cq = c05087_cq3;
                }
                if (c05087_cq2 != null) {
                    c05087_cq2.a(c05087_cq3);
                }
                c05087_cq2 = c05087_cq3;
                n2 = Math.max(c05087_cq3.eq(), n2);
                resourceLocation3 = c05087_cq3.getParentLocation();
            }
            if (c05087_cq == null) {
                return null;
            }
            if (n2 < true || !C05095_cy.a(c05087_cq, resourceLocation)) break;
            n = n2 - 1;
            c05087_cq = null;
        }
        return c05087_cq;
    }

    private static boolean a(ModelBlock modelBlock, ResourceLocation resourceLocation) {
        if ("grass".equals(resourceLocation.getResourcePath())) {
            return true;
        }
        for (BlockPart blockPart : modelBlock.getElements()) {
            if (!hQ.equals((Object)blockPart.positionFrom)) {
                return true;
            }
            if (!hR.equals((Object)blockPart.positionTo)) {
                return true;
            }
            for (EnumFacing enumFacing : EnumFacing.values()) {
                BlockPartFace blockPartFace = blockPart.mapFaces.get(enumFacing);
                if (blockPartFace == null) {
                    return true;
                }
                if (blockPartFace.cullFace == null || blockPartFace.cullFace == enumFacing) continue;
                return true;
            }
        }
        return false;
    }

    private static C05087_cq b(ResourceLocation resourceLocation, int n) {
        List list = hU.get((Object)resourceLocation);
        for (int i = Math.min(list.size() - 1, n); i >= 0; --i) {
            ModelBlock modelBlock = (ModelBlock)list.get(i);
            if (modelBlock == null) continue;
            return new C05087_cq(modelBlock, i);
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void b(IResourceManager iResourceManager, ResourceLocation resourceLocation) {
        Object object;
        List<Object> list;
        Object object2;
        Object object3;
        String string = resourceLocation.getResourcePath();
        switch (string) {
            case "builtin/generated": {
                hU.put((Object)resourceLocation, (Object)ModelBakery.MODEL_GENERATED);
                return;
            }
            case "builtin/compass": {
                hU.put((Object)resourceLocation, (Object)ModelBakery.MODEL_COMPASS);
                return;
            }
            case "builtin/clock": {
                hU.put((Object)resourceLocation, (Object)ModelBakery.MODEL_CLOCK);
                return;
            }
            case "builtin/entity": {
                hU.put((Object)resourceLocation, (Object)ModelBakery.MODEL_ENTITY);
                return;
            }
        }
        if (string.startsWith("builtin/")) {
            object3 = string.substring("builtin/".length());
            object2 = ModelBakery.BUILT_IN_MODELS.get(object3);
            if (object2 == null) {
                throw new FileNotFoundException(resourceLocation.toString());
            }
            list = Collections.singletonList(new StringReader((String)object2));
        } else {
            object3 = iResourceManager.getAllResources(C05095_cy.i(resourceLocation));
            list = Lists.newArrayList();
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (IResource)object2.next();
                int n = object.getResourcePackPosition();
                while (list.size() <= n) {
                    list.add(null);
                }
                InputStreamReader inputStreamReader = new InputStreamReader(object.getInputStream(), StandardCharsets.UTF_8);
                list.set(n, inputStreamReader);
            }
        }
        object3 = hU.get((Object)resourceLocation);
        object3.addAll(Collections.nCopies(list.size(), null));
        for (int i = 0; i < list.size(); ++i) {
            object = (Reader)list.get(i);
            if (object == null) continue;
            try {
                ModelBlock modelBlock = ModelBlock.deserialize((Reader)object);
                modelBlock.name = resourceLocation.toString();
                object3.set(i, modelBlock);
                continue;
            }
            catch (JsonParseException jsonParseException) {
                jsonParseException.printStackTrace();
                continue;
            }
            finally {
                ((Reader)object).close();
            }
        }
    }

    private static ResourceLocation h(ResourceLocation resourceLocation) {
        return new ResourceLocation(resourceLocation.getResourceDomain(), "blockstates/" + resourceLocation.getResourcePath() + ".json");
    }

    private static ResourceLocation i(ResourceLocation resourceLocation) {
        return new ResourceLocation(resourceLocation.getResourceDomain(), "models/" + resourceLocation.getResourcePath() + ".json");
    }
}

