package org.bukkit.event.player;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Called after a player has fully joined and spawned in the world.
 * At this point, it is safe to teleport or modify the player.
 */
public class PlayerSpawnCompleteEvent extends PlayerEvent {
    private static final HandlerList handlers = new HandlerList();

    public PlayerSpawnCompleteEvent(@NotNull Player player) {
        super(player);
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    @NotNull
    public static HandlerList getHandlerList() {
        return handlers;
    }
}
