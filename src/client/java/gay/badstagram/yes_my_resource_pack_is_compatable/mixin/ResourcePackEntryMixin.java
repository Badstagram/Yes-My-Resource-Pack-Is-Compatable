package gay.badstagram.yes_my_resource_pack_is_compatable.mixin;



import net.minecraft.client.gui.screen.pack.PackListWidget.ResourcePackEntry;
import net.minecraft.resource.ResourcePackCompatibility;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ResourcePackEntry.class)
public class ResourcePackEntryMixin {
    @Redirect(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/resource/ResourcePackCompatibility;isCompatible()Z"
            )
    )
    private boolean addResourcePackProfilesToManagerIsCompatable(ResourcePackCompatibility instance) {
        return true;
    }

    @Redirect(
            method = "enable",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/resource/ResourcePackCompatibility;isCompatible()Z"
            )
    )
    private boolean refreshResourcePacksIsCompatable(ResourcePackCompatibility instance) {
        return true;
    }
}
