package walksy.crossbowoptimizer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundEvent;
import java.util.ArrayDeque;
import java.nio.file.Files;
import java.util.Properties;
public class CrossbowOptimizer implements ModInitializer {
    private static boolean enabled=true;
    private record Echo(SoundEvent sound,long time){}
    private static final ArrayDeque<Echo> pending=new ArrayDeque<>();
    public void onInitialize(){
        var file=FabricLoader.getInstance().getConfigDir().resolve("crossbowoptimizer.properties");
        try {
            Properties p=new Properties();
            if(Files.exists(file)){
                try(var in=Files.newInputStream(file)){p.load(in);}
                enabled=Boolean.parseBoolean(p.getProperty("enabled","true"));
            }else Files.writeString(file,"enabled=true\n");
        }catch(java.io.IOException e){System.err.println("Crossbow Optimizer: "+e.getMessage());}
    }
    public static boolean active(LivingEntity user){
        var mc=MinecraftClient.getInstance();
        return enabled && user!=null && user==mc.player && !mc.isInSingleplayer();
    }
    public static void remember(SoundEvent sound){
        if(pending.size()>=16)pending.removeFirst();
        pending.add(new Echo(sound,System.nanoTime()));
    }
    public static boolean consume(SoundEvent sound){
        long now=System.nanoTime();
        pending.removeIf(e->now-e.time()>750000000L);
        for(var it=pending.iterator();it.hasNext();)if(it.next().sound()==sound){it.remove();return true;}
        return false;
    }
}
