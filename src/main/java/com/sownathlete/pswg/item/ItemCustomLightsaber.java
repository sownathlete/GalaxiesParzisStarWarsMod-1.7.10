package com.sownathlete.pswg.item;
import com.sownathlete.pswg.Galaxies;

import net.minecraft.item.Item;

public class ItemCustomLightsaber extends Item {
    public String name;

    public ItemCustomLightsaber(String name) {
        this.name = name;
        this.setUnlocalizedName("pswg." + this.name);
        this.setTextureName("pswg:" + this.name);
        this.setCreativeTab(Galaxies.TabLightsabers);
    }
}