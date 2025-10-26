package com.sownathlete.pswg.block;

import com.sownathlete.pswg.Galaxies;
import net.minecraft.block.material.Material;

public class BlockImperialPanel extends BlockConnected {
    public BlockImperialPanel() {
        super("imperialPanel", "imperial_panel", Material.iron);
        this.setHardness(3.0F);
        this.setStepSound(soundTypeMetal);
        this.setCreativeTab(Galaxies.TabBlocks);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }
}
