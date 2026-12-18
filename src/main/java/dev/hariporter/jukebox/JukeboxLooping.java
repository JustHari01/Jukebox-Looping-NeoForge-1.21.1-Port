package dev.hariporter.jukebox;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.Mod;

@Mod(JukeboxLooping.ID)
public final class JukeboxLooping {
    public static final String ID="jukebox_looping";
    public static final TagKey<Block> FORCE=TagKey.create(Registries.BLOCK,ResourceLocation.fromNamespaceAndPath(ID,"force_loop"));
    public static final TagKey<Block> BLOCK=TagKey.create(Registries.BLOCK,ResourceLocation.fromNamespaceAndPath(ID,"block_loop"));
    public static boolean shouldLoop(ServerLevel l,BlockPos pos){
        var state=l.getBlockState(pos);
        if(state.is(FORCE))return true;
        if(state.is(BLOCK))return false;
        return l.getBlockEntity(pos.below())==null;
    }
}
