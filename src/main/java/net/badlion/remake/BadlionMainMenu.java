package net.badlion.remake;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Badlion-inspired 1.8.9 main menu. Uses the official Badlion lion/diamond
 * logo resource; buttons retain vanilla singleplayer/multiplayer/options flow.
 */
public class BadlionMainMenu extends GuiScreen {
    private static final ResourceLocation LOGO =
        new ResourceLocation("badlionremake", "textures/gui/badlion-logo.png");

    private final GuiScreen parent;
    private final List<GuiButton> menuButtons = new ArrayList<GuiButton>();

    public BadlionMainMenu(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.menuButtons.clear();

        int buttonWidth = 200;
        int buttonHeight = 22;
        int left = (this.width - buttonWidth) / 2;
        int top = this.height / 2 + 42;

        addMenuButton(0, left, top, buttonWidth, buttonHeight, "Singleplayer");
        addMenuButton(1, left, top + 27, buttonWidth, buttonHeight, "Multiplayer");
        addMenuButton(2, left, top + 54, buttonWidth, buttonHeight, "Options");
        addMenuButton(3, left, top + 81, buttonWidth, buttonHeight, "Quit");
    }

    private void addMenuButton(int id, int x, int y, int width, int height, String label) {
        GuiButton button = new GuiButton(id, x, y, width, height, label);
        this.buttonList.add(button);
        this.menuButtons.add(button);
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
        // Dark Badlion-style backdrop with a restrained blue accent.
        drawGradientRect(0, 0, this.width, this.height, 0xFF101318, 0xFF202833);
        drawRect(0, 0, this.width, 3, 0xFF28A9D2);
        drawRect(0, this.height - 3, this.width, this.height, 0xFF28A9D2);

        int logoSize = 116;
        int logoX = (this.width - logoSize) / 2;
        int logoY = Math.max(22, this.height / 2 - 154);
        this.mc.getTextureManager().bindTexture(LOGO);
        drawModalRectWithCustomSizedTexture(logoX, logoY, 0.0F, 0.0F,
            logoSize, logoSize, 256.0F, 256.0F);

        String title = "BADLION CLIENT";
        drawCenteredString(this.fontRendererObj, title, this.width / 2,
            logoY + logoSize + 8, 0xFFFFFFFF);
        drawCenteredString(this.fontRendererObj, "1.8.9", this.width / 2,
            logoY + logoSize + 23, 0xFF9BA8B5);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
    }
}
