package p1xel.nobuildplus.listener.gui;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import p1xel.nobuildplus.listener.version.FeatureListener;

public class GUIListener implements FeatureListener {

    private final NamespacedKey menu_id_key = new NamespacedKey("nobuildplus", "menu_id");

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        HumanEntity entity = event.getWhoClicked();

        if (!(entity instanceof Player)) {
            return;
        }

        Inventory inventory = event.getClickedInventory();

        if (inventory == null) {
            return;
        }

        InventoryHolder holder = inventory.getHolder();
        if (!(holder instanceof GUIMain || holder instanceof GUIWorld || holder instanceof GUIWorldList
                || holder instanceof GUITemplate || holder instanceof GUITemplateList)) {
            return;
        }

        // 先取消点击，避免后续处理异常时事件未被取消导致物品被拿走
        event.setCancelled(true);

        ItemStack item = inventory.getItem(event.getSlot());
        if (item == null) {
            return;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        if (!container.has(menu_id_key, PersistentDataType.STRING)) {
            return;
        }

        String menuId = container.get(menu_id_key, PersistentDataType.STRING);
        if (menuId == null) {
            return;
        }

        Player player = (Player) entity;

        if (holder instanceof GUIMain) {
            ((GUIMain) holder).check(player, menuId, event.getClick());
        } else if (holder instanceof GUIWorld) {
            ((GUIWorld) holder).check(player, menuId, event.getSlot());
        } else if (holder instanceof GUIWorldList) {
            ((GUIWorldList) holder).check(player, menuId, event.getClick());
        } else if (holder instanceof GUITemplate) {
            ((GUITemplate) holder).check(player, menuId, event.getSlot());
        } else if (holder instanceof GUITemplateList) {
            ((GUITemplateList) holder).check(player, menuId, event.getClick());
        }
    }

    @Override
    public String getName() {
        return "GUIListener 1.15.2+";
    }

    @Override
    public boolean matchRequirement(int[] version) {
        return version[0] > 1 || (version[0] == 1 && (version[1] > 15 || (version[1] == 15 && version[2] >= 2)));
    }
}
