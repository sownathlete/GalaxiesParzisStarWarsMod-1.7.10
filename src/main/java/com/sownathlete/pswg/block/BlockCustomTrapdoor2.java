package com.sownathlete.pswg.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class BlockCustomTrapdoor2 extends BlockTrapDoor {

	public BlockCustomTrapdoor2(Block mainBlock) {
	    super(Material.wood);
	    String name = mainBlock.getUnlocalizedName().substring(5);
	    
	    if (name.endsWith("_planks")) {
	        name = name.substring(0, name.length() - 7);
	    }

	    this.setBlockName(name + "_trapdoor");
	    this.setBlockTextureName("pswg:" + name + "_trapdoor");
	    this.setHardness(mainBlock.getBlockHardness(null, 0, 0, 0));
	    this.setStepSound(mainBlock.stepSound);
	    this.setCreativeTab(CreativeTabs.tabAllSearch);
	}
}