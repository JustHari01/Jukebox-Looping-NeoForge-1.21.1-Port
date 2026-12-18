package dev.hariporter.jukebox.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.hariporter.jukebox.JukeboxLooping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.JukeboxSongPlayer;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(JukeboxSongPlayer.class)
abstract class JukeboxFinishMixin {
    @Shadow @Final private BlockPos blockPos;
    @Shadow private Holder<JukeboxSong> song;

    @WrapOperation(method="tick(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/level/block/state/BlockState;)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/world/item/JukeboxSongPlayer;stop(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/level/block/state/BlockState;)V"),require=1,allow=1)
    private void jukeboxLooping$finishOnly(JukeboxSongPlayer player,LevelAccessor world,BlockState state,Operation<Void> stop){
        if(world instanceof ServerLevel l&&song!=null&&l.getBlockEntity(blockPos) instanceof JukeboxBlockEntity jb
            &&jb.getSongPlayer()==player&&JukeboxLooping.shouldLoop(l,blockPos)
            &&JukeboxSong.fromStack(l.registryAccess(),jb.getTheItem()).filter(song::equals).isPresent()){
            player.play(world,song);
        }else stop.call(player,world,state);
    }
}
