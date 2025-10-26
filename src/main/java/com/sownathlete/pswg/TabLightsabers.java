package com.sownathlete.pswg;

import com.sownathlete.pswg.container.SwgItems;
import com.sownathlete.pswg.container.SwgLightsabers;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class TabLightsabers extends CreativeTabs {

    public TabLightsabers(String label) {
        super(label);
    }

    @Override
    public Item getTabIconItem() {
        return SwgLightsabers.getRegisteredItem("lightsaber_luke_rotj");
    }
}
