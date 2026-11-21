package net.mhodboss.magicknights.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;


public class ExtendedKeyMapping extends KeyMapping {

    private boolean canBeConsumed;
    private boolean wasDown;

    public ExtendedKeyMapping(String description,
                              net.neoforged.neoforge.client.settings.IKeyConflictContext keyConflictContext,
                              final InputConstants.Type inputType,
                              final int keyCode,
                              String category) {
        super(description, keyConflictContext, inputType.getOrCreate(keyCode), category);
    }

    @Override
    public void setDown(boolean value) {
        super.setDown(value);
        if (value && !wasDown) {
            canBeConsumed = true;
        }
        wasDown = value;
    }


    public boolean consume() {
        if (canBeConsumed) {
            canBeConsumed = false;
            return true;
        }
        return false;
    }

    @Override
    @Deprecated
    public boolean consumeClick() {
        return super.consumeClick();
    }
}