package com.sownathlete.pswg.item;
import com.sownathlete.pswg.Galaxies;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemCustomBlaster extends Item {
    public String name;

    public ItemCustomBlaster(String name) {
        this.name = name;
        this.setUnlocalizedName("pswg." + this.name);
        this.setTextureName("pswg:" + this.name);
        this.setCreativeTab(Galaxies.TabBlasters);
    }
}