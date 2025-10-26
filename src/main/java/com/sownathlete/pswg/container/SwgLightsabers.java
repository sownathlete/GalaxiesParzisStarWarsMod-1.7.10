package com.sownathlete.pswg.container;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sownathlete.pswg.Galaxies;
import com.sownathlete.pswg.block.CustomBlockCrops;
import com.sownathlete.pswg.item.ItemCustom;
import com.sownathlete.pswg.item.ItemCustomArmor;
import com.sownathlete.pswg.item.ItemCustomAxe;
import com.sownathlete.pswg.item.ItemCustomBow;
import com.sownathlete.pswg.item.ItemCustomHoe;
import com.sownathlete.pswg.item.ItemCustomLightsaber;
import com.sownathlete.pswg.item.ItemCustomPickaxe;
import com.sownathlete.pswg.item.ItemCustomShovel;
import com.sownathlete.pswg.item.ItemCustomSword;

import net.minecraftforge.common.util.EnumHelper;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemStack;

public class SwgLightsabers {
    private static final Map<String, Item> registeredItems = new HashMap<>();
    
    public static void register() {
    	SwgLightsabers.registerItem("lightsaber_luke_rotj");
    }


    public static Item registerItem(String name) {
        if (registeredItems.containsKey(name))
            return registeredItems.get(name);
        else {
            Item item = new ItemCustomLightsaber(name);
            GameRegistry.registerItem(item, name);
            registeredItems.put(name, item);
            return item;
        }
    }

    public static Item getRegisteredItem(String name) {
        return registeredItems.get(name);
    }


}
