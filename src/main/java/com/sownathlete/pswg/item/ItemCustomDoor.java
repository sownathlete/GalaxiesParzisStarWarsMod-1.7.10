package com.sownathlete.pswg.item;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ItemCustomDoor extends ItemDoor {

    private final Block doorBlock;

    public ItemCustomDoor(Block doorBlock) {
        super(Material.wood);
        String name = doorBlock.getUnlocalizedName().substring(5);

        if (name.endsWith("_planks_door")) {
            name = name.replace("_planks_door", "_door");
        }

        this.doorBlock = doorBlock;
        this.setUnlocalizedName(doorBlock.getUnlocalizedName().substring(5) + "_item");
        this.setTextureName("pswg:" + name);
    }

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world,
                             int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
        if (side != 1) return false;
        ++y;

        if (player.canPlayerEdit(x, y, z, side, stack) && player.canPlayerEdit(x, y + 1, z, side, stack)) {
            if (!doorBlock.canPlaceBlockAt(world, x, y, z)) return false;

            int meta = MathHelper.floor_double((player.rotationYaw + 180.0F) * 4.0F / 360.0F - 0.5D) & 3;
            ItemDoor.placeDoorBlock(world, x, y, z, meta, doorBlock);
            --stack.stackSize;
            return true;
        }
        return false;
    }

    @Override
    public String getItemStackDisplayName(ItemStack stack) {
        return doorBlock.getLocalizedName();
    }
}
