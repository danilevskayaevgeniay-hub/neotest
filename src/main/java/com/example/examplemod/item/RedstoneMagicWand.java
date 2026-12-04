package com.example.examplemod.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import com.example.examplemod.entity.RedstoneProjectile;
import com.example.examplemod.ExampleMod;

public class RedstoneMagicWandItem extends Item {

    public RedstoneMagicWandItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            RedstoneProjectile projectile =
                    new RedstoneProjectile(level, player);

            projectile.shootFromRotation(
                    player,
                    player.getXRot(),
                    player.getYRot(),
                    0.0F,
                    1.5F,
                    1.0F
            );

            level.addFreshEntity(projectile);

            if (stack.getDamageValue() + 1 >= stack.getMaxDamage()) {
                player.setItemInHand(hand, new ItemStack(ExampleMod.MAGIC_WAND.get()));
            }
            else{
                stack.setDamageValue(stack.getDamageValue() + 1);
            }

            player.getCooldowns().addCooldown(this, 20);
        }

        return InteractionResultHolder.sidedSuccess(
                stack,
                level.isClientSide()
        );
    }
}
