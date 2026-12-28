package com.refinedmods.refinedstorage.rei.fabric;

import me.shedaniel.rei.api.client.REIRuntime;
import me.shedaniel.rei.api.client.gui.widgets.TextField;
import org.jspecify.annotations.Nullable;

public final class ReiHelper {
    private ReiHelper() {
    }

    @Nullable
    public static String getSearchFieldText() {
        final TextField field = REIRuntime.getInstance().getSearchTextField();
        if (field != null) {
            return field.getText();
        }
        return null;
    }

    public static void setSearchFieldText(final String text) {
        final TextField field = REIRuntime.getInstance().getSearchTextField();
        if (field != null) {
            field.setText(text);
        }
    }
}
