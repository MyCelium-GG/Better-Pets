package my.celium.org.betterpets.compat;

import java.util.SequencedSet;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.component.TooltipDisplay;

/** Calls that differ between Minecraft lines (this copy: 26.1 to 26.3). */
public final class Compat {
    private Compat() {
    }

    public static SoundEvent woolPlace() {
        return SoundEvents.WOOL_PLACE;
    }

    public static SoundEvent woolBreak() {
        return SoundEvents.WOOL_BREAK;
    }

    public static SoundEvent snowBreak() {
        return SoundEvents.SNOW_BREAK;
    }

    /** A tooltip display that hides the whole tooltip. */
    public static TooltipDisplay hiddenTooltip(SequencedSet<DataComponentType<?>> hidden) {
        return new TooltipDisplay(true, hidden);
    }
}
