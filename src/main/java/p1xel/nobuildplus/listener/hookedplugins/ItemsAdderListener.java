package p1xel.nobuildplus.listener.hookedplugins;

import dev.lone.itemsadder.api.Events.FurnitureInteractEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import p1xel.nobuildplus.flag.ItemsAdderFlags;
import p1xel.nobuildplus.hook.HookedPlugins;
import p1xel.nobuildplus.world.ProtectedWorld;
import p1xel.nobuildplus.world.WorldManager;

@Deprecated
public class ItemsAdderListener implements Listener {

    @EventHandler
    public void onFurnitureSit(FurnitureInteractEvent event) {
        Entity entity = event.getFurniture().getEntity();
        if (HookedPlugins.cancel(entity)) {
            return;
        }

        String worldName = entity.getWorld().getName();
        ProtectedWorld world = WorldManager.getWorld(worldName);
        if (!ItemsAdderFlags.ia_furniture_sit.isEnabled(world)) {
            return;
        }

        Player player = event.getPlayer();
        if (player.hasPermission(world.getPermission())) {
            return;
        }

        WorldManager.sendMessage(player, world);
        event.setCancelled(true);

    }

}
