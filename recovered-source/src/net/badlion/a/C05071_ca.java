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
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;
import org.apache.logging.log4j.LogManager;

public class C05071_ca {
    public static final C05071_ca gH = new C05071_ca();

    public boolean a(C04796_awQ c04796_awQ, EnumFacing enumFacing, boolean bl) {
        if (c04796_awQ == null) {
            return false;
        }
        try {
            C04786_awG c04786_awG = c04796_awQ.eh();
            C04860_axb c04860_axb = this.a(c04786_awG, enumFacing, bl);
            c04796_awQ.a(c04860_axb);
            for (C02378_UU c02378_UU : c04796_awQ.eh().bkO()) {
                c04796_awQ.a(c02378_UU);
            }
            return true;
        }
        catch (N06399_a n06399_a) {
            LogManager.getLogger().error(n06399_a.getMessage());
        }
        catch (Exception exception) {
            LogManager.getLogger().fatal("Something went wrong!", (Throwable)exception);
        }
        return false;
    }

    public C04860_axb a(C04786_awG c04786_awG, EnumFacing enumFacing, boolean bl) {
        Object object;
        Object object2;
        Vec3i vec3i = new Vec3i(c04786_awG.getWidth(), c04786_awG.getHeight(), c04786_awG.getLength());
        C04860_axb c04860_axb = new C04860_axb(c04786_awG.getIcon(), vec3i.getX(), vec3i.getY(), vec3i.getZ());
        C02525_XI c02525_XI = new C02525_XI();
        C02525_XI c02525_XI2 = new C02525_XI();
        for (BlockPos object32 : BlockPos.getAllInBoxMutable(new BlockPos(0, 0, 0), new BlockPos(c04786_awG.getWidth() - 1, c04786_awG.getHeight() - 1, c04786_awG.getLength() - 1))) {
            c02525_XI2.Q(object32.getX(), object32.getY(), object32.getZ());
            object2 = ((C03530_aQF)c04786_awG.k(c02525_XI2)).bJM();
            object = this.a((IBlockState)object2, enumFacing, bl);
            c04860_axb.a((C02554_Xl)this.a(c02525_XI2, enumFacing, vec3i, c02525_XI), new C03530_aQF((IBlockState)object));
        }
        List<C02378_UU> list = c04786_awG.bkO();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            object2 = (C02378_UU)iterator.next();
            object = object2.ZC();
            object2.c(this.a((C02554_Xl)object, enumFacing, vec3i, c02525_XI));
            c04860_axb.a(object2.ZC(), (C02378_UU)object2);
        }
        return c04860_axb;
    }

    private C02525_XI a(C02554_Xl c02554_Xl, EnumFacing enumFacing, Vec3i vec3i, C02525_XI c02525_XI) {
        switch (enumFacing) {
            case DOWN: 
            case UP: {
                return c02525_XI.Q(c02554_Xl.getX(), vec3i.getY() - 1 - c02554_Xl.getY(), c02554_Xl.getZ());
            }
            case NORTH: 
            case SOUTH: {
                return c02525_XI.Q(c02554_Xl.getX(), c02554_Xl.getY(), vec3i.getZ() - 1 - c02554_Xl.getZ());
            }
            case WEST: 
            case EAST: {
                return c02525_XI.Q(vec3i.getX() - 1 - c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
            }
        }
        throw new N06399_a("'%s' is not a valid axis!", enumFacing.getName());
    }

    private IBlockState a(IBlockState iBlockState, EnumFacing enumFacing, boolean bl) {
        IProperty iProperty = C05016_bY.a(iBlockState, "facing");
        if (iProperty instanceof PropertyDirection) {
            Object t = iBlockState.getValue(iProperty);
            if (t instanceof EnumFacing) {
                EnumFacing enumFacing2 = C05071_ca.a(enumFacing, (EnumFacing)t);
                if (iProperty.getAllowedValues().contains(enumFacing2)) {
                    return iBlockState.withProperty(iProperty, enumFacing2);
                }
            }
        } else if (iProperty instanceof PropertyEnum) {
            if (BlockLever.EnumOrientation.class.isAssignableFrom(iProperty.getValueClass())) {
                BlockLever.EnumOrientation enumOrientation = (BlockLever.EnumOrientation)iBlockState.getValue(iProperty);
                BlockLever.EnumOrientation enumOrientation2 = C05071_ca.a(enumFacing, enumOrientation);
                if (iProperty.getAllowedValues().contains(enumOrientation2)) {
                    return iBlockState.withProperty(iProperty, enumOrientation2);
                }
            }
        } else if (iProperty != null) {
            LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", Block.blockRegistry.getNameForObject(iBlockState.getBlock()), (Object)iProperty.getClass().getSimpleName());
        }
        if (!bl && iProperty != null) {
            throw new N06399_a("'%s' cannot be flipped across '%s'", Block.blockRegistry.getNameForObject(iBlockState.getBlock()), enumFacing);
        }
        return iBlockState;
    }

    private static EnumFacing a(EnumFacing enumFacing, EnumFacing enumFacing2) {
        if (enumFacing.getAxis() == enumFacing2.getAxis()) {
            return enumFacing2.getOpposite();
        }
        return enumFacing2;
    }

    private static BlockLever.EnumOrientation a(EnumFacing enumFacing, BlockLever.EnumOrientation enumOrientation) {
        if (enumFacing.getAxis() != enumOrientation.getFacing().getAxis()) {
            return enumOrientation;
        }
        EnumFacing enumFacing2 = enumOrientation == BlockLever.EnumOrientation.UP_Z || enumOrientation == BlockLever.EnumOrientation.DOWN_Z ? EnumFacing.NORTH : (enumOrientation == BlockLever.EnumOrientation.UP_X || enumOrientation == BlockLever.EnumOrientation.DOWN_X ? EnumFacing.WEST : enumOrientation.getFacing());
        EnumFacing enumFacing3 = C05071_ca.a(enumFacing, enumOrientation.getFacing());
        return BlockLever.EnumOrientation.forFacings(enumFacing3, enumFacing2);
    }

    public static class N06399_a
    extends Exception {
        N06399_a(String string, Object ... objectArray) {
            super(String.format(Locale.ROOT, string, objectArray));
        }
    }
}

