package com.sownathlete.pswg;

import java.util.Random;

import com.sownathlete.pswg.client.SwgCommonProxy;
import com.sownathlete.pswg.container.SwgBlasters;
import com.sownathlete.pswg.container.SwgBlocks;
import com.sownathlete.pswg.container.SwgEntities;
import com.sownathlete.pswg.container.SwgFluids;
import com.sownathlete.pswg.container.SwgItems;
import com.sownathlete.pswg.container.SwgLightsabers;
import com.sownathlete.pswg.container.SwgRecipes;
import com.sownathlete.pswg.handler.BucketHandler;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = "pswg", version = "1.0.0", name = "Galaxies: Parzi's Star Wars Mod", acceptedMinecraftVersions = "[1.7.10]")
public class Galaxies {

    public static final String MODID = "pswg";
    public static final Random rngGeneral = new Random();

    @Mod.Instance(value = "pswg")
    public static Galaxies instance;

    @SidedProxy(clientSide = "com.sownathlete.pswg.client.SwgClientProxy", serverSide = "com.sownathlete.pswg.client.SwgCommonProxy")
    public static SwgCommonProxy proxy;

    public static SimpleNetworkWrapper network;
	public static CreativeTabs TabBlasters;
	public static CreativeTabs TabBlocks;
	public static CreativeTabs TabItems;
	public static CreativeTabs TabLightsabers;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
        
        proxy.doSidedThings();
        SwgEntities.register();
        SwgItems.register();
        SwgBlasters.register();
        SwgLightsabers.register();
        SwgBlocks.register();
        SwgFluids.register();
        MinecraftForge.EVENT_BUS.register(new BucketHandler());
        SwgRecipes.registerAll();
        proxy.registerRendering();
    }

	static {
		TabBlasters = new TabBlasters("pswg.blasters");
		TabBlocks = new TabBlocks("pswg.blocks");
		TabItems = new TabItems("pswg.items");
		TabLightsabers = new TabLightsabers("pswg.lightsabers");
	}
}
