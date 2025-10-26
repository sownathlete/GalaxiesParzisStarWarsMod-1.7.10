package com.sownathlete.pswg.client.model.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSlidingDoor extends ModelBase {

    private final ModelRenderer frame;
    private final ModelRenderer door;

    public ModelSlidingDoor() {
        textureWidth = 128;
        textureHeight = 128;

        frame = new ModelRenderer(this);
        frame.setRotationPoint(8.0F, 24.0F, 0.0F);
        frame.setTextureOffset(0, 0)  .addBox(-16F, -32F, -4F, 16, 32, 8, 0F);
        frame.setTextureOffset(0, 40) .addBox(-15F, -31F, -4F, 14, 30, 8, 0F);

        door = new ModelRenderer(this);
        door.setRotationPoint(8.0F, 24.0F, 0.0F);
        door.setTextureOffset(48, 0)  .addBox(-15F, -31F, -2F, 14, 30, 4, 0F);
    }

    public void renderFrame(float s) { frame.render(s); }
    public void renderDoor (float s) { door .render(s); }

    @Override public void render(Entity e,float a,float b,float c,float d,float e2,float s){}
}
