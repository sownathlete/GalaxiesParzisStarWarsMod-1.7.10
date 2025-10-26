package com.sownathlete.pswg.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import com.sownathlete.pswg.Galaxies;

public class BlockCustomTransparent extends Block {
    private final String textureName;
    private final String renderLayer;
    private IIcon blockIcon;

    public BlockCustomTransparent(String name, String textureName, Material material, float hardness, String harvestTool, int harvestLevel, Block.SoundType stepSound, String renderLayer) {
        super(material);
        this.textureName = textureName;
        this.renderLayer = renderLayer;
        setBlockName(name);
        setHardness(hardness);
        setHarvestLevel(harvestTool, harvestLevel);
        setStepSound(stepSound);
        this.setCreativeTab(Galaxies.TabBlocks);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister iconRegister) {
        this.blockIcon = iconRegister.registerIcon("pswg:" + this.textureName);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return this.blockIcon;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public boolean canRenderInPass(int pass) {
        return renderLayer.equals("TRANSLUCENT") ? pass == 1 : pass == 0;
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
        return this.renderLayer.equals("TRANSLUCENT") ? 1 : 0;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess world, int x, int y, int z, int side) {
        switch (side) {
            case 0: y--; break;
            case 1: y++; break;
            case 2: z--; break;
            case 3: z++; break;
            case 4: x--; break;
            case 5: x++; break;
        }

        Block adjacentBlock = world.getBlock(x, y, z);

        if (this.getUnlocalizedName().toLowerCase().contains("terrarium")) {
            return true;
        }

        return adjacentBlock != this;
    }
}
