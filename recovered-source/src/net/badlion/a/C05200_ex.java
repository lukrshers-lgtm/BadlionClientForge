/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05201_ey;

@C02744_aBO
public class C05200_ex {
    public String name = "";
    public String primaryMesh = "";
    public float scale = 1.0f;
    public float scaleGui = 1.0f;
    public float scaleItems = 1.0f;
    public boolean renderHeldItems = true;
    public Map<String, C05201_ey> leftHands = new HashMap<String, C05201_ey>();
    public Map<String, C05201_ey> rightHands = new HashMap<String, C05201_ey>();
    public String head = "head";
    public Map<String, C05193_eq> meshes = new HashMap<String, C05193_eq>();

    public void a(C05200_ex c05200_ex) {
        this.name = c05200_ex.name;
        this.primaryMesh = c05200_ex.primaryMesh;
        this.scale = c05200_ex.scale;
        this.scaleGui = c05200_ex.scaleGui;
        this.scaleItems = c05200_ex.scaleItems;
        this.renderHeldItems = c05200_ex.renderHeldItems;
        this.head = c05200_ex.head;
        this.leftHands.clear();
        this.rightHands.clear();
        this.meshes.clear();
        for (Map.Entry<String, C05201_ey> entry : c05200_ex.leftHands.entrySet()) {
            this.leftHands.put(entry.getKey(), entry.getValue().kd());
        }
        for (Map.Entry<String, C05201_ey> entry : c05200_ex.rightHands.entrySet()) {
            this.rightHands.put(entry.getKey(), entry.getValue().kd());
        }
        for (Map.Entry<String, Object> entry : c05200_ex.meshes.entrySet()) {
            this.meshes.put(entry.getKey(), ((C05193_eq)entry.getValue()).kc());
        }
    }
}

