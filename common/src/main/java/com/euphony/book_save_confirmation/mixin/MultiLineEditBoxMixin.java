package com.euphony.book_save_confirmation.mixin;

import com.euphony.book_save_confirmation.api.IMultiLineEditBox;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.components.AbstractTextAreaWidget;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiLineEditBox.class)
public abstract class MultiLineEditBoxMixin extends AbstractTextAreaWidget implements IMultiLineEditBox {
    @Unique
    private static boolean book_save_confirmation$isModified;

    public MultiLineEditBoxMixin(int i, int j, int k, int l, Component component) {
        super(i, j, k, l, component, AbstractScrollArea.defaultSettings(4));
    }

    @ModifyReturnValue(method = "charTyped", at = @At("RETURN"))
    private boolean book_save_confirmation$charTypedInject(boolean original) {
        if (original) {
            book_save_confirmation$isModified = true;
        }
        return original;
    }

    @Override
    public void book_save_confirmation$setIsModified(boolean isModified) {
        book_save_confirmation$isModified = isModified;
    }

    @Override
    public boolean book_save_confirmation$getIsModified() {
        return book_save_confirmation$isModified;
    }
}
