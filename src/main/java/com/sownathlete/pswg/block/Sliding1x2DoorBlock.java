package com.sownathlete.pswg.block;

import com.sownathlete.pswg.container.SwgItems;
import com.sownathlete.pswg.blockentity.SlidingDoorBlockEntity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class Sliding1x2DoorBlock extends BlockContainer {

    private static final float HALF_THICK = 0.25F;

    public Sliding1x2DoorBlock() {
        super(BlockConstants.MATERIAL_IRON);
        setBlockName("sliding_door");
        setBlockTextureName("pswg:render/sliding_door");
        setHardness(3.5F);
        setResistance(20.0F);
        setHarvestLevel("pickaxe", 1);
        setStepSound(BlockConstants.SOUND_METAL);
        setCreativeTab(CreativeTabs.tabRedstone);
    }

    private int baseY(World w, int x, int y, int z) {
        return (w.getBlockMetadata(x, y, z) & 8) != 0 ? y - 1 : y;
    }

    private float doorProgress(IBlockAccess w, int x, int y, int z) {
        TileEntity te = w.getTileEntity(x, y, z);
        return te instanceof SlidingDoorBlockEntity
             ? ((SlidingDoorBlockEntity) te).getOffsetFrac(0F)
             : 0F;
    }

    private AxisAlignedBB halfAABB(int facing, int x, int y, int z) {
        float minX, maxX, minZ, maxZ;
        if (facing == 1 || facing == 3) {
            minX = 0.5F - HALF_THICK;
            maxX = 0.5F + HALF_THICK;
            minZ = 0F;
            maxZ = 1F;
        } else {
            minX = 0F;
            maxX = 1F;
            minZ = 0.5F - HALF_THICK;
            maxZ = 0.5F + HALF_THICK;
        }
        return AxisAlignedBB.getBoundingBox(
                x + minX, y, z + minZ,
                x + maxX, y + 1F, z + maxZ);
    }

    @Override public boolean isOpaqueCube()        { return false; }
    @Override public boolean renderAsNormalBlock() { return false; }
    @Override public int     getRenderType()       { return -1; }
    @Override public boolean hasTileEntity(int m)  { return (m & 8) == 0; }
    @Override public TileEntity createNewTileEntity(World w, int m) {
        return (m & 8) == 0 ? new SlidingDoorBlockEntity() : null;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World w, int x, int y, int z) {
        int meta     = w.getBlockMetadata(x, y, z);
        int by       = baseY(w, x, y, z);
        int facing   = w.getBlockMetadata(x, by, z) & 3;
        float prog   = doorProgress(w, x, by, z);
        if (prog <= 0.05F) {
            TileEntity te = w.getTileEntity(x, by, z);
            boolean hasInsert = te instanceof SlidingDoorBlockEntity
                              && !((SlidingDoorBlockEntity) te).getColor().isEmpty();
            if (hasInsert) {
                return halfAABB(facing, x, y, z);
            }
        }
        return null;
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBoxFromPool(World world, int x, int y, int z) {
        int meta   = world.getBlockMetadata(x, y, z);
        boolean top = (meta & 8) != 0;
        int by     = top ? y - 1 : y;
        int facing = world.getBlockMetadata(x, by, z) & 3;
        AxisAlignedBB bb = halfAABB(facing, x, y, z);
        if (top) {
            return AxisAlignedBB.getBoundingBox(
                bb.minX, bb.minY - 1.0, bb.minZ,
                bb.maxX, bb.maxY,      bb.maxZ
            );
        } else {
            return AxisAlignedBB.getBoundingBox(
                bb.minX, bb.minY,      bb.minZ,
                bb.maxX, bb.maxY + 1.0, bb.maxZ
            );
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public MovingObjectPosition collisionRayTrace(World world,
                                                  int x, int y, int z,
                                                  Vec3 start, Vec3 end) {
        this.setBlockBoundsBasedOnState(world, x, y, z);
        return super.collisionRayTrace(world, x, y, z, start, end);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess w, int x, int y, int z) {
        int meta   = w.getBlockMetadata(x, y, z);
        int facing = meta & 3;
        if (facing == 1 || facing == 3)
            setBlockBounds(
                0.5F - HALF_THICK, 0, 0,
                0.5F + HALF_THICK, 1, 1
            );
        else
            setBlockBounds(
                0, 0, 0.5F - HALF_THICK,
                1, 1, 0.5F + HALF_THICK
            );
    }

    @Override
    public void onBlockPlacedBy(World w, int x, int y, int z,
                                EntityLivingBase placer, ItemStack stack) {
        int facing = MathHelper.floor_double(
            placer.rotationYaw * 4F / 360F + 0.5D
        ) & 3;
        w.setBlockMetadataWithNotify(x, y, z, facing, 2);
        w.setBlock(x, y + 1, z, this, facing | 8, 2);
        TileEntity te = w.getTileEntity(x, y, z);
        if (te instanceof SlidingDoorBlockEntity
            && ((SlidingDoorBlockEntity) te).getColor().isEmpty()) {
            ((SlidingDoorBlockEntity) te).setTarget(true);
        }
    }

    @Override
    public void breakBlock(World world, int x, int y, int z,
                           Block oldBlock, int meta) {
        if ((meta & 8) == 0) {
            if (world.getBlock(x, y + 1, z) == this)
                world.setBlockToAir(x, y + 1, z);
        } else {
            if (world.getBlock(x, y - 1, z) == this)
                world.setBlockToAir(x, y - 1, z);
        }
        super.breakBlock(world, x, y, z, oldBlock, meta);
    }

    @Override
    public void onBlockHarvested(World world, int x, int y, int z,
                                 int meta, EntityPlayer player) {
        if (!world.isRemote
         && (meta & 8) == 0
         && !player.capabilities.isCreativeMode) {

            TileEntity te = world.getTileEntity(x, y, z);
            if (te instanceof SlidingDoorBlockEntity) {
                String colour = ((SlidingDoorBlockEntity) te).getColor();
                if (!colour.isEmpty()) {
                    ItemStack drop = new ItemStack(
                        SwgItems.getRegisteredItem(colour + "_door_insert")
                    );
                    dropBlockAsItem(world, x, y, z, drop);
                }
            }
        }
        super.onBlockHarvested(world, x, y, z, meta, player);
    }

    @Override
    public boolean onBlockActivated(World w, int x, int y, int z,
                                    EntityPlayer player,
                                    int side, float hitX, float hitY, float hitZ) {
        if ((w.getBlockMetadata(x, y, z) & 8) != 0) --y;
        TileEntity te = w.getTileEntity(x, y, z);
        if (!(te instanceof SlidingDoorBlockEntity)) return true;
        SlidingDoorBlockEntity door = (SlidingDoorBlockEntity) te;
        ItemStack held = player.getHeldItem();
        if (held != null
         && held.getItem().getUnlocalizedName().endsWith("_door_insert")) {
            String raw = held.getItem().getUnlocalizedName()
                             .replace("item.", "")
                             .replace("pswg.", "")
                             .replace("_door_insert", "");
            door.setColor(raw);
            if (!w.isRemote) {
                door.setTarget(false);
                w.markBlockForUpdate(x, y, z);
            }
            if (!player.capabilities.isCreativeMode)
                held.stackSize--;
            return true;
        }
        if (door.getColor().isEmpty()) return true;
        if (!w.isRemote) {
            door.toggle();
            w.markBlockForUpdate(x, y, z);
        }
        return true;
    }

    @Override
    public void onNeighborBlockChange(World w, int x, int y, int z, Block neighbour) {
        int meta           = w.getBlockMetadata(x, y, z);
        boolean upperHalf  = (meta & 8) != 0;
        boolean powered    = w.isBlockIndirectlyGettingPowered(x, y, z)
                          || w.isBlockIndirectlyGettingPowered(
                                 x, upperHalf ? y - 1 : y + 1, z
                             );
        int bx = x, by = upperHalf ? y - 1 : y;
        if (w.isRemote) return;
        TileEntity te = w.getTileEntity(bx, by, z);
        if (te instanceof SlidingDoorBlockEntity) {
            SlidingDoorBlockEntity door = (SlidingDoorBlockEntity) te;
            if (powered != door.isTargetOpen())
                door.setTarget(powered);
        }
    }
}
