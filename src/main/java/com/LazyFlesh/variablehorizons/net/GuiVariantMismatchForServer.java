package com.LazyFlesh.variablehorizons.net;

import java.util.Set;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiErrorScreen;
import net.minecraft.client.resources.I18n;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import cpw.mods.fml.client.FMLClientHandler;

/**
 * Adapted from {@link cpw.mods.fml.client.GuiModsMissingForServer}
 */
public class GuiVariantMismatchForServer extends GuiErrorScreen {

    private final Set<VariantNames> serverVariants;

    public GuiVariantMismatchForServer(VariantMismatchException v) {
        super(null, null);
        this.serverVariants = v.serverVariants;
    }

    /**
     * Adds the buttons (and other controls) to the screen in question.
     */
    @SuppressWarnings("unchecked")
    @Override
    public void initGui() {
        this.buttonList.add(new GuiButton(1, this.width / 2 - 75, this.height - 38, I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton p_73875_1_) {
        if (p_73875_1_.enabled && p_73875_1_.id == 1) {
            FMLClientHandler.instance()
                .showGuiScreen(null);
        }
    }

    /**
     * Draws the screen and all the components in it.
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        int offset = Math.max(85 - serverVariants.size() * 10, 10);
        this.drawCenteredString(
            this.fontRendererObj,
            "Could not connect to this server",
            this.width / 2,
            offset,
            0xFFFFFF);
        offset += 10;
        this.drawCenteredString(
            this.fontRendererObj,
            "The Server has the following Variants active",
            this.width / 2,
            offset,
            0xFFFFFF);
        offset += 10;
        this.drawCenteredString(
            this.fontRendererObj,
            "The Client has either missing or additional variants active",
            this.width / 2,
            offset,
            0xFFFFFF);
        offset += 5;
        for (VariantNames v : serverVariants) {
            offset += 10;
            this.drawCenteredString(this.fontRendererObj, "\t" + v.id + "\t", this.width / 2, offset, 0xEEEEEE);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
