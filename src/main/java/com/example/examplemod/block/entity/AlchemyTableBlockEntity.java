package com.example.examplemod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AlchemyTableBlockEntity extends BlockEntity {
    public static final int POTIONSLOT1 = 0;

    // Второе зелье.
    public static final int POTIONSLOT2 = 1;

    // Пустая бутылочка,
    // которая потом превращается в результат.
    public static final int POTIONSLOT3 = 2;

    // Порошок ифрита.
    public static final int POTIONSLOT4 = 3;

    // Всего четыре внутренних слота.
    public static final int CONTAINER_SIZE = 4;

    public AlchemyTableBlockEntity(
            BlockPos pos,
            BlockState state
    ) {
        super(
                ModBlockEntities.ALCHEMY_TABLE_BLOCK_ENTITY.get(),
                pos,
                state
        );
    }
}
