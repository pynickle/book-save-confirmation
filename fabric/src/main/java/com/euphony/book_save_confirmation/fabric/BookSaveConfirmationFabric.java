package com.euphony.book_save_confirmation.fabric;

import com.euphony.book_save_confirmation.BookSaveConfirmation;
import net.fabricmc.api.ModInitializer;

public final class BookSaveConfirmationFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        BookSaveConfirmation.init();
    }
}
