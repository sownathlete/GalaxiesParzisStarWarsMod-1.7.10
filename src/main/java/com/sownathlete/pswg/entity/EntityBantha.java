package com.sownathlete.pswg.entity;

import java.util.Random;

import com.sownathlete.pswg.container.SwgItems;

import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityBantha extends EntityTameable {

    private final Random rand = new Random();
    private final EntityAISit sitAI;

    public EntityBantha(World w) {
        super(w);
        setSize(2.0F, 3.0F);
        getNavigator().setAvoidsWater(false);

        tasks.addTask(0,new EntityAISwimming(this));
        sitAI = new EntityAISit(this);
        tasks.addTask(1,sitAI);
        tasks.addTask(2,new EntityAIPanic(this,1.6D));
        tasks.addTask(3,new EntityAIMate(this,1.0D));
        tasks.addTask(4,new EntityAITempt(this,1.25D,Items.wheat,false));
        tasks.addTask(5,new EntityAIFollowOwner(this,0.9D,8.0F,2.0F));
        tasks.addTask(6,new EntityAIFollowParent(this,0.9D));
        tasks.addTask(7,new EntityAIWander(this,0.6D));
        tasks.addTask(8,new EntityAIWatchClosest(this,EntityPlayer.class,8.0F));
        tasks.addTask(9,new EntityAILookIdle(this));

        targetTasks.addTask(1,new EntityAIOwnerHurtByTarget(this));
        targetTasks.addTask(2,new EntityAIOwnerHurtTarget(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0D);
        getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25D);
        getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.6D);
    }

    @Override protected String getLivingSound() { return "mob.cow.say"; }
    @Override protected String getHurtSound()   { return "mob.cow.hurt"; }
    @Override protected String getDeathSound()  { return "mob.cow.hurt"; }
    @Override protected float  getSoundVolume() { return 0.9F; }

    @Override
    public boolean interact(EntityPlayer player) {
        ItemStack stack = player.inventory.getCurrentItem();
        boolean wheat   = stack!=null && stack.getItem()==Items.wheat;

        if(isTamed() && player.isSneaking() && (stack==null || !wheat)){
            sitAI.setSitting(!isSitting());
            return true;
        }

        if(!isTamed() && wheat){
            if(!player.capabilities.isCreativeMode) stack.stackSize--;
            if(!worldObj.isRemote){
                if(rand.nextInt(4)==0){
                    setTamed(true);
                    func_152115_b(player.getCommandSenderName());
                    setHealth(getMaxHealth());
                    worldObj.setEntityState(this,(byte)7);
                    sitAI.setSitting(true);
                }else worldObj.setEntityState(this,(byte)6);
            }
            return true;
        }

        if(isTamed()) return super.interact(player);

        return super.interact(player);
    }

    @Override public boolean isBreedingItem(ItemStack st){
        return st!=null && st.getItem()==Items.wheat;
    }

    @Override
    public boolean canMateWith(EntityAnimal mate){
        if(mate==this || !(mate instanceof EntityBantha)) return false;
        return isInLove() && mate.isInLove();
    }

    @Override
    public EntityBantha createChild(EntityAgeable parent) {
        EntityBantha baby = new EntityBantha(worldObj);
        if(isTamed()){
            baby.setTamed(true);
            baby.func_152115_b(func_152113_b());
        }
        return baby;
    }

    @Override
    protected void dropFewItems(boolean hit, int looting) {
        int horns = rand.nextInt(2 + looting);
        int chops = 1 + rand.nextInt(3 + looting);

        for (int i = 0; i < horns; i++)
            dropItem(SwgItems.getRegisteredItem("bantha_horn"), 1);

        for (int i = 0; i < chops; i++)
            dropItem(SwgItems.getRegisteredItem("bantha_chop"), 1);
    }

    @Override public boolean isAIEnabled(){ return true; }
}
