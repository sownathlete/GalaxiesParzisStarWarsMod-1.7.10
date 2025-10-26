package com.sownathlete.pswg;

import java.util.List;

import com.sownathlete.pswg.container.SwgBlocks;

import java.util.ArrayList;
import java.util.Collections;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class TabBlocks extends CreativeTabs {

    public TabBlocks(String label) {
        super(label);
    }

    @Override
    public Item getTabIconItem() {
        return Item.getItemFromBlock(SwgBlocks.getRegisteredBlock("gray_imperial_light_1"));
    }
    
    @Override
    public void displayAllReleventItems(List items) {
        for (Object obj : SwgBlocks.orderedBlocks) {
            if (obj instanceof Block) {
                items.add(new ItemStack((Block) obj));
            } else if (obj instanceof Item) {
                items.add(new ItemStack((Item) obj));
            }
        }
    }
}
