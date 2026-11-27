package com.example.pocketpets;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class PocketPetsMod implements ModInitializer {
    public static final String MOD_ID = "pocketpets";
    public static final Set<UUID> FALL_IMMUNE_PLAYERS = new HashSet<>();

    @Override
    public void onInitialize() {
        ModItems.registerAll();
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof ServerPlayerEntity player && source.isOf(DamageTypes.FALL)) {
                if (FALL_IMMUNE_PLAYERS.remove(player.getUuid())) {
                    return false;
                }
            }
            return true;
        });
    }
}
