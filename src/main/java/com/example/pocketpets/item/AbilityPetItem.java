package com.example.pocketpets.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class AbilityPetItem extends BasePetItem {
    @FunctionalInterface
    public interface PetAction { void activate(World world, PlayerEntity player); }

    private final int cooldownTicks;
    private final PetAction action;

    public AbilityPetItem(Settings settings, Item favoriteFood, int cooldownTicks, PetAction action) {
        super(settings, favoriteFood);
        this.cooldownTicks = cooldownTicks;
        this.action = action;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            if (!tryFeedOrConsume(world, user, stack)) return TypedActionResult.fail(stack);
            action.activate(world, user);
            user.getItemCooldownManager().set(this, cooldownTicks);
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
