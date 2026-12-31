package walksy.crossbowoptimizer.mixin;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.world.World;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import walksy.crossbowoptimizer.CrossbowOptimizer;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin {
    @Inject(method="usageTick",at=@At("HEAD"))
    private void predictLoad(World world, LivingEntity user, ItemStack stack, int remaining, CallbackInfo ci){
        if(!world.isClient || !CrossbowOptimizer.active(user) || CrossbowItem.isCharged(stack))return;
        int elapsed=stack.getMaxUseTime()-remaining;
        int pull=CrossbowItem.getPullTime(stack);
        if(elapsed!=pull)return;
        // Vanilla 1.20.1 uses NBT and already guards against loading a charged stack twice.
        ((CrossbowItem)(Object)this).onStoppedUsing(stack,world,user,remaining);
        if(CrossbowItem.isCharged(stack)){
            user.playSound(SoundEvents.ITEM_CROSSBOW_LOADING_END,1f,1f);
            CrossbowOptimizer.remember(SoundEvents.ITEM_CROSSBOW_LOADING_END);
        }
    }
}
