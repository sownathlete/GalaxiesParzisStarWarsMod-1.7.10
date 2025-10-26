package com.sownathlete.pswg.client.render.block;

import com.sownathlete.pswg.client.model.block.ModelSlidingDoor;
import com.sownathlete.pswg.blockentity.SlidingDoorBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SlidingDoorRenderer extends TileEntitySpecialRenderer {
    private static final ResourceLocation FRAME = new ResourceLocation(
        "pswg", "textures/blocks/model/door/sliding_1x2/frame.png"
    );
    private static final String DOOR_PATH = "textures/blocks/model/door/sliding_1x2/door_";
    private static final Map<String, ResourceLocation> OVERLAID_FRAMES = new HashMap<>();

    private final ModelSlidingDoor model = new ModelSlidingDoor();

    @Override
    public void renderTileEntityAt(TileEntity teBase,
                                   double x, double y, double z,
                                   float partial) {
        if (!(teBase instanceof SlidingDoorBlockEntity)) return;
        SlidingDoorBlockEntity te = (SlidingDoorBlockEntity) teBase;
        String col = te.getColor();

        ResourceLocation frameTex = FRAME;
        if (!col.isEmpty()) {
            if (!OVERLAID_FRAMES.containsKey(col)) {
                createOverlayTexture(col);
            }
            frameTex = OVERLAID_FRAMES.getOrDefault(col, FRAME);
        }

        int meta  = te.getBlockMetadata() & 3;
        float slide = 0.84375F * te.getOffsetFrac(partial);

        GL11.glPushMatrix();
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glTranslated(x + 0.5, y + 0.5, z + 0.5);
        switch (meta) {
            case 1: GL11.glRotatef(-90F, 0F, 1F, 0F); break;
            case 2: GL11.glRotatef(180F, 0F, 1F, 0F); break;
            case 3: GL11.glRotatef(90F, 0F, 1F, 0F); break;
        }

        bindTexture(frameTex);
        model.renderFrame(0.0625F);

        if (!col.isEmpty()) {
            bindTexture(new ResourceLocation("pswg", DOOR_PATH + col + ".png"));

            GL11.glMatrixMode(GL11.GL_TEXTURE);
            GL11.glPushMatrix();
            GL11.glLoadIdentity();
            GL11.glScalef(2F, 2F, 1F);
            GL11.glTranslatef(-0.734375F, 0F, 0F);
            GL11.glMatrixMode(GL11.GL_MODELVIEW);

            GL11.glPushMatrix();
            GL11.glTranslatef(-slide, 0F, 0F);
            model.renderDoor(0.0625F);
            GL11.glPopMatrix();

            GL11.glPushMatrix();
            GL11.glRotatef(180F, 0F, 1F, 0F);
            GL11.glTranslatef(slide, 0F, 0F);
            model.renderDoor(0.0625F);
            GL11.glPopMatrix();

            GL11.glMatrixMode(GL11.GL_TEXTURE);
            GL11.glPopMatrix();
            GL11.glMatrixMode(GL11.GL_MODELVIEW);
        } else {
            GL11.glPushMatrix();
            GL11.glTranslatef(-slide, 0F, 0F);
            model.renderDoor(0.0625F);
            GL11.glPopMatrix();
        }

        GL11.glEnable(GL11.GL_CULL_FACE);
        GL11.glPopMatrix();
    }

    private static void createOverlayTexture(String color) {
        ResourceLocation key = new ResourceLocation("pswg", "frame_overlay_" + color);
        try {
            BufferedImage frameImg = ImageIO.read(
                Minecraft.getMinecraft()
                         .getResourceManager()
                         .getResource(FRAME)
                         .getInputStream()
            );
            BufferedImage doorImg = ImageIO.read(
                Minecraft.getMinecraft()
                         .getResourceManager()
                         .getResource(new ResourceLocation("pswg", DOOR_PATH + color + ".png"))
                         .getInputStream()
            );

            Graphics2D g = frameImg.createGraphics();
            g.drawImage(doorImg, 48, 0, null);
            g.dispose();

            DynamicTexture dyn = new DynamicTexture(frameImg);
            Minecraft.getMinecraft()
                     .getTextureManager()
                     .loadTexture(key, dyn);

            OVERLAID_FRAMES.put(color, key);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
