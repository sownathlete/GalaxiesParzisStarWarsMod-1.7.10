package com.sownathlete.pswg.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

public abstract class BlockConnected extends Block {
    protected IIcon[] icons = new IIcon[16];
    protected String textureBase;

    public BlockConnected(String name, String textureBase, Material material) {
        super(material);
        this.setBlockName(name);
        this.textureBase = textureBase;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(IBlockAccess world, int x, int y, int z, int side) {
        return getConnectedTexture(world, x, y, z, side);
    }
    
    private String renderLayer = "SOLID";

    public void setBlockLayer(String layer) {
        this.renderLayer = layer;
    }

    public String getBlockLayer() {
        return this.renderLayer;
    }
    
    @Override
    public int getRenderBlockPass() {
        return "TRANSLUCENT".equals(this.renderLayer) ? 1 : 0;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(int side, int meta) {
        return icons[0];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerBlockIcons(IIconRegister reg) {
        for (int i = 0; i < 16; i++) {
            icons[i] = reg.registerIcon("pswg:connected/" + textureBase + "_" + i);
        }
    }

    protected boolean shouldConnectTo(Block neighbor) {
        return neighbor == this;
    }

    protected IIcon getConnectedTexture(IBlockAccess world, int x, int y, int z, int side) {
        if (side != 1 && side != 0)
            return icons[0];

        boolean north = shouldConnectTo(world.getBlock(x, y, z - 1));
        boolean south = shouldConnectTo(world.getBlock(x, y, z + 1));
        boolean west =  shouldConnectTo(world.getBlock(x - 1, y, z));
        boolean east =  shouldConnectTo(world.getBlock(x + 1, y, z));

        int idx = (north ? 1 : 0) |
                  (south ? 2 : 0) |
                  (west  ? 4 : 0) |
                  (east  ? 8 : 0);

        return icons[idx];
    }
}
