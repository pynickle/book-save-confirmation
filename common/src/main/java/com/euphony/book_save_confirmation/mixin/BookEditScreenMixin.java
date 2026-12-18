package com.euphony.book_save_confirmation.mixin;

import com.euphony.book_save_confirmation.BookPages;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(BookEditScreen.class)
public abstract class BookEditScreenMixin extends Screen {
    @Shadow @Final
    private List<String> pages;

    @Unique
    private List<String> book_save_confirmation$initialPages = List.of();

    protected BookEditScreenMixin(Component component) {
        super(component);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void book_save_confirmation$captureInitialPages(CallbackInfo ci) {
        this.book_save_confirmation$initialPages = BookPages.normalize(this.pages);
    }

    @Override
    public void onClose() {
        if (BookPages.hasUnsavedChanges(this.book_save_confirmation$initialPages, this.pages)) {
            this.minecraft.gui.setScreen(new ConfirmScreen(response -> {
                this.minecraft.gui.setScreen(response ? null : this);
            }, Component.translatable("message.book_save_confirmation.book_save.title"),
                    Component.translatable("message.book_save_confirmation.book_save.question")));
        } else {
            super.onClose();
        }
    }
}
