/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C04991_b;
import net.badlion.a.C05203_f;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05574_m;

@C05574_m
public class C05309_h
extends C04991_b {
    private final List<C05362_i> boxes;
    private boolean editable = true;
    private transient boolean initialized = false;

    public C05309_h(List<C05362_i> list, C05521_l c05521_l, float f2, float f3, float f4, float f5, int n, int n2) {
        super(c05521_l, f2, f3, f4, f5, n, n2);
        this.boxes = list;
        this.init();
    }

    @Override
    public C05203_f matchesIdentifier(String string) {
        this.init();
        for (C05362_i c05362_i : this.boxes) {
            C05203_f c05203_f = c05362_i.matchesIdentifier(string);
            if (c05203_f == null) continue;
            return c05203_f;
        }
        return super.matchesIdentifier(string);
    }

    @Override
    public void handleResize(int n, int n2) {
        this.init();
        super.handleResize(n, n2);
        for (C05362_i c05362_i : this.boxes) {
            c05362_i.handleResize(n, n2);
        }
    }

    @Override
    public void setPosition(C05521_l c05521_l, float f2, float f3) {
        super.setPosition(c05521_l, f2, f3);
        for (C05362_i c05362_i : this.boxes) {
            c05362_i.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
        }
    }

    @Override
    public void setSize(float f2, float f3) {
        super.setSize(f2, f3);
        for (C05362_i c05362_i : this.boxes) {
            c05362_i.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
        }
    }

    @Override
    public C05203_f clone() {
        throw new UnsupportedOperationException("Grouped boxes cannot be cloned!");
    }

    public List<C05362_i> getBoxes() {
        return this.boxes;
    }

    public void setEditable(boolean bl) {
        this.editable = bl;
    }

    public boolean isEditable() {
        return this.editable;
    }

    private void init() {
        if (!this.initialized) {
            for (C05362_i c05362_i : this.boxes) {
                c05362_i.setParent(this);
            }
            this.initialized = true;
        }
    }
}

