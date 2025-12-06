package gay.badstagram.yes_my_resource_pack_is_compatable.mixin;

import net.minecraft.resource.ResourcePackCompatibility;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GameOptions.class)
public class GameOptionsMixin {
    @Redirect(
            method = "addResourcePackProfilesToManager",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/resource/ResourcePackCompatibility;isCompatible()Z"
            )
    )
    private boolean addResourcePackProfilesToManagerIsCompatable(ResourcePackCompatibility instance) {
        return true;
    }

    @Redirect(
            method = "refreshResourcePacks",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/resource/ResourcePackCompatibility;isCompatible()Z"
            )
    )
    private boolean refreshResourcePacksIsCompatable(ResourcePackCompatibility instance) {
        return true;
    }
}
