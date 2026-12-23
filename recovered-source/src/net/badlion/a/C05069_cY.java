/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 */
package net.badlion.a;

import com.google.common.collect.AbstractIterator;
import net.minecraft.util.BlockPos;

final class C05069_cY
extends AbstractIterator<BlockPos.MutableBlockPos> {
    private BlockPos.MutableBlockPos iH;
    final /* synthetic */ int iI;
    final /* synthetic */ int iJ;
    final /* synthetic */ int iK;
    final /* synthetic */ int iL;
    final /* synthetic */ int iM;
    final /* synthetic */ int iN;

    C05069_cY(int n, int n2, int n3, int n4, int n5, int n6) {
        this.iI = n;
        this.iJ = n2;
        this.iK = n3;
        this.iL = n4;
        this.iM = n5;
        this.iN = n6;
    }

    protected BlockPos.MutableBlockPos eU() {
        BlockPos.MutableBlockPos mutableBlockPos = this.iH;
        if (mutableBlockPos == null) {
            this.iH = mutableBlockPos = new BlockPos.MutableBlockPos(this.iI, this.iJ, this.iK);
            return this.iH;
        }
        int n = mutableBlockPos.getX();
        int n2 = mutableBlockPos.getY();
        int n3 = mutableBlockPos.getZ();
        if (n == this.iL && n2 == this.iM && n3 == this.iN) {
            return (BlockPos.MutableBlockPos)this.endOfData();
        }
        if (n < this.iL) {
            ++n;
        } else if (n2 < this.iM) {
            n = this.iI;
            ++n2;
        } else if (n3 < this.iN) {
            n = this.iI;
            n2 = this.iJ;
            ++n3;
        }
        return mutableBlockPos.set(n, n2, n3);
    }

    protected /* synthetic */ Object computeNext() {
        return this.eU();
    }
}

