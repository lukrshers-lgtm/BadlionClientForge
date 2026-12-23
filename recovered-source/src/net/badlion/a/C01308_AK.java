/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01309_AL;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01883_LC;
import net.badlion.clientcommon.util.C07049_cx;

public class C01308_AK<T, D extends C01308_AK<T, ?>>
extends C01312_AO<D> {
    private final String text;
    private final List<T> Ea;
    private final C07049_cx<T> Ln;
    private final Function<T, String> YJ;
    private T YK;

    public C01308_AK(String string, T t, T[] TArray, C07049_cx<T> c07049_cx) {
        this(string, t, Arrays.asList(TArray), c07049_cx, new C01309_AL());
    }

    public C01308_AK(String string, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        this(string, t, Arrays.asList(TArray), c07049_cx, function);
    }

    public C01308_AK(String string, T t, List<T> list, C07049_cx<T> c07049_cx, Function<T, String> function) {
        super(string);
        this.text = string;
        this.Ea = list;
        this.Ln = c07049_cx;
        this.YJ = function;
        this.YK = t;
        this.Cd();
    }

    private void Cd() {
        this.setLabel(this.getText());
    }

    private String getText() {
        String string = this.YK.toString();
        if (this.YJ != null) {
            string = (String)this.YJ.apply(this.YK);
        }
        return C01883_LC.translate(this.text, string);
    }

    @Override
    public void onClick() {
        int n = this.Ea.indexOf(this.YK);
        this.YK = n + 1 == this.Ea.size() ? this.Ea.get(0) : this.Ea.get(n + 1);
        this.Cd();
        if (this.Ln != null) {
            this.Ln.update(this.YK);
        }
    }
}

