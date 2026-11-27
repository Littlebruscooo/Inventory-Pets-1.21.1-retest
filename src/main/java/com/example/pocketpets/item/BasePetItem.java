package com.example.pocketpets.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public abstract class BasePetItem extends Item {
    private final Item favoriteFood;

    public BasePetItem(Settings settings, Item favoriteFood) {
        super(settings);
        this.favoriteFood = favoriteFood;
    }

    protected boolean tryFeedOrConsume(World world, PlayerEntity player, ItemStack petStack) {
        if (petStack.getDamage() < petStack.getMaxDamage() - 1) {
            petStack.setDamage(petStack.getDamage() + 1);
            return true;
        }
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack invStack = player.getInventory().getStack(i);
            if (invStack.isOf(favoriteFood)) {
                invStack.decrement(1);
                petStack.setDamage(0);
                world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS, 0.8f, 1.2f);
                return true;
            }
        }
        return false;
    }
}
