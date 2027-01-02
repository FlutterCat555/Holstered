package dev.fluttercat.holstered.mixin;

import dev.fluttercat.holstered.Holstered;
import dev.fluttercat.holstered.TempInterface;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {//should only run if player.

    @Inject(at = @At("HEAD"), method = "getItemBySlot", cancellable = true)
    private void getItemBySlot(EquipmentSlot slot, CallbackInfoReturnable<ItemStack> cir) {
//		List<AbstractClientPlayer> playersList = Minecraft.getInstance().level.players();
//		playersList.get(0).getId()

        if ((Object) this instanceof Player player) {//can i PLEASE just remember this for ONCE..
            if (((TempInterface) player).holstered$isHoldingBackslotItem()) {
                ItemStack backslotItem = player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT);
                if (backslotItem != null) {
                    if (backslotItem != ItemStack.EMPTY) {
                        if (slot.equals(EquipmentSlot.MAINHAND)) {
                            cir.setReturnValue(backslotItem);
                        }
                    }
                }
            }
        }
    }
}
