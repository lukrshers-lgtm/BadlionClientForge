/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02536_XT;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03428_aOJ;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03571_aQu;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;

public class C03529_aQE
implements C02540_XX {
    private final Block block;

    public C03529_aQE(Block block) {
        this.block = block;
    }

    public Block bJL() {
        return this.block;
    }

    @Override
    public boolean b(C02541_XY c02541_XY) {
        return this.block.hasTileEntity();
    }

    @Override
    public boolean akm() {
        return this.block == Blocks.melon_stem || this.block == Blocks.pumpkin_stem;
    }

    @Override
    public boolean aaf() {
        return this.block == Blocks.reeds;
    }

    @Override
    public boolean akn() {
        return this.block == Blocks.coal_ore || this.block == Blocks.iron_ore || this.block == Blocks.gold_ore || this.block == Blocks.lapis_ore || this.block == Blocks.redstone_ore || this.block == Blocks.lit_redstone_ore || this.block == Blocks.emerald_ore || this.block == Blocks.diamond_ore;
    }

    @Override
    public boolean ako() {
        return this.akn() || this.block == Blocks.diamond_block || this.block == Blocks.obsidian;
    }

    @Override
    public boolean akp() {
        return this.block == Blocks.glowstone || this.block == Blocks.quartz_ore || this.block == Blocks.nether_wart || this.block == Blocks.stained_glass || this.block == Blocks.stained_glass_pane || this.block == Blocks.sand || this.block == Blocks.mycelium || this.block == Blocks.sponge;
    }

    @Override
    public boolean akq() {
        return this.block == Blocks.log || this.block == Blocks.log2;
    }

    @Override
    public boolean akr() {
        return this.block == Blocks.planks;
    }

    @Override
    public boolean aks() {
        return this.block == Blocks.water || this.block == Blocks.flowing_water;
    }

    @Override
    public boolean akt() {
        return this.block == Blocks.lava || this.block == Blocks.flowing_lava;
    }

    @Override
    public boolean aae() {
        return this.block == Blocks.skull;
    }

    @Override
    public boolean aku() {
        return this.block instanceof BlockDirectional;
    }

    @Override
    public boolean akv() {
        return this.block instanceof BlockFenceGate;
    }

    @Override
    public boolean akw() {
        return this.block instanceof BlockBanner.BlockBannerStanding;
    }

    @Override
    public boolean akx() {
        return this.block instanceof BlockBanner.BlockBannerHanging;
    }

    @Override
    public boolean aky() {
        return this.block instanceof BlockStandingSign;
    }

    @Override
    public boolean akz() {
        return this.block instanceof BlockWallSign;
    }

    @Override
    public boolean akA() {
        return this.block instanceof BlockRailBase;
    }

    @Override
    public boolean akB() {
        return this.block instanceof BlockLadder;
    }

    @Override
    public int a(C02554_Xl c02554_Xl, boolean bl) {
        C03571_aQu c03571_aQu = (C03571_aQu)c02554_Xl;
        Chunk chunk = Minecraft.getMinecraft().theWorld.getChunkFromBlockCoords(c03571_aQu.bJH());
        return chunk.getLightFor(bl ? EnumSkyBlock.SKY : EnumSkyBlock.BLOCK, c03571_aQu.bJH().add(0, c03571_aQu.getY() == 255 ? 0 : 1, 0));
    }

    @Override
    public float akC() {
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        float f2 = this.g(entityPlayerSP);
        float f3 = (float)((double)this.block.getBlockHardness(null, null) * (entityPlayerSP.canHarvestBlock(this.block) ? 1.5 : 5.0));
        return f3 / f2;
    }

    @Override
    public float akD() {
        return this.akC() * 5.0f;
    }

    @Override
    public String e(C02554_Xl c02554_Xl) {
        C03434_aOP c03434_aOP = (C03434_aOP)this.f(c02554_Xl);
        if (c03434_aOP.isEmpty() || c03434_aOP.bJj() == null || c03434_aOP.bJj().getItem() == null) {
            return "";
        }
        return c03434_aOP.getDisplayName();
    }

    @Override
    public C02442_Vf akE() {
        return new C03428_aOJ(Item.getItemFromBlock(this.block));
    }

    @Override
    @NotNull
    public C02444_Vh f(C02554_Xl c02554_Xl) {
        BlockPos blockPos = ((C03571_aQu)c02554_Xl).bJH();
        if (this.block.getMaterial() == Material.air || Minecraft.getMinecraft().theWorld.getBlockState(blockPos).getBlock() == Blocks.air) {
            return C03424_aOF.cUq;
        }
        Item item = this.block.getItem(Minecraft.getMinecraft().theWorld, blockPos);
        if (item == null) {
            return C03424_aOF.cUq;
        }
        Block block = item instanceof ItemBlock && !this.block.isFlowerPot() ? Block.getBlockFromItem(item) : this.block;
        int n = block.getDamageValue(Minecraft.getMinecraft().theWorld, blockPos);
        if (this.block instanceof BlockBanner) {
            n = ((TileEntityBanner)Minecraft.getMinecraft().theWorld.getTileEntity(blockPos)).getBaseColor();
        }
        return new C03434_aOP(new ItemStack(item, 1, n));
    }

    @Override
    public boolean akF() {
        ItemTool itemTool = (ItemTool)Items.wooden_pickaxe;
        ItemStack itemStack = new ItemStack(itemTool);
        return itemTool.getStrVsBlock(itemStack, this.block) != 1.0f;
    }

    @Override
    public boolean akG() {
        ItemAxe itemAxe = (ItemAxe)Items.wooden_axe;
        boolean bl = (double)itemAxe.getStrVsBlock(new ItemStack(itemAxe), this.block) != 1.0;
        boolean bl2 = Arrays.asList(Blocks.planks, Blocks.bookshelf, Blocks.log, Blocks.log2, Blocks.chest, Blocks.pumpkin, Blocks.lit_pumpkin, Blocks.melon_block, Blocks.ladder).contains(this.block);
        return bl || bl2 && this.akC() > 0.0f;
    }

    @Override
    public boolean akH() {
        ItemTool itemTool = (ItemTool)Items.wooden_shovel;
        ItemStack itemStack = new ItemStack(itemTool);
        return itemTool.getStrVsBlock(itemStack, this.block) != 1.0f;
    }

    @Override
    public boolean akI() {
        return false;
    }

    @Override
    public boolean akJ() {
        ItemShears itemShears = Items.shears;
        ItemStack itemStack = new ItemStack(itemShears);
        boolean bl = this.block.getMaterial() == Material.leaves || this.block == Blocks.web || this.block == Blocks.tallgrass || this.block instanceof BlockBush && !(this.block instanceof BlockFlower) && this.block != Blocks.sapling || this.block == Blocks.vine || this.block == Blocks.tripwire;
        boolean bl2 = itemShears.getStrVsBlock(itemStack, this.block) != 1.0f && this.akC() > 0.0f;
        return bl || bl2;
    }

    @Override
    public boolean akK() {
        return false;
    }

    private float g(EntityPlayer entityPlayer) {
        int n;
        float f2;
        ItemStack itemStack = entityPlayer.getCurrentEquippedItem();
        float f3 = f2 = entityPlayer.getCurrentEquippedItem() != null ? entityPlayer.getCurrentEquippedItem().getStrVsBlock(this.block) : 1.0f;
        if (f2 > 1.0f && (n = EnchantmentHelper.getEfficiencyModifier(entityPlayer)) > 0 && itemStack != null) {
            f2 += (float)(n * n + 1);
        }
        if (entityPlayer.isPotionActive(Potion.digSpeed)) {
            f2 *= 1.0f + (float)(entityPlayer.getActivePotionEffect(Potion.digSpeed).getAmplifier() + 1) * 0.2f;
        }
        if (entityPlayer.isPotionActive(Potion.digSlowdown)) {
            float f4;
            switch (entityPlayer.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) {
                case 0: {
                    f4 = 0.3f;
                    break;
                }
                case 1: {
                    f4 = 0.09f;
                    break;
                }
                case 2: {
                    f4 = 0.0027f;
                    break;
                }
                default: {
                    f4 = 8.1E-4f;
                }
            }
            f2 *= f4;
        }
        if (entityPlayer.isInsideOfMaterial(Material.water) && !EnchantmentHelper.getAquaAffinityModifier(entityPlayer)) {
            f2 /= 5.0f;
        }
        if (!entityPlayer.onGround) {
            f2 /= 5.0f;
        }
        return f2;
    }

    @Override
    public boolean akL() {
        return this.block == null || this.block == Blocks.air;
    }

    @Override
    public boolean afO() {
        return this.block == Blocks.chest || this.block == Blocks.trapped_chest;
    }

    @Override
    public boolean akM() {
        return this.block == Blocks.end_portal_frame;
    }

    @Override
    public boolean akN() {
        return this.block == Blocks.end_portal;
    }

    @Override
    public boolean akP() {
        return this.block == Blocks.sticky_piston || this.block == Blocks.piston;
    }

    @Override
    public boolean akO() {
        return this.block == Blocks.iron_bars;
    }

    @Override
    public boolean akQ() {
        return this.block == Blocks.ice;
    }

    @Override
    public boolean akR() {
        return this.block == Blocks.packed_ice;
    }

    @Override
    public boolean akS() {
        return this.block instanceof BlockStairs;
    }

    @Override
    public boolean akT() {
        return this.block == Blocks.sea_lantern;
    }

    @Override
    public boolean akU() {
        return this.block == Blocks.prismarine;
    }

    @Override
    public boolean akW() {
        return this.block == Blocks.coal_block;
    }

    @Override
    public boolean akV() {
        return this.block == Blocks.emerald_block;
    }

    @Override
    public boolean akX() {
        return this.block == Blocks.quartz_block;
    }

    @Override
    public boolean aaA() {
        return this.block instanceof BlockBed;
    }

    @Override
    public boolean aay() {
        return this.block == Blocks.beacon;
    }

    @Override
    public boolean akY() {
        return this.block instanceof BlockSlab;
    }

    @Override
    public double b(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMinX();
    }

    @Override
    public double c(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMinY();
    }

    @Override
    public double d(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMinZ();
    }

    @Override
    public double e(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMaxX();
    }

    @Override
    public double f(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMaxY();
    }

    @Override
    public double g(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.block.getBlockBoundsMaxZ();
    }

    @Override
    public String akZ() {
        return ((ResourceLocation)Block.blockRegistry.getNameForObject(this.block)).toString();
    }

    @Override
    public boolean ala() {
        return this.block instanceof BlockTripWire;
    }

    @Override
    public boolean alb() {
        return this.block instanceof BlockTripWireHook;
    }

    @Override
    public boolean alc() {
        return this.block == Blocks.fire;
    }

    @Override
    public boolean ald() {
        return this.block instanceof BlockFence;
    }

    @Override
    public boolean aas() {
        return this.block instanceof BlockHopper;
    }

    @Override
    public boolean ale() {
        return this.block instanceof BlockCauldron;
    }

    @Override
    public boolean alf() {
        return false;
    }

    @Override
    public boolean alg() {
        return false;
    }

    @Override
    public boolean alh() {
        return this.block instanceof BlockWall;
    }

    @Override
    public boolean aba() {
        return this.block instanceof BlockStainedGlass || this.block instanceof BlockStainedGlassPane;
    }

    @Override
    public boolean ali() {
        return this.block == Blocks.obsidian || this.block == Blocks.end_stone;
    }

    @Override
    public boolean alj() {
        return this.block == Blocks.brown_mushroom || this.block == Blocks.red_mushroom;
    }

    @Override
    public boolean alk() {
        return this.block == Blocks.red_mushroom;
    }

    @Override
    public boolean all() {
        return this.block == Blocks.lever;
    }

    @Override
    public boolean aar() {
        return this.block == Blocks.barrier;
    }

    @Override
    public C02541_XY alm() {
        return new C03530_aQF(this.block.getDefaultState());
    }

    @Override
    public boolean aln() {
        return this.block instanceof BlockGrass;
    }

    @Override
    public boolean alo() {
        return this.block instanceof BlockDirt;
    }

    @Override
    public boolean alp() {
        return false;
    }

    @Override
    public boolean alq() {
        return this.block instanceof BlockMycelium;
    }

    @Override
    public boolean alr() {
        return false;
    }

    @Override
    public boolean als() {
        return false;
    }

    @Override
    public boolean alt() {
        return false;
    }

    @Override
    public boolean alu() {
        return this.block == Blocks.snow || this.block == Blocks.snow_layer;
    }

    @Override
    public boolean alv() {
        return this.block == Blocks.snow;
    }

    @Override
    public boolean alw() {
        return this.block instanceof BlockBush && (this.block instanceof BlockDoublePlant || this.block instanceof BlockFlower || this.block instanceof BlockMushroom || this.block instanceof BlockSapling || this.block instanceof BlockTallGrass);
    }

    @Override
    public boolean alx() {
        return this.block == Blocks.flower_pot;
    }

    @Override
    public boolean aly() {
        return false;
    }

    @Override
    public boolean alz() {
        return this.block == Blocks.reeds;
    }

    @Override
    public boolean alA() {
        return this.block == Blocks.redstone_torch;
    }

    @Override
    public boolean isButton() {
        return this.block instanceof BlockButton;
    }

    @Override
    public boolean alB() {
        return false;
    }

    @Override
    public boolean alC() {
        return this.block == Blocks.vine;
    }

    @Override
    public boolean alD() {
        return this.block == Blocks.waterlily;
    }

    @Override
    public boolean alE() {
        return this.block == Blocks.redstone_wire;
    }

    @Override
    public boolean alF() {
        return this.block == Blocks.melon_stem;
    }

    @Override
    public boolean alG() {
        return this.block == Blocks.pumpkin_stem;
    }

    @Override
    public boolean alH() {
        return this.block == Blocks.leaves;
    }

    @Override
    public boolean alI() {
        return false;
    }

    @Override
    public boolean alJ() {
        return false;
    }

    @Override
    public boolean alK() {
        return this.block == Blocks.glowstone;
    }

    @Override
    public C02536_XT alL() {
        if (this.alj()) {
            return C02536_XT.MUSHROOM;
        }
        if (this.aaf()) {
            return C02536_XT.SUGAR_CANE;
        }
        if (this.block == Blocks.carrots) {
            return C02536_XT.CARROT;
        }
        if (this.block == Blocks.potatoes) {
            return C02536_XT.POTATO;
        }
        if (this.block == Blocks.cocoa) {
            return C02536_XT.COCOA_BEANS;
        }
        if (this.block == Blocks.pumpkin) {
            return C02536_XT.PUMPKIN;
        }
        if (this.block == Blocks.melon_block) {
            return C02536_XT.MELON;
        }
        if (this.block == Blocks.cactus) {
            return C02536_XT.CACTUS;
        }
        if (this.block == Blocks.wheat) {
            return C02536_XT.WHEAT;
        }
        if (this.block == Blocks.nether_wart) {
            return C02536_XT.NETHER_WART;
        }
        return C02536_XT.NONE;
    }

    @Override
    public boolean alM() {
        return this.block == Blocks.stone;
    }

    @Override
    public boolean alN() {
        return this.block == Blocks.cobblestone;
    }

    @Override
    public boolean alO() {
        return this.block == Blocks.bedrock;
    }

    @Override
    public boolean alP() {
        return this.block == Blocks.redstone_block;
    }

    @Override
    public boolean alQ() {
        return this.block == Blocks.stained_hardened_clay;
    }

    @Override
    public boolean alR() {
        return this.block instanceof BlockAnvil;
    }

    @Override
    public boolean alS() {
        return false;
    }

    @Override
    public boolean alT() {
        return false;
    }

    @Override
    public boolean alU() {
        return false;
    }

    @Override
    public Optional<C02382_UY> alV() {
        String string = ((ResourceLocation)Block.blockRegistry.getNameForObject(this.block)).getResourcePath();
        try {
            return Optional.of(C02382_UY.valueOf(string.toUpperCase(Locale.ROOT)));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Optional.empty();
        }
    }

    @Override
    public boolean alW() {
        return false;
    }

    public boolean equals(Object object) {
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03529_aQE c03529_aQE = (C03529_aQE)object;
        return this.block == c03529_aQE.block;
    }
}

