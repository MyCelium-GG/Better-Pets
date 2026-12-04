package my.celium.org.betterpets.compat;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Client calls that differ between Minecraft lines (this copy: 26.4). */
public final class ClientCompat {
    private ClientCompat() {
    }

    public static void blitSprite(GuiGraphicsExtractor gfx, Identifier sprite, int x, int y, int w, int h) {
        gfx.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, w, h);
    }

    public static SimpleSoundInstance uiSound(Holder<SoundEvent> sound) {
        return SimpleSoundInstance.forUI(sound);
    }

    /** The book page turn, a plain sound event before 26.4 and a holder from 26.4 on. */
    public static SimpleSoundInstance pageTurn() {
        return SimpleSoundInstance.forUI(net.minecraft.sounds.SoundEvents.BOOK_PAGE_TURN);
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        widget.setVisible(visible);
    }

    public static void registerImage(Identifier id, String label, NativeImage image) {
        Minecraft.getInstance().getTextureManager().registerProvider(id,
                new ExternalTextureProvider(TextureResources.from2dImage(() -> label, image)));
    }

    /**
     * Draws {@code living} in the box, looking at the GUI point ({@code lookX}, {@code lookY}). 26.4's
     * EntityPortraitWidget helper always follows the real mouse, so this is its math with our look point.
     */
    public static void entity(GuiGraphicsExtractor gfx, int x0, int y0, int x1, int y1, int size,
                              float lookX, float lookY, LivingEntity living) {
        Minecraft mc = Minecraft.getInstance();
        EntityRenderState state = mc.getEntityRenderDispatcher().getRenderer(living).createRenderState(living, 1f);
        state.shadowPieces.clear();
        state.outlineColor = 0;
        if (state instanceof LivingEntityRenderState l) {
            l.boundingBoxWidth /= l.scale;
            l.boundingBoxHeight /= l.scale;
            l.eyeHeight /= l.scale;
            l.scale = 1f;
        }
        float yOffset = state.boundingBoxHeight / 2f;
        float cx = (x0 + x1) / 2f;
        float eyeY = (y0 + y1) / 2f + (yOffset - state.eyeHeight) * size;
        float turnX = (float) Math.atan((cx - lookX) * 0.025f);
        float turnY = (float) Math.atan((eyeY - lookY) * 0.025f);
        Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI);
        Quaternionf tilt = new Quaternionf().rotateX(turnY * 20f * ((float) Math.PI / 180f));
        rotation.mul(tilt);
        if (state instanceof LivingEntityRenderState l) {
            l.bodyRot = 180f + turnX * 20f;
            l.yRot = turnX * 20f;
            l.xRot = l.pose != Pose.FALL_FLYING ? -turnY * 20f : 0f;
        }
        gfx.entity(state, size, new Vector3f(0f, yOffset, 0f), rotation, tilt, x0, y0, x1, y1);
    }
}
