package com.sownathlete.pswg.block;

import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockImperialGrateTrapdoor extends BlockTrapDoor {
    public BlockImperialGrateTrapdoor(String name) {
        super(Material.iron);
        this.setBlockName(name);
        this.setBlockTextureName("pswg:" + name);
        this.setHardness(3.5F);
        this.setStepSound(soundTypeMetal);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public int getRenderBlockPass() {
        return 0;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z,
                                    EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (this.blockMaterial == Material.iron) {
            int meta = world.getBlockMetadata(x, y, z);
            meta ^= 4;
            world.setBlockMetadataWithNotify(x, y, z, meta, 2);
            world.playAuxSFXAtEntity(player, 1003, x, y, z, 0);
            return true;
        }
        return super.onBlockActivated(world, x, y, z, player, side, hitX, hitY, hitZ);
    }
}
