package com.example.companion.modules;

import com.example.companion.CompanionAddon;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.packet.s2c.play.PlaySoundS2Cpacket;

import java.util.HashSet;
import java.util.Set;

public class Activity2Detector extends Module {
    private final SettingGroup sgRender;
    private final Setting<SettingColor> baseColor;
    private final Set<BlockPos> baseCache;

    public Activity2Detector() {
        super(CompanionAddon.CATEGORY, "activity-2.0", "Enhanced base detection via sound packets.");
        this.sgRender = this.settings.createGroup("Render");
        this.baseColor = this.sgRender.add(
            new ColorSetting.Builder()
                .name("base-pillar")
                .defaultValue(new SettingColor(255, 0, 255, 200))
                .build()
        );
        this.baseCache = new HashSet<>();
    }

    public void onActivate() {
        this.baseCache.clear();
    }

    @EventHandler
    private void onPacketReceive(PacketEvent.Receive event) {
        if (event.packet instanceof PlaySoundS2CPacket p) {
            String s = p.getSound().getId().toString();
            if (s.contains("block.chest") || s.contains("block.ender_chest") ||
                s.contains("block.anvil") || s.contains("block.piston") ||
                s.contains("block.hit") || s.contains("block.destroy") ||
                s.contains("entity.player.attack") || s.contains("entity.player.levelup") ||
                s.contains("item.armor.equip") || s.contains("entity.enderman.teleport") ||
                s.contains("entity.generic.explode") || s.contains("entity.ender_dragon.growl") ||
                s.contains("entity.evoker_fangs") || s.contains("entity.experience_orb.pickup") ||
                s.contains("block.lava") || s.contains("entity.item.pickup")) {
                int x = (int) p.getX();
                int y = (int) p.getY();
                int z = (int) p.getZ();
                this.baseCache.add(new BlockPos(x, y, z));
            }
        }
    }

    @EventHandler
    private void onRender(Render3DEvent event) {
        for (BlockPos pos : this.baseCache) {
            double x = pos.getX();
            double y = pos.getY();
            double z = pos.getZ();
            double x2 = x + 1.0;
            double y2 = 319.0;
            double z2 = z + 1.0;
            SettingColor color = this.baseColor.get();
            event.renderer.box(x, y, z, x2, y2, z2, color, color, ShapeMode.Both, 0);
        }
    }
}
