package com.sownathlete.pswg.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockCustomSlab extends BlockSlab {
    private final boolean isDouble;
    private final Block mainBlock;
    private final Item singleSlabItem;

    @SideOnly(Side.CLIENT)
    private IIcon sideIcon;

    private String customSideTexture;

    public BlockCustomSlab(boolean isDouble, Block mainBlock, Item singleSlabItem) {
        super(isDouble, mainBlock.getMaterial());
        this.isDouble = isDouble;
        this.mainBlock = mainBlock;
        this.singleSlabItem = singleSlabItem;

        String name = mainBlock.getUnlocalizedName().substring(5);
        this.setBlockName(name + "_slab");
        this.setHardness(mainBlock.getBlockHardness(null, 0, 0, 0));
        this.setStepSound(mainBlock.stepSound);

        if (!isDouble) {
            this.setCreativeTab(CreativeTabs.tabAllSearch);
        }
    }

    public BlockCustomSlab setCustomSideTexture(String texture) {
        this.customSideTexture = texture;
        return this;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister iconRegister) {
        if (this.customSideTexture != null) {
            this.sideIcon = iconRegister.registerIcon(this.customSideTexture);
        } else {
            this.sideIcon = this.mainBlock.getBlockTextureFromSide(2);
        }
    }

    @Override
    public IIcon getIcon(int side, int meta) {
        if (side == 0 || side == 1) {
            return this.mainBlock.getIcon(side, meta);
        } else {
            return this.sideIcon;
        }
    }

    @Override
    public int quantityDropped(Random random) {
        return this.isDouble ? 2 : 1;
    }

    @Override
    public Item getItemDropped(int metadata, Random rand, int fortune) {
        return Item.getItemFromBlock(this);
    }

    @Override
    public String func_150002_b(int metadata) {
        return this.getUnlocalizedName();
    }

    @Override
    protected ItemStack createStackedBlock(int id) {
        return new ItemStack(this, 1, id);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public Item getItem(World world, int x, int y, int z) {
        return Item.getItemFromBlock(this);
    }
}
