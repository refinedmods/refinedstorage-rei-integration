package com.refinedmods.refinedstorage.rei.forge;

import com.refinedmods.refinedstorage.common.content.Items;

import java.util.function.Supplier;

import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import me.shedaniel.rei.forge.REIPluginCommon;

@REIPluginCommon
public class ReiCommonPlugin implements REICommonPlugin {
    @Override
    public void registerItemComparators(final ItemComparatorRegistry registry) {
        Items.INSTANCE.getControllers().stream().map(Supplier::get).forEach(registry::registerComponents);
    }
}
