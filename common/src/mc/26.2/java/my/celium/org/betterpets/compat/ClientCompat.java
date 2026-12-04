package my.celium.org.betterpets.compat;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;

/** Client calls that differ between Minecraft lines (this copy: 26.1 to 26.3). */
public final class ClientCompat {
    private ClientCompat() {
    }

    public static void blitSprite(GuiGraphicsExtractor gfx, Identifier sprite, int x, int y, int w, int h) {
        gfx.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, w, h);
    }

    public static SimpleSoundInstance uiSound(Holder<SoundEvent> sound) {
        return SimpleSoundInstance.forUI(sound, 1f);
    }

    /** The book page turn, a plain sound event before 26.4 and a holder from 26.4 on. */
    public static SimpleSoundInstance pageTurn() {
        return SimpleSoundInstance.forUI(net.minecraft.sounds.SoundEvents.BOOK_PAGE_TURN, 1f);
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        widget.visible = visible;
    }

    public static void registerImage(Identifier id, String label, NativeImage image) {
        Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> label, image));
    }

    /** Draws {@code living} in the box, looking at the GUI point ({@code lookX}, {@code lookY}). */
    public static void entity(GuiGraphicsExtractor gfx, int x0, int y0, int x1, int y1, int size,
                              float lookX, float lookY, LivingEntity living) {
        InventoryScreen.extractEntityInInventoryFollowsMouse(gfx, x0, y0, x1, y1, size, 0f, lookX, lookY, living);
    }
}
