package com.euphony.book_save_confirmation.mixin;

import com.euphony.book_save_confirmation.api.IMultiLineEditBox;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BookEditScreen.class)
public abstract class BookEditScreenMixin extends Screen {
    @Shadow
    private MultiLineEditBox page;

    @Unique
    private boolean book_save_confirmation$isModified;

    protected BookEditScreenMixin(Component component) {
        super(component);
    }

    @Inject(
            method = "appendPageToBook",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screens/inventory/BookEditScreen;getNumPages()I",
                    shift = At.Shift.AFTER))
    private void book_save_confirmation$appendPageToBookInject(CallbackInfo ci) {
        this.book_save_confirmation$isModified = true;
    }

    @Override
    public void onClose() {
        if (this.book_save_confirmation$isModified
                || ((IMultiLineEditBox) this.page).book_save_confirmation$getIsModified()) {
            this.minecraft.setScreen(new ConfirmScreen(
                    response -> {
                        if (response) {
                            this.book_save_confirmation$isModified = false;
                            ((IMultiLineEditBox) this.page).book_save_confirmation$setIsModified(false);
                            this.minecraft.setScreen(null);
                        } else {
                            this.minecraft.setScreen(this);
                        }
                    },
                    Component.translatable("message.book_save_confirmation.book_save.title"),
                    Component.translatable("message.book_save_confirmation.book_save.question")));
        } else {
            super.onClose();
        }
    }
}
