package p1xel.nobuildplus.api;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import p1xel.nobuildplus.Flag;
import p1xel.nobuildplus.FlagRegistry;
import p1xel.nobuildplus.Flags;
import p1xel.nobuildplus.NoBuildPlus;
import p1xel.nobuildplus.hook.HookedPlugins;
import p1xel.nobuildplus.storage.Config;
import p1xel.nobuildplus.storage.FlagsManager;
import p1xel.nobuildplus.storage.Worlds;
import p1xel.nobuildplus.storage.template.Template;
import p1xel.nobuildplus.world.ProtectedWorld;
import p1xel.nobuildplus.world.WorldManager;

import java.util.ArrayList;
import java.util.List;

public class NBPAPI implements NoBuildPlusAPI {

    private final String version;

    public NBPAPI() {
        this.version = "v0.5";
    }

    @Override
    public String getVersion() {
        return this.version;
    }

    @Override
    public void registerFlag(Flag flag) {
        FlagRegistry.registerFlag(flag);
        FlagsManager.defaultFlagList();
    }

    @Override
    public boolean canDo(String world, Flag flag) {
        return !flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flags flag) {
        return flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flag flag) {
        return flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flag flag, Player player) {
        return !HookedPlugins.cancel(player) && flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flag flag, Location location) {
        return !HookedPlugins.cancel(location) && flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flag flag, Entity entity) {
        return !HookedPlugins.cancel(entity) && flag.isEnabled(world);
    }

    @Override
    public boolean canExecute(String world, Flag flag, Block block) {
        return !HookedPlugins.cancel(block) && flag.isEnabled(world);
    }

    @Override
    public ProtectedWorld getWorld(String worldName) {
        return WorldManager.getWorld(worldName);
    }

    @Override
    public String getLang() {
        return Config.getLanguage();
    }

    @Override
    public boolean isWorldEnabled(String world) {
        return WorldManager.getWorld(world) != null;
    }

    @Override
    public boolean enableWorld(String worldName) {
        if (worldName == null || worldName.trim().isEmpty() || Bukkit.getWorld(worldName) == null) {
            return false;
        }
        if (isWorldEnabled(worldName)) {
            return true;
        }
        WorldManager.enableWorld(worldName);
        return isWorldEnabled(worldName);
    }

    @Override
    public boolean enableWorld(String worldName, String templateName) {
        if (!enableWorld(worldName)) {
            return false;
        }
        return applyTemplate(worldName, templateName);
    }

    @Override
    public boolean disableWorld(String worldName) {
        if (!isWorldEnabled(worldName)) {
            return false;
        }
        WorldManager.removeWorld(worldName);
        return !isWorldEnabled(worldName);
    }

    @Override
    public boolean applyTemplate(String worldName, String templateName) {
        if (worldName == null || templateName == null) {
            return false;
        }
        ProtectedWorld world = WorldManager.getWorld(worldName);
        Template template = NoBuildPlus.getTemplateManager().getTemplate(templateName);
        if (world == null || template == null) {
            return false;
        }
        WorldManager.applyTemplate(world, template);
        return true;
    }

    @Override
    public List<String> getTemplateNames() {
        List<String> names = new ArrayList<>();
        for (Template template : NoBuildPlus.getTemplateManager().getTemplates()) {
            names.add(template.getName());
        }
        return names;
    }

    @Override
    public boolean isFlagEnabled(String flag) {
        return FlagsManager.isInTheFlagsList(flag) || FlagsManager.getFlagsIsEnabled(flag);
    }

    @Deprecated
    @Override
    public boolean getFlag(String world, String flag) {
        return Worlds.getFlag(world, flag);
    }



}
