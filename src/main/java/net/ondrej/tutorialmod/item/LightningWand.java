package net.ondrej.tutorialmod.item;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.server.world.ServerWorld;


public class LightningWand extends Item {
    public LightningWand(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        // Server-side only: prevents desync & ghost entities
        if (world.isClient()) {
            user.swingHand(hand);
            return ActionResult.SUCCESS;
        }

        user.swingHand(hand, true);

        // How far the spell can reach
        double range = 30.0;

        // Raycast from the player's eyes in the look direction
        HitResult hit = user.raycast(
                range,
                1.0F,          // tick delta (1.0 is fine for item use)
                false          // ignore fluids
        );

        if (hit.getType() != HitResult.Type.BLOCK) {
            return ActionResult.PASS; // nothing meaningful hit
        }

        BlockPos strikePos = BlockPos.ofFloored(hit.getPos());

        // Spawn lightning bolt
        ServerWorld serverWorld = (ServerWorld) world;

        LightningEntity lightning =
                new LightningEntity(EntityType.LIGHTNING_BOLT, serverWorld);

        lightning.refreshPositionAfterTeleport(
                strikePos.getX() + 0.5,
                strikePos.getY(),
                strikePos.getZ() + 0.5
        );

        serverWorld.spawnEntity(lightning);

        return ActionResult.SUCCESS;
    }

}
