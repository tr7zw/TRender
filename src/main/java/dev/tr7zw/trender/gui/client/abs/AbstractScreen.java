package dev.tr7zw.trender.gui.client.abs;

import dev.tr7zw.trender.gui.client.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screens.*;
import net.minecraft.network.chat.*;


public abstract class AbstractScreen extends Screen {
    public AbstractScreen(Component title) {
        super(title);
    }

    public AbstractScreen(Minecraft minecraft, Font font, Component title) {
        super(minecraft, font, title);
    }

    @Override
            //? if >= 26.4 {
    public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor context) {
        super.extractRenderState(context);
        RenderContext renderContext = new RenderContext(context);
        int mouseX = context.mouseX();
        int mouseY = context.mouseY();
        float partialTicks = context.partialTicks();
        //? } elif >= 26.0 {
        /*
        public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor context, int mouseX, int mouseY,
            float partialTicks) {
        super.extractRenderState(context, mouseX, mouseY, partialTicks);
        RenderContext renderContext = new RenderContext(context);
        *///? } elif >= 1.20.0 {

        /*public void render(net.minecraft.client.gui.GuiGraphicsExtractor context, int mouseX, int mouseY,
            float partialTicks) {
        super.render(context, mouseX, mouseY, partialTicks);
        RenderContext renderContext = new RenderContext(context);
        *///? } else {

        /*public void render(PoseStack context, int mouseX, int mouseY, float partialTicks) {
        super.render(context, mouseX, mouseY, partialTicks);
        RenderContext renderContext = new RenderContext(this, context);
        *///? }
        //? if <= 1.19.4 {

        /*super.renderBackground(renderContext.getPose());
         *///? } elif <= 1.20.1 {

        /*super.renderBackground(context);
         *///? }
        onRender(renderContext, mouseX, mouseY, partialTicks);
    }

    public abstract void onRender(RenderContext context, int mouseX, int mouseY, float partialTicks);

}