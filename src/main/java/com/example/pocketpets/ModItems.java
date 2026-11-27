package com.example.pocketpets;

import com.example.pocketpets.item.AbilityPetItem;
import com.example.pocketpets.item.PassivePetItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;

public class ModItems {
    public static final List<Item> ALL_PETS = new ArrayList<>();

    private static Item.Settings petSettings(int uses) {
        return new Item.Settings().maxCount(1).maxDamage(uses);
    }

    private static <T extends Item> T register(String name, T item) {
        ALL_PETS.add(item);
        return Registry.register(Registries.ITEM, Identifier.of(PocketPetsMod.MOD_ID, name), item);
    }

    public static final Item CREEPER_PET = register("creeper_pet", new AbilityPetItem(
            petSettings(24), Items.GUNPOWDER, 40, (world, player) -> {
                PocketPetsMod.FALL_IMMUNE_PLAYERS.add(player.getUuid());
                world.createExplosion(player, player.getX(), player.getY(), player.getZ(), 2.0F, World.ExplosionSourceType.NONE);
                player.addVelocity(0.0, 1.35, 0.0);
                player.velocityModified = true;
            }
    ));

    public static final Item ENDERMAN_PET = register("enderman_pet", new AbilityPetItem(
            petSettings(16), Items.ENDER_PEARL, 30, (world, player) -> {
                HitResult hit = player.raycast(32.0D, 0.0F, false);
                Vec3d pos = hit.getPos();
                player.requestTeleport(pos.x, pos.y + 0.5, pos.z);
                world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }
    ));

    public static final Item BLAZE_PET = register("blaze_pet", new AbilityPetItem(
            petSettings(20), Items.BLAZE_POWDER, 25, (world, player) -> {
                Vec3d look = player.getRotationVec(1.0F);
                SmallFireballEntity fireball = new SmallFireballEntity(world, player, look);
                fireball.setPosition(player.getX() + look.x, player.getEyeY(), player.getZ() + look.z);
                world.spawnEntity(fireball);
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 200, 0));
            }
    ));

    public static final Item IRON_GOLEM_PET = register("iron_golem_pet", new AbilityPetItem(
            petSettings(16), Items.IRON_NUGGET, 100, (world, player) -> {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 200, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 200, 1));
            }
    ));

    public static final Item COW_PET = register("cow_pet", new AbilityPetItem(
            petSettings(20), Items.WHEAT, 40, (world, player) -> {
                player.clearStatusEffects();
                world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_COW_MILK, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }
    ));

    public static final Item CHICKEN_PET = register("chicken_pet", new PassivePetItem(
            petSettings(30), Items.WHEAT_SEEDS, () -> new StatusEffectInstance[]{
                    new StatusEffectInstance(StatusEffects.SLOW_FALLING, 100, 0, true, false)
            }
    ));

    public static final Item SQUID_PET = register("squid_pet", new PassivePetItem(
            petSettings(30), Items.COD, () -> new StatusEffectInstance[]{
                    new StatusEffectInstance(StatusEffects.WATER_BREATHING, 100, 0, true, false),
                    new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 100, 0, true, false)
            }
    ));

    public static final Item MAGMA_CUBE_PET = register("magma_cube_pet", new PassivePetItem(
            petSettings(30), Items.MAGMA_CREAM, () -> new StatusEffectInstance[]{
                    new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 100, 0, true, false),
                    new StatusEffectInstance(StatusEffects.JUMP_BOOST, 100, 1, true, false)
            }
    ));

    public static void registerAll() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> ALL_PETS.forEach(entries::add));
    }
}
