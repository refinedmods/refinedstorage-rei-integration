package com.refinedmods.refinedstorage.rei.forge;

import com.refinedmods.refinedstorage.common.grid.AutocraftableResourceHint;
import com.refinedmods.refinedstorage.common.support.Colors;

import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.widgets.Slot;
import me.shedaniel.rei.api.client.registry.transfer.TransferHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

abstract class AbstractTransferHandler implements TransferHandler {
    protected static MutableComponent createAutocraftableHint(final Component component) {
        return component.copy().withColor(Colors.textAutocraftableHint);
    }

    protected static void renderSlotHighlight(final GuiGraphicsExtractor graphics, final Slot slot, final int color) {
        graphics.pose().pushMatrix();
        final Rectangle innerBounds = slot.getInnerBounds();
        graphics.fill(
            innerBounds.x,
            innerBounds.y,
            innerBounds.getMaxX(),
            innerBounds.getMaxY(),
            color
        );
        graphics.pose().popMatrix();
    }
}
