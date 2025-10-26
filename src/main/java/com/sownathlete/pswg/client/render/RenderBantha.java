package com.sownathlete.pswg.client.render;

import com.sownathlete.pswg.client.model.entity.ModelBantha;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderBantha extends RenderLiving {

    private static final ResourceLocation TEX =
            new ResourceLocation("pswg", "textures/entity/mammal/bantha.png");

    public RenderBantha() { super(new ModelBantha(), 1.0F); }

    @Override protected ResourceLocation getEntityTexture(Entity e) { return TEX; }

    @Override
    protected void preRenderCallback(EntityLivingBase ent, float pTicks) {
        float s = ent.isChild() ? 0.5F : 1.0F;
        GL11.glScalef(s, s, s);
        shadowSize = s;
    }
}
