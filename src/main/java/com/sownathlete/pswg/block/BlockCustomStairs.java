package com.sownathlete.pswg.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;
import net.minecraft.creativetab.CreativeTabs;

public class BlockCustomStairs extends BlockStairs {

    public BlockCustomStairs(Block mainBlock) {
        super(mainBlock, 0);
        String name = mainBlock.getUnlocalizedName().substring(5);
        this.setBlockName(name + "_stairs");
        this.setBlockTextureName("pswg:" + name);
        this.setHardness(mainBlock.getBlockHardness(null, 0, 0, 0));
        this.setStepSound(mainBlock.stepSound);
        this.setCreativeTab(CreativeTabs.tabAllSearch);
    }
}