package my.celium.org.betterpets.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** A screen whose drawing hook has the same shape on every Minecraft line (this copy: 26.4). */
public abstract class CompatScreen extends Screen {
    protected CompatScreen(Component title) {
        super(title);
    }

    @Override
    public final void extractRenderState(GuiGraphicsExtractor gfx) {
        extract(gfx, gfx.mouseX(), gfx.mouseY(), gfx.partialTicks());
    }

    /** Draws the screen. */
    protected abstract void extract(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick);

    /** Draws the widgets, like {@code super.extractRenderState}. */
    protected final void extractWidgets(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx);
    }
}
