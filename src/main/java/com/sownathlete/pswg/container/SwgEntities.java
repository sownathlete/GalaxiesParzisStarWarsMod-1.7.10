package com.sownathlete.pswg.container;

import com.sownathlete.pswg.Galaxies;
import com.sownathlete.pswg.entity.EntityBantha;
import cpw.mods.fml.common.registry.EntityRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;

public final class SwgEntities {

    private static int modId = 1;

    public static void register() {
    	reg("bantha", EntityBantha.class, 0x332117, 0xB79F81, 64, 3, true);
    }

    @SuppressWarnings("unchecked")
	private static void reg(String n, Class<? extends Entity> c, int col1, int col2, int r, int f, boolean v) {
        int gid = EntityRegistry.findGlobalUniqueEntityId();
        EntityRegistry.registerGlobalEntityID(c, n, gid);
        EntityRegistry.registerModEntity(c, n, modId++, Galaxies.instance, r, f, v);
        EntityList.entityEggs.put(gid, new EntityList.EntityEggInfo(gid, col1, col2));
    }
}
