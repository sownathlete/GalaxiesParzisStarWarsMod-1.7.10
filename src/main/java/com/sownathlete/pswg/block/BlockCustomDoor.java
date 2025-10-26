package com.sownathlete.pswg.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.IconFlipped;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import java.util.Random;

import com.sownathlete.pswg.container.SwgBlocks;
import com.sownathlete.pswg.container.SwgItems;

public class BlockCustomDoor extends BlockDoor {

    @SideOnly(Side.CLIENT)
    private IIcon[] iconTop;
    @SideOnly(Side.CLIENT)
    private IIcon[] iconBottom;

    private final String textureName;

    public BlockCustomDoor(String textureName) {
        super(Material.wood);
        this.textureName = textureName;
        this.setBlockName(textureName + "_door");
        this.setStepSound(soundTypeWood);
        this.setHardness(3.0F);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(int side, int meta) {
        return this.iconBottom[0];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(IBlockAccess world, int x, int y, int z, int side) {
        if (side != 1 && side != 0) {
            int state = this.func_150012_g(world, x, y, z);
            int orientation = state & 3;
            boolean isOpen = (state & 4) != 0;
            boolean flipped = false;
            boolean isUpper = (state & 8) != 0;

            if (isOpen) {
                if (orientation == 0 && side == 2) flipped = !flipped;
                else if (orientation == 1 && side == 5) flipped = !flipped;
                else if (orientation == 2 && side == 3) flipped = !flipped;
                else if (orientation == 3 && side == 4) flipped = !flipped;
            } else {
                if (orientation == 0 && side == 5) flipped = !flipped;
                else if (orientation == 1 && side == 3) flipped = !flipped;
                else if (orientation == 2 && side == 4) flipped = !flipped;
                else if (orientation == 3 && side == 2) flipped = !flipped;
                if ((state & 16) != 0) flipped = !flipped;
            }

            return isUpper ? this.iconTop[flipped ? 1 : 0] : this.iconBottom[flipped ? 1 : 0];
        }

        return this.iconBottom[0];
    }
    
    @Override
    public void onBlockAdded(World world, int x, int y, int z) {
        super.onBlockAdded(world, x, y, z);
        world.playSoundEffect(
            x + 0.5D,
            y + 0.5D,
            z + 0.5D,
            this.stepSound.func_150496_b(),
            this.stepSound.getVolume() * 0.75F,
            this.stepSound.getPitch()
        );
    }
    
    @Override
    @SideOnly(Side.CLIENT)
    public ItemStack getPickBlock(net.minecraft.util.MovingObjectPosition target, World world, int x, int y, int z) {
        return new ItemStack(SwgBlocks.getRegisteredItem(this.textureName + "_door_item"));
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerBlockIcons(IIconRegister reg) {
        this.iconTop = new IIcon[2];
        this.iconBottom = new IIcon[2];

        this.iconTop[0] = reg.registerIcon("pswg:" + textureName + "_door_top");
        this.iconBottom[0] = reg.registerIcon("pswg:" + textureName + "_door_bottom");
        this.iconTop[1] = new IconFlipped(this.iconTop[0], true, false);
        this.iconBottom[1] = new IconFlipped(this.iconBottom[0], true, false);
    }

    @Override
    public Item getItemDropped(int meta, Random rand, int fortune) {
        return SwgItems.getRegisteredItem(textureName + "_door_item");
    }

    @SideOnly(Side.CLIENT)
    @Override
    public Item getItem(World world, int x, int y, int z) {
        return SwgItems.getRegisteredItem(textureName + "_door_item");
    }
}
