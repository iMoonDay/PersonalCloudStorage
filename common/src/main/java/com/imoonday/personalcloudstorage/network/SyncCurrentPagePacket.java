package com.imoonday.personalcloudstorage.network;

import com.imoonday.personalcloudstorage.client.ClientHandler;
import com.imoonday.personalcloudstorage.client.screen.menu.CloudStorageMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public record SyncCurrentPagePacket(int page) implements NetworkPacket {

    public SyncCurrentPagePacket(FriendlyByteBuf buf) {
        this(buf.readInt());
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeInt(page);
    }

    @Override
    public void handle(@Nullable Player player) {
        if (player != null) {
            Level level = player.level();
            if (level.isClientSide) {
                ClientHandler.updateCurrentPage(page);
            } else if (player.containerMenu instanceof CloudStorageMenu menu) {
                menu.turnToPage(page);
            }
        }
    }
}
