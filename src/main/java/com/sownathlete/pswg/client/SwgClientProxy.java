package com.sownathlete.pswg.client;

import com.sownathlete.pswg.entity.EntityBantha;
import com.sownathlete.pswg.blockentity.SlidingDoorBlockEntity;
import com.sownathlete.pswg.client.render.RenderBantha;
import com.sownathlete.pswg.client.render.block.SlidingDoorRenderer;
import com.sownathlete.pswg.container.SwgBlocks;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.item.Item;
import net.minecraftforge.client.MinecraftForgeClient;

@SideOnly(Side.CLIENT)
public class SwgClientProxy extends SwgCommonProxy {

    @Override
    public void doSidedThings() {
    }

    @Override
    public void onPreload() {
        System.setProperty("fml.skipFirstTextureLoad", "false");
    }

    @Override
    public void registerRendering() {
        RenderingRegistry.registerEntityRenderingHandler(EntityBantha.class, (Render)new RenderBantha());
        ClientRegistry.bindTileEntitySpecialRenderer(SlidingDoorBlockEntity.class, new SlidingDoorRenderer());
    }
}
