package com.sownathlete.pswg.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.creativetab.CreativeTabs;

public class BlockCustomFenceGate extends BlockFenceGate {

    public BlockCustomFenceGate(Block baseBlock) {
        String name = baseBlock.getUnlocalizedName().substring(5);
        this.setBlockName(name + "_fence_gate");
        this.setBlockTextureName("pswg:" + baseBlock);
        this.setHardness(baseBlock.getBlockHardness(null, 0, 0, 0));
        this.setStepSound(baseBlock.stepSound);
        this.setCreativeTab(CreativeTabs.tabAllSearch);
    }
}