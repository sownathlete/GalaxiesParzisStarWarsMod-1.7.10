package com.sownathlete.pswg.blockentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class SlidingDoorBlockEntity extends TileEntity {

    private static final int ANIM_TICKS = 10;

    private int animTick = 0;
    private boolean targetOpen = false;
    private boolean prevTarget = false;
    private String color = "";

    @Override
    public void updateEntity() {
        if (targetOpen && animTick < ANIM_TICKS) {
            animTick++;
        } else if (!targetOpen && animTick > 0) {
            animTick--;
        }

        if (!worldObj.isRemote && targetOpen != prevTarget && hasInsert()) {
            worldObj.playSoundEffect(
                xCoord + 0.5D, yCoord + 0.5D, zCoord + 0.5D,
                "pswg:door.pneumatic", 1.0F, 1.0F
            );
        }
        prevTarget = targetOpen;
    }

    public void toggle() {
        setTarget(!targetOpen);
    }

    public void setTarget(boolean open) {
        this.targetOpen = open;
        if (!worldObj.isRemote) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
        markDirty();
    }

    public boolean isTargetOpen() {
        return targetOpen;
    }

    public float getOffsetFrac(float partial) {
        float tick = animTick + (targetOpen ? partial : -partial);
        tick = Math.max(0, Math.min(ANIM_TICKS, tick));
        float u = tick / (float) ANIM_TICKS;
        return targetOpen ? easeOutCubic(u) : easeInCubic(u);
    }

    private static float easeInCubic(float u) {
        return u * u * u;
    }

    private static float easeOutCubic(float u) {
        float k = 1.0f - u;
        return 1.0f - k * k * k;
    }

    public void setColor(String c) {
        this.color = c == null ? "" : c;
        if (!worldObj.isRemote) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
        markDirty();
    }

    public String getColor() {
        return color;
    }

    private boolean hasInsert() {
        return !color.isEmpty();
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        animTick = tag.getInteger("AnimTick");
        targetOpen = tag.getBoolean("Target");
        color = tag.getString("Color");
        prevTarget = targetOpen;
    }

    @Override
    public void writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setInteger("AnimTick", animTick);
        tag.setBoolean("Target", targetOpen);
        tag.setString("Color", color);
    }

    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound tag = new NBTTagCompound();
        writeToNBT(tag);
        return new S35PacketUpdateTileEntity(xCoord, yCoord, zCoord, 0, tag);
    }

    @Override
    public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity pkt) {
        readFromNBT(pkt.func_148857_g());
    }

    @SideOnly(Side.CLIENT)
    @Override
    public AxisAlignedBB getRenderBoundingBox() {
        return AxisAlignedBB.getBoundingBox(
            xCoord,     yCoord,     zCoord,
            xCoord + 1, yCoord + 2, zCoord + 1
        );
    }

    @SideOnly(Side.CLIENT)
    @Override
    public double getMaxRenderDistanceSquared() {
        return 65536.0D;
    }
}