package com.euphony.book_save_confirmation.neoforge;

import com.euphony.book_save_confirmation.BookSaveConfirmation;
import net.neoforged.fml.common.Mod;

@Mod(BookSaveConfirmation.MOD_ID)
public final class BookSaveConfirmationNeoForge {
    public BookSaveConfirmationNeoForge() {
        BookSaveConfirmation.init();
    }
}
