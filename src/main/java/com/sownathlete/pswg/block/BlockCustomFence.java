package com.sownathlete.pswg.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

import java.util.List;

import com.sownathlete.pswg.Galaxies;

public class BlockCustomFence extends BlockFence {
    private final Block mainBlock;

    public BlockCustomFence(String textureName, Block mainBlock) {
        super("pswg:" + textureName, mainBlock.getMaterial());

        this.mainBlock = mainBlock;

        setBlockName(textureName + "_fence");
        setBlockTextureName("pswg:" + textureName);
        setHardness(mainBlock.getBlockHardness(null, 0, 0, 0));
        setResistance(mainBlock.getExplosionResistance(null));
        setStepSound(mainBlock.stepSound);
        this.setCreativeTab(Galaxies.TabBlocks);
    }

    @Override
    public IIcon getIcon(int side, int meta) {
        return mainBlock.getIcon(side, 0);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List list) {
        if (Item.getItemFromBlock(this) == item) {
            list.add(new ItemStack(item));
        }
    }
}
