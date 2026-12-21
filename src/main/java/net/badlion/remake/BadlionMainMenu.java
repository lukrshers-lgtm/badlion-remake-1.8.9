package net.badlion.remake;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/**
 * Branded 1.8.9 front-end with real vanilla navigation actions.
 * Layout is resolution-aware; no launcher-only APIs are required.
 */
public class BadlionMainMenu extends GuiScreen {
    private static final ResourceLocation LOGO =
        new ResourceLocation("badlionremake", "textures/gui/badlion-logo.png");

    private static final int PANEL = 0xD910141B;
    private static final int PANEL_EDGE = 0xFF252D38;
    private static final int ACCENT = 0xFF22A7D5;
    private static final int TEXT = 0xFFF2F5F8;
    private static final int MUTED = 0xFF9BA8B5;

    @Override
    public void initGui() {
        this.buttonList.clear();
        int left = Math.max(24, this.width / 2 - 205);
        int top = this.height / 2 - 10;
        int width = 190;
        int height =  buttonHeight();
        this.buttonList.add(new GuiButton(0, left, top, width, height, "SINGLEPLAYER"));
        this.buttonList.add(new GuiButton(1, left, top + 39, width, height, "MULTIPLAYER"));
        this.buttonList.add(new GuiButton(2, left, top + 78, width, height, "SETTINGS"));
        this.buttonList.add(new GuiButton(3, left, top + 117, width, height, "QUIT GAME"));
    }

    private int buttonHeight() {
        return  buttonHeightValue();
    }

    private int buttonHeightValue() {
        return  30;
    }

    private int 30 {
        return 30;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                this.mc.displayGuiScreen(new GuiSelectWorld(this));
                break;
            case 1:
                this.mc.displayGuiScreen(new GuiMultiplayer(this));
                break;
            case 2:
                this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                break;
            case 3:
                this.mc.shutdown();
                break;
            default:
                break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        // Left navigation rail.
        drawRect(0, 0, 5, this.height, ACCENT);
        drawRect(18, 18, 232, this.height - 18, PANEL);
        drawRect(18, 18, 232, 19, PANEL_EDGE);
        drawRect(18, this.height - 19, 232, this.height - 18, PANEL_EDGE);

        // Brand lockup.
        this.mc.getTextureManager().bindTexture(LOGO);
        drawModalRectWithCustomSizedTexture(42, 43, 0.0F, 0.0F,
            48, 48, 256.0F, 256.0F);
        drawString(this.fontRendererObj, "BADLION", 101, 49, TEXT);
        drawString(this.fontRendererObj, "CLIENT", 101, 63, MUTED);
        drawRect(38, 108, 212, 109, PANEL_EDGE);
        drawString(this.fontRendererObj, "GAME", 39, 126, MUTED);

        // The buttons are vanilla GuiButtons so their actions and keyboard
        // navigation remain functional in Forge 1.8.9.
        super.drawScreen(mouseX, mouseY, partialTicks);

        // Right-side welcome panel.
        int panelLeft = 250;
        int panelRight = this.width - 24;
        int panelTop = 24;
        int panelBottom = this.height - 24;
        drawRect(panelLeft, panelTop, panelRight, panelBottom, 0xA810141B);
        drawRect(panelLeft, panelTop, panelRight, panelTop + 2, ACCENT);

        String heading = "WELCOME BACK";
        drawString(this.fontRendererObj, heading, panelLeft + 28,
            panelTop + 34, TEXT);
        drawString(this.fontRendererObj, "BADLION CLIENT  •  1.8.9",
            panelLeft + 28, panelTop + 51, MUTED);

        int logoSize = Math.min(150, Math.max(90, this.height / 4));
        int logoX = panelLeft + (panelRight - panelLeft - logoSize) / 2;
        int logoY = panelTop + (panelBottom - panelTop - logoSize) / 2 - 5;
        this.mc.getTextureManager().bindTexture(LOGO);
        drawModalRectWithCustomSizedTexture(logoX, logoY, 0.0F, 0.0F,
            logoSize, logoSize, 256.0F, 256.0F);

        String footer = "Forge Edition";
        drawCenteredString(this.fontRendererObj, footer,
            (panelLeft + panelRight) / 2, panelBottom - 34, MUTED);
        drawString(this.fontRendererObj, "1.8.9",
            panelLeft + 16, panelBottom - 14, MUTED);
    }
}
