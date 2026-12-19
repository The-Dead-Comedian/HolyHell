package com.dead_comedian.holyhell.client.event;

import com.dead_comedian.holyhell.HolyHell;
import com.dead_comedian.holyhell.server.registries.HolyHellAttachments;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = HolyHell.MOD_ID, value = Dist.CLIENT)
public class BossTextOverlay {

    public static float pluhTimer = 0;

    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiLayerEvent.Post event) {
        if (event.getName().equals(VanillaGuiLayers.CROSSHAIR)) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;

            if (player != null && shouldShowOverlay(player)) {
                GuiGraphics guiGraphics = event.getGuiGraphics();
                renderOverlay(guiGraphics, mc.getWindow().getGuiScaledWidth(), mc.getWindow().getGuiScaledHeight(), event.getPartialTick().getGameTimeDeltaTicks());

            }
        }
    }

    private static void renderOverlay(GuiGraphics guiGraphics, int screenWidth, int screenHeight, float tick) {


        pluhTimer += tick;
        System.out.println(tick);

        if (pluhTimer > 50) {
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.enableBlend();

            guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1 - ((float) 1 / pluhTimer - 40));
            guiGraphics.blit(ResourceLocation.fromNamespaceAndPath(HolyHell.MOD_ID, "textures/misc/all-seer.png"), 0, 0, -90, 0.0F, 0.0F, screenWidth, screenHeight, screenWidth, screenHeight);

            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
        }
        if (pluhTimer > 100) {
            Minecraft.getInstance().player.setData(HolyHellAttachments.SEER_TEXT, false);
            pluhTimer = 0;
        }

    }

    private static boolean shouldShowOverlay(Player player) {

        return player.getData(HolyHellAttachments.SEER_TEXT);
    }
}