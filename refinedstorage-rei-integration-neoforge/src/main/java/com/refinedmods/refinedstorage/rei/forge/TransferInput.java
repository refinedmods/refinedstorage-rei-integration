package com.refinedmods.refinedstorage.rei.forge;

import com.refinedmods.refinedstorage.common.support.resource.ItemResource;

import me.shedaniel.rei.api.common.entry.EntryIngredient;
import org.jspecify.annotations.Nullable;

record TransferInput(EntryIngredient ingredient, TransferInputType type, @Nullable ItemResource autocraftableResource) {
}
