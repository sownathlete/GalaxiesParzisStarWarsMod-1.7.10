package com.sownathlete.pswg;

import com.sownathlete.pswg.container.SwgBlasters;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class TabBlasters extends CreativeTabs {

    public TabBlasters(String label) {
        super(label);
    }

    @Override
    public Item getTabIconItem() {
        return SwgBlasters.getRegisteredItem("blaster_a280");
    }
}
