package walksy.crossbowoptimizer.mixin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import walksy.crossbowoptimizer.CrossbowOptimizer;
@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {
    @Inject(method="onPlaySound",at=@At("HEAD"),cancellable=true)
    private void suppressEcho(PlaySoundS2CPacket packet, CallbackInfo ci){
        var mc=MinecraftClient.getInstance();
        if(!mc.isOnThread() || !CrossbowOptimizer.active(mc.player))return;
        if(mc.player.squaredDistanceTo(packet.getX(),packet.getY(),packet.getZ())<1.0
            && CrossbowOptimizer.consume(packet.getSound().value()))ci.cancel();
    }
}
