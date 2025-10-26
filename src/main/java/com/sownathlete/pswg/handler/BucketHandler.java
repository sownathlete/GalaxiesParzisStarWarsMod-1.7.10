package com.sownathlete.pswg.handler;

import java.util.Map;

import com.sownathlete.pswg.container.SwgFluids;
import com.sownathlete.pswg.item.ItemCustomBucket;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.player.FillBucketEvent;
import net.minecraftforge.fluids.Fluid;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class BucketHandler {

    @SubscribeEvent
    public void onBucketFill(FillBucketEvent event) {

        for (Map.Entry<String, Fluid> entry : SwgFluids.getRegisteredFluids().entrySet()) {
            String fluidName = entry.getKey();
            Fluid fluid = entry.getValue();

            if (event.world.getBlock(event.target.blockX, event.target.blockY, event.target.blockZ) == fluid.getBlock()) {

                if (event.current.getItem() == Items.bucket) {

                    event.result = new ItemStack(ItemCustomBucket.getBucketForFluid(fluidName));
                    event.world.setBlockToAir(event.target.blockX, event.target.blockY, event.target.blockZ);
                    event.setResult(Event.Result.ALLOW);
                    return;
                }
            }
        }
    }
}
