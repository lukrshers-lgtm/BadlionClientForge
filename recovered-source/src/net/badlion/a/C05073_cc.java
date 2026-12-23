/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04860_axb;
import net.badlion.a.C05016_bY;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;
import org.apache.logging.log4j.LogManager;

public class C05073_cc {
    public static final C05073_cc gI = new C05073_cc();
    private static final EnumFacing[][] gJ = new EnumFacing[EnumFacing.VALUES.length][];
    private static final EnumFacing.Axis[][] gK = new EnumFacing.Axis[EnumFacing.Axis.values().length][];
    private static final BlockLog.EnumAxis[][] gL = new BlockLog.EnumAxis[EnumFacing.Axis.values().length][];
    private static final BlockQuartz.EnumType[][] gM = new BlockQuartz.EnumType[EnumFacing.Axis.values().length][];

    public boolean b(C04796_awQ c04796_awQ, EnumFacing enumFacing, boolean bl) {
        if (c04796_awQ == null) {
            return false;
        }
        try {
            C04786_awG c04786_awG = c04796_awQ.eh();
            C04860_axb c04860_axb = this.b(c04786_awG, enumFacing, bl);
            this.a(c04796_awQ, enumFacing);
            c04796_awQ.a(c04860_axb);
            for (C02378_UU c02378_UU : c04796_awQ.eh().bkO()) {
                c04796_awQ.a(c02378_UU);
            }
            return true;
        }
        catch (N06402_a n06402_a) {
            LogManager.getLogger().error(n06402_a.getMessage());
        }
        catch (Exception exception) {
            LogManager.getLogger().fatal("Something went wrong!", (Throwable)exception);
        }
        return false;
    }

    private void a(C04796_awQ c04796_awQ, EnumFacing enumFacing) {
        C02525_XI c02525_XI = c04796_awQ.em();
        switch (enumFacing) {
            case DOWN: 
            case UP: {
                int n = (c04796_awQ.eh().getWidth() - c04796_awQ.eh().getLength()) / 2;
                c02525_XI.Q(c02525_XI.getX() + n, c02525_XI.getY(), c02525_XI.getZ() - n);
                break;
            }
            case NORTH: 
            case SOUTH: {
                int n = (c04796_awQ.eh().getWidth() - c04796_awQ.eh().getHeight()) / 2;
                c02525_XI.Q(c02525_XI.getX() + n, c02525_XI.getY() - n, c02525_XI.getZ());
                break;
            }
            case WEST: 
            case EAST: {
                int n = (c04796_awQ.eh().getHeight() - c04796_awQ.eh().getLength()) / 2;
                c02525_XI.Q(c02525_XI.getX(), c02525_XI.getY() + n, c02525_XI.getZ() - n);
                break;
            }
        }
    }

    public C04860_axb b(C04786_awG c04786_awG, EnumFacing enumFacing, boolean bl) {
        Object object;
        Object object2;
        Vec3i vec3i = this.a(enumFacing, c04786_awG.getWidth(), c04786_awG.getHeight(), c04786_awG.getLength());
        C04860_axb c04860_axb = new C04860_axb(c04786_awG.getIcon(), vec3i.getX(), vec3i.getY(), vec3i.getZ());
        C02525_XI c02525_XI = new C02525_XI();
        C02525_XI c02525_XI2 = new C02525_XI();
        for (BlockPos object32 : BlockPos.getAllInBoxMutable(new BlockPos(0, 0, 0), new BlockPos(c04786_awG.getWidth() - 1, c04786_awG.getHeight() - 1, c04786_awG.getLength() - 1))) {
            c02525_XI2.Q(object32.getX(), object32.getY(), object32.getZ());
            object2 = ((C03530_aQF)c04786_awG.k(c02525_XI2)).bJM();
            object = this.b((IBlockState)object2, enumFacing, bl);
            c04860_axb.a(this.b(c02525_XI2, enumFacing, vec3i, c02525_XI), new C03530_aQF((IBlockState)object));
        }
        List<C02378_UU> list = c04786_awG.bkO();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            object2 = (C02378_UU)iterator.next();
            object = object2.ZC();
            object2.c(this.b((C02554_Xl)object, enumFacing, vec3i, c02525_XI));
            c04860_axb.a(object2.ZC(), (C02378_UU)object2);
        }
        return c04860_axb;
    }

    private Vec3i a(EnumFacing enumFacing, int n, int n2, int n3) {
        switch (enumFacing) {
            case DOWN: 
            case UP: {
                return new Vec3i(n3, n2, n);
            }
            case NORTH: 
            case SOUTH: {
                return new Vec3i(n2, n, n3);
            }
            case WEST: 
            case EAST: {
                return new Vec3i(n, n3, n2);
            }
        }
        throw new N06402_a("'%s' is not a valid axis!", enumFacing.getName());
    }

    private C02554_Xl b(C02554_Xl c02554_Xl, EnumFacing enumFacing, Vec3i vec3i, C02525_XI c02525_XI) {
        switch (enumFacing) {
            case DOWN: {
                return c02525_XI.Q(c02554_Xl.getZ(), c02554_Xl.getY(), vec3i.getZ() - 1 - c02554_Xl.getX());
            }
            case UP: {
                return c02525_XI.Q(vec3i.getX() - 1 - c02554_Xl.getZ(), c02554_Xl.getY(), c02554_Xl.getX());
            }
            case NORTH: {
                return c02525_XI.Q(vec3i.getX() - 1 - c02554_Xl.getY(), c02554_Xl.getX(), c02554_Xl.getZ());
            }
            case SOUTH: {
                return c02525_XI.Q(c02554_Xl.getY(), vec3i.getY() - 1 - c02554_Xl.getX(), c02554_Xl.getZ());
            }
            case WEST: {
                return c02525_XI.Q(c02554_Xl.getX(), vec3i.getY() - 1 - c02554_Xl.getZ(), c02554_Xl.getY());
            }
            case EAST: {
                return c02525_XI.Q(c02554_Xl.getX(), c02554_Xl.getZ(), vec3i.getZ() - 1 - c02554_Xl.getY());
            }
        }
        throw new N06402_a("'%s' is not a valid axis!", enumFacing.getName());
    }

    private IBlockState b(IBlockState iBlockState, EnumFacing enumFacing, boolean bl) {
        Object object;
        Object object2;
        IProperty iProperty = C05016_bY.a(iBlockState, "facing");
        if (iProperty instanceof PropertyDirection) {
            object2 = iBlockState.getValue(iProperty);
            if (object2 instanceof EnumFacing) {
                object = C05073_cc.b(enumFacing, (EnumFacing)object2);
                if (iProperty.getAllowedValues().contains(object)) {
                    return iBlockState.withProperty(iProperty, object);
                }
            }
        } else if (iProperty instanceof PropertyEnum) {
            if (BlockLever.EnumOrientation.class.isAssignableFrom(iProperty.getValueClass())) {
                object2 = (BlockLever.EnumOrientation)iBlockState.getValue(iProperty);
                object = C05073_cc.b(enumFacing, (BlockLever.EnumOrientation)object2);
                if (iProperty.getAllowedValues().contains(object)) {
                    return iBlockState.withProperty(iProperty, object);
                }
            }
        } else if (iProperty != null) {
            LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", Block.blockRegistry.getNameForObject(iBlockState.getBlock()), (Object)iProperty.getClass().getSimpleName());
        }
        if ((object2 = C05016_bY.a(iBlockState, "axis")) instanceof PropertyEnum) {
            if (EnumFacing.Axis.class.isAssignableFrom(object2.getValueClass())) {
                object = (EnumFacing.Axis)iBlockState.getValue(object2);
                EnumFacing.Axis axis = C05073_cc.a(enumFacing, (EnumFacing.Axis)object);
                return iBlockState.withProperty(object2, axis);
            }
            if (BlockLog.EnumAxis.class.isAssignableFrom(object2.getValueClass())) {
                object = (BlockLog.EnumAxis)iBlockState.getValue(object2);
                BlockLog.EnumAxis enumAxis = C05073_cc.a(enumFacing, (BlockLog.EnumAxis)object);
                return iBlockState.withProperty(object2, enumAxis);
            }
        } else if (object2 != null) {
            LogManager.getLogger().error("'{}': found 'axis' property with unknown type {}", Block.blockRegistry.getNameForObject(iBlockState.getBlock()), (Object)object2.getClass().getSimpleName());
        }
        if ((object = C05016_bY.a(iBlockState, "variant")) instanceof PropertyEnum && BlockQuartz.EnumType.class.isAssignableFrom(object.getValueClass())) {
            BlockQuartz.EnumType enumType = (BlockQuartz.EnumType)iBlockState.getValue(object);
            BlockQuartz.EnumType enumType2 = C05073_cc.a(enumFacing, enumType);
            return iBlockState.withProperty(object, enumType2);
        }
        if (!(bl || iProperty == null && object2 == null)) {
            throw new N06402_a("'%s' cannot be rotated around '%s'", Block.blockRegistry.getNameForObject(iBlockState.getBlock()), enumFacing);
        }
        return iBlockState;
    }

    private static EnumFacing b(EnumFacing enumFacing, EnumFacing enumFacing2) {
        return gJ[enumFacing.ordinal()][enumFacing2.ordinal()];
    }

    private static EnumFacing.Axis a(EnumFacing enumFacing, EnumFacing.Axis axis) {
        return gK[enumFacing.getAxis().ordinal()][axis.ordinal()];
    }

    private static BlockLog.EnumAxis a(EnumFacing enumFacing, BlockLog.EnumAxis enumAxis) {
        return gL[enumFacing.getAxis().ordinal()][enumAxis.ordinal()];
    }

    private static BlockQuartz.EnumType a(EnumFacing enumFacing, BlockQuartz.EnumType enumType) {
        return gM[enumFacing.getAxis().ordinal()][enumType.ordinal()];
    }

    private static BlockLever.EnumOrientation b(EnumFacing enumFacing, BlockLever.EnumOrientation enumOrientation) {
        EnumFacing enumFacing2 = enumFacing.getAxis().isVertical() && enumOrientation.getFacing().getAxis().isVertical() ? (enumOrientation == BlockLever.EnumOrientation.UP_X || enumOrientation == BlockLever.EnumOrientation.DOWN_X ? EnumFacing.NORTH : EnumFacing.WEST) : enumOrientation.getFacing();
        EnumFacing enumFacing3 = C05073_cc.b(enumFacing, enumOrientation.getFacing());
        return BlockLever.EnumOrientation.forFacings(enumFacing3, enumFacing2);
    }

    static {
        C05073_cc.gJ[EnumFacing.DOWN.ordinal()] = new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH};
        C05073_cc.gJ[EnumFacing.UP.ordinal()] = new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH};
        C05073_cc.gJ[EnumFacing.NORTH.ordinal()] = new EnumFacing[]{EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.DOWN, EnumFacing.UP};
        C05073_cc.gJ[EnumFacing.SOUTH.ordinal()] = new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.UP, EnumFacing.DOWN};
        C05073_cc.gJ[EnumFacing.WEST.ordinal()] = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.UP, EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.EAST};
        C05073_cc.gJ[EnumFacing.EAST.ordinal()] = new EnumFacing[]{EnumFacing.SOUTH, EnumFacing.NORTH, EnumFacing.DOWN, EnumFacing.UP, EnumFacing.WEST, EnumFacing.EAST};
        C05073_cc.gK[EnumFacing.Axis.X.ordinal()] = new EnumFacing.Axis[]{EnumFacing.Axis.X, EnumFacing.Axis.Z, EnumFacing.Axis.Y};
        C05073_cc.gK[EnumFacing.Axis.Y.ordinal()] = new EnumFacing.Axis[]{EnumFacing.Axis.Z, EnumFacing.Axis.Y, EnumFacing.Axis.X};
        C05073_cc.gK[EnumFacing.Axis.Z.ordinal()] = new EnumFacing.Axis[]{EnumFacing.Axis.Y, EnumFacing.Axis.X, EnumFacing.Axis.Z};
        C05073_cc.gL[EnumFacing.Axis.X.ordinal()] = new BlockLog.EnumAxis[]{BlockLog.EnumAxis.X, BlockLog.EnumAxis.Z, BlockLog.EnumAxis.Y, BlockLog.EnumAxis.NONE};
        C05073_cc.gL[EnumFacing.Axis.Y.ordinal()] = new BlockLog.EnumAxis[]{BlockLog.EnumAxis.Z, BlockLog.EnumAxis.Y, BlockLog.EnumAxis.X, BlockLog.EnumAxis.NONE};
        C05073_cc.gL[EnumFacing.Axis.Z.ordinal()] = new BlockLog.EnumAxis[]{BlockLog.EnumAxis.Y, BlockLog.EnumAxis.X, BlockLog.EnumAxis.Z, BlockLog.EnumAxis.NONE};
        C05073_cc.gM[EnumFacing.Axis.X.ordinal()] = new BlockQuartz.EnumType[]{BlockQuartz.EnumType.DEFAULT, BlockQuartz.EnumType.CHISELED, BlockQuartz.EnumType.LINES_Z, BlockQuartz.EnumType.LINES_X, BlockQuartz.EnumType.LINES_Y};
        C05073_cc.gM[EnumFacing.Axis.Y.ordinal()] = new BlockQuartz.EnumType[]{BlockQuartz.EnumType.DEFAULT, BlockQuartz.EnumType.CHISELED, BlockQuartz.EnumType.LINES_Y, BlockQuartz.EnumType.LINES_Z, BlockQuartz.EnumType.LINES_X};
        C05073_cc.gM[EnumFacing.Axis.Z.ordinal()] = new BlockQuartz.EnumType[]{BlockQuartz.EnumType.DEFAULT, BlockQuartz.EnumType.CHISELED, BlockQuartz.EnumType.LINES_X, BlockQuartz.EnumType.LINES_Y, BlockQuartz.EnumType.LINES_Z};
    }

    public static class N06402_a
    extends Exception {
        N06402_a(String string, Object ... objectArray) {
            super(String.format(Locale.ROOT, string, objectArray));
        }
    }
}

