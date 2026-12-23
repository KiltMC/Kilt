package xyz.bluspring.kilt.workarounds

import net.minecraft.core.HolderLookup
import net.minecraft.nbt.CompoundTag
import xyz.bluspring.kilt.util.KiltHelper

interface AttachmentHolderWorkaround {
    fun deserializeAttachments(provider: HolderLookup.Provider, tag: CompoundTag) {
        throw KiltHelper.createMixinException(AttachmentHolderWorkaround::class.java, "deserializeAttachments")
    }

    fun serializeAttachments(provider: HolderLookup.Provider): CompoundTag? {
        throw KiltHelper.createMixinException(AttachmentHolderWorkaround::class.java, "serializeAttachments")
    }
}
