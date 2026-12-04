package com.example.examplemod.entity;

import com.example.examplemod.ExampleMod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class TemporaryLightManager {

    private static final Map<ServerLevel, Map<BlockPos, Long>> LIGHTS =
            new HashMap<>();


    public static void addLight(
            ServerLevel level,
            BlockPos pos,
            int duration
    ) {

        long removeTime =
                level.getGameTime() + duration;

        LIGHTS
                .computeIfAbsent(
                        level,
                        key -> new HashMap<>()
                )
                .put(
                        pos.immutable(),
                        removeTime
                );
    }


    @SubscribeEvent
    public static void onLevelTick(
            LevelTickEvent.Post event
    ) {

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }


        Map<BlockPos, Long> worldLights =
                LIGHTS.get(level);

        if (worldLights == null) {
            return;
        }


        long currentTime =
                level.getGameTime();

        Iterator<Map.Entry<BlockPos, Long>> iterator =
                worldLights.entrySet().iterator();


        while (iterator.hasNext()) {

            Map.Entry<BlockPos, Long> entry =
                    iterator.next();


            if (currentTime >= entry.getValue()) {

                BlockPos pos =
                        entry.getKey();


                if (
                        level
                                .getBlockState(pos)
                                .is(Blocks.LIGHT)
                ) {

                    level.removeBlock(
                            pos,
                            false
                    );
                }


                iterator.remove();
            }
        }
    }


    private TemporaryLightManager() {
    }
}
