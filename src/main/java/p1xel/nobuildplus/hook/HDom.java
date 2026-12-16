package p1xel.nobuildplus.hook;

import cn.lunadeer.dominion.api.DominionAPI;
import cn.lunadeer.dominion.api.dtos.DominionDTO;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import p1xel.nobuildplus.NoBuildPlus;
import p1xel.nobuildplus.listener.hookedplugins.DominionListener;
import p1xel.nobuildplus.storage.Config;
import p1xel.nobuildplus.storage.Logger;

import java.util.Collections;
import java.util.List;


public class HDom extends Hooks {

    private DominionAPI dominionAPI = null;
    private final boolean enabled = Config.isDominionEnabled();

    public HDom() {
        try {
            dominionAPI = DominionAPI.getInstance();
        } catch (Exception e) {
            NoBuildPlus.getInstance().getLogger().info("Dominion function loading failure.");
        }
    }

    @Override
    public List<Listener> getListeners() {
        return Collections.singletonList(new DominionListener());
    }

    @Override
    public boolean cancel(Location loc) {
        return getDominion(loc) != null;
    }

    @Override
    public boolean cancel(Player p) {
        return getDominion(p.getLocation()) != null;
    }

    @Override
    public boolean cancel(Block b) {
        return getDominion(b.getLocation()) != null;
    }

    @Override
    public boolean cancel(Entity e) {
        return getDominion(e.getLocation()) != null;
    }

    /**
     * 查询指定位置所属的 Dominion 领地，异常或功能未启用时返回 null。
     *
     * @param loc 要查询的位置
     * @return 所在领地，不存在或查询失败时返回 null
     */
    private DominionDTO getDominion(Location loc) {
        if (!enabled || dominionAPI == null) {
            return null;
        }
        try {
            return dominionAPI.getDominion(loc);
        } catch (Exception e) {
            Logger.debug("Dominion query failed at " + loc + ": " + e.getMessage());
            return null;
        }
    }


}
