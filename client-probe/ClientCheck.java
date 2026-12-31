package probe;
public class ClientCheck implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){
 try {
 for(String name:new String[]{"net.minecraft.item.CrossbowItem","net.minecraft.client.network.ClientPlayNetworkHandler","walksy.crossbowoptimizer.CrossbowOptimizer"}){
 Class.forName(name,false,getClass().getClassLoader());
 System.out.println("PASS "+name);
 }
 net.minecraft.SharedConstants.createGameVersion(); net.minecraft.Bootstrap.initialize();
 var sound=net.minecraft.sound.SoundEvents.ITEM_CROSSBOW_LOADING_END;
 var other=net.minecraft.sound.SoundEvents.ITEM_CROSSBOW_SHOOT;
 walksy.crossbowoptimizer.CrossbowOptimizer.remember(sound);
 if(walksy.crossbowoptimizer.CrossbowOptimizer.consume(other) ||
    !walksy.crossbowoptimizer.CrossbowOptimizer.consume(sound) ||
    walksy.crossbowoptimizer.CrossbowOptimizer.consume(sound))throw new AssertionError("echo");
 walksy.crossbowoptimizer.CrossbowOptimizer.remember(sound);
 Thread.sleep(800);
 if(walksy.crossbowoptimizer.CrossbowOptimizer.consume(sound))throw new AssertionError("expired echo");
 System.out.println("PASS echo matching and expiry");
 }catch(Throwable e){e.printStackTrace();System.exit(1);}
 System.exit(0);
 }
}

