package xyz.bluspring.kilt.injections.client.gui.screens.inventory;

import java.util.concurrent.atomic.AtomicInteger;

import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.world.inventory.Slot;

public interface AbstractContainerScreenInjection {
    AtomicInteger kilt$slotColor = new AtomicInteger(-2130706433);
    int defaultSlotColor = -2130706433;

    default Slot getSlotUnderMouse() {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getSlotUnderMouse");
    }

    default int getGuiLeft() {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getGuiLeft");
    }

    default int getGuiTop() {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getGuiTop");
    }

    default int getXSize() {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getXSize");
    }

    default int getYSize() {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getYSize");
    }

    default int getSlotColor(int index) {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "getSlotColor");
    }

    default void kilt$setSlotColor(int slotColor) {
        throw KiltHelper.createMixinException(AbstractContainerScreenInjection.class, "kilt$setSlotColor");
    }

}
