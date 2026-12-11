package com.example.examplemod.entity;

import com.example.examplemod.ExampleMod;

import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

public final class ModEntitySpawns {

public static void registerSpawnPlacements(
  RegisterSpawnPlacementsEvent event
) {
    event.register(
    ExampleMod.CRYSTAL_SPIDER.get(),
    SpawnPlacementTypes.ON_GROUND,
    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
    CrystalSpider::checkCrystalSpiderSpawnRules,
    RegisterSpawnPlacementsEvent.Operation.REPLACE
    );
  }

private ModEntitySpawns() {
}
}
