package my.celium.org.betterpets.compat;

import java.util.SequencedSet;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;

/** Calls that differ between Minecraft lines (this copy: 26.4, block sounds come in collections). */
public final class Compat {
    private Compat() {
    }

    public static SoundEvent woolPlace() {
        return sound(SoundEvents.WOOL.placeSound());
    }

    public static SoundEvent woolBreak() {
        return sound(SoundEvents.WOOL.breakSound());
    }

    public static SoundEvent snowBreak() {
        return sound(SoundEvents.SNOW.breakSound());
    }

    private static SoundEvent sound(java.util.Optional<Holder<SoundEvent>> sound) {
        return sound.map(Holder::value).orElse(SoundEvents.UI_BUTTON_CLICK.value());
    }

    /** A tooltip display that hides the whole tooltip. */
    public static TooltipDisplay hiddenTooltip(SequencedSet<DataComponentType<?>> hidden) {
        return new TooltipDisplay(TooltipDisplay.DEFAULT.splitLines(), true, hidden);
    }
}
